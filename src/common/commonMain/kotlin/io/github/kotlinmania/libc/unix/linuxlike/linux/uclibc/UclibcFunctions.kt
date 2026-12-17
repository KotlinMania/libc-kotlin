package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.Sigval
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.IdT
import io.github.kotlinmania.libc.unix.linuxlike.linux.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.linux.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc.x8664.SiginfoT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.constPtrFromRustCast
import io.github.kotlinmania.rustlang.core.mem.rustDerefPtr
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public expect fun gettimeofday(tp: MutPtr, tz: MutPtr): CInt

public expect fun pthreadRwlockattrGetkindNp(attr: ConstPtr, value: MutPtr): CInt

public expect fun pthreadRwlockattrSetkindNp(attr: MutPtr, value: CInt): CInt

public expect fun ptrace(request: CUint, vararg variadicArgs: Long): CLong

public expect fun sendmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt): CInt

public expect fun recvmmsg(sockfd: CInt, msgvec: MutPtr, vlen: CUint, flags: CInt, timeout: MutPtr): CInt

public expect fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): CInt

public expect fun forkpty(amaster: MutPtr, name: MutPtr, termp: MutPtr, winp: MutPtr): PidT

public expect fun getnameinfo(sa: ConstPtr, salen: SocklenT, host: MutPtr, hostlen: SocklenT, serv: MutPtr, servlen: SocklenT, flags: CInt): CInt

public expect fun pwritev(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT

public expect fun preadv(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT

public expect fun sethostid(hostid: CLong): CInt

public expect fun fanotifyMark(fd: CInt, flags: CUint, mask: ULong, dirfd: CInt, path: ConstPtr): CInt

public expect fun getrlimit64(resource: RlimitResourceT, rlim: MutPtr): CInt

public expect fun setrlimit64(resource: RlimitResourceT, rlim: ConstPtr): CInt

public expect fun getrlimit(resource: RlimitResourceT, rlim: MutPtr): CInt

public expect fun setrlimit(resource: RlimitResourceT, rlim: ConstPtr): CInt

public expect fun getpriority(which: PriorityWhichT, who: IdT): CInt

public expect fun setpriority(which: PriorityWhichT, who: IdT, prio: CInt): CInt

public expect fun getauxval(type: CUlong): CUlong

public fun SiginfoT.siAddr(): MutPtr {
    open class SiginfoSigfault(
        public var siSigno: CInt,
        public var siErrno: CInt,
        public var siCode: CInt,
        public var siAddr: MutPtr,
    )
    fun localTypeLayoutL161C15(): StructTypeLayout<SiginfoSigfault> {
        val structLayout =
            StructLayout.compute(
                name = "SiginfoSigfault",
                fields =
                    listOf(
                        FieldSpec("siSigno", 4L, 4L),
                        FieldSpec("siErrno", 4L, 4L),
                        FieldSpec("siCode", 4L, 4L),
                        FieldSpec("siAddr", 8L, 8L),
                    ),
                repr = ReprKind.C,
            )
        return StructTypeLayout(
            structLayout,
            { addr ->
                SiginfoSigfault(
                    (PrimitiveLayouts.C_INT).readNative(addr),
                    (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                )
            },
            { addr, value ->
                (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.siAddr)
            },
        )
    }
    return (localTypeLayoutL161C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siAddr
}

public fun SiginfoT.siValue(): Sigval {
    open class SiginfoSiValue(
        public var siSigno: CInt,
        public var siErrno: CInt,
        public var siCode: CInt,
        public var siTimerid: CInt,
        public var siOverrun: CInt,
        public var siValue: Sigval,
    )
    fun localTypeLayoutL172C15(): StructTypeLayout<SiginfoSiValue> {
        val structLayout =
            StructLayout.compute(
                name = "SiginfoSiValue",
                fields =
                    listOf(
                        FieldSpec("siSigno", 4L, 4L),
                        FieldSpec("siErrno", 4L, 4L),
                        FieldSpec("siCode", 4L, 4L),
                        FieldSpec("siTimerid", 4L, 4L),
                        FieldSpec("siOverrun", 4L, 4L),
                        FieldSpec("siValue", Sigval.typeLayout().sizeBytes, Sigval.typeLayout().alignBytes),
                    ),
                repr = ReprKind.C,
            )
        return StructTypeLayout(
            structLayout,
            { addr ->
                SiginfoSiValue(
                    (PrimitiveLayouts.C_INT).readNative(addr),
                    (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                    (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    (Sigval.typeLayout()).readNative(addr + structLayout.offsetOf("siValue")),
                )
            },
            { addr, value ->
                (PrimitiveLayouts.C_INT).writeNative(addr, value.siSigno)
                (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.siErrno)
                (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.siCode)
                (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.siTimerid)
                (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.siOverrun)
                (Sigval.typeLayout()).writeNative(addr + structLayout.offsetOf("siValue"), value.siValue)
            },
        )
    }
    return (localTypeLayoutL172C15()).readNative((((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).rawAddress).siValue
}

public fun SiginfoT.sifields(): Sifields = rustDerefPtr<SiginfoF>(((constPtrFromRustCast(this)).let { ptrSrc -> ConstPtr(ptrSrc.rawAddress, ptrSrc.rawMeta) })).sifields

public fun SiginfoT.siPid(): PidT = (this.sifields().sigchld)!!.siPid

public fun SiginfoT.siUid(): UidT = (this.sifields().sigchld)!!.siUid

public fun SiginfoT.siStatus(): CInt = (this.sifields().sigchld)!!.siStatus

public fun SiginfoT.siUtime(): CLong = (this.sifields().sigchld)!!.siUtime

public fun SiginfoT.siStime(): CLong = (this.sifields().sigchld)!!.siStime
