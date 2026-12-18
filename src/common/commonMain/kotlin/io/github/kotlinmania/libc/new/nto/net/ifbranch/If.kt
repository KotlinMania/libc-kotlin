// port-lint: source new/nto/net/if_.rs
package io.github.kotlinmania.libc.new.nto.net.ifbranch

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.unix.nto.Sockaddr
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public class CAnonymousIfrIfru internal constructor(
    public var ifruAddr: Sockaddr?,
    public var ifruDstaddr: Sockaddr?,
    public var ifruBroadaddr: Sockaddr?,
    public var ifruBuffer: IfreqBuffer?,
    public var ifruFlags: MutableList<CShort>?,
    public var ifruIndex: CShort?,
    public var ifruJid: CInt?,
    public var ifruMetric: CInt?,
    public var ifruMtu: CInt?,
    public var ifruPhys: CInt?,
    public var ifruMedia: CInt?,
    ifruDataCtorArg: MutPtr?,
    public var ifruCap: MutableList<CInt>?,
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
            ifruFlags: MutableList<CShort>? = null,
            ifruIndex: CShort? = null,
            ifruJid: CInt? = null,
            ifruMetric: CInt? = null,
            ifruMtu: CInt? = null,
            ifruPhys: CInt? = null,
            ifruMedia: CInt? = null,
            ifruData: MutPtr? = null,
            ifruCap: MutableList<CInt>? = null,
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
                override val alignBytes: Long = listOf((Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (Sockaddr.typeLayout()).alignBytes, (IfreqBuffer.typeLayout()).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).alignBytes, (PrimitiveLayouts.C_SHORT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.C_INT).alignBytes, (PrimitiveLayouts.mutPtrLayout(64)).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).alignBytes, (PrimitiveLayouts.C_UINT).alignBytes, (PrimitiveLayouts.C_UCHAR).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (Sockaddr.typeLayout()).sizeBytes, (IfreqBuffer.typeLayout()).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).sizeBytes, (PrimitiveLayouts.C_SHORT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.C_INT).sizeBytes, (PrimitiveLayouts.mutPtrLayout(64)).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).sizeBytes, (PrimitiveLayouts.C_UINT).sizeBytes, (PrimitiveLayouts.C_UCHAR).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousIfrIfru =
                    CAnonymousIfrIfru((Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (Sockaddr.typeLayout()).readNative(addr), (IfreqBuffer.typeLayout()).readNative(addr), (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).readNative(addr).toMutableList(), (PrimitiveLayouts.C_SHORT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.C_INT).readNative(addr), (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr), (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).readNative(addr).toMutableList(), (PrimitiveLayouts.C_UINT).readNative(addr), (PrimitiveLayouts.C_UCHAR).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousIfrIfru) {
                    value.ifruAddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruDstaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBroadaddr?.let { (Sockaddr.typeLayout()).writeNative(addr, it) }
                    value.ifruBuffer?.let { (IfreqBuffer.typeLayout()).writeNative(addr, it) }
                    value.ifruFlags?.let { (fixedListTypeLayout(PrimitiveLayouts.C_SHORT, 2)).writeNative(addr, it) }
                    value.ifruIndex?.let { (PrimitiveLayouts.C_SHORT).writeNative(addr, it) }
                    value.ifruJid?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMetric?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMtu?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruPhys?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruMedia?.let { (PrimitiveLayouts.C_INT).writeNative(addr, it) }
                    value.ifruData?.let { (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr, it) }
                    value.ifruCap?.let { (fixedListTypeLayout(PrimitiveLayouts.C_INT, 2)).writeNative(addr, it) }
                    value.ifruFib?.let { (PrimitiveLayouts.C_UINT).writeNative(addr, it) }
                    value.ifruVlanPcp?.let { (PrimitiveLayouts.C_UCHAR).writeNative(addr, it) }
                }
            }
    }
}

public open class Ifreq(
    /**
     * if name, e.g. "en0"
     */
    public var ifrName: MutableList<CChar>,
    public var ifrIfru: CAnonymousIfrIfru,
) {
    public open fun clone(): Ifreq = Ifreq(ifrName.toMutableList(), ifrIfru)

    override fun toString(): String = "ifreq { ifr_name: $ifrName, ifr_ifru: $ifrIfru }"

    public companion object
}

public open class IfreqBuffer internal constructor(
    public var length: SizeT,
    bufferCtorArg: MutPtr,
) {
    public var buffer: MutPtr = bufferCtorArg
        internal set

    public open fun clone(): IfreqBuffer = IfreqBuffer(length, buffer)

    override fun toString(): String = "ifreq_buffer { length: $length, buffer: $buffer }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IfreqBuffer> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IfreqBuffer",
                    fields =
                        listOf(
                            FieldSpec("length", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("buffer", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IfreqBuffer(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("length")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("buffer")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("length"), value.length)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("buffer"), value.buffer)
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
