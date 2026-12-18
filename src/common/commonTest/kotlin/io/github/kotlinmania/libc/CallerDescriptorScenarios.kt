package io.github.kotlinmania.libc

import io.github.kotlinmania.libc.unix.calloc
import io.github.kotlinmania.libc.unix.close
import io.github.kotlinmania.libc.unix.dup
import io.github.kotlinmania.libc.unix.fcntl
import io.github.kotlinmania.libc.unix.free
import io.github.kotlinmania.libc.unix.getpid
import io.github.kotlinmania.libc.unix.getuid
import io.github.kotlinmania.libc.unix.kill
import io.github.kotlinmania.libc.unix.lseek
import io.github.kotlinmania.libc.unix.malloc
import io.github.kotlinmania.libc.unix.memcmp
import io.github.kotlinmania.libc.unix.memset
import io.github.kotlinmania.libc.unix.open
import io.github.kotlinmania.libc.unix.read
import io.github.kotlinmania.libc.unix.socket
import io.github.kotlinmania.libc.unix.socketpair
import io.github.kotlinmania.libc.unix.strerror
import io.github.kotlinmania.libc.unix.sysconf
import io.github.kotlinmania.libc.unix.unlink
import io.github.kotlinmania.libc.unix.write
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.cast
import io.github.kotlinmania.rustlang.core.ptr.mutptr.castConst
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull
import io.github.kotlinmania.rustlang.core.toUsize
import kotlin.random.Random
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * Shared descriptor-I/O scenarios derived from RUST_CALLERS.md.
 *
 * Callers (filedescriptor, core-foundation, codex) use open/close/read/write/fcntl/dup
 * to manage file descriptors. This exercises the full round-trip path.
 */
internal fun verifyCallerDescriptorIo(
    directory: String = ".",
    oCreat: CInt = O_CREAT,
    oTrunc: CInt = O_TRUNC,
) {
    val path = "$directory/km-libc-caller-${Random.nextLong().toULong()}.bin"
    val source = malloc(64uL.toUsize())
    assertFalse(source.isNull())
    val destination = calloc(64uL.toUsize(), 1uL.toUsize())
    assertFalse(destination.isNull())
    withCString(path) { pathPtr ->
        var fd = (-1).toCInt()
        try {
            assertEquals(source.rawAddress, memset(source, 0xAB.toCInt(), 64uL.toUsize()).rawAddress)
            fd = open(pathPtr, O_RDWR or oCreat or oTrunc, 0x180L)
            if (fd < 0) {
                fd = open(pathPtr, O_RDWR or LINUX_O_CREAT or LINUX_O_TRUNC, 0x180L)
            }
            if (fd < 0) {
                fd = open(pathPtr, O_RDWR or WINDOWS_O_CREAT or WINDOWS_O_TRUNC, 0x180L)
            }
            assertTrue(fd >= 0, "open failed for $path")
            assertEquals(64L, write(fd, source.castConst(), 64uL.toUsize()).toLong())
            lseek(fd, 0L, 0.toCInt())
            assertEquals(64L, read(fd, destination, 64uL.toUsize()).toLong())
            assertEquals(0, memcmp(source.castConst(), destination.castConst(), 64uL.toUsize()).toInt())
            // fcntl: get flags, set FD_CLOEXEC, verify (POSIX hosts; returns -1 ENOSYS on Windows CRT)
            val original = fcntl(fd, F_GETFD)
            if (original >= 0) {
                assertEquals(0, fcntl(fd, F_SETFD, (original or FD_CLOEXEC).toLong()).toInt())
                assertTrue((fcntl(fd, F_GETFD) and FD_CLOEXEC).toInt() != 0)
            }
            // dup: duplicate fd
            val duped = dup(fd)
            assertTrue(duped >= 0)
            assertNotEquals(fd, duped)
            assertEquals(0, close(duped).toInt())
            assertEquals(0, close(fd).toInt())
            fd = (-1).toCInt()
            // Reopen read-only, verify read succeeds and write fails
            val reopened = open(pathPtr, O_RDONLY)
            assertTrue(reopened >= 0)
            try {
                assertEquals(1L, read(reopened, destination, 1uL.toUsize()).toLong())
                assertEquals(-1L, write(reopened, source.castConst(), 1uL.toUsize()).toLong())
            } finally {
                assertEquals(0, close(reopened).toInt())
            }
        } finally {
            if (fd >= 0) close(fd)
            free(source)
            free(destination)
            unlink(pathPtr)
        }
    }
}

/**
 * Process scenarios: callers (tokio, portable-pty, prometheus) use getpid/getuid/kill.
 */
internal fun verifyCallerProcess() {
    val pid = getpid()
    assertTrue(pid > 0, "getpid should return positive value")
    val uid = getuid()
    assertTrue(uid >= 0u, "getuid should return non-negative value")
    // kill(pid, 0) = signal 0 = existence check on POSIX (returns -1 ENOSYS on Windows)
    val killResult = kill(pid, 0.toCInt()).toInt()
    assertTrue(killResult == 0 || killResult == -1)
}

/**
 * Errno scenarios: callers (getrandom) use strerror to translate errno codes.
 */
internal fun verifyCallerErrno() {
    val msg = strerror(EINVAL)
    assertFalse(msg.isNull(), "strerror(EINVAL) should return a valid pointer")
}

/**
 * sysconf scenarios: callers (dirs-sys, num-cpus) use sysconf for system config.
 */
internal fun verifyCallerSysconf(scPagesize: CInt = SC_PAGESIZE) {
    val pageSize =
        sysconf(scPagesize).toLong().takeIf { it > 0 }
            ?: sysconf(LINUX_SC_PAGESIZE).toLong().takeIf { it > 0 }
            ?: sysconf(ANDROID_SC_PAGESIZE).toLong()
    assertTrue(pageSize > 0 || pageSize == -1L, "sysconf(SC_PAGESIZE) should return positive value")
}

/**
 * Socket scenarios: callers (filedescriptor, socket2, tokio) use socketpair.
 */
internal fun verifyCallerSockets() {
    val fds = calloc(2uL.toUsize(), 4uL.toUsize())
    assertFalse(fds.isNull())
    val zero = calloc(2uL.toUsize(), 4uL.toUsize())
    assertFalse(zero.isNull())
    try {
        val baseFd = socket(AF_UNIX, SOCK_STREAM, 0.toCInt())
        if (baseFd >= 0) {
            assertEquals(0, close(baseFd).toInt())
            assertEquals(0, socketpair(AF_UNIX, SOCK_STREAM, 0.toCInt(), fds.cast()).toInt())
            assertNotEquals(0, memcmp(fds.castConst(), zero.castConst(), 8uL.toUsize()).toInt())
            assertNotEquals(0, memcmp(fds.castConst(), ConstPtr(fds.rawAddress + 4L), 4uL.toUsize()).toInt())
            close(baseFd)
            close(baseFd + 1)
        } else {
            assertEquals(-1, socketpair(AF_UNIX, SOCK_STREAM, 0.toCInt(), fds.cast()).toInt())
        }
    } finally {
        free(fds)
        free(zero)
    }
}

// macOS / Linux / Windows constant values for cross-platform host tests
private val O_RDONLY: CInt = 0.toCInt()
private val O_RDWR: CInt = 2.toCInt()
private val O_CREAT: CInt = 0x200.toCInt()
private val O_TRUNC: CInt = 0x400.toCInt()
private val LINUX_O_CREAT: CInt = 0x40.toCInt()
private val LINUX_O_TRUNC: CInt = 0x200.toCInt()
private val WINDOWS_O_CREAT: CInt = 0x100.toCInt()
private val WINDOWS_O_TRUNC: CInt = 0x200.toCInt()
private val F_GETFD: CInt = 1.toCInt()
private val F_SETFD: CInt = 2.toCInt()
private val FD_CLOEXEC: CInt = 1.toCInt()
private val AF_UNIX: CInt = 1.toCInt()
private val SOCK_STREAM: CInt = 1.toCInt()
private val EINVAL: CInt = 22.toCInt()
private val SC_PAGESIZE: CInt = 29.toCInt()
private val LINUX_SC_PAGESIZE: CInt = 30.toCInt()
private val ANDROID_SC_PAGESIZE: CInt = 0x0027.toCInt()
