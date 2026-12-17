// port-lint: source trusty.rs
package io.github.kotlinmania.libc.trusty

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public typealias SizeT = Usize

public typealias SsizeT = Isize

public typealias OffT = Long

public typealias CUint8T = UByte

public typealias CUint16T = UShort

public typealias CUint32T = UInt

public typealias CUint64T = ULong

public typealias CInt8T = Byte

public typealias CInt16T = Short

public typealias CInt32T = Int

public typealias CInt64T = Long

public typealias IntptrT = Isize

public typealias UintptrT = Usize

public typealias TimeT = CLong

public typealias ClockidT = CInt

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

public open class Timespec(
    public var tvSec: TimeT,
    public var tvNsec: CLong,
) {
    public open fun clone(): Timespec = Timespec(tvSec, tvNsec)

    override fun toString(): String = "timespec { tv_sec: $tvSec, tv_nsec: $tvNsec }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Timespec> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Timespec",
                    fields =
                        listOf(
                            FieldSpec("tvSec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                            FieldSpec("tvNsec", PrimitiveLayouts.C_LONG.sizeBytes, PrimitiveLayouts.C_LONG.alignBytes),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Timespec(
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec")),
                        (PrimitiveLayouts.C_LONG).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvSec"), value.tvSec)
                    (PrimitiveLayouts.C_LONG).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("tvNsec"), value.tvNsec)
                },
            )

        public fun typeLayout(): StructTypeLayout<Timespec> = TYPE_LAYOUT
    }
}

public val PROT_READ: Int = 1

public val PROT_WRITE: Int = 2

// Trusty only supports `CLOCK_BOOTTIME`.
public val CLOCK_BOOTTIME: ClockidT = 7.toCInt()

public val STDOUT_FILENO: CInt = 1.toCInt()

public val STDERR_FILENO: CInt = 2.toCInt()

public val AT_PAGESZ: CUlong = 6u.toCUlong()

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

public expect fun calloc(nobj: SizeT, size: SizeT): MutPtr

public expect fun malloc(size: SizeT): MutPtr

public expect fun realloc(p: MutPtr, size: SizeT): MutPtr

public expect fun free(p: MutPtr)

public expect fun memalign(align: SizeT, size: SizeT): MutPtr

public expect fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt

public expect fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT

public expect fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT

public expect fun close(fd: CInt): CInt

public expect fun strlen(cs: ConstPtr): SizeT

public expect fun getauxval(type: CUlong): CUlong

public expect fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr

public expect fun munmap(addr: MutPtr, len: SizeT): CInt

public expect fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt

public expect fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt
