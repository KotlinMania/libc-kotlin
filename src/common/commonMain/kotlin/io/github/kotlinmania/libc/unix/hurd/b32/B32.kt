// port-lint: source unix/hurd/b32.rs
package io.github.kotlinmania.libc.unix.hurd.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public typealias Int64T = CLonglong

public typealias Uint64T = CUlonglong

public typealias IntFast16T = CInt

public typealias IntFast32T = CInt

public typealias IntFast64T = CLonglong

public typealias UintFast16T = CUint

public typealias UintFast32T = CUint

public typealias UintFast64T = CUlonglong

public typealias QuadT = CLonglong

public typealias UQuadT = CUlonglong

public typealias IntmaxT = CLonglong

public typealias UintmaxT = CUlonglong

public typealias SquadType = Int64T

public typealias UquadType = Uint64T

public typealias SwordType = CInt

public typealias UwordType = CUint

public typealias Slong32Type = CLong

public typealias Ulong32Type = CUlong

public typealias S64Type = Int64T

public typealias U64Type = Uint64T

public typealias IpcPidT = CUshort

public typealias Elf32Half = UShort

public typealias Elf32Word = UInt

public typealias Elf32Off = UInt

public typealias Elf32Addr = UInt

public typealias Elf32Section = UShort

public typealias ElfAddr = Elf32Addr

public typealias ElfHalf = Elf32Half

public typealias ElfEhdr = Elf32Ehdr

public typealias ElfPhdr = Elf32Phdr

public typealias ElfShdr = Elf32Shdr

public typealias ElfSym = Elf32Sym

public open class Elf32Ehdr(
    public var eIdent: MutableList<CUchar>,
    public var eType: Elf32Half,
    public var eMachine: Elf32Half,
    public var eVersion: Elf32Word,
    public var eEntry: Elf32Addr,
    public var ePhoff: Elf32Off,
    public var eShoff: Elf32Off,
    public var eFlags: Elf32Word,
    public var eEhsize: Elf32Half,
    public var ePhentsize: Elf32Half,
    public var ePhnum: Elf32Half,
    public var eShentsize: Elf32Half,
    public var eShnum: Elf32Half,
    public var eShstrndx: Elf32Half,
) {
    public open fun clone(): Elf32Ehdr = Elf32Ehdr(eIdent.toMutableList(), eType, eMachine, eVersion, eEntry, ePhoff, eShoff, eFlags, eEhsize, ePhentsize, ePhnum, eShentsize, eShnum, eShstrndx)

    override fun toString(): String = "Elf32_Ehdr { e_ident: $eIdent, e_type: $eType, e_machine: $eMachine, e_version: $eVersion, e_entry: $eEntry, e_phoff: $ePhoff, e_shoff: $eShoff, e_flags: $eFlags, e_ehsize: $eEhsize, e_phentsize: $ePhentsize, e_phnum: $ePhnum, e_shentsize: $eShentsize, e_shnum: $eShnum, e_shstrndx: $eShstrndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Ehdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Ehdr",
                    fields =
                        listOf(
                            FieldSpec("eIdent", 16L, 1L),
                            FieldSpec("eType", 2L, 2L),
                            FieldSpec("eMachine", 2L, 2L),
                            FieldSpec("eVersion", 4L, 4L),
                            FieldSpec("eEntry", 4L, 4L),
                            FieldSpec("ePhoff", 4L, 4L),
                            FieldSpec("eShoff", 4L, 4L),
                            FieldSpec("eFlags", 4L, 4L),
                            FieldSpec("eEhsize", 2L, 2L),
                            FieldSpec("ePhentsize", 2L, 2L),
                            FieldSpec("ePhnum", 2L, 2L),
                            FieldSpec("eShentsize", 2L, 2L),
                            FieldSpec("eShnum", 2L, 2L),
                            FieldSpec("eShstrndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Ehdr(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U16).readNative(addr + 40L),
                        (PrimitiveLayouts.U16).readNative(addr + 42L),
                        (PrimitiveLayouts.U16).readNative(addr + 44L),
                        (PrimitiveLayouts.U16).readNative(addr + 46L),
                        (PrimitiveLayouts.U16).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 50L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).writeNative(addr, value.eIdent)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.eType)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.eMachine)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.eVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.eEntry)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.ePhoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.eShoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.eFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 40L, value.eEhsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 42L, value.ePhentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 44L, value.ePhnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 46L, value.eShentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 48L, value.eShnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 50L, value.eShstrndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Ehdr> = TYPE_LAYOUT
    }
}

public open class Elf32Shdr(
    public var shName: Elf32Word,
    public var shType: Elf32Word,
    public var shFlags: Elf32Word,
    public var shAddr: Elf32Addr,
    public var shOffset: Elf32Off,
    public var shSize: Elf32Word,
    public var shLink: Elf32Word,
    public var shInfo: Elf32Word,
    public var shAddralign: Elf32Word,
    public var shEntsize: Elf32Word,
) {
    public open fun clone(): Elf32Shdr = Elf32Shdr(shName, shType, shFlags, shAddr, shOffset, shSize, shLink, shInfo, shAddralign, shEntsize)

    override fun toString(): String = "Elf32_Shdr { sh_name: $shName, sh_type: $shType, sh_flags: $shFlags, sh_addr: $shAddr, sh_offset: $shOffset, sh_size: $shSize, sh_link: $shLink, sh_info: $shInfo, sh_addralign: $shAddralign, sh_entsize: $shEntsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Shdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Shdr",
                    fields =
                        listOf(
                            FieldSpec("shName", 4L, 4L),
                            FieldSpec("shType", 4L, 4L),
                            FieldSpec("shFlags", 4L, 4L),
                            FieldSpec("shAddr", 4L, 4L),
                            FieldSpec("shOffset", 4L, 4L),
                            FieldSpec("shSize", 4L, 4L),
                            FieldSpec("shLink", 4L, 4L),
                            FieldSpec("shInfo", 4L, 4L),
                            FieldSpec("shAddralign", 4L, 4L),
                            FieldSpec("shEntsize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Shdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.shName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.shType)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.shFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.shAddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.shOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.shSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.shLink)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.shInfo)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.shAddralign)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.shEntsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Shdr> = TYPE_LAYOUT
    }
}

public open class Elf32Sym(
    public var stName: Elf32Word,
    public var stValue: Elf32Addr,
    public var stSize: Elf32Word,
    public var stInfo: CUchar,
    public var stOther: CUchar,
    public var stShndx: Elf32Section,
) {
    public open fun clone(): Elf32Sym = Elf32Sym(stName, stValue, stSize, stInfo, stOther, stShndx)

    override fun toString(): String = "Elf32_Sym { st_name: $stName, st_value: $stValue, st_size: $stSize, st_info: $stInfo, st_other: $stOther, st_shndx: $stShndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Sym> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Sym",
                    fields =
                        listOf(
                            FieldSpec("stName", 4L, 4L),
                            FieldSpec("stValue", 4L, 4L),
                            FieldSpec("stSize", 4L, 4L),
                            FieldSpec("stInfo", 1L, 1L),
                            FieldSpec("stOther", 1L, 1L),
                            FieldSpec("stShndx", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Sym(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 12L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 13L),
                        (PrimitiveLayouts.U16).readNative(addr + 14L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.stValue)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.stSize)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 12L, value.stInfo)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 13L, value.stOther)
                    (PrimitiveLayouts.U16).writeNative(addr + 14L, value.stShndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Sym> = TYPE_LAYOUT
    }
}

public open class Elf32Phdr(
    public var pType: Elf32Word,
    public var pOffset: Elf32Off,
    public var pVaddr: Elf32Addr,
    public var pPaddr: Elf32Addr,
    public var pFilesz: Elf32Word,
    public var pMemsz: Elf32Word,
    public var pFlags: Elf32Word,
    public var pAlign: Elf32Word,
) {
    public open fun clone(): Elf32Phdr = Elf32Phdr(pType, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pFlags, pAlign)

    override fun toString(): String = "Elf32_Phdr { p_type: $pType, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_flags: $pFlags, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf32Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf32Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pOffset", 4L, 4L),
                            FieldSpec("pVaddr", 4L, 4L),
                            FieldSpec("pPaddr", 4L, 4L),
                            FieldSpec("pFilesz", 4L, 4L),
                            FieldSpec("pMemsz", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pAlign", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf32Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pOffset)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.pVaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.pPaddr)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.pFilesz)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.pMemsz)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.pFlags)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf32Phdr> = TYPE_LAYOUT
    }
}
