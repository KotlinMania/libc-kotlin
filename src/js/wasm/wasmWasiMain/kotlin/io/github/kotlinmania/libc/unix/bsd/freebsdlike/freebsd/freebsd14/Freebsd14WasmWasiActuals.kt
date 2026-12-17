@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14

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
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent()

public actual fun setgrent() {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Int): Int

public actual fun cpusetGetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr, policy: MutPtr): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress.toInt(), policy.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Int): Int

public actual fun cpusetSetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr, policy: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress.toInt(), policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14Basename")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Basename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14Basename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L).toInt(), arg.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp(p0: Int): Long

public actual fun kvmKerndisp(kd: MutPtr): KssizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp(kd.rawAddress.toInt())
