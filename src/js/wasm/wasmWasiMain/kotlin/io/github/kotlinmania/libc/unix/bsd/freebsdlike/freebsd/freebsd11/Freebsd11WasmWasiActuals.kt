@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent(): Int

public actual fun setgrent(): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent().toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: ConstPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(addr.rawAddress.toInt(), len.toLong(), prot.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(p0: Int): Int

public actual fun freelocale(loc: LocaleT): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(loc.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): CInt =
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(msqid.toInt(), msgp.rawAddress.toInt(), msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(p0: Int): Int

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11Basename")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(p0: Int): Int

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(path.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR")
private external fun wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    wasiLibcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(base.rawAddress.toInt(), num.toLong(), size.toLong(), arg.rawAddress.toInt(), (compar?.rawAddress ?: 0L).toInt())
}
