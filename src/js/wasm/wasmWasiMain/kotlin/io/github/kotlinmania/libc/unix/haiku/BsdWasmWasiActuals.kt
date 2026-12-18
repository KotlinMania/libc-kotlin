@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdDaemon")
private external fun wasiLibcUnixHaikuBsdDaemon(p0: Int, p1: Int): Int

public actual fun daemon(nochdir: CInt, noclose: CInt): CInt =
    wasiLibcUnixHaikuBsdDaemon(nochdir.toInt(), noclose.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdGetprogname")
private external fun wasiLibcUnixHaikuBsdGetprogname(): Int

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasiLibcUnixHaikuBsdGetprogname().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdSetprogname")
private external fun wasiLibcUnixHaikuBsdSetprogname(p0: Int)

public actual fun setprogname(progname: ConstPtr) {
    wasiLibcUnixHaikuBsdSetprogname(progname.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdArc4random")
private external fun wasiLibcUnixHaikuBsdArc4random(): Int

public actual fun arc4random(): UInt =
    wasiLibcUnixHaikuBsdArc4random().toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdArc4randomUniform")
private external fun wasiLibcUnixHaikuBsdArc4randomUniform(p0: Int): Int

public actual fun arc4randomUniform(upperBound: UInt): UInt =
    wasiLibcUnixHaikuBsdArc4randomUniform(upperBound.toInt()).toUInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdArc4randomBuf")
private external fun wasiLibcUnixHaikuBsdArc4randomBuf(p0: Int, p1: Long)

public actual fun arc4randomBuf(buf: MutPtr, n: SizeT) {
    wasiLibcUnixHaikuBsdArc4randomBuf(buf.rawAddress.toInt(), n.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdMkstemps")
private external fun wasiLibcUnixHaikuBsdMkstemps(p0: Int, p1: Int): Int

public actual fun mkstemps(template: MutPtr, suffixlen: CInt): CInt =
    wasiLibcUnixHaikuBsdMkstemps(template.rawAddress.toInt(), suffixlen.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdStrtonum")
private external fun wasiLibcUnixHaikuBsdStrtonum(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun strtonum(nptr: ConstPtr, minval: CLonglong, maxval: CLonglong, errstr: MutPtr): CLonglong =
    wasiLibcUnixHaikuBsdStrtonum(nptr.rawAddress.toInt(), minval.toLong(), maxval.toLong(), errstr.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdOpenpty")
private external fun wasiLibcUnixHaikuBsdOpenpty(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt =
    wasiLibcUnixHaikuBsdOpenpty(amaster.rawAddress.toInt(), aslave.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdLoginTty")
private external fun wasiLibcUnixHaikuBsdLoginTty(p0: Int): Int

public actual fun loginTty(fd: CInt): CInt =
    wasiLibcUnixHaikuBsdLoginTty(fd.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdForkpty")
private external fun wasiLibcUnixHaikuBsdForkpty(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT =
    wasiLibcUnixHaikuBsdForkpty(amaster.rawAddress.toInt(), name.rawAddress.toInt(), termp.rawAddress.toInt(), winp.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdStrsep")
private external fun wasiLibcUnixHaikuBsdStrsep(p0: Int, p1: Int): Int

public actual fun strsep(string: MutPtr, delimiters: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuBsdStrsep(string.rawAddress.toInt(), delimiters.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdExplicitBzero")
private external fun wasiLibcUnixHaikuBsdExplicitBzero(p0: Int, p1: Long)

public actual fun explicitBzero(buf: MutPtr, len: SizeT) {
    wasiLibcUnixHaikuBsdExplicitBzero(buf.rawAddress.toInt(), len.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdSlInit")
private external fun wasiLibcUnixHaikuBsdSlInit(): Int

public actual fun slInit(): MutPtr =
    MutPtr(wasiLibcUnixHaikuBsdSlInit().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdSlAdd")
private external fun wasiLibcUnixHaikuBsdSlAdd(p0: Int, p1: Int): Int

public actual fun slAdd(sl: MutPtr, n: MutPtr): CInt =
    wasiLibcUnixHaikuBsdSlAdd(sl.rawAddress.toInt(), n.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdSlFree")
private external fun wasiLibcUnixHaikuBsdSlFree(p0: Int, p1: Int)

public actual fun slFree(sl: MutPtr, i: CInt) {
    wasiLibcUnixHaikuBsdSlFree(sl.rawAddress.toInt(), i.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdSlFind")
private external fun wasiLibcUnixHaikuBsdSlFind(p0: Int, p1: Int): Int

public actual fun slFind(sl: MutPtr, n: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixHaikuBsdSlFind(sl.rawAddress.toInt(), n.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdKqueue")
private external fun wasiLibcUnixHaikuBsdKqueue(): Int

public actual fun kqueue(): CInt =
    wasiLibcUnixHaikuBsdKqueue().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdKevent")
private external fun wasiLibcUnixHaikuBsdKevent(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

public actual fun kevent(kq: CInt, changelist: ConstPtr, nchanges: CInt, eventlist: MutPtr, nevents: CInt, timeout: ConstPtr): CInt =
    wasiLibcUnixHaikuBsdKevent(kq.toInt(), changelist.rawAddress.toInt(), nchanges.toInt(), eventlist.rawAddress.toInt(), nevents.toInt(), timeout.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdDlIteratePhdr")
private external fun wasiLibcUnixHaikuBsdDlIteratePhdr(p0: Int, p1: Int): Int

public actual fun dlIteratePhdr(callback: CFnPtr?, data: MutPtr): CInt =
    wasiLibcUnixHaikuBsdDlIteratePhdr((callback?.rawAddress ?: 0L).toInt(), data.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdLutimes")
private external fun wasiLibcUnixHaikuBsdLutimes(p0: Int, p1: Int): Int

public actual fun lutimes(file: ConstPtr, times: ConstPtr): CInt =
    wasiLibcUnixHaikuBsdLutimes(file.rawAddress.toInt(), times.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdPreadv")
private external fun wasiLibcUnixHaikuBsdPreadv(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixHaikuBsdPreadv(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdPwritev")
private external fun wasiLibcUnixHaikuBsdPwritev(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: OffT): SsizeT =
    wasiLibcUnixHaikuBsdPwritev(fd.toInt(), iov.rawAddress.toInt(), iovcnt.toInt(), offset).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixHaikuBsdWait4")
private external fun wasiLibcUnixHaikuBsdWait4(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasiLibcUnixHaikuBsdWait4(pid, status.rawAddress.toInt(), options.toInt(), rusage.rawAddress.toInt())
