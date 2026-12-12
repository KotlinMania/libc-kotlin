@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.bsd.apple.b64.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.mem.AlignedTypeLayout
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TransparentTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.allocateNativeCell
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface FnCallback {
    public operator fun invoke(zone: MutPtr, ptr: ConstPtr): SizeT
}

public open class MallocIntrospectionT(
    public var private: ULongArray,
) {
    public open fun clone(): MallocIntrospectionT = MallocIntrospectionT(private)

    override fun toString(): String = "MallocIntrospectionT(private=$private)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<MallocIntrospectionT> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "MallocIntrospectionT",
                    fields =
                        listOf(
                            FieldSpec("private", 128L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    MallocIntrospectionT(
                        (PrimitiveArrayLayouts.uLongArray(16)).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uLongArray(16)).writeNative(addr, value.private)
                },
            )

        public fun typeLayout(): StructTypeLayout<MallocIntrospectionT> = TYPE_LAYOUT
    }
}

public open class MallocZoneT internal constructor(
    reserved1CtorArg: MutPtr,
    reserved2CtorArg: MutPtr,
    public var size: CFnPtr?,
    public var malloc: CFnPtr?,
    public var calloc: CFnPtr?,
    public var valloc: CFnPtr?,
    public var free: CFnPtr?,
    public var realloc: CFnPtr?,
    public var destroy: CFnPtr?,
    zoneNameCtorArg: ConstPtr,
    public var batchMalloc: CFnPtr?,
    public var batchFree: CFnPtr?,
    introspectCtorArg: MutPtr,
    public var version: CUint,
    public var memalign: CFnPtr?,
    public var freeDefiniteSize: CFnPtr?,
    public var pressureRelief: CFnPtr?,
    public var claimedAddress: CFnPtr?,
) {
    public var reserved1: MutPtr = reserved1CtorArg
        internal set

    public var reserved2: MutPtr = reserved2CtorArg
        internal set

    public var zoneName: ConstPtr = zoneNameCtorArg
        internal set

    public var introspect: MutPtr = introspectCtorArg
        internal set

    public open fun clone(): MallocZoneT = MallocZoneT(reserved1, reserved2, size, malloc, calloc, valloc, free, realloc, destroy, zoneName, batchMalloc, batchFree, introspect, version, memalign, freeDefiniteSize, pressureRelief, claimedAddress)

    override fun toString(): String = "MallocZoneT(reserved1=$reserved1, reserved2=$reserved2, size=$size, malloc=$malloc, calloc=$calloc, valloc=$valloc, free=$free, realloc=$realloc, destroy=$destroy, zoneName=$zoneName, batchMalloc=$batchMalloc, batchFree=$batchFree, introspect=$introspect, version=$version, memalign=$memalign, freeDefiniteSize=$freeDefiniteSize, pressureRelief=$pressureRelief, claimedAddress=$claimedAddress)"

    public companion object {
        public operator fun invoke(
            reserved1: MutPtr,
            reserved2: MutPtr,
            size: CFnPtr?,
            malloc: CFnPtr?,
            calloc: CFnPtr?,
            valloc: CFnPtr?,
            free: CFnPtr?,
            realloc: CFnPtr?,
            destroy: CFnPtr?,
            zoneName: ConstPtr,
            batchMalloc: CFnPtr?,
            batchFree: CFnPtr?,
            introspect: MutPtr,
            version: CUint,
            memalign: CFnPtr?,
            freeDefiniteSize: CFnPtr?,
            pressureRelief: CFnPtr?,
            claimedAddress: CFnPtr?,
        ): MallocZoneT =
            MallocZoneT(
                reserved1CtorArg = reserved1,
                reserved2CtorArg = reserved2,
                size = size,
                malloc = malloc,
                calloc = calloc,
                valloc = valloc,
                free = free,
                realloc = realloc,
                destroy = destroy,
                zoneNameCtorArg = zoneName,
                batchMalloc = batchMalloc,
                batchFree = batchFree,
                introspectCtorArg = introspect,
                version = version,
                memalign = memalign,
                freeDefiniteSize = freeDefiniteSize,
                pressureRelief = pressureRelief,
                claimedAddress = claimedAddress,
            )
    }
}

public open class MaxAlignT internal constructor(
    public val fieldStorage: MutPtr,
    public val fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout(),
) {
    public var priv: DoubleArray
        get() = fieldLayout.readNative(fieldStorage.rawAddress)
        set(value) {
            fieldLayout.writeNative(fieldStorage.rawAddress, value)
        }

    internal constructor(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()) : this(allocateNativeCell(priv, AlignedTypeLayout(fieldLayout, 16L)), AlignedTypeLayout(fieldLayout, 16L))

    public fun pointerLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(fieldLayout, { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })

    public open fun clone(): MaxAlignT = MaxAlignT(priv, fieldLayout)

    public companion object {
        public operator fun invoke(priv: DoubleArray, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(priv, fieldLayout)

        public fun fromFieldStorage(fieldStorage: MutPtr, fieldLayout: TypeLayout<DoubleArray> = NativeHandleTypeLayout()): MaxAlignT = MaxAlignT(fieldStorage, fieldLayout)

        public fun typeLayout(): TypeLayout<MaxAlignT> = TransparentTypeLayout(AlignedTypeLayout(PrimitiveArrayLayouts.doubleArray(2), 16L), { ptr, layout -> MaxAlignT(ptr, layout) }, { it.priv })
    }
}
