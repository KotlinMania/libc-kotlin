@file:OptIn(ExperimentalUnsignedTypes::class)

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

private object UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge {
    init {
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent()

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect(addr: Long, len: Long, prot: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale(loc: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv(msqid: Int, msgp: Long, msgsz: Long, msgtyp: Long, msgflg: Int): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain(level: Int, which: Int, id: Long, setsize: Long, mask: Long, policy: Long): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain(level: Int, which: Int, id: Long, setsize: Long, mask: Long, policy: Int): Int

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname(path: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14Basename(path: Long): Long

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR(base: Long, num: Long, size: Long, compar: Long, arg: Long)

    @JvmStatic
    external fun libcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp(kd: Long): Long
}

public actual fun setgrent() {
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent()
}

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect(addr.rawAddress, len.toLong(), prot.toInt()).toCInt()

public actual fun freelocale(loc: LocaleT) {
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale(loc.rawAddress)
}

public actual fun msgrcv(msqid: CInt, msgp: MutPtr, msgsz: SizeT, msgtyp: CLong, msgflg: CInt): SsizeT =
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv(msqid.toInt(), msgp.rawAddress, msgsz.toLong(), msgtyp.toLong(), msgflg.toInt()).toIsize()

public actual fun cpusetGetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: MutPtr, policy: MutPtr): CInt =
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress, policy.rawAddress).toCInt()

public actual fun cpusetSetdomain(level: CpulevelT, which: CpuwhichT, id: IdT, setsize: SizeT, mask: ConstPtr, policy: CInt): CInt =
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain(level.toInt(), which.toInt(), id, setsize.toLong(), mask.rawAddress, policy.toInt()).toCInt()

public actual fun dirname(path: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname(path.rawAddress))

public actual fun basename(path: MutPtr): MutPtr =
    MutPtr(UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14Basename(path.rawAddress))

public actual fun qsortR(base: MutPtr, num: SizeT, size: SizeT, compar: CFnPtr?, arg: MutPtr) {
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR(base.rawAddress, num.toLong(), size.toLong(), (compar?.rawAddress ?: 0L), arg.rawAddress)
}

public actual fun kvmKerndisp(kd: MutPtr): KssizeT =
    UnixBsdFreebsdlikeFreebsdFreebsd14JniBridge.libcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp(kd.rawAddress)
