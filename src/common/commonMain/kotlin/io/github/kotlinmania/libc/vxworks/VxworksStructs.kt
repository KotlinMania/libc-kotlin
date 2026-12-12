@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.vxworks

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.fmt.DebugStruct
import io.github.kotlinmania.rustlang.core.fmt.Error
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result

public fun interface FnCallback {
    public operator fun invoke(arg0: CInt): Nothing
}

// Dummy functions, these don't really exist in VxWorks.
// wait.h macros
// bPthreadCondattrT.h
public open class PthreadCondattrT(
    public var condAttrStatus: CInt,
    public var condAttrPshared: CInt,
    public var condAttrClockId: ClockidT,
) {
    public open fun clone(): PthreadCondattrT = PthreadCondattrT(condAttrStatus, condAttrPshared, condAttrClockId)

    override fun toString(): String = "PthreadCondattrT(condAttrStatus=$condAttrStatus, condAttrPshared=$condAttrPshared, condAttrClockId=$condAttrClockId)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondattrT",
                    fields =
                        listOf(
                            FieldSpec("condAttrStatus", 4L, 4L),
                            FieldSpec("condAttrPshared", 4L, 4L),
                            FieldSpec("condAttrClockId", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondattrT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.condAttrStatus)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.condAttrPshared)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.condAttrClockId)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondattrT> = TYPE_LAYOUT
    }
}

// bPthreadCondT.h
public open class PthreadCondT internal constructor(
    condSemIdCtorArg: VxSemId,
    public var condValid: CInt,
    public var condInitted: CInt,
    public var condRefCount: CInt,
    condMutexCtorArg: MutPtr,
    condAttrCtorArg: PthreadCondattrT,
    public var condSemName: UByteArray,
) {
    public var condSemId: VxSemId = condSemIdCtorArg
        internal set

    public var condMutex: MutPtr = condMutexCtorArg
        internal set

    public var condAttr: PthreadCondattrT = condAttrCtorArg
        internal set

    public open fun clone(): PthreadCondT = PthreadCondT(condSemId, condValid, condInitted, condRefCount, condMutex, condAttr, condSemName)

    override fun toString(): String = "PthreadCondT(condSemId=$condSemId, condValid=$condValid, condInitted=$condInitted, condRefCount=$condRefCount, condMutex=$condMutex, condAttr=$condAttr, condSemName=$condSemName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadCondT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadCondT",
                    fields =
                        listOf(
                            FieldSpec("condSemId", 8L, 8L),
                            FieldSpec("condValid", 4L, 4L),
                            FieldSpec("condInitted", 4L, 4L),
                            FieldSpec("condRefCount", 4L, 4L),
                            FieldSpec("condMutex", 8L, 8L),
                            FieldSpec("condAttr", 12L, 4L),
                            FieldSpec("condSemName", ((PTHREAD_SHARED_SEM_NAME_MAX).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PthreadCondattrT.typeLayout()).readNative(addr + 32L),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_SHARED_SEM_NAME_MAX)).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.condSemId)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.condValid)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.condInitted)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.condRefCount)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.condMutex)
                    (PthreadCondattrT.typeLayout()).writeNative(addr + 32L, value.condAttr)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_SHARED_SEM_NAME_MAX)).writeNative(addr + 44L, value.condSemName)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadCondT> = TYPE_LAYOUT

        public operator fun invoke(
            condSemId: VxSemId,
            condValid: CInt,
            condInitted: CInt,
            condRefCount: CInt,
            condMutex: MutPtr,
            condAttr: PthreadCondattrT,
            condSemName: UByteArray,
        ): PthreadCondT =
            PthreadCondT(
                condSemIdCtorArg = condSemId,
                condValid = condValid,
                condInitted = condInitted,
                condRefCount = condRefCount,
                condMutexCtorArg = condMutex,
                condAttrCtorArg = condAttr,
                condSemName = condSemName,
            )
    }
}

// bPthreadRwlockattrT.h
public open class PthreadRwlockattrT(
    public var rwlockAttrStatus: CInt,
    public var rwlockAttrPshared: CInt,
    public var rwlockAttrMaxReaders: CUint,
    public var rwlockAttrConformOpt: CUint,
) {
    public open fun clone(): PthreadRwlockattrT = PthreadRwlockattrT(rwlockAttrStatus, rwlockAttrPshared, rwlockAttrMaxReaders, rwlockAttrConformOpt)

    override fun toString(): String = "PthreadRwlockattrT(rwlockAttrStatus=$rwlockAttrStatus, rwlockAttrPshared=$rwlockAttrPshared, rwlockAttrMaxReaders=$rwlockAttrMaxReaders, rwlockAttrConformOpt=$rwlockAttrConformOpt)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockattrT",
                    fields =
                        listOf(
                            FieldSpec("rwlockAttrStatus", 4L, 4L),
                            FieldSpec("rwlockAttrPshared", 4L, 4L),
                            FieldSpec("rwlockAttrMaxReaders", 4L, 4L),
                            FieldSpec("rwlockAttrConformOpt", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockattrT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.rwlockAttrStatus)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.rwlockAttrPshared)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.rwlockAttrMaxReaders)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.rwlockAttrConformOpt)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockattrT> = TYPE_LAYOUT
    }
}

// bPthreadRwlockT.h
public open class PthreadRwlockT internal constructor(
    rwlockSemIdCtorArg: VxSemId,
    public var rwlockReadersRefCount: CUint,
    public var rwlockValid: CInt,
    public var rwlockInitted: CInt,
    rwlockAttrCtorArg: PthreadRwlockattrT,
    public var rwlockSemName: UByteArray,
) {
    public var rwlockSemId: VxSemId = rwlockSemIdCtorArg
        internal set

    public var rwlockAttr: PthreadRwlockattrT = rwlockAttrCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(rwlockSemId, rwlockReadersRefCount, rwlockValid, rwlockInitted, rwlockAttr, rwlockSemName)

    override fun toString(): String = "PthreadRwlockT(rwlockSemId=$rwlockSemId, rwlockReadersRefCount=$rwlockReadersRefCount, rwlockValid=$rwlockValid, rwlockInitted=$rwlockInitted, rwlockAttr=$rwlockAttr, rwlockSemName=$rwlockSemName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadRwlockT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadRwlockT",
                    fields =
                        listOf(
                            FieldSpec("rwlockSemId", 8L, 8L),
                            FieldSpec("rwlockReadersRefCount", 4L, 4L),
                            FieldSpec("rwlockValid", 4L, 4L),
                            FieldSpec("rwlockInitted", 4L, 4L),
                            FieldSpec("rwlockAttr", 16L, 4L),
                            FieldSpec("rwlockSemName", ((PTHREAD_SHARED_SEM_NAME_MAX).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PthreadRwlockattrT.typeLayout()).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_SHARED_SEM_NAME_MAX)).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.rwlockSemId)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.rwlockReadersRefCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.rwlockValid)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.rwlockInitted)
                    (PthreadRwlockattrT.typeLayout()).writeNative(addr + 20L, value.rwlockAttr)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_SHARED_SEM_NAME_MAX)).writeNative(addr + 36L, value.rwlockSemName)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            rwlockSemId: VxSemId,
            rwlockReadersRefCount: CUint,
            rwlockValid: CInt,
            rwlockInitted: CInt,
            rwlockAttr: PthreadRwlockattrT,
            rwlockSemName: UByteArray,
        ): PthreadRwlockT =
            PthreadRwlockT(
                rwlockSemIdCtorArg = rwlockSemId,
                rwlockReadersRefCount = rwlockReadersRefCount,
                rwlockValid = rwlockValid,
                rwlockInitted = rwlockInitted,
                rwlockAttrCtorArg = rwlockAttr,
                rwlockSemName = rwlockSemName,
            )
    }
}

// bStructTimeval.h
public open class Timeval(
    public var tvSec: TimeT,
    public var tvUsec: SusecondsT,
) {
    public open fun clone(): Timeval = Timeval(tvSec, tvUsec)

    override fun toString(): String = "Timeval(tvSec=$tvSec, tvUsec=$tvUsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvUsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvUsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timeval> = TYPE_LAYOUT
    }
}

// socket.h
public open class Linger(
    public var lOnoff: CInt,
    public var lLinger: CInt,
) {
    public open fun clone(): Linger = Linger(lOnoff, lLinger)

    override fun toString(): String = "Linger(lOnoff=$lOnoff, lLinger=$lLinger)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Linger> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Linger",
                    fields =
                        listOf(
                            FieldSpec("lOnoff", 4L, 4L),
                            FieldSpec("lLinger", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Linger(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.lOnoff)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.lLinger)
                },
            )

        public fun typeLayout(): StructTypeLayout<Linger> = TYPE_LAYOUT
    }
}

public open class Sockaddr(
    public var saLen: CUchar,
    public var saFamily: SaFamilyT,
    public var saData: UByteArray,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData)

    override fun toString(): String = "Sockaddr(saLen=$saLen, saFamily=$saFamily, saData=$saData)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Sockaddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Sockaddr",
                    fields =
                        listOf(
                            FieldSpec("saLen", 1L, 1L),
                            FieldSpec("saFamily", 1L, 1L),
                            FieldSpec("saData", 14L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Sockaddr(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(14)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.saFamily)
                    (PrimitiveArrayLayouts.uByteArray(14)).writeNative(addr + 2L, value.saData)
                },
            )

        public fun typeLayout(): StructTypeLayout<Sockaddr> = TYPE_LAYOUT
    }
}

public open class Iovec internal constructor(
    iovBaseCtorArg: MutPtr,
    public var iovLen: SizeT,
) {
    public var iovBase: MutPtr = iovBaseCtorArg
        internal set

    public open fun clone(): Iovec = Iovec(iovBase, iovLen)

    override fun toString(): String = "Iovec(iovBase=$iovBase, iovLen=$iovLen)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Iovec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Iovec",
                    fields =
                        listOf(
                            FieldSpec("iovBase", 8L, 8L),
                            FieldSpec("iovLen", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Iovec(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.iovBase)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.iovLen)
                },
            )

        public fun typeLayout(): StructTypeLayout<Iovec> = TYPE_LAYOUT

        public operator fun invoke(
            iovBase: MutPtr,
            iovLen: SizeT,
        ): Iovec =
            Iovec(
                iovBaseCtorArg = iovBase,
                iovLen = iovLen,
            )
    }
}

public open class Msghdr internal constructor(
    msgNameCtorArg: MutPtr,
    public var msgNamelen: SocklenT,
    msgIovCtorArg: MutPtr,
    public var msgIovlen: CInt,
    msgControlCtorArg: MutPtr,
    public var msgControllen: SocklenT,
    public var msgFlags: CInt,
) {
    public var msgName: MutPtr = msgNameCtorArg
        internal set

    public var msgIov: MutPtr = msgIovCtorArg
        internal set

    public var msgControl: MutPtr = msgControlCtorArg
        internal set

    public open fun clone(): Msghdr = Msghdr(msgName, msgNamelen, msgIov, msgIovlen, msgControl, msgControllen, msgFlags)

    override fun toString(): String = "Msghdr(msgName=$msgName, msgNamelen=$msgNamelen, msgIov=$msgIov, msgIovlen=$msgIovlen, msgControl=$msgControl, msgControllen=$msgControllen, msgFlags=$msgFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Msghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Msghdr",
                    fields =
                        listOf(
                            FieldSpec("msgName", 8L, 8L),
                            FieldSpec("msgNamelen", 4L, 4L),
                            FieldSpec("msgIov", 8L, 8L),
                            FieldSpec("msgIovlen", 4L, 4L),
                            FieldSpec("msgControl", 8L, 8L),
                            FieldSpec("msgControllen", 4L, 4L),
                            FieldSpec("msgFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Msghdr(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.I32).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.I32).writeNative(addr + 44L, value.msgFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<Msghdr> = TYPE_LAYOUT

        public operator fun invoke(
            msgName: MutPtr,
            msgNamelen: SocklenT,
            msgIov: MutPtr,
            msgIovlen: CInt,
            msgControl: MutPtr,
            msgControllen: SocklenT,
            msgFlags: CInt,
        ): Msghdr =
            Msghdr(
                msgNameCtorArg = msgName,
                msgNamelen = msgNamelen,
                msgIovCtorArg = msgIov,
                msgIovlen = msgIovlen,
                msgControlCtorArg = msgControl,
                msgControllen = msgControllen,
                msgFlags = msgFlags,
            )
    }
}

public open class Cmsghdr(
    public var cmsgLen: SocklenT,
    public var cmsgLevel: CInt,
    public var cmsgType: CInt,
) {
    public open fun clone(): Cmsghdr = Cmsghdr(cmsgLen, cmsgLevel, cmsgType)

    override fun toString(): String = "Cmsghdr(cmsgLen=$cmsgLen, cmsgLevel=$cmsgLevel, cmsgType=$cmsgType)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Cmsghdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Cmsghdr",
                    fields =
                        listOf(
                            FieldSpec("cmsgLen", 4L, 4L),
                            FieldSpec("cmsgLevel", 4L, 4L),
                            FieldSpec("cmsgType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Cmsghdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.cmsgLevel)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.cmsgType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Cmsghdr> = TYPE_LAYOUT
    }
}

// poll.h
public open class Pollfd(
    public var fd: CInt,
    public var events: CShort,
    public var revents: CShort,
) {
    public open fun clone(): Pollfd = Pollfd(fd, events, revents)

    override fun toString(): String = "Pollfd(fd=$fd, events=$events, revents=$revents)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Pollfd> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Pollfd",
                    fields =
                        listOf(
                            FieldSpec("fd", 4L, 4L),
                            FieldSpec("events", 2L, 2L),
                            FieldSpec("revents", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Pollfd(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I16).readNative(addr + 4L),
                        (PrimitiveLayouts.I16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.fd)
                    (PrimitiveLayouts.I16).writeNative(addr + 4L, value.events)
                    (PrimitiveLayouts.I16).writeNative(addr + 6L, value.revents)
                },
            )

        public fun typeLayout(): StructTypeLayout<Pollfd> = TYPE_LAYOUT
    }
}

// resource.h
public open class Rlimit(
    public var rlimCur: RlimT,
    public var rlimMax: RlimT,
) {
    public open fun clone(): Rlimit = Rlimit(rlimCur, rlimMax)

    override fun toString(): String = "Rlimit(rlimCur=$rlimCur, rlimMax=$rlimMax)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", 8L, 8L),
                            FieldSpec("rlimMax", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.rlimCur)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.rlimMax)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rlimit> = TYPE_LAYOUT
    }
}

// stat.h
public open class Stat(
    public var stDev: DevT,
    public var stIno: InoT,
    public var stMode: ModeT,
    public var stNlink: NlinkT,
    public var stUid: UidT,
    public var stGid: GidT,
    public var stRdev: DevT,
    public var stSize: OffT,
    public var stAtim: Timespec,
    public var stAtime: TimeT,
    public var stMtim: Timespec,
    public var stMtime: TimeT,
    public var stCtim: Timespec,
    public var stCtime: TimeT,
    public var stBlksize: BlksizeT,
    public var stBlocks: BlkcntT,
    public var stAttrib: CUchar,
    public var stReserved1: CInt,
    public var stReserved2: CInt,
    public var stReserved3: CInt,
    public var stReserved4: CInt,
) {
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtim, stAtime, stMtim, stMtime, stCtim, stCtime, stBlksize, stBlocks, stAttrib, stReserved1, stReserved2, stReserved3, stReserved4)

    override fun toString(): String = "Stat(stDev=$stDev, stIno=$stIno, stMode=$stMode, stNlink=$stNlink, stUid=$stUid, stGid=$stGid, stRdev=$stRdev, stSize=$stSize, stAtim=$stAtim, stAtime=$stAtime, stMtim=$stMtim, stMtime=$stMtime, stCtim=$stCtim, stCtime=$stCtime, stBlksize=$stBlksize, stBlocks=$stBlocks, stAttrib=$stAttrib, stReserved1=$stReserved1, stReserved2=$stReserved2, stReserved3=$stReserved3, stReserved4=$stReserved4)"

    public companion object
}

// bStructTimespec.h
public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec)

    override fun toString(): String = "Timespec(tvSec=$tvSec, tvNsec=$tvNsec)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

// bStructSchedParam.h
public open class SchedParam(
    public var schedPriority: CInt,
    // scheduling priority
    public var schedSsLowPriority: CInt,
    // low scheduling priority
    public var schedSsReplPeriod: Timespec,
    // replenishment period
    public var schedSsInitBudget: Timespec,
    // initial budget
    public var schedSsMaxRepl: CInt,
) {
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedSsLowPriority, schedSsReplPeriod, schedSsInitBudget, schedSsMaxRepl)

    override fun toString(): String = "SchedParam(schedPriority=$schedPriority, schedSsLowPriority=$schedSsLowPriority, schedSsReplPeriod=$schedSsReplPeriod, schedSsInitBudget=$schedSsInitBudget, schedSsMaxRepl=$schedSsMaxRepl)"

    public companion object
}

// bPthreadAttrT.h
public open class PthreadAttrT internal constructor(
    public var threadAttrStatus: CInt,
    public var threadAttrStacksize: SizeT,
    threadAttrStackaddrCtorArg: MutPtr,
    public var threadAttrGuardsize: SizeT,
    public var threadAttrDetachstate: CInt,
    public var threadAttrContentionscope: CInt,
    public var threadAttrInheritsched: CInt,
    public var threadAttrSchedpolicy: CInt,
    threadAttrNameCtorArg: MutPtr,
    public var threadAttrOptions: CInt,
    public var threadAttrSchedparam: SchedParam,
) {
    public var threadAttrStackaddr: MutPtr = threadAttrStackaddrCtorArg
        internal set

    public var threadAttrName: MutPtr = threadAttrNameCtorArg
        internal set

    public open fun clone(): PthreadAttrT = PthreadAttrT(threadAttrStatus, threadAttrStacksize, threadAttrStackaddr, threadAttrGuardsize, threadAttrDetachstate, threadAttrContentionscope, threadAttrInheritsched, threadAttrSchedpolicy, threadAttrName, threadAttrOptions, threadAttrSchedparam)

    override fun toString(): String = "PthreadAttrT(threadAttrStatus=$threadAttrStatus, threadAttrStacksize=$threadAttrStacksize, threadAttrStackaddr=$threadAttrStackaddr, threadAttrGuardsize=$threadAttrGuardsize, threadAttrDetachstate=$threadAttrDetachstate, threadAttrContentionscope=$threadAttrContentionscope, threadAttrInheritsched=$threadAttrInheritsched, threadAttrSchedpolicy=$threadAttrSchedpolicy, threadAttrName=$threadAttrName, threadAttrOptions=$threadAttrOptions, threadAttrSchedparam=$threadAttrSchedparam)"

    public companion object {
        public operator fun invoke(
            threadAttrStatus: CInt,
            threadAttrStacksize: SizeT,
            threadAttrStackaddr: MutPtr,
            threadAttrGuardsize: SizeT,
            threadAttrDetachstate: CInt,
            threadAttrContentionscope: CInt,
            threadAttrInheritsched: CInt,
            threadAttrSchedpolicy: CInt,
            threadAttrName: MutPtr,
            threadAttrOptions: CInt,
            threadAttrSchedparam: SchedParam,
        ): PthreadAttrT =
            PthreadAttrT(
                threadAttrStatus = threadAttrStatus,
                threadAttrStacksize = threadAttrStacksize,
                threadAttrStackaddrCtorArg = threadAttrStackaddr,
                threadAttrGuardsize = threadAttrGuardsize,
                threadAttrDetachstate = threadAttrDetachstate,
                threadAttrContentionscope = threadAttrContentionscope,
                threadAttrInheritsched = threadAttrInheritsched,
                threadAttrSchedpolicy = threadAttrSchedpolicy,
                threadAttrNameCtorArg = threadAttrName,
                threadAttrOptions = threadAttrOptions,
                threadAttrSchedparam = threadAttrSchedparam,
            )
    }
}

// signal.h
public open class Sigaction(
    public var saU: SaUT,
    public var saSigaction: SighandlerT,
    public var saMask: SigsetT,
    public var saFlags: CInt,
) {
    public open fun clone(): Sigaction = Sigaction(saU, saSigaction, saMask, saFlags)

    override fun toString(): String = "Sigaction(saU=$saU, saSigaction=$saSigaction, saMask=$saMask, saFlags=$saFlags)"

    public companion object
}

// bStackT.h
public open class StackT internal constructor(
    ssSpCtorArg: MutPtr,
    public var ssSize: SizeT,
    public var ssFlags: CInt,
) {
    public var ssSp: MutPtr = ssSpCtorArg
        internal set

    public open fun clone(): StackT = StackT(ssSp, ssSize, ssFlags)

    override fun toString(): String = "StackT(ssSp=$ssSp, ssSize=$ssSize, ssFlags=$ssFlags)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", 8L, 8L),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.ssSize)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.ssFlags)
                },
            )

        public fun typeLayout(): StructTypeLayout<StackT> = TYPE_LAYOUT

        public operator fun invoke(
            ssSp: MutPtr,
            ssSize: SizeT,
            ssFlags: CInt,
        ): StackT =
            StackT(
                ssSpCtorArg = ssSp,
                ssSize = ssSize,
                ssFlags = ssFlags,
            )
    }
}

// signal.h
public open class SiginfoT(
    public var siSigno: CInt,
    public var siCode: CInt,
    internal var siValue: Sigval,
    public var siErrno: CInt,
    internal var siStatus: CInt,
    internal var siAddr: MutPtr,
    internal var siUid: UidT,
    internal var siPid: PidT,
) {
    public open fun clone(): SiginfoT = SiginfoT(siSigno, siCode, siValue, siErrno, siStatus, siAddr, siUid, siPid)

    override fun toString(): String = "SiginfoT(siSigno=$siSigno, siCode=$siCode, siValue=$siValue, siErrno=$siErrno, siStatus=$siStatus, siAddr=$siAddr, siUid=$siUid, siPid=$siPid)"

    public open fun siAddr(): MutPtr = this.siAddr

    public open fun siValue(): Sigval = this.siValue

    public open fun siPid(): PidT = this.siPid

    public open fun siUid(): UidT = this.siUid

    public open fun siStatus(): CInt = this.siStatus

    public companion object
}

// pthread.h (krnl)
// bPthreadMutexattrT.h (usr)
public open class PthreadMutexattrT(
    public var mutexAttrStatus: CInt,
    public var mutexAttrPshared: CInt,
    public var mutexAttrProtocol: CInt,
    public var mutexAttrPrioceiling: CInt,
    public var mutexAttrType: CInt,
) {
    public open fun clone(): PthreadMutexattrT = PthreadMutexattrT(mutexAttrStatus, mutexAttrPshared, mutexAttrProtocol, mutexAttrPrioceiling, mutexAttrType)

    override fun toString(): String = "PthreadMutexattrT(mutexAttrStatus=$mutexAttrStatus, mutexAttrPshared=$mutexAttrPshared, mutexAttrProtocol=$mutexAttrProtocol, mutexAttrPrioceiling=$mutexAttrPrioceiling, mutexAttrType=$mutexAttrType)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexattrT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexattrT",
                    fields =
                        listOf(
                            FieldSpec("mutexAttrStatus", 4L, 4L),
                            FieldSpec("mutexAttrPshared", 4L, 4L),
                            FieldSpec("mutexAttrProtocol", 4L, 4L),
                            FieldSpec("mutexAttrPrioceiling", 4L, 4L),
                            FieldSpec("mutexAttrType", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexattrT(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.mutexAttrStatus)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.mutexAttrPshared)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.mutexAttrProtocol)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.mutexAttrPrioceiling)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.mutexAttrType)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexattrT> = TYPE_LAYOUT
    }
}

// pthread.h (krnl)
// bPthreadMutexT.h (usr)
public open class PthreadMutexT internal constructor(
    mutexSemIdCtorArg: VxSemId,
    // _Vx_SEM_ID ..
    public var mutexValid: CInt,
    public var mutexInitted: CInt,
    public var mutexCondRefCount: CInt,
    public var mutexSavPriority: CInt,
    mutexAttrCtorArg: PthreadMutexattrT,
    public var mutexSemName: UByteArray,
) {
    public var mutexSemId: VxSemId = mutexSemIdCtorArg
        internal set

    public var mutexAttr: PthreadMutexattrT = mutexAttrCtorArg
        internal set

    public open fun clone(): PthreadMutexT = PthreadMutexT(mutexSemId, mutexValid, mutexInitted, mutexCondRefCount, mutexSavPriority, mutexAttr, mutexSemName)

    override fun toString(): String = "PthreadMutexT(mutexSemId=$mutexSemId, mutexValid=$mutexValid, mutexInitted=$mutexInitted, mutexCondRefCount=$mutexCondRefCount, mutexSavPriority=$mutexSavPriority, mutexAttr=$mutexAttr, mutexSemName=$mutexSemName)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PthreadMutexT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PthreadMutexT",
                    fields =
                        listOf(
                            FieldSpec("mutexSemId", 8L, 8L),
                            FieldSpec("mutexValid", 4L, 4L),
                            FieldSpec("mutexInitted", 4L, 4L),
                            FieldSpec("mutexCondRefCount", 4L, 4L),
                            FieldSpec("mutexSavPriority", 4L, 4L),
                            FieldSpec("mutexAttr", 20L, 4L),
                            FieldSpec("mutexSemName", ((PTHREAD_SHARED_SEM_NAME_MAX).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PthreadMutexattrT.typeLayout()).readNative(addr + 24L),
                        (PrimitiveArrayLayouts.uByteArray(PTHREAD_SHARED_SEM_NAME_MAX)).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.mutexSemId)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.mutexValid)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.mutexInitted)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.mutexCondRefCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.mutexSavPriority)
                    (PthreadMutexattrT.typeLayout()).writeNative(addr + 24L, value.mutexAttr)
                    (PrimitiveArrayLayouts.uByteArray(PTHREAD_SHARED_SEM_NAME_MAX)).writeNative(addr + 44L, value.mutexSemName)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadMutexT> = TYPE_LAYOUT

        public operator fun invoke(
            mutexSemId: VxSemId,
            mutexValid: CInt,
            mutexInitted: CInt,
            mutexCondRefCount: CInt,
            mutexSavPriority: CInt,
            mutexAttr: PthreadMutexattrT,
            mutexSemName: UByteArray,
        ): PthreadMutexT =
            PthreadMutexT(
                mutexSemIdCtorArg = mutexSemId,
                mutexValid = mutexValid,
                mutexInitted = mutexInitted,
                mutexCondRefCount = mutexCondRefCount,
                mutexSavPriority = mutexSavPriority,
                mutexAttrCtorArg = mutexAttr,
                mutexSemName = mutexSemName,
            )
    }
}

// time.h
public open class Tm(
    public var tmSec: CInt,
    public var tmMin: CInt,
    public var tmHour: CInt,
    public var tmMday: CInt,
    public var tmMon: CInt,
    public var tmYear: CInt,
    public var tmWday: CInt,
    public var tmYday: CInt,
    public var tmIsdst: CInt,
) {
    public open fun clone(): Tm = Tm(tmSec, tmMin, tmHour, tmMday, tmMon, tmYear, tmWday, tmYday, tmIsdst)

    override fun toString(): String = "Tm(tmSec=$tmSec, tmMin=$tmMin, tmHour=$tmHour, tmMday=$tmMday, tmMon=$tmMon, tmYear=$tmYear, tmWday=$tmWday, tmYday=$tmYday, tmIsdst=$tmIsdst)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tm",
                    fields =
                        listOf(
                            FieldSpec("tmSec", 4L, 4L),
                            FieldSpec("tmMin", 4L, 4L),
                            FieldSpec("tmHour", 4L, 4L),
                            FieldSpec("tmMday", 4L, 4L),
                            FieldSpec("tmMon", 4L, 4L),
                            FieldSpec("tmYear", 4L, 4L),
                            FieldSpec("tmWday", 4L, 4L),
                            FieldSpec("tmYday", 4L, 4L),
                            FieldSpec("tmIsdst", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tm(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + 28L),
                        (PrimitiveLayouts.I32).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.I32).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.I32).writeNative(addr + 32L, value.tmIsdst)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tm> = TYPE_LAYOUT
    }
}

// sys/times.h
public open class Tms(
    public var tmsUtime: ClockT,
    public var tmsStime: ClockT,
    public var tmsCutime: ClockT,
    public var tmsCstime: ClockT,
) {
    public open fun clone(): Tms = Tms(tmsUtime, tmsStime, tmsCutime, tmsCstime)

    override fun toString(): String = "Tms(tmsUtime=$tmsUtime, tmsStime=$tmsStime, tmsCutime=$tmsCutime, tmsCstime=$tmsCstime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tms> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tms",
                    fields =
                        listOf(
                            FieldSpec("tmsUtime", 8L, 8L),
                            FieldSpec("tmsStime", 8L, 8L),
                            FieldSpec("tmsCutime", 8L, 8L),
                            FieldSpec("tmsCstime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tms(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.tmsUtime)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.tmsStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.tmsCutime)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.tmsCstime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Tms> = TYPE_LAYOUT
    }
}

// utime.h
public open class Utimbuf(
    public var actime: TimeT,
    public var modtime: TimeT,
) {
    public open fun clone(): Utimbuf = Utimbuf(actime, modtime)

    override fun toString(): String = "Utimbuf(actime=$actime, modtime=$modtime)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utimbuf> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utimbuf",
                    fields =
                        listOf(
                            FieldSpec("actime", 8L, 8L),
                            FieldSpec("modtime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utimbuf(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.actime)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.modtime)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utimbuf> = TYPE_LAYOUT
    }
}

// in.h
public open class InAddr(
    public var sAddr: InAddrT,
) {
    public open fun clone(): InAddr = InAddr(sAddr)

    override fun toString(): String = "InAddr(sAddr=$sAddr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<InAddr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "InAddr",
                    fields =
                        listOf(
                            FieldSpec("sAddr", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    InAddr(
                        (PrimitiveLayouts.U32).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.sAddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<InAddr> = TYPE_LAYOUT
    }
}

// in.h
public open class IpMreq(
    public var imrMultiaddr: InAddr,
    public var imrInterface: InAddr,
) {
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr, imrInterface)

    override fun toString(): String = "IpMreq(imrMultiaddr=$imrMultiaddr, imrInterface=$imrInterface)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpMreq> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpMreq",
                    fields =
                        listOf(
                            FieldSpec("imrMultiaddr", 4L, 4L),
                            FieldSpec("imrInterface", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpMreq(
                        (InAddr.typeLayout()).readNative(addr),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (InAddr.typeLayout()).writeNative(addr, value.imrMultiaddr)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.imrInterface)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpMreq> = TYPE_LAYOUT
    }
}

public open class In6Addr internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout(),
) {
    public var s6Addr: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(s6Addr, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(fieldLayout, { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })

    public open fun clone(): In6Addr = In6Addr(s6Addr, fieldLayout)

    public companion object {
        public operator fun invoke(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): In6Addr = In6Addr(s6Addr, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = NativeHandleTypeLayout()): In6Addr = In6Addr(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 4L), { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })
    }
}

// in6.h
public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: CUint,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr, ipv6mrInterface)

    override fun toString(): String = "Ipv6Mreq(ipv6mrMultiaddr=$ipv6mrMultiaddr, ipv6mrInterface=$ipv6mrInterface)"

    public companion object
}

// netdb.h
public open class Addrinfo internal constructor(
    public var aiFlags: CInt,
    public var aiFamily: CInt,
    public var aiSocktype: CInt,
    public var aiProtocol: CInt,
    public var aiAddrlen: SizeT,
    aiCanonnameCtorArg: MutPtr,
    aiAddrCtorArg: MutPtr,
    aiNextCtorArg: MutPtr,
) {
    public var aiCanonname: MutPtr = aiCanonnameCtorArg
        internal set

    public var aiAddr: MutPtr = aiAddrCtorArg
        internal set

    public var aiNext: MutPtr = aiNextCtorArg
        internal set

    public open fun clone(): Addrinfo = Addrinfo(aiFlags, aiFamily, aiSocktype, aiProtocol, aiAddrlen, aiCanonname, aiAddr, aiNext)

    override fun toString(): String = "Addrinfo(aiFlags=$aiFlags, aiFamily=$aiFamily, aiSocktype=$aiSocktype, aiProtocol=$aiProtocol, aiAddrlen=$aiAddrlen, aiCanonname=$aiCanonname, aiAddr=$aiAddr, aiNext=$aiNext)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Addrinfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Addrinfo",
                    fields =
                        listOf(
                            FieldSpec("aiFlags", 4L, 4L),
                            FieldSpec("aiFamily", 4L, 4L),
                            FieldSpec("aiSocktype", 4L, 4L),
                            FieldSpec("aiProtocol", 4L, 4L),
                            FieldSpec("aiAddrlen", 8L, 8L),
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiAddr", 8L, 8L),
                            FieldSpec("aiNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.aiNext)
                },
            )

        public fun typeLayout(): StructTypeLayout<Addrinfo> = TYPE_LAYOUT

        public operator fun invoke(
            aiFlags: CInt,
            aiFamily: CInt,
            aiSocktype: CInt,
            aiProtocol: CInt,
            aiAddrlen: SizeT,
            aiCanonname: MutPtr,
            aiAddr: MutPtr,
            aiNext: MutPtr,
        ): Addrinfo =
            Addrinfo(
                aiFlags = aiFlags,
                aiFamily = aiFamily,
                aiSocktype = aiSocktype,
                aiProtocol = aiProtocol,
                aiAddrlen = aiAddrlen,
                aiCanonnameCtorArg = aiCanonname,
                aiAddrCtorArg = aiAddr,
                aiNextCtorArg = aiNext,
            )
    }
}

// netdb.h
public open class Servent internal constructor(
    sNameCtorArg: MutPtr,
    sAliasesCtorArg: MutPtr,
    public var sPort: CInt,
    sProtoCtorArg: MutPtr,
) {
    public var sName: MutPtr = sNameCtorArg
        internal set

    public var sAliases: MutPtr = sAliasesCtorArg
        internal set

    public var sProto: MutPtr = sProtoCtorArg
        internal set

    public open fun clone(): Servent = Servent(sName, sAliases, sPort, sProto)

    override fun toString(): String = "Servent(sName=$sName, sAliases=$sAliases, sPort=$sPort, sProto=$sProto)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Servent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Servent",
                    fields =
                        listOf(
                            FieldSpec("sName", 8L, 8L),
                            FieldSpec("sAliases", 8L, 8L),
                            FieldSpec("sPort", 4L, 4L),
                            FieldSpec("sProto", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Servent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.sName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.sAliases)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.sPort)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.sProto)
                },
            )

        public fun typeLayout(): StructTypeLayout<Servent> = TYPE_LAYOUT

        public operator fun invoke(
            sName: MutPtr,
            sAliases: MutPtr,
            sPort: CInt,
            sProto: MutPtr,
        ): Servent =
            Servent(
                sNameCtorArg = sName,
                sAliasesCtorArg = sAliases,
                sPort = sPort,
                sProtoCtorArg = sProto,
            )
    }
}

// netdb.h
public open class Protoent internal constructor(
    pNameCtorArg: MutPtr,
    pAliasesCtorArg: MutPtr,
    public var pProto: CInt,
) {
    public var pName: MutPtr = pNameCtorArg
        internal set

    public var pAliases: MutPtr = pAliasesCtorArg
        internal set

    public open fun clone(): Protoent = Protoent(pName, pAliases, pProto)

    override fun toString(): String = "Protoent(pName=$pName, pAliases=$pAliases, pProto=$pProto)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Protoent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Protoent",
                    fields =
                        listOf(
                            FieldSpec("pName", 8L, 8L),
                            FieldSpec("pAliases", 8L, 8L),
                            FieldSpec("pProto", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Protoent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pAliases)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.pProto)
                },
            )

        public fun typeLayout(): StructTypeLayout<Protoent> = TYPE_LAYOUT

        public operator fun invoke(
            pName: MutPtr,
            pAliases: MutPtr,
            pProto: CInt,
        ): Protoent =
            Protoent(
                pNameCtorArg = pName,
                pAliasesCtorArg = pAliases,
                pProto = pProto,
            )
    }
}

// netdb.h
public open class Hostent internal constructor(
    hNameCtorArg: MutPtr,
    hAliasesCtorArg: MutPtr,
    public var hAddrtype: CInt,
    public var hLength: CInt,
    hAddrListCtorArg: MutPtr,
) {
    public var hName: MutPtr = hNameCtorArg
        internal set

    public var hAliases: MutPtr = hAliasesCtorArg
        internal set

    public var hAddrList: MutPtr = hAddrListCtorArg
        internal set

    public open fun clone(): Hostent = Hostent(hName, hAliases, hAddrtype, hLength, hAddrList)

    override fun toString(): String = "Hostent(hName=$hName, hAliases=$hAliases, hAddrtype=$hAddrtype, hLength=$hLength, hAddrList=$hAddrList)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Hostent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Hostent",
                    fields =
                        listOf(
                            FieldSpec("hName", 8L, 8L),
                            FieldSpec("hAliases", 8L, 8L),
                            FieldSpec("hAddrtype", 4L, 4L),
                            FieldSpec("hLength", 4L, 4L),
                            FieldSpec("hAddrList", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Hostent(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.hName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.hAliases)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.hAddrtype)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.hLength)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.hAddrList)
                },
            )

        public fun typeLayout(): StructTypeLayout<Hostent> = TYPE_LAYOUT

        public operator fun invoke(
            hName: MutPtr,
            hAliases: MutPtr,
            hAddrtype: CInt,
            hLength: CInt,
            hAddrList: MutPtr,
        ): Hostent =
            Hostent(
                hNameCtorArg = hName,
                hAliasesCtorArg = hAliases,
                hAddrtype = hAddrtype,
                hLength = hLength,
                hAddrListCtorArg = hAddrList,
            )
    }
}

// in.h
public open class SockaddrIn(
    public var sinLen: UByte,
    public var sinFamily: UByte,
    public var sinPort: UShort,
    public var sinAddr: InAddr,
    public var sinZero: UByteArray,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr, sinZero)

    override fun toString(): String = "SockaddrIn(sinLen=$sinLen, sinFamily=$sinFamily, sinPort=$sinPort, sinAddr=$sinAddr, sinZero=$sinZero)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrIn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrIn",
                    fields =
                        listOf(
                            FieldSpec("sinLen", 1L, 1L),
                            FieldSpec("sinFamily", 1L, 1L),
                            FieldSpec("sinPort", 2L, 2L),
                            FieldSpec("sinAddr", 4L, 4L),
                            FieldSpec("sinZero", 8L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrIn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (InAddr.typeLayout()).readNative(addr + 4L),
                        (PrimitiveArrayLayouts.uByteArray(8)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (PrimitiveArrayLayouts.uByteArray(8)).writeNative(addr + 8L, value.sinZero)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrIn> = TYPE_LAYOUT
    }
}

// in6.h
public open class SockaddrIn6(
    public var sin6Len: UByte,
    public var sin6Family: UByte,
    public var sin6Port: UShort,
    public var sin6Flowinfo: UInt,
    public var sin6Addr: In6Addr,
    public var sin6ScopeId: UInt,
) {
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr, sin6ScopeId)

    override fun toString(): String = "SockaddrIn6(sin6Len=$sin6Len, sin6Family=$sin6Family, sin6Port=$sin6Port, sin6Flowinfo=$sin6Flowinfo, sin6Addr=$sin6Addr, sin6ScopeId=$sin6ScopeId)"

    public companion object
}

public open class DlInfo internal constructor(
    dliFnameCtorArg: ConstPtr,
    dliFbaseCtorArg: MutPtr,
    dliSnameCtorArg: ConstPtr,
    dliSaddrCtorArg: MutPtr,
) {
    public var dliFname: ConstPtr = dliFnameCtorArg
        internal set

    public var dliFbase: MutPtr = dliFbaseCtorArg
        internal set

    public var dliSname: ConstPtr = dliSnameCtorArg
        internal set

    public var dliSaddr: MutPtr = dliSaddrCtorArg
        internal set

    public open fun clone(): DlInfo = DlInfo(dliFname, dliFbase, dliSname, dliSaddr)

    override fun toString(): String = "DlInfo(dliFname=$dliFname, dliFbase=$dliFbase, dliSname=$dliSname, dliSaddr=$dliSaddr)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<DlInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "DlInfo",
                    fields =
                        listOf(
                            FieldSpec("dliFname", 8L, 8L),
                            FieldSpec("dliFbase", 8L, 8L),
                            FieldSpec("dliSname", 8L, 8L),
                            FieldSpec("dliSaddr", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    DlInfo(
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.constPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr, value.dliFname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.dliFbase)
                    (PrimitiveLayouts.constPtrLayout(64)).writeNative(addr + 16L, value.dliSname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.dliSaddr)
                },
            )

        public fun typeLayout(): StructTypeLayout<DlInfo> = TYPE_LAYOUT

        public operator fun invoke(
            dliFname: ConstPtr,
            dliFbase: MutPtr,
            dliSname: ConstPtr,
            dliSaddr: MutPtr,
        ): DlInfo =
            DlInfo(
                dliFnameCtorArg = dliFname,
                dliFbaseCtorArg = dliFbase,
                dliSnameCtorArg = dliSname,
                dliSaddrCtorArg = dliSaddr,
            )
    }
}

public open class MqAttr(
    public var mqMaxmsg: CLong,
    public var mqMsgsize: CLong,
    public var mqFlags: CLong,
    public var mqCurmsgs: CLong,
) {
    public open fun clone(): MqAttr = MqAttr(mqMaxmsg, mqMsgsize, mqFlags, mqCurmsgs)

    override fun toString(): String = "MqAttr(mqMaxmsg=$mqMaxmsg, mqMsgsize=$mqMsgsize, mqFlags=$mqFlags, mqCurmsgs=$mqCurmsgs)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqMaxmsg", 8L, 8L),
                            FieldSpec("mqMsgsize", 8L, 8L),
                            FieldSpec("mqFlags", 8L, 8L),
                            FieldSpec("mqCurmsgs", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.mqMaxmsg)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.mqMsgsize)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.mqFlags)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.mqCurmsgs)
                },
            )

        public fun typeLayout(): StructTypeLayout<MqAttr> = TYPE_LAYOUT
    }
}

public open class Winsize(
    public var wsRow: CUshort,
    public var wsCol: CUshort,
    public var wsXpixel: CUshort,
    public var wsYpixel: CUshort,
) {
    public open fun clone(): Winsize = Winsize(wsRow, wsCol, wsXpixel, wsYpixel)

    override fun toString(): String = "Winsize(wsRow=$wsRow, wsCol=$wsCol, wsXpixel=$wsXpixel, wsYpixel=$wsYpixel)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Winsize> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Winsize",
                    fields =
                        listOf(
                            FieldSpec("wsRow", 2L, 2L),
                            FieldSpec("wsCol", 2L, 2L),
                            FieldSpec("wsXpixel", 2L, 2L),
                            FieldSpec("wsYpixel", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Winsize(
                        (PrimitiveLayouts.U16).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 2L),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U16).writeNative(addr, value.wsRow)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.wsCol)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.wsXpixel)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.wsYpixel)
                },
            )

        public fun typeLayout(): StructTypeLayout<Winsize> = TYPE_LAYOUT
    }
}

public open class Termios(
    public var cIflag: TcflagT,
    public var cOflag: TcflagT,
    public var cCflag: TcflagT,
    public var cLflag: TcflagT,
    public var cCc: UByteArray,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc, cIspeed, cOspeed)

    override fun toString(): String = "Termios(cIflag=$cIflag, cOflag=$cOflag, cCflag=$cCflag, cLflag=$cLflag, cCc=$cCc, cIspeed=$cIspeed, cOspeed=$cOspeed)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Termios> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Termios",
                    fields =
                        listOf(
                            FieldSpec("cIflag", 4L, 4L),
                            FieldSpec("cOflag", 4L, 4L),
                            FieldSpec("cCflag", 4L, 4L),
                            FieldSpec("cLflag", 4L, 4L),
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveArrayLayouts.uByteArray(NCCS)).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.cLflag)
                    (PrimitiveArrayLayouts.uByteArray(NCCS)).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
                },
            )

        public fun typeLayout(): StructTypeLayout<Termios> = TYPE_LAYOUT
    }
}

public open class Rusage(
    public var ruUtime: Timeval,
    public var ruStime: Timeval,
    public var ruMaxrss: CLong,
    public var ruIxrss: CLong,
    public var ruIdrss: CLong,
    public var ruIsrss: CLong,
    public var ruMinflt: CLong,
    public var ruMajflt: CLong,
    public var ruNswap: CLong,
    public var ruInblock: CLong,
    public var ruOublock: CLong,
    public var ruMsgsnd: CLong,
    public var ruMsgrcv: CLong,
    public var ruNsignals: CLong,
    public var ruNvcsw: CLong,
    public var ruNivcsw: CLong,
) {
    public open fun clone(): Rusage = Rusage(ruUtime, ruStime, ruMaxrss, ruIxrss, ruIdrss, ruIsrss, ruMinflt, ruMajflt, ruNswap, ruInblock, ruOublock, ruMsgsnd, ruMsgrcv, ruNsignals, ruNvcsw, ruNivcsw)

    override fun toString(): String = "Rusage(ruUtime=$ruUtime, ruStime=$ruStime, ruMaxrss=$ruMaxrss, ruIxrss=$ruIxrss, ruIdrss=$ruIdrss, ruIsrss=$ruIsrss, ruMinflt=$ruMinflt, ruMajflt=$ruMajflt, ruNswap=$ruNswap, ruInblock=$ruInblock, ruOublock=$ruOublock, ruMsgsnd=$ruMsgsnd, ruMsgrcv=$ruMsgrcv, ruNsignals=$ruNsignals, ruNvcsw=$ruNvcsw, ruNivcsw=$ruNivcsw)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rusage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rusage",
                    fields =
                        listOf(
                            FieldSpec("ruUtime", 16L, 8L),
                            FieldSpec("ruStime", 16L, 8L),
                            FieldSpec("ruMaxrss", 8L, 8L),
                            FieldSpec("ruIxrss", 8L, 8L),
                            FieldSpec("ruIdrss", 8L, 8L),
                            FieldSpec("ruIsrss", 8L, 8L),
                            FieldSpec("ruMinflt", 8L, 8L),
                            FieldSpec("ruMajflt", 8L, 8L),
                            FieldSpec("ruNswap", 8L, 8L),
                            FieldSpec("ruInblock", 8L, 8L),
                            FieldSpec("ruOublock", 8L, 8L),
                            FieldSpec("ruMsgsnd", 8L, 8L),
                            FieldSpec("ruMsgrcv", 8L, 8L),
                            FieldSpec("ruNsignals", 8L, 8L),
                            FieldSpec("ruNvcsw", 8L, 8L),
                            FieldSpec("ruNivcsw", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rusage(
                        (Timeval.typeLayout()).readNative(addr),
                        (Timeval.typeLayout()).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (PrimitiveLayouts.I64).readNative(addr + 72L),
                        (PrimitiveLayouts.I64).readNative(addr + 80L),
                        (PrimitiveLayouts.I64).readNative(addr + 88L),
                        (PrimitiveLayouts.I64).readNative(addr + 96L),
                        (PrimitiveLayouts.I64).readNative(addr + 104L),
                        (PrimitiveLayouts.I64).readNative(addr + 112L),
                        (PrimitiveLayouts.I64).readNative(addr + 120L),
                        (PrimitiveLayouts.I64).readNative(addr + 128L),
                        (PrimitiveLayouts.I64).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr, value.ruUtime)
                    (Timeval.typeLayout()).writeNative(addr + 16L, value.ruStime)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.ruMaxrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.ruIxrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.ruIdrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.ruIsrss)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.ruMinflt)
                    (PrimitiveLayouts.I64).writeNative(addr + 72L, value.ruMajflt)
                    (PrimitiveLayouts.I64).writeNative(addr + 80L, value.ruNswap)
                    (PrimitiveLayouts.I64).writeNative(addr + 88L, value.ruInblock)
                    (PrimitiveLayouts.I64).writeNative(addr + 96L, value.ruOublock)
                    (PrimitiveLayouts.I64).writeNative(addr + 104L, value.ruMsgsnd)
                    (PrimitiveLayouts.I64).writeNative(addr + 112L, value.ruMsgrcv)
                    (PrimitiveLayouts.I64).writeNative(addr + 120L, value.ruNsignals)
                    (PrimitiveLayouts.I64).writeNative(addr + 128L, value.ruNvcsw)
                    (PrimitiveLayouts.I64).writeNative(addr + 136L, value.ruNivcsw)
                },
            )

        public fun typeLayout(): StructTypeLayout<Rusage> = TYPE_LAYOUT
    }
}

public open class Lconv internal constructor(
    currencySymbolCtorArg: MutPtr,
    intCurrSymbolCtorArg: MutPtr,
    monDecimalPointCtorArg: MutPtr,
    monGroupingCtorArg: MutPtr,
    monThousandsSepCtorArg: MutPtr,
    negativeSignCtorArg: MutPtr,
    positiveSignCtorArg: MutPtr,
    public var fracDigits: CChar,
    public var nCsPrecedes: CChar,
    public var nSepBySpace: CChar,
    public var nSignPosn: CChar,
    public var pCsPrecedes: CChar,
    public var pSepBySpace: CChar,
    public var pSignPosn: CChar,
    public var intFracDigits: CChar,
    public var intNCsPrecedes: CChar,
    public var intNSepBySpace: CChar,
    public var intNSignPosn: CChar,
    public var intPCsPrecedes: CChar,
    public var intPSepBySpace: CChar,
    public var intPSignPosn: CChar,
    decimalPointCtorArg: MutPtr,
    groupingCtorArg: MutPtr,
    thousandsSepCtorArg: MutPtr,
    fracGroupingCtorArg: MutPtr,
    fracSepCtorArg: MutPtr,
    falseValCtorArg: MutPtr,
    trueValCtorArg: MutPtr,
    noCtorArg: MutPtr,
    yesCtorArg: MutPtr,
) {
    public var currencySymbol: MutPtr = currencySymbolCtorArg
        internal set

    public var intCurrSymbol: MutPtr = intCurrSymbolCtorArg
        internal set

    public var monDecimalPoint: MutPtr = monDecimalPointCtorArg
        internal set

    public var monGrouping: MutPtr = monGroupingCtorArg
        internal set

    public var monThousandsSep: MutPtr = monThousandsSepCtorArg
        internal set

    public var negativeSign: MutPtr = negativeSignCtorArg
        internal set

    public var positiveSign: MutPtr = positiveSignCtorArg
        internal set

    public var decimalPoint: MutPtr = decimalPointCtorArg
        internal set

    public var grouping: MutPtr = groupingCtorArg
        internal set

    public var thousandsSep: MutPtr = thousandsSepCtorArg
        internal set

    public var fracGrouping: MutPtr = fracGroupingCtorArg
        internal set

    public var fracSep: MutPtr = fracSepCtorArg
        internal set

    public var falseVal: MutPtr = falseValCtorArg
        internal set

    public var trueVal: MutPtr = trueValCtorArg
        internal set

    public var no: MutPtr = noCtorArg
        internal set

    public var yes: MutPtr = yesCtorArg
        internal set

    public open fun clone(): Lconv = Lconv(currencySymbol, intCurrSymbol, monDecimalPoint, monGrouping, monThousandsSep, negativeSign, positiveSign, fracDigits, nCsPrecedes, nSepBySpace, nSignPosn, pCsPrecedes, pSepBySpace, pSignPosn, intFracDigits, intNCsPrecedes, intNSepBySpace, intNSignPosn, intPCsPrecedes, intPSepBySpace, intPSignPosn, decimalPoint, grouping, thousandsSep, fracGrouping, fracSep, falseVal, trueVal, no, yes)

    override fun toString(): String = "Lconv(currencySymbol=$currencySymbol, intCurrSymbol=$intCurrSymbol, monDecimalPoint=$monDecimalPoint, monGrouping=$monGrouping, monThousandsSep=$monThousandsSep, negativeSign=$negativeSign, positiveSign=$positiveSign, fracDigits=$fracDigits, nCsPrecedes=$nCsPrecedes, nSepBySpace=$nSepBySpace, nSignPosn=$nSignPosn, pCsPrecedes=$pCsPrecedes, pSepBySpace=$pSepBySpace, pSignPosn=$pSignPosn, intFracDigits=$intFracDigits, intNCsPrecedes=$intNCsPrecedes, intNSepBySpace=$intNSepBySpace, intNSignPosn=$intNSignPosn, intPCsPrecedes=$intPCsPrecedes, intPSepBySpace=$intPSepBySpace, intPSignPosn=$intPSignPosn, decimalPoint=$decimalPoint, grouping=$grouping, thousandsSep=$thousandsSep, fracGrouping=$fracGrouping, fracSep=$fracSep, falseVal=$falseVal, trueVal=$trueVal, no=$no, yes=$yes)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Lconv> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Lconv",
                    fields =
                        listOf(
                            FieldSpec("currencySymbol", 8L, 8L),
                            FieldSpec("intCurrSymbol", 8L, 8L),
                            FieldSpec("monDecimalPoint", 8L, 8L),
                            FieldSpec("monGrouping", 8L, 8L),
                            FieldSpec("monThousandsSep", 8L, 8L),
                            FieldSpec("negativeSign", 8L, 8L),
                            FieldSpec("positiveSign", 8L, 8L),
                            FieldSpec("fracDigits", 1L, 1L),
                            FieldSpec("nCsPrecedes", 1L, 1L),
                            FieldSpec("nSepBySpace", 1L, 1L),
                            FieldSpec("nSignPosn", 1L, 1L),
                            FieldSpec("pCsPrecedes", 1L, 1L),
                            FieldSpec("pSepBySpace", 1L, 1L),
                            FieldSpec("pSignPosn", 1L, 1L),
                            FieldSpec("intFracDigits", 1L, 1L),
                            FieldSpec("intNCsPrecedes", 1L, 1L),
                            FieldSpec("intNSepBySpace", 1L, 1L),
                            FieldSpec("intNSignPosn", 1L, 1L),
                            FieldSpec("intPCsPrecedes", 1L, 1L),
                            FieldSpec("intPSepBySpace", 1L, 1L),
                            FieldSpec("intPSignPosn", 1L, 1L),
                            FieldSpec("decimalPoint", 8L, 8L),
                            FieldSpec("grouping", 8L, 8L),
                            FieldSpec("thousandsSep", 8L, 8L),
                            FieldSpec("fracGrouping", 8L, 8L),
                            FieldSpec("fracSep", 8L, 8L),
                            FieldSpec("falseVal", 8L, 8L),
                            FieldSpec("trueVal", 8L, 8L),
                            FieldSpec("no", 8L, 8L),
                            FieldSpec("yes", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Lconv(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 40L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 48L),
                        (PrimitiveLayouts.U8).readNative(addr + 56L),
                        (PrimitiveLayouts.U8).readNative(addr + 57L),
                        (PrimitiveLayouts.U8).readNative(addr + 58L),
                        (PrimitiveLayouts.U8).readNative(addr + 59L),
                        (PrimitiveLayouts.U8).readNative(addr + 60L),
                        (PrimitiveLayouts.U8).readNative(addr + 61L),
                        (PrimitiveLayouts.U8).readNative(addr + 62L),
                        (PrimitiveLayouts.U8).readNative(addr + 63L),
                        (PrimitiveLayouts.U8).readNative(addr + 64L),
                        (PrimitiveLayouts.U8).readNative(addr + 65L),
                        (PrimitiveLayouts.U8).readNative(addr + 66L),
                        (PrimitiveLayouts.U8).readNative(addr + 67L),
                        (PrimitiveLayouts.U8).readNative(addr + 68L),
                        (PrimitiveLayouts.U8).readNative(addr + 69L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 72L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 80L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 88L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 96L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 104L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 112L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 120L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 128L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 136L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.currencySymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.intCurrSymbol)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.monDecimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.monGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.monThousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 40L, value.negativeSign)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 48L, value.positiveSign)
                    (PrimitiveLayouts.U8).writeNative(addr + 56L, value.fracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 57L, value.nCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 58L, value.nSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 59L, value.nSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 60L, value.pCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 61L, value.pSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 62L, value.pSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 63L, value.intFracDigits)
                    (PrimitiveLayouts.U8).writeNative(addr + 64L, value.intNCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 65L, value.intNSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 66L, value.intNSignPosn)
                    (PrimitiveLayouts.U8).writeNative(addr + 67L, value.intPCsPrecedes)
                    (PrimitiveLayouts.U8).writeNative(addr + 68L, value.intPSepBySpace)
                    (PrimitiveLayouts.U8).writeNative(addr + 69L, value.intPSignPosn)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 72L, value.decimalPoint)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 80L, value.grouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 88L, value.thousandsSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 96L, value.fracGrouping)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 104L, value.fracSep)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 112L, value.falseVal)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 120L, value.trueVal)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 128L, value.no)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 136L, value.yes)
                },
            )

        public fun typeLayout(): StructTypeLayout<Lconv> = TYPE_LAYOUT

        public operator fun invoke(
            currencySymbol: MutPtr,
            intCurrSymbol: MutPtr,
            monDecimalPoint: MutPtr,
            monGrouping: MutPtr,
            monThousandsSep: MutPtr,
            negativeSign: MutPtr,
            positiveSign: MutPtr,
            fracDigits: CChar,
            nCsPrecedes: CChar,
            nSepBySpace: CChar,
            nSignPosn: CChar,
            pCsPrecedes: CChar,
            pSepBySpace: CChar,
            pSignPosn: CChar,
            intFracDigits: CChar,
            intNCsPrecedes: CChar,
            intNSepBySpace: CChar,
            intNSignPosn: CChar,
            intPCsPrecedes: CChar,
            intPSepBySpace: CChar,
            intPSignPosn: CChar,
            decimalPoint: MutPtr,
            grouping: MutPtr,
            thousandsSep: MutPtr,
            fracGrouping: MutPtr,
            fracSep: MutPtr,
            falseVal: MutPtr,
            trueVal: MutPtr,
            no: MutPtr,
            yes: MutPtr,
        ): Lconv =
            Lconv(
                currencySymbolCtorArg = currencySymbol,
                intCurrSymbolCtorArg = intCurrSymbol,
                monDecimalPointCtorArg = monDecimalPoint,
                monGroupingCtorArg = monGrouping,
                monThousandsSepCtorArg = monThousandsSep,
                negativeSignCtorArg = negativeSign,
                positiveSignCtorArg = positiveSign,
                fracDigits = fracDigits,
                nCsPrecedes = nCsPrecedes,
                nSepBySpace = nSepBySpace,
                nSignPosn = nSignPosn,
                pCsPrecedes = pCsPrecedes,
                pSepBySpace = pSepBySpace,
                pSignPosn = pSignPosn,
                intFracDigits = intFracDigits,
                intNCsPrecedes = intNCsPrecedes,
                intNSepBySpace = intNSepBySpace,
                intNSignPosn = intNSignPosn,
                intPCsPrecedes = intPCsPrecedes,
                intPSepBySpace = intPSepBySpace,
                intPSignPosn = intPSignPosn,
                decimalPointCtorArg = decimalPoint,
                groupingCtorArg = grouping,
                thousandsSepCtorArg = thousandsSep,
                fracGroupingCtorArg = fracGrouping,
                fracSepCtorArg = fracSep,
                falseValCtorArg = falseVal,
                trueValCtorArg = trueVal,
                noCtorArg = no,
                yesCtorArg = yes,
            )
    }
}

// grp.h
public open class Group internal constructor(
    grNameCtorArg: MutPtr,
    grPasswdCtorArg: MutPtr,
    public var grGid: CInt,
    grMemCtorArg: MutPtr,
) {
    public var grName: MutPtr = grNameCtorArg
        internal set

    public var grPasswd: MutPtr = grPasswdCtorArg
        internal set

    public var grMem: MutPtr = grMemCtorArg
        internal set

    public open fun clone(): Group = Group(grName, grPasswd, grGid, grMem)

    override fun toString(): String = "Group(grName=$grName, grPasswd=$grPasswd, grGid=$grGid, grMem=$grMem)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Group> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Group",
                    fields =
                        listOf(
                            FieldSpec("grName", 8L, 8L),
                            FieldSpec("grPasswd", 8L, 8L),
                            FieldSpec("grGid", 4L, 4L),
                            FieldSpec("grMem", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Group(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.grName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.grPasswd)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.grGid)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.grMem)
                },
            )

        public fun typeLayout(): StructTypeLayout<Group> = TYPE_LAYOUT

        public operator fun invoke(
            grName: MutPtr,
            grPasswd: MutPtr,
            grGid: CInt,
            grMem: MutPtr,
        ): Group =
            Group(
                grNameCtorArg = grName,
                grPasswdCtorArg = grPasswd,
                grGid = grGid,
                grMemCtorArg = grMem,
            )
    }
}

public open class Utsname(
    public var sysname: UByteArray,
    public var nodename: UByteArray,
    public var release: UByteArray,
    public var version: UByteArray,
    public var machine: UByteArray,
    public var endian: UByteArray,
    public var kernelversion: UByteArray,
    public var releaseversion: UByteArray,
    public var processor: UByteArray,
    public var bsprevision: UByteArray,
    public var builddate: UByteArray,
) {
    public open fun clone(): Utsname = Utsname(sysname, nodename, release, version, machine, endian, kernelversion, releaseversion, processor, bsprevision, builddate)

    override fun toString(): String = "Utsname(sysname=$sysname, nodename=$nodename, release=$release, version=$version, machine=$machine, endian=$endian, kernelversion=$kernelversion, releaseversion=$releaseversion, processor=$processor, bsprevision=$bsprevision, builddate=$builddate)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Utsname> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Utsname",
                    fields =
                        listOf(
                            FieldSpec("sysname", 80L, 1L),
                            FieldSpec("nodename", 256L, 1L),
                            FieldSpec("release", 80L, 1L),
                            FieldSpec("version", 256L, 1L),
                            FieldSpec("machine", 256L, 1L),
                            FieldSpec("endian", 80L, 1L),
                            FieldSpec("kernelversion", 80L, 1L),
                            FieldSpec("releaseversion", 80L, 1L),
                            FieldSpec("processor", 80L, 1L),
                            FieldSpec("bsprevision", 80L, 1L),
                            FieldSpec("builddate", 80L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Utsname(
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 80L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 336L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 416L),
                        (PrimitiveArrayLayouts.uByteArray(256)).readNative(addr + 672L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 928L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 1008L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 1088L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 1168L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 1248L),
                        (PrimitiveArrayLayouts.uByteArray(80)).readNative(addr + 1328L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr, value.sysname)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 80L, value.nodename)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 336L, value.release)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 416L, value.version)
                    (PrimitiveArrayLayouts.uByteArray(256)).writeNative(addr + 672L, value.machine)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 928L, value.endian)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 1008L, value.kernelversion)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 1088L, value.releaseversion)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 1168L, value.processor)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 1248L, value.bsprevision)
                    (PrimitiveArrayLayouts.uByteArray(80)).writeNative(addr + 1328L, value.builddate)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

// dirent.h
public open class Dirent(
    public var dIno: InoT,
    public var dName: UByteArray,
    public var dType: CUchar,
) {
    public open fun clone(): Dirent = Dirent(dIno, dName, dType)

    override fun toString(): String = "Dirent(dIno=$dIno, dName=$dName, dType=$dType)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", 8L, 8L),
                            FieldSpec("dName", ((PARM_NAME_MAX + 1).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("dType", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(PARM_NAME_MAX + 1)).readNative(addr + 8L),
                        (PrimitiveLayouts.U8).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dType")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.dIno)
                    (PrimitiveArrayLayouts.uByteArray(PARM_NAME_MAX + 1)).writeNative(addr + 8L, value.dName)
                    (PrimitiveLayouts.U8).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dType"), value.dType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunLen: UByte,
    public var sunFamily: SaFamilyT,
    public var sunPath: UByteArray,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunLen, sunFamily, sunPath)

    override fun toString(): String = "SockaddrUn(sunLen=$sunLen, sunFamily=$sunFamily, sunPath=$sunPath)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrUn> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrUn",
                    fields =
                        listOf(
                            FieldSpec("sunLen", 1L, 1L),
                            FieldSpec("sunFamily", 1L, 1L),
                            FieldSpec("sunPath", 104L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrUn(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(104)).readNative(addr + 2L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sunLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sunFamily)
                    (PrimitiveArrayLayouts.uByteArray(104)).writeNative(addr + 2L, value.sunPath)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrUn> = TYPE_LAYOUT
    }
}

// rtpLibCommon.h
public open class RtpDesc internal constructor(
    public var status: CInt,
    public var options: UInt,
    entrAddrCtorArg: MutPtr,
    public var initTaskId: TaskId,
    public var parentId: RtpId,
    public var pathName: UByteArray,
    public var taskCnt: CInt,
    textStartCtorArg: MutPtr,
    textEndCtorArg: MutPtr,
) {
    public var entrAddr: MutPtr = entrAddrCtorArg
        internal set

    public var textStart: MutPtr = textStartCtorArg
        internal set

    public var textEnd: MutPtr = textEndCtorArg
        internal set

    public open fun clone(): RtpDesc = RtpDesc(status, options, entrAddr, initTaskId, parentId, pathName, taskCnt, textStart, textEnd)

    override fun toString(): String = "RtpDesc(status=$status, options=$options, entrAddr=$entrAddr, initTaskId=$initTaskId, parentId=$parentId, pathName=$pathName, taskCnt=$taskCnt, textStart=$textStart, textEnd=$textEnd)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<RtpDesc> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "RtpDesc",
                    fields =
                        listOf(
                            FieldSpec("status", 4L, 4L),
                            FieldSpec("options", 4L, 4L),
                            FieldSpec("entrAddr", 8L, 8L),
                            FieldSpec("initTaskId", 4L, 4L),
                            FieldSpec("parentId", 4L, 4L),
                            FieldSpec("pathName", ((VX_RTP_NAME_LENGTH + 1).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("taskCnt", 4L, 4L),
                            FieldSpec("textStart", 8L, 8L),
                            FieldSpec("textEnd", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RtpDesc(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveArrayLayouts.uByteArray(VX_RTP_NAME_LENGTH + 1)).readNative(addr + 24L),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("taskCnt")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textStart")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textEnd")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.status)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.options)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.entrAddr)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.initTaskId)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.parentId)
                    (PrimitiveArrayLayouts.uByteArray(VX_RTP_NAME_LENGTH + 1)).writeNative(addr + 24L, value.pathName)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("taskCnt"), value.taskCnt)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textStart"), value.textStart)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textEnd"), value.textEnd)
                },
            )

        public fun typeLayout(): StructTypeLayout<RtpDesc> = TYPE_LAYOUT

        public operator fun invoke(
            status: CInt,
            options: UInt,
            entrAddr: MutPtr,
            initTaskId: TaskId,
            parentId: RtpId,
            pathName: UByteArray,
            taskCnt: CInt,
            textStart: MutPtr,
            textEnd: MutPtr,
        ): RtpDesc =
            RtpDesc(
                status = status,
                options = options,
                entrAddrCtorArg = entrAddr,
                initTaskId = initTaskId,
                parentId = parentId,
                pathName = pathName,
                taskCnt = taskCnt,
                textStartCtorArg = textStart,
                textEndCtorArg = textEnd,
            )
    }
}

// socket.h
public open class SockaddrStorage(
    public var ssLen: CUchar,
    public var ssFamily: SaFamilyT,
    public var ssPad1: UByteArray,
    public var ssAlign: Int,
    public var ssPad2: UByteArray,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1, ssAlign, ssPad2)

    override fun toString(): String = "SockaddrStorage(ssLen=$ssLen, ssFamily=$ssFamily, ssPad1=$ssPad1, ssAlign=$ssAlign, ssPad2=$ssPad2)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("ssPad1", ((SS_PAD1SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                            FieldSpec("ssAlign", 4L, 4L),
                            FieldSpec("ssPad2", ((SS_PAD2SIZE).toLong() * (PrimitiveLayouts.U8).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveLayouts.U8).readNative(addr + 1L),
                        (PrimitiveArrayLayouts.uByteArray(SS_PAD1SIZE)).readNative(addr + 2L),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign")),
                        (PrimitiveArrayLayouts.uByteArray(SS_PAD2SIZE)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssPad2")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.ssFamily)
                    (PrimitiveArrayLayouts.uByteArray(SS_PAD1SIZE)).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign"), value.ssAlign)
                    (PrimitiveArrayLayouts.uByteArray(SS_PAD2SIZE)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssPad2"), value.ssPad2)
                },
            )

        public fun typeLayout(): StructTypeLayout<SockaddrStorage> = TYPE_LAYOUT
    }
}

public open class SaUT(
    public var saHandler: CFnPtr? = null,
    public var saSigaction: CFnPtr? = null,
) {
    public open fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "sa_u_t").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public open fun eq(other: SaUT): Boolean =
        run {
            val h1 =
                when (val matchVal = this.saHandler) {
                    null -> 0
                    else -> {
                        val handler = matchVal
                        handler.rawAddress.toInt()
                    }
                }
            val h2 =
                when (val matchVal1 = other.saHandler) {
                    null -> 0
                    else -> {
                        val handler1 = matchVal1
                        handler1.rawAddress.toInt()
                    }
                }
            h1 == h2
        }

    public override fun hashCode(): Int {
        var state = 0
        run {
            val h =
                when (val matchVal = this.saHandler) {
                    null -> 0
                    else -> {
                        val handler = matchVal
                        handler.rawAddress.toInt()
                    }
                }
            state = 31 * state + (h).hashCode()
        }
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is SaUT -> this.eq(other)
            else -> false
        }
}

public class Sigval internal constructor(
    public var sivalInt: CInt?,
    sivalPtrCtorArg: MutPtr?,
) {
    public var sivalPtr: MutPtr? = sivalPtrCtorArg
        internal set

    public constructor() : this(
        sivalInt = null,
        sivalPtrCtorArg = null,
    )

    public fun fmt(f: StringBuilder): Result<Unit, Error> =
        run {
            DebugStruct(f, "sigval").finishNonExhaustive()
            Result.Ok<Unit, Error>(Unit)
        }

    public fun eq(other: Sigval): Boolean = (this.sivalPtr?.rawAddress ?: 0L).toInt() == (other.sivalPtr?.rawAddress ?: 0L).toInt()

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (((this.sivalPtr?.rawAddress ?: 0L).toInt())).hashCode()
        return state
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is Sigval -> this.eq(other)
            else -> false
        }

    public companion object {
        public operator fun invoke(
            sivalInt: CInt? = null,
            sivalPtr: MutPtr? = null,
        ): Sigval =
            Sigval(
                sivalInt = sivalInt,
                sivalPtrCtorArg = sivalPtr,
            )

        public fun typeLayout(): TypeLayout<Sigval> =
            object : TypeLayout<Sigval> {
                override val alignBytes: Long = listOf((PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Sigval =
                    Sigval((PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: Sigval) {
                    value.sivalInt?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.sivalPtr?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}
