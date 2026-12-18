@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd15

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.CpulevelT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.CpuwhichT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15Setgrent")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Setgrent()

public actual fun setgrent() {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Setgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15Mprotect")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Mprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Mprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15Freelocale")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Freelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Freelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15Msgrcv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Msgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Msgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15CpusetGetdomain")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15CpusetGetdomain(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Int): Int

public actual fun cpusetGetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr, policy: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15CpusetGetdomain(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress.toInt(), policy.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15CpusetSetdomain")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15CpusetSetdomain(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Int): Int

public actual fun cpusetSetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr, policy: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15CpusetSetdomain(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress.toInt(), policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15Dirname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Dirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Dirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15Basename")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Basename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15Basename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15QsortR")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15QsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15QsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd15KvmKerndisp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15KvmKerndisp(p0: Int): Long

public actual fun kvmKerndisp(kd: MutPtr): KssizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd15KvmKerndisp(kd.rawAddress.toInt())
