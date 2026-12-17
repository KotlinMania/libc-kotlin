@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11Basename
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd11.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun setgrent(): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent().toCInt()

public actual fun mprotect(addr: ConstPtr, len: SizeT, prot: CInt): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(loc.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(msqid.toInt(), msgp.rawAddress.toCPointer<ByteVar>(), msgsz.toULong(), msgtyp.toLong(), msgflg.toInt()).toCInt()

public actual fun dirname(path: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun basename(path: ConstPtr): MutPtr =
    MutPtr(libcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, arg: MutPtr, compar: CFnPtr?) {
    libcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(base.rawAddress.toCPointer<ByteVar>(), num.toULong(), size.toULong(), arg.rawAddress.toCPointer<ByteVar>(), (compar?.rawAddress ?: 0L).toCPointer<ByteVar>())
}
