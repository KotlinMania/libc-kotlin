// port-lint: source new/openbsd/sys/ipc.rs
package io.github.kotlinmania.libc.new.openbsd.sys.ipc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.new.qurt.GidT
import io.github.kotlinmania.libc.new.qurt.ModeT
import io.github.kotlinmania.libc.new.qurt.UidT
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.KeyT
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout

// Header: `sys / ipc.h`
//
// <https://github.com/openbsd/src/blob/master/sys/sys/ipc.h>

public open class IpcPerm(
    public var cuid: UidT,
    public var cgid: GidT,
    public var uid: UidT,
    public var gid: GidT,
    public var mode: ModeT,
    public var seq: CUshort,
    public var key: KeyT,
) {
    public open fun clone(): IpcPerm = IpcPerm(cuid, cgid, uid, gid, mode, seq, key)

    override fun toString(): String = "IpcPerm(cuid=$cuid, cgid=$cgid, uid=$uid, gid=$gid, mode=$mode, seq=$seq, key=$key)"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IpcPerm> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IpcPerm",
                    fields =
                        listOf(
                            FieldSpec("cuid", 4L, 4L),
                            FieldSpec("cgid", 4L, 4L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                            FieldSpec("mode", 4L, 4L),
                            FieldSpec("seq", 2L, 2L),
                            FieldSpec("key", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IpcPerm(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 20L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.cuid)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cgid)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.gid)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.mode)
                    (PrimitiveLayouts.U16).writeNative(addr + 20L, value.seq)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.key)
                },
            )

        public fun typeLayout(): StructTypeLayout<IpcPerm> = TYPE_LAYOUT
    }
}
