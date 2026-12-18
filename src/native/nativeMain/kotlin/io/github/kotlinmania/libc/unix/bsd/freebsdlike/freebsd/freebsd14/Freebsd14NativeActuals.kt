@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.IdT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.CpulevelT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.CpuwhichT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14Basename
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.freebsd14.cinterop.libcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun setgrent() {
    libcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent()
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect(addr.rawAddress.toCPointer<ByteVar>(), len.toULong(), prot.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT) {
    libcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale(loc.rawAddress.toCPointer<ByteVar>())
}

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    libcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv(msqid.toInt(), msgp.rawAddress.toCPointer<ByteVar>(), msgsz.toULong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

public actual fun cpusetGetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr, policy: MutPtr): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain(level.toInt(), which.toInt(), id, setsize.toULong(), mask.rawAddress.toCPointer<ByteVar>(), policy.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun cpusetSetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr, policy: CInt): CInt =
    libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain(level.toInt(), which.toInt(), id, setsize.toULong(), mask.rawAddress.toCPointer<ByteVar>(), policy.toInt()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(libcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(libcUnixBsdFreebsdlikeFreebsdFreebsd14Basename(path.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    libcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR(base.rawAddress.toCPointer<ByteVar>(), num.toULong(), size.toULong(), (compar?.rawAddress ?: 0L).toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>())
}

public actual fun kvmKerndisp(kd: MutPtr): KssizeT =
    libcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp(kd.rawAddress.toCPointer<ByteVar>())
