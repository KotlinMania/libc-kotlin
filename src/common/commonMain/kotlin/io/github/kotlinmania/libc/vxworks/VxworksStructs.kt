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
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.result.Result
import io.github.kotlinmania.rustlang.core.toUsize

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

    override fun toString(): String = "pthread_condattr_t { condAttrStatus: $condAttrStatus, condAttrPshared: $condAttrPshared, condAttrClockId: $condAttrClockId }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.condAttrStatus)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.condAttrPshared)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.condAttrClockId)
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
    public var condSemName: MutableList<CChar>,
) {
    public var condSemId: VxSemId = condSemIdCtorArg
        internal set

    public var condMutex: MutPtr = condMutexCtorArg
        internal set

    public var condAttr: PthreadCondattrT = condAttrCtorArg
        internal set

    public open fun clone(): PthreadCondT = PthreadCondT(condSemId, condValid, condInitted, condRefCount, condMutex, condAttr.clone(), condSemName.toMutableList())

    override fun toString(): String = "pthread_cond_t { condSemId: $condSemId, condValid: $condValid, condInitted: $condInitted, condRefCount: $condRefCount, condMutex: $condMutex, condAttr: $condAttr, condSemName: $condSemName }"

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
                            FieldSpec("condSemName", ((PTHREAD_SHARED_SEM_NAME_MAX).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadCondT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                        (PthreadCondattrT.typeLayout()).readNative(addr + 32L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_SHARED_SEM_NAME_MAX.toIndex())).readNative(addr + 44L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.condSemId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.condValid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.condInitted)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.condRefCount)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 24L, value.condMutex)
                    (PthreadCondattrT.typeLayout()).writeNative(addr + 32L, value.condAttr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_SHARED_SEM_NAME_MAX.toIndex())).writeNative(addr + 44L, value.condSemName)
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
            condSemName: MutableList<CChar>,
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

    override fun toString(): String = "pthread_rwlockattr_t { rwlockAttrStatus: $rwlockAttrStatus, rwlockAttrPshared: $rwlockAttrPshared, rwlockAttrMaxReaders: $rwlockAttrMaxReaders, rwlockAttrConformOpt: $rwlockAttrConformOpt }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.rwlockAttrStatus)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.rwlockAttrPshared)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.rwlockAttrMaxReaders)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.rwlockAttrConformOpt)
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
    public var rwlockSemName: MutableList<CChar>,
) {
    public var rwlockSemId: VxSemId = rwlockSemIdCtorArg
        internal set

    public var rwlockAttr: PthreadRwlockattrT = rwlockAttrCtorArg
        internal set

    public open fun clone(): PthreadRwlockT = PthreadRwlockT(rwlockSemId, rwlockReadersRefCount, rwlockValid, rwlockInitted, rwlockAttr.clone(), rwlockSemName.toMutableList())

    override fun toString(): String = "pthread_rwlock_t { rwlockSemId: $rwlockSemId, rwlockReadersRefCount: $rwlockReadersRefCount, rwlockValid: $rwlockValid, rwlockInitted: $rwlockInitted, rwlockAttr: $rwlockAttr, rwlockSemName: $rwlockSemName }"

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
                            FieldSpec("rwlockSemName", ((PTHREAD_SHARED_SEM_NAME_MAX).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadRwlockT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PthreadRwlockattrT.typeLayout()).readNative(addr + 20L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_SHARED_SEM_NAME_MAX.toIndex())).readNative(addr + 36L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.rwlockSemId)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.rwlockReadersRefCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.rwlockValid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.rwlockInitted)
                    (PthreadRwlockattrT.typeLayout()).writeNative(addr + 20L, value.rwlockAttr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_SHARED_SEM_NAME_MAX.toIndex())).writeNative(addr + 36L, value.rwlockSemName)
                },
            )

        public fun typeLayout(): StructTypeLayout<PthreadRwlockT> = TYPE_LAYOUT

        public operator fun invoke(
            rwlockSemId: VxSemId,
            rwlockReadersRefCount: CUint,
            rwlockValid: CInt,
            rwlockInitted: CInt,
            rwlockAttr: PthreadRwlockattrT,
            rwlockSemName: MutableList<CChar>,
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

    override fun toString(): String = "timeval { tv_sec: $tvSec, tv_usec: $tvUsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timeval> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timeval",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvUsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timeval(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvUsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvUsec"), value.tvUsec)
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

    override fun toString(): String = "linger { l_onoff: $lOnoff, l_linger: $lLinger }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.lOnoff)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.lLinger)
                },
            )

        public fun typeLayout(): StructTypeLayout<Linger> = TYPE_LAYOUT
    }
}

public open class Sockaddr(
    public var saLen: CUchar,
    public var saFamily: SaFamilyT,
    public var saData: MutableList<CChar>,
) {
    public open fun clone(): Sockaddr = Sockaddr(saLen, saFamily, saData.toMutableList())

    override fun toString(): String = "sockaddr { sa_len: $saLen, sa_family: $saFamily, sa_data: $saData }"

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
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.saLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.saFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 14)).writeNative(addr + 2L, value.saData)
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

    override fun toString(): String = "iovec { iov_base: $iovBase, iov_len: $iovLen }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Iovec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Iovec",
                    fields =
                        listOf(
                            FieldSpec("iovBase", 8L, 8L),
                            FieldSpec("iovLen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Iovec(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.iovBase)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("iovLen"), value.iovLen)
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

    override fun toString(): String = "msghdr { msg_name: $msgName, msg_namelen: $msgNamelen, msg_iov: $msgIov, msg_iovlen: $msgIovlen, msg_control: $msgControl, msg_controllen: $msgControllen, msg_flags: $msgFlags }"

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
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 32L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 40L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 44L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.msgName)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.msgNamelen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 16L, value.msgIov)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.msgIovlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 32L, value.msgControl)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 40L, value.msgControllen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 44L, value.msgFlags)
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

    override fun toString(): String = "cmsghdr { cmsg_len: $cmsgLen, cmsg_level: $cmsgLevel, cmsg_type: $cmsgType }"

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
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cmsgLen)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.cmsgLevel)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.cmsgType)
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

    override fun toString(): String = "pollfd { fd: $fd, events: $events, revents: $revents }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_SHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.fd)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 4L, value.events)
                    (PrimitiveLayouts.C_SHORT).writeNative(addr + 6L, value.revents)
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

    override fun toString(): String = "rlimit { rlim_cur: $rlimCur, rlim_max: $rlimMax }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rlimit> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rlimit",
                    fields =
                        listOf(
                            FieldSpec("rlimCur", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("rlimMax", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rlimit(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rlimCur")),
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rlimMax")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rlimCur"), value.rlimCur)
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("rlimMax"), value.rlimMax)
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
    public open fun clone(): Stat = Stat(stDev, stIno, stMode, stNlink, stUid, stGid, stRdev, stSize, stAtim.clone(), stAtime, stMtim.clone(), stMtime, stCtim.clone(), stCtime, stBlksize, stBlocks, stAttrib, stReserved1, stReserved2, stReserved3, stReserved4)

    override fun toString(): String = "stat { st_dev: $stDev, st_ino: $stIno, st_mode: $stMode, st_nlink: $stNlink, st_uid: $stUid, st_gid: $stGid, st_rdev: $stRdev, st_size: $stSize, st_atim: $stAtim, st_atime: $stAtime, st_mtim: $stMtim, st_mtime: $stMtime, st_ctim: $stCtim, st_ctime: $stCtime, st_blksize: $stBlksize, st_blocks: $stBlocks, st_attrib: $stAttrib, st_reserved1: $stReserved1, st_reserved2: $stReserved2, st_reserved3: $stReserved3, st_reserved4: $stReserved4 }"

    public companion object
}

// bStructTimespec.h
public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec)

    override fun toString(): String = "_Timespec { tv_sec: $tvSec, tv_nsec: $tvNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", 8L, 8L),
                            FieldSpec("tvNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec"), value.tvNsec)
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
    public open fun clone(): SchedParam = SchedParam(schedPriority, schedSsLowPriority, schedSsReplPeriod.clone(), schedSsInitBudget.clone(), schedSsMaxRepl)

    override fun toString(): String = "sched_param { sched_priority: $schedPriority, sched_ss_low_priority: $schedSsLowPriority, sched_ss_repl_period: $schedSsReplPeriod, sched_ss_init_budget: $schedSsInitBudget, sched_ss_max_repl: $schedSsMaxRepl }"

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

    override fun toString(): String = "pthread_attr_t { threadAttrStatus: $threadAttrStatus, threadAttrStacksize: $threadAttrStacksize, threadAttrStackaddr: $threadAttrStackaddr, threadAttrGuardsize: $threadAttrGuardsize, threadAttrDetachstate: $threadAttrDetachstate, threadAttrContentionscope: $threadAttrContentionscope, threadAttrInheritsched: $threadAttrInheritsched, threadAttrSchedpolicy: $threadAttrSchedpolicy, threadAttrName: $threadAttrName, threadAttrOptions: $threadAttrOptions, threadAttrSchedparam: $threadAttrSchedparam }"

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

    override fun toString(): String = "sigaction { sa_u: $saU, sa_sigaction: $saSigaction, sa_mask: $saMask, sa_flags: $saFlags }"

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

    override fun toString(): String = "stack_t { ss_sp: $ssSp, ss_size: $ssSize, ss_flags: $ssFlags }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<StackT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "StackT",
                    fields =
                        listOf(
                            FieldSpec("ssSp", 8L, 8L),
                            FieldSpec("ssSize", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("ssFlags", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    StackT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize")),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.ssSp)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssSize"), value.ssSize)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssFlags"), value.ssFlags)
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

    override fun toString(): String = "siginfo_t { si_signo: $siSigno, si_code: $siCode, si_value: $siValue, si_errno: $siErrno, si_status: $siStatus, si_addr: $siAddr, si_uid: $siUid, si_pid: $siPid }"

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

    override fun toString(): String = "pthread_mutexattr_t { mutexAttrStatus: $mutexAttrStatus, mutexAttrPshared: $mutexAttrPshared, mutexAttrProtocol: $mutexAttrProtocol, mutexAttrPrioceiling: $mutexAttrPrioceiling, mutexAttrType: $mutexAttrType }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.mutexAttrStatus)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.mutexAttrPshared)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.mutexAttrProtocol)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.mutexAttrPrioceiling)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.mutexAttrType)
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
    public var mutexSemName: MutableList<CChar>,
) {
    public var mutexSemId: VxSemId = mutexSemIdCtorArg
        internal set

    public var mutexAttr: PthreadMutexattrT = mutexAttrCtorArg
        internal set

    public open fun clone(): PthreadMutexT = PthreadMutexT(mutexSemId, mutexValid, mutexInitted, mutexCondRefCount, mutexSavPriority, mutexAttr.clone(), mutexSemName.toMutableList())

    override fun toString(): String = "pthread_mutex_t { mutexSemId: $mutexSemId, mutexValid: $mutexValid, mutexInitted: $mutexInitted, mutexCondRefCount: $mutexCondRefCount, mutexSavPriority: $mutexSavPriority, mutexAttr: $mutexAttr, mutexSemName: $mutexSemName }"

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
                            FieldSpec("mutexSemName", ((PTHREAD_SHARED_SEM_NAME_MAX).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PthreadMutexT(
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PthreadMutexattrT.typeLayout()).readNative(addr + 24L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_SHARED_SEM_NAME_MAX.toIndex())).readNative(addr + 44L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.mutexSemId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.mutexValid)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.mutexInitted)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.mutexCondRefCount)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.mutexSavPriority)
                    (PthreadMutexattrT.typeLayout()).writeNative(addr + 24L, value.mutexAttr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, PTHREAD_SHARED_SEM_NAME_MAX.toIndex())).writeNative(addr + 44L, value.mutexSemName)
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
            mutexSemName: MutableList<CChar>,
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

    override fun toString(): String = "tm { tm_sec: $tmSec, tm_min: $tmMin, tm_hour: $tmHour, tm_mday: $tmMday, tm_mon: $tmMon, tm_year: $tmYear, tm_wday: $tmWday, tm_yday: $tmYday, tm_isdst: $tmIsdst }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 24L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 28L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 32L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.tmSec)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.tmMin)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.tmHour)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.tmMday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.tmMon)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.tmYear)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 24L, value.tmWday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 28L, value.tmYday)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 32L, value.tmIsdst)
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

    override fun toString(): String = "tms { tms_utime: $tmsUtime, tms_stime: $tmsStime, tms_cutime: $tmsCutime, tms_cstime: $tmsCstime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Tms> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Tms",
                    fields =
                        listOf(
                            FieldSpec("tmsUtime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmsStime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmsCutime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tmsCstime", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Tms(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsUtime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsStime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCutime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCstime")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsUtime"), value.tmsUtime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsStime"), value.tmsStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCutime"), value.tmsCutime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tmsCstime"), value.tmsCstime)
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

    override fun toString(): String = "utimbuf { actime: $actime, modtime: $modtime }"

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
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr),
                        (PrimitiveLayouts.C_LONGLONG).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr, value.actime)
                    (PrimitiveLayouts.C_LONGLONG).writeNative(addr + 8L, value.modtime)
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

    override fun toString(): String = "in_addr { s_addr: $sAddr }"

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
    public open fun clone(): IpMreq = IpMreq(imrMultiaddr.clone(), imrInterface.clone())

    override fun toString(): String = "ip_mreq { imr_multiaddr: $imrMultiaddr, imr_interface: $imrInterface }"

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
    public val fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16),
) {
    public var s6Addr: UByteArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)) : this(allocateNativeCell(s6Addr, AlignedTypeLayout(fieldLayout, 4L)), AlignedTypeLayout(fieldLayout, 4L))

    public fun pointerLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(fieldLayout, { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })

    public open fun clone(): In6Addr = In6Addr(s6Addr, fieldLayout)

    public companion object {
        public operator fun invoke(s6Addr: UByteArray, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)): In6Addr = In6Addr(s6Addr, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<UByteArray> = PrimitiveArrayLayouts.uByteArray(16)): In6Addr = In6Addr(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<In6Addr> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.uByteArray(16), 4L), { ptr, layout -> In6Addr(ptr, layout) }, { it.s6Addr })
    }
}

// in6.h
public open class Ipv6Mreq(
    public var ipv6mrMultiaddr: In6Addr,
    public var ipv6mrInterface: CUint,
) {
    public open fun clone(): Ipv6Mreq = Ipv6Mreq(ipv6mrMultiaddr.clone(), ipv6mrInterface)

    override fun toString(): String = "ipv6_mreq { ipv6mr_multiaddr: $ipv6mrMultiaddr, ipv6mr_interface: $ipv6mrInterface }"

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

    override fun toString(): String = "addrinfo { ai_flags: $aiFlags, ai_family: $aiFamily, ai_socktype: $aiSocktype, ai_protocol: $aiProtocol, ai_addrlen: $aiAddrlen, ai_canonname: $aiCanonname, ai_addr: $aiAddr, ai_next: $aiNext }"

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
                            FieldSpec("aiAddrlen", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("aiCanonname", 8L, 8L),
                            FieldSpec("aiAddr", 8L, 8L),
                            FieldSpec("aiNext", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Addrinfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.C_INT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 12L),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddrlen")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiCanonname")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddr")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiNext")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.aiFlags)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 4L, value.aiFamily)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 8L, value.aiSocktype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 12L, value.aiProtocol)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddrlen"), value.aiAddrlen)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiCanonname"), value.aiCanonname)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiAddr"), value.aiAddr)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("aiNext"), value.aiNext)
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

    override fun toString(): String = "servent { s_name: $sName, s_aliases: $sAliases, s_port: $sPort, s_proto: $sProto }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.sName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.sAliases)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.sPort)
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

    override fun toString(): String = "protoent { p_name: $pName, p_aliases: $pAliases, p_proto: $pProto }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.pName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.pAliases)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.pProto)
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

    override fun toString(): String = "hostent { h_name: $hName, h_aliases: $hAliases, h_addrtype: $hAddrtype, h_length: $hLength, h_addr_list: $hAddrList }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.hName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.hAliases)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.hAddrtype)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.hLength)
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
    public var sinZero: MutableList<CChar>,
) {
    public open fun clone(): SockaddrIn = SockaddrIn(sinLen, sinFamily, sinPort, sinAddr.clone(), sinZero.toMutableList())

    override fun toString(): String = "sockaddr_in { sin_len: $sinLen, sin_family: $sinFamily, sin_port: $sinPort, sin_addr: $sinAddr, sin_zero: $sinZero }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).readNative(addr + 8L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sinLen)
                    (PrimitiveLayouts.U8).writeNative(addr + 1L, value.sinFamily)
                    (PrimitiveLayouts.U16).writeNative(addr + 2L, value.sinPort)
                    (InAddr.typeLayout()).writeNative(addr + 4L, value.sinAddr)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 8)).writeNative(addr + 8L, value.sinZero)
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
    public open fun clone(): SockaddrIn6 = SockaddrIn6(sin6Len, sin6Family, sin6Port, sin6Flowinfo, sin6Addr.clone(), sin6ScopeId)

    override fun toString(): String = "sockaddr_in6 { sin6_len: $sin6Len, sin6_family: $sin6Family, sin6_port: $sin6Port, sin6_flowinfo: $sin6Flowinfo, sin6_addr: $sin6Addr, sin6_scope_id: $sin6ScopeId }"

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

    override fun toString(): String = "Dl_info { dli_fname: $dliFname, dli_fbase: $dliFbase, dli_sname: $dliSname, dli_saddr: $dliSaddr }"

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

    override fun toString(): String = "mq_attr { mq_maxmsg: $mqMaxmsg, mq_msgsize: $mqMsgsize, mq_flags: $mqFlags, mq_curmsgs: $mqCurmsgs }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MqAttr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MqAttr",
                    fields =
                        listOf(
                            FieldSpec("mqMaxmsg", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqMsgsize", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqFlags", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("mqCurmsgs", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MqAttr(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMaxmsg"), value.mqMaxmsg)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqMsgsize"), value.mqMsgsize)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqFlags"), value.mqFlags)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("mqCurmsgs"), value.mqCurmsgs)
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

    override fun toString(): String = "winsize { ws_row: $wsRow, ws_col: $wsCol, ws_xpixel: $wsXpixel, ws_ypixel: $wsYpixel }"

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
                        (PrimitiveLayouts.C_USHORT).readNative(addr),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 2L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_USHORT).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_USHORT).writeNative(addr, value.wsRow)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 2L, value.wsCol)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 4L, value.wsXpixel)
                    (PrimitiveLayouts.C_USHORT).writeNative(addr + 6L, value.wsYpixel)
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
    public var cCc: MutableList<CcT>,
    public var cIspeed: SpeedT,
    public var cOspeed: SpeedT,
) {
    public open fun clone(): Termios = Termios(cIflag, cOflag, cCflag, cLflag, cCc.toMutableList(), cIspeed, cOspeed)

    override fun toString(): String = "termios { c_iflag: $cIflag, c_oflag: $cOflag, c_cflag: $cCflag, c_lflag: $cLflag, c_cc: $cCc, c_ispeed: $cIspeed, c_ospeed: $cOspeed }"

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
                            FieldSpec("cCc", ((NCCS).toLong() * (PrimitiveLayouts.C_UCHAR).strideBytes), 1L),
                            FieldSpec("cIspeed", 4L, 4L),
                            FieldSpec("cOspeed", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Termios(
                        (PrimitiveLayouts.C_UINT).readNative(addr),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UINT).readNative(addr + 12L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).readNative(addr + 16L).toMutableList(),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed")),
                        (PrimitiveLayouts.C_UINT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UINT).writeNative(addr, value.cIflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 4L, value.cOflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 8L, value.cCflag)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + 12L, value.cLflag)
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, NCCS.toIndex())).writeNative(addr + 16L, value.cCc)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cIspeed"), value.cIspeed)
                    (PrimitiveLayouts.C_UINT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("cOspeed"), value.cOspeed)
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
    public open fun clone(): Rusage = Rusage(ruUtime.clone(), ruStime.clone(), ruMaxrss, ruIxrss, ruIdrss, ruIsrss, ruMinflt, ruMajflt, ruNswap, ruInblock, ruOublock, ruMsgsnd, ruMsgrcv, ruNsignals, ruNvcsw, ruNivcsw)

    override fun toString(): String = "rusage { ru_utime: $ruUtime, ru_stime: $ruStime, ru_maxrss: $ruMaxrss, ru_ixrss: $ruIxrss, ru_idrss: $ruIdrss, ru_isrss: $ruIsrss, ru_minflt: $ruMinflt, ru_majflt: $ruMajflt, ru_nswap: $ruNswap, ru_inblock: $ruInblock, ru_oublock: $ruOublock, ru_msgsnd: $ruMsgsnd, ru_msgrcv: $ruMsgrcv, ru_nsignals: $ruNsignals, ru_nvcsw: $ruNvcsw, ru_nivcsw: $ruNivcsw }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Rusage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Rusage",
                    fields =
                        listOf(
                            FieldSpec("ruUtime", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("ruStime", Timeval.typeLayout().sizeBytes, Timeval.typeLayout().alignBytes),
                            FieldSpec("ruMaxrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruIxrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruIdrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruIsrss", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMinflt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMajflt", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNswap", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruInblock", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruOublock", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMsgsnd", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruMsgrcv", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNsignals", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNvcsw", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("ruNivcsw", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Rusage(
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruUtime")),
                        (Timeval.typeLayout()).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruStime")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMaxrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIxrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIdrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIsrss")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMinflt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMajflt")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNswap")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruInblock")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruOublock")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgsnd")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgrcv")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNsignals")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNvcsw")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNivcsw")),
                    )
                },
                { addr, value ->
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruUtime"), value.ruUtime)
                    (Timeval.typeLayout()).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruStime"), value.ruStime)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMaxrss"), value.ruMaxrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIxrss"), value.ruIxrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIdrss"), value.ruIdrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruIsrss"), value.ruIsrss)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMinflt"), value.ruMinflt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMajflt"), value.ruMajflt)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNswap"), value.ruNswap)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruInblock"), value.ruInblock)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruOublock"), value.ruOublock)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgsnd"), value.ruMsgsnd)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruMsgrcv"), value.ruMsgrcv)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNsignals"), value.ruNsignals)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNvcsw"), value.ruNvcsw)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ruNivcsw"), value.ruNivcsw)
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

    override fun toString(): String = "lconv { currency_symbol: $currencySymbol, int_curr_symbol: $intCurrSymbol, mon_decimal_point: $monDecimalPoint, mon_grouping: $monGrouping, mon_thousands_sep: $monThousandsSep, negative_sign: $negativeSign, positive_sign: $positiveSign, frac_digits: $fracDigits, n_cs_precedes: $nCsPrecedes, n_sep_by_space: $nSepBySpace, n_sign_posn: $nSignPosn, p_cs_precedes: $pCsPrecedes, p_sep_by_space: $pSepBySpace, p_sign_posn: $pSignPosn, int_frac_digits: $intFracDigits, int_n_cs_precedes: $intNCsPrecedes, int_n_sep_by_space: $intNSepBySpace, int_n_sign_posn: $intNSignPosn, int_p_cs_precedes: $intPCsPrecedes, int_p_sep_by_space: $intPSepBySpace, int_p_sign_posn: $intPSignPosn, decimal_point: $decimalPoint, grouping: $grouping, thousands_sep: $thousandsSep, _Frac_grouping: $fracGrouping, _Frac_sep: $fracSep, _False: $falseVal, _True: $trueVal, _No: $no, _Yes: $yes }"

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
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 56L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 57L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 58L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 59L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 60L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 61L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 62L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 63L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 64L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 65L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 66L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 67L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 68L),
                        (PrimitiveLayouts.C_CHAR).readNative(addr + 69L),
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
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 56L, value.fracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 57L, value.nCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 58L, value.nSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 59L, value.nSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 60L, value.pCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 61L, value.pSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 62L, value.pSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 63L, value.intFracDigits)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 64L, value.intNCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 65L, value.intNSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 66L, value.intNSignPosn)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 67L, value.intPCsPrecedes)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 68L, value.intPSepBySpace)
                    (PrimitiveLayouts.C_CHAR).writeNative(addr + 69L, value.intPSignPosn)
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

    override fun toString(): String = "group { gr_name: $grName, gr_passwd: $grPasswd, gr_gid: $grGid, gr_mem: $grMem }"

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
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, value.grName)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.grPasswd)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.grGid)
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
    public var sysname: MutableList<CChar>,
    public var nodename: MutableList<CChar>,
    public var release: MutableList<CChar>,
    public var version: MutableList<CChar>,
    public var machine: MutableList<CChar>,
    public var endian: MutableList<CChar>,
    public var kernelversion: MutableList<CChar>,
    public var releaseversion: MutableList<CChar>,
    public var processor: MutableList<CChar>,
    public var bsprevision: MutableList<CChar>,
    public var builddate: MutableList<CChar>,
) {
    public open fun clone(): Utsname = Utsname(sysname.toMutableList(), nodename.toMutableList(), release.toMutableList(), version.toMutableList(), machine.toMutableList(), endian.toMutableList(), kernelversion.toMutableList(), releaseversion.toMutableList(), processor.toMutableList(), bsprevision.toMutableList(), builddate.toMutableList())

    override fun toString(): String = "utsname { sysname: $sysname, nodename: $nodename, release: $release, version: $version, machine: $machine, endian: $endian, kernelversion: $kernelversion, releaseversion: $releaseversion, processor: $processor, bsprevision: $bsprevision, builddate: $builddate }"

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
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 80L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 336L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 416L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).readNative(addr + 672L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 928L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 1008L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 1088L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 1168L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 1248L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).readNative(addr + 1328L).toMutableList(),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr, value.sysname)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 80L, value.nodename)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 336L, value.release)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 416L, value.version)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 256)).writeNative(addr + 672L, value.machine)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 928L, value.endian)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 1008L, value.kernelversion)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 1088L, value.releaseversion)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 1168L, value.processor)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 1248L, value.bsprevision)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 80)).writeNative(addr + 1328L, value.builddate)
                },
            )

        public fun typeLayout(): StructTypeLayout<Utsname> = TYPE_LAYOUT
    }
}

// dirent.h
public open class Dirent(
    public var dIno: InoT,
    public var dName: MutableList<CChar>,
    public var dType: CUchar,
) {
    public open fun clone(): Dirent = Dirent(dIno, dName.toMutableList(), dType)

    override fun toString(): String = "dirent { d_ino: $dIno, d_name: $dName, d_type: $dType }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Dirent> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Dirent",
                    fields =
                        listOf(
                            FieldSpec("dIno", PrimitiveLayouts.C_ULONG.sizeBytes, PrimitiveLayouts.C_ULONG.alignBytes),
                            FieldSpec("dName", ((PARM_NAME_MAX.toUsize() + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("dType", 1L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Dirent(
                        (PrimitiveLayouts.C_ULONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dIno")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PARM_NAME_MAX.toUsize() + 1u).toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dName")).toMutableList(),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dType")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_ULONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dIno"), value.dIno)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (PARM_NAME_MAX.toUsize() + 1u).toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dName"), value.dName)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("dType"), value.dType)
                },
            )

        public fun typeLayout(): StructTypeLayout<Dirent> = TYPE_LAYOUT
    }
}

public open class SockaddrUn(
    public var sunLen: UByte,
    public var sunFamily: SaFamilyT,
    public var sunPath: MutableList<CChar>,
) {
    public open fun clone(): SockaddrUn = SockaddrUn(sunLen, sunFamily, sunPath.toMutableList())

    override fun toString(): String = "sockaddr_un { sun_len: $sunLen, sun_family: $sunFamily, sun_path: $sunPath }"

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
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 104)).readNative(addr + 2L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.sunLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.sunFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 104)).writeNative(addr + 2L, value.sunPath)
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
    public var pathName: MutableList<CChar>,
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

    public open fun clone(): RtpDesc = RtpDesc(status, options, entrAddr, initTaskId, parentId, pathName.toMutableList(), taskCnt, textStart, textEnd)

    override fun toString(): String = "RTP_DESC { status: $status, options: $options, entrAddr: $entrAddr, initTaskId: $initTaskId, parentId: $parentId, pathName: $pathName, taskCnt: $taskCnt, textStart: $textStart, textEnd: $textEnd }"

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
                            FieldSpec("pathName", ((VX_RTP_NAME_LENGTH.toUsize() + 1u).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("taskCnt", 4L, 4L),
                            FieldSpec("textStart", 8L, 8L),
                            FieldSpec("textEnd", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    RtpDesc(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 16L),
                        (PrimitiveLayouts.C_INT).readNative(addr + 20L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (VX_RTP_NAME_LENGTH.toUsize() + 1u).toIndex())).readNative(addr + 24L).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("taskCnt")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textStart")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("textEnd")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.status)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.options)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.entrAddr)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 16L, value.initTaskId)
                    (PrimitiveLayouts.C_INT).writeNative(addr + 20L, value.parentId)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, (VX_RTP_NAME_LENGTH.toUsize() + 1u).toIndex())).writeNative(addr + 24L, value.pathName)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("taskCnt"), value.taskCnt)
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
            pathName: MutableList<CChar>,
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
    public var ssPad1: MutableList<CChar>,
    public var ssAlign: Int,
    public var ssPad2: MutableList<CChar>,
) {
    public open fun clone(): SockaddrStorage = SockaddrStorage(ssLen, ssFamily, ssPad1.toMutableList(), ssAlign, ssPad2.toMutableList())

    override fun toString(): String = "sockaddr_storage { ss_len: $ssLen, ss_family: $ssFamily, __ss_pad1: $ssPad1, __ss_align: $ssAlign, __ss_pad2: $ssPad2 }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SockaddrStorage> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SockaddrStorage",
                    fields =
                        listOf(
                            FieldSpec("ssLen", 1L, 1L),
                            FieldSpec("ssFamily", 1L, 1L),
                            FieldSpec("ssPad1", ((SS_PAD1SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("ssAlign", 4L, 4L),
                            FieldSpec("ssPad2", ((SS_PAD2SIZE).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SockaddrStorage(
                        (PrimitiveLayouts.C_UCHAR).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 1L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SS_PAD1SIZE.toIndex())).readNative(addr + 2L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign")),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SS_PAD2SIZE.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssPad2")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr, value.ssLen)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 1L, value.ssFamily)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SS_PAD1SIZE.toIndex())).writeNative(addr + 2L, value.ssPad1)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssAlign"), value.ssAlign)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, SS_PAD2SIZE.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ssPad2"), value.ssPad2)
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
                    null -> 0.toUsize()
                    else -> {
                        val handler = matchVal
                        handler.rawAddress.toUsize()
                    }
                }
            val h2 =
                when (val matchVal1 = other.saHandler) {
                    null -> 0.toUsize()
                    else -> {
                        val handler1 = matchVal1
                        handler1.rawAddress.toUsize()
                    }
                }
            h1 == h2
        }

    public override fun hashCode(): Int {
        var state = 0
        run {
            val h =
                when (val matchVal = this.saHandler) {
                    null -> 0.toUsize()
                    else -> {
                        val handler = matchVal
                        handler.rawAddress.toUsize()
                    }
                }
            state = 31 * state + (h).hashCode()
        }
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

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

    public fun eq(other: Sigval): Boolean = (this.sivalPtr?.rawAddress ?: 0L).toUsize() == (other.sivalPtr?.rawAddress ?: 0L).toUsize()

    public override fun hashCode(): Int {
        var state = 0
        state = 31 * state + (((this.sivalPtr?.rawAddress ?: 0L).toUsize())).hashCode()
        return state
    }

    override fun toString(): String = StringBuilder().also { this.fmt(it) }.toString()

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
                override val alignBytes: Long = listOf((PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): Sigval =
                    Sigval((PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr))
                override fun writeNative(addr: Long, value: Sigval) {
                    value.sivalInt?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.sivalPtr?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                }
            }
    }
}
