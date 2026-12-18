@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd12

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent()

public actual fun setgrent() {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent()
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale(p0: Int)

public actual fun freelocale(loc: LocaleT) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale(loc.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Long

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname(p0: Int): Int

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12Basename")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Basename(p0: Int): Int

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12Basename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), arg.rawAddress.toInt(), (compar?.rawAddress ?: 0L).toInt())
}
