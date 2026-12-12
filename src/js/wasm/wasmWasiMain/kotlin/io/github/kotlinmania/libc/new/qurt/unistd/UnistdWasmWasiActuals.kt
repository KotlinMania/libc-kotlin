@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.unistd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.PidT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.SsizeT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdAccess")
private external fun wasiLibcNewQurtUnistdAccess(p0: Int, p1: Int): Int

public actual fun access(pathname: ConstPtr, mode: CInt): CInt =
    wasiLibcNewQurtUnistdAccess(pathname.rawAddress.toInt(), mode)

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdClose")
private external fun wasiLibcNewQurtUnistdClose(p0: Int): Int

public actual fun close(fd: CInt): CInt =
    wasiLibcNewQurtUnistdClose(fd)

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdLseek")
private external fun wasiLibcNewQurtUnistdLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT =
    wasiLibcNewQurtUnistdLseek(fd, offset, whence)

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdRead")
private external fun wasiLibcNewQurtUnistdRead(p0: Int, p1: Int, p2: Long): Int

public actual fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT =
    wasiLibcNewQurtUnistdRead(fd, buf.rawAddress.toInt(), count.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdWrite")
private external fun wasiLibcNewQurtUnistdWrite(p0: Int, p1: Int, p2: Long): Int

public actual fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT =
    wasiLibcNewQurtUnistdWrite(fd, buf.rawAddress.toInt(), count.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdFtruncate")
private external fun wasiLibcNewQurtUnistdFtruncate(p0: Int, p1: Long): Int

public actual fun ftruncate(fd: CInt, length: OffT): CInt =
    wasiLibcNewQurtUnistdFtruncate(fd, length)

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdUnlink")
private external fun wasiLibcNewQurtUnistdUnlink(p0: Int): Int

public actual fun unlink(pathname: ConstPtr): CInt =
    wasiLibcNewQurtUnistdUnlink(pathname.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdGetcwd")
private external fun wasiLibcNewQurtUnistdGetcwd(p0: Int, p1: Long): Int

public actual fun getcwd(buf: MutPtr, size: SizeT): MutPtr =
    MutPtr(wasiLibcNewQurtUnistdGetcwd(buf.rawAddress.toInt(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdRmdir")
private external fun wasiLibcNewQurtUnistdRmdir(p0: Int): Int

public actual fun rmdir(pathname: ConstPtr): CInt =
    wasiLibcNewQurtUnistdRmdir(pathname.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdGetpid")
private external fun wasiLibcNewQurtUnistdGetpid(): Int

public actual fun getpid(): PidT =
    wasiLibcNewQurtUnistdGetpid()

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdSleep")
private external fun wasiLibcNewQurtUnistdSleep(p0: Int): Int

public actual fun sleep(seconds: CUint): CUint =
    wasiLibcNewQurtUnistdSleep(seconds.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtUnistdSysconf")
private external fun wasiLibcNewQurtUnistdSysconf(p0: Int): Long

public actual fun sysconf(name: CInt): CLong =
    wasiLibcNewQurtUnistdSysconf(name)
