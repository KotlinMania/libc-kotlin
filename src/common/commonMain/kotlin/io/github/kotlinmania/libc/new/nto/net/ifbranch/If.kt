// port-lint: source new/nto/net/if_.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.nto.net.ifbranch

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.unix.nto.Sockaddr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruBuffer: IfreqBuffer?,
    public var ifruFlags: ShortArray?,
    public var ifruIndex: CShort?,
    public var ifruJid: CInt?,
    public var ifruMetric: CInt?,
    public var ifruMtu: CInt?,
    public var ifruPhys: CInt?,
    public var ifruMedia: CInt?,
    ifruDataCtorArg: MutPtr?,
    public var ifruCap: IntArray?,
    public var ifruFib: CUint?,
    public var ifruVlanPcp: CUchar?,
) {
    public var ifruData: MutPtr? = ifruDataCtorArg
        internal set

    public constructor() : this(
        ifruAddr = null,
        ifruDstaddr = null,
        ifruBroadaddr = null,
        ifruBuffer = null,
        ifruFlags = null,
        ifruIndex = null,
        ifruJid = null,
        ifruMetric = null,
        ifruMtu = null,
        ifruPhys = null,
        ifruMedia = null,
        ifruDataCtorArg = null,
        ifruCap = null,
        ifruFib = null,
        ifruVlanPcp = null,
    )

    public companion object {
        public operator fun invoke(
            ifruAddr: Sockaddr? = null,
            ifruDstaddr: Sockaddr? = null,
            ifruBroadaddr: Sockaddr? = null,
            ifruBuffer: IfreqBuffer? = null,
            ifruFlags: ShortArray? = null,
            ifruIndex: CShort? = null,
            ifruJid: CInt? = null,
            ifruMetric: CInt? = null,
            ifruMtu: CInt? = null,
            ifruPhys: CInt? = null,
            ifruMedia: CInt? = null,
            ifruData: MutPtr? = null,
            ifruCap: IntArray? = null,
            ifruFib: CUint? = null,
            ifruVlanPcp: CUchar? = null,
        ): CAnonymousIfrIfru =
            CAnonymousIfrIfru(
                ifruAddr = ifruAddr,
                ifruDstaddr = ifruDstaddr,
                ifruBroadaddr = ifruBroadaddr,
                ifruBuffer = ifruBuffer,
                ifruFlags = ifruFlags,
                ifruIndex = ifruIndex,
                ifruJid = ifruJid,
                ifruMetric = ifruMetric,
                ifruMtu = ifruMtu,
                ifruPhys = ifruPhys,
                ifruMedia = ifruMedia,
                ifruDataCtorArg = ifruData,
                ifruCap = ifruCap,
                ifruFib = ifruFib,
                ifruVlanPcp = ifruVlanPcp,
            )

        public fun typeLayout(): TypeLayout<CAnonymousIfrIfru> =
            object : TypeLayout<CAnonymousIfrIfru> {
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (IfreqBuffer.typeLayout()).alignBytes, (PrimitiveArrayLayouts.shortArray(2)).alignBytes, (PrimitiveLayouts.I16).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.I32).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (PrimitiveArrayLayouts.intArray(2)).alignBytes, (PrimitiveLayouts.U32).alignBytes, (PrimitiveLayouts.U8).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (IfreqBuffer.typeLayout()).sizeBytes, (PrimitiveArrayLayouts.shortArray(2)).sizeBytes, (PrimitiveLayouts.I16).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.I32).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (PrimitiveArrayLayouts.intArray(2)).sizeBytes, (PrimitiveLayouts.U32).sizeBytes, (PrimitiveLayouts.U8).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (IfreqBuffer.typeLayout()).readNative(addr), (PrimitiveArrayLayouts.shortArray(2)).readNative(addr), (PrimitiveLayouts.I16).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.I32).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (PrimitiveArrayLayouts.intArray(2)).readNative(addr), (PrimitiveLayouts.U32).readNative(addr), (PrimitiveLayouts.U8).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBuffer?.let { (IfreqBuffer.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (PrimitiveArrayLayouts.shortArray(2)).writeNative(addr, it) }
                    value.ifruIndex?.let { (PrimitiveLayouts.I16).writeNative(addr, it) }
                    value.ifruJid?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMetric?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruPhys?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruMedia?.let { (PrimitiveLayouts.I32).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifruCap?.let { (PrimitiveArrayLayouts.intArray(2)).writeNative(addr, it) }
                    value.ifruFib?.let { (PrimitiveLayouts.U32).writeNative(addr, it) }
                    value.ifruVlanPcp?.let { (PrimitiveLayouts.U8).writeNative(addr, it) }
                }
            }
    }
}

public open class Ifreq(
    /**
     * if name, e.g. "en0"
     */
    public var ifrName: UByteArray,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName, ifrIfru)

    override fun toString(): String = "Ifreq(ifrName=$ifrName, ifrIfru=$ifrIfru)"

    public companion object
}

public open class IfreqBuffer internal constructor(
    public var length: SizeT,
    bufferCtorArg: MutPtr,
) {
    public var buffer: MutPtr = bufferCtorArg
        internal set

    public open fun clone(): IfreqBuffer = IfreqBuffer(length, buffer)

    override fun toString(): String = "IfreqBuffer(length=$length, buffer=$buffer)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfreqBuffer> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfreqBuffer",
                    fields =
                        listOf(
                            FieldSpec("length", 8L, 8L),
                            FieldSpec("buffer", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfreqBuffer(
                        (PrimitiveLayouts.U64).readNative(addr),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U64).writeNative(addr, value.length)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + 8L, value.buffer)
                },
            )

        public fun typeLayout(): StructTypeLayout<IfreqBuffer> = TYPE_LAYOUT

        public operator fun invoke(
            length: SizeT,
            buffer: MutPtr,
        ): IfreqBuffer =
            IfreqBuffer(
                length = length,
                bufferCtorArg = buffer,
            )
    }
}
