// port-lint: source unix/hurd/b64.rs
package io.github.kotlinmania.libc.unix.hurd.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout

public typealias Int64T = CLong

public typealias Uint64T = CUlong

public typealias IntFast16T = CLong

public typealias IntFast32T = CLong

public typealias IntFast64T = CLong

public typealias UintFast16T = CUlong

public typealias UintFast32T = CUlong

public typealias UintFast64T = CUlong

public typealias QuadT = CLong

public typealias UQuadT = CUlong

public typealias IntmaxT = CLong

public typealias UintmaxT = CUlong

public typealias SquadType = CLong

public typealias UquadType = CUlong

public typealias SwordType = CLong

public typealias UwordType = CUlong

public typealias Slong32Type = CInt

public typealias Ulong32Type = CUint

public typealias S64Type = CLong

public typealias U64Type = CUlong

public typealias IpcPidT = CInt

public typealias Elf64Half = UShort

public typealias Elf64Word = UInt

public typealias Elf64Off = ULong

public typealias Elf64Addr = ULong

public typealias Elf64Xword = ULong

public typealias Elf64Sxword = Long

public typealias Elf64Section = UShort

public typealias ElfAddr = Elf64Addr

public typealias ElfHalf = Elf64Half

public typealias ElfEhdr = Elf64Ehdr

public typealias ElfPhdr = Elf64Phdr

public typealias ElfShdr = Elf64Shdr

public typealias ElfSym = Elf64Sym

public open class Elf64Ehdr(
    public var eIdent: MutableList<CUchar>,
    public var eType: Elf64Half,
    public var eMachine: Elf64Half,
    public var eVersion: Elf64Word,
    public var eEntry: Elf64Addr,
    public var ePhoff: Elf64Off,
    public var eShoff: Elf64Off,
    public var eFlags: Elf64Word,
    public var eEhsize: Elf64Half,
    public var ePhentsize: Elf64Half,
    public var ePhnum: Elf64Half,
    public var eShentsize: Elf64Half,
    public var eShnum: Elf64Half,
    public var eShstrndx: Elf64Half,
) {
    public open fun clone(): Elf64Ehdr = Elf64Ehdr(eIdent.toMutableList(), eType, eMachine, eVersion, eEntry, ePhoff, eShoff, eFlags, eEhsize, ePhentsize, ePhnum, eShentsize, eShnum, eShstrndx)

    override fun toString(): String = "Elf64_Ehdr { e_ident: $eIdent, e_type: $eType, e_machine: $eMachine, e_version: $eVersion, e_entry: $eEntry, e_phoff: $ePhoff, e_shoff: $eShoff, e_flags: $eFlags, e_ehsize: $eEhsize, e_phentsize: $ePhentsize, e_phnum: $ePhnum, e_shentsize: $eShentsize, e_shnum: $eShnum, e_shstrndx: $eShstrndx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Ehdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Ehdr",
                    fields =
                        listOf(
                            FieldSpec("eIdent", 16L, 1L),
                            FieldSpec("eType", 2L, 2L),
                            FieldSpec("eMachine", 2L, 2L),
                            FieldSpec("eVersion", 4L, 4L),
                            FieldSpec("eEntry", 8L, 8L),
                            FieldSpec("ePhoff", 8L, 8L),
                            FieldSpec("eShoff", 8L, 8L),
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
                    Elf64Ehdr(
                        (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).readNative(addr).toMutableList(),
                        (PrimitiveLayouts.U16).readNative(addr + 16L),
                        (PrimitiveLayouts.U16).readNative(addr + 18L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U16).readNative(addr + 52L),
                        (PrimitiveLayouts.U16).readNative(addr + 54L),
                        (PrimitiveLayouts.U16).readNative(addr + 56L),
                        (PrimitiveLayouts.U16).readNative(addr + 58L),
                        (PrimitiveLayouts.U16).readNative(addr + 60L),
                        (PrimitiveLayouts.U16).readNative(addr + 62L),
                    )
                },
                { addr, value ->
                    (fixedListTypeLayout(PrimitiveLayouts.C_UCHAR, 16)).writeNative(addr, value.eIdent)
                    (PrimitiveLayouts.U16).writeNative(addr + 16L, value.eType)
                    (PrimitiveLayouts.U16).writeNative(addr + 18L, value.eMachine)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.eVersion)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.eEntry)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.ePhoff)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.eShoff)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.eFlags)
                    (PrimitiveLayouts.U16).writeNative(addr + 52L, value.eEhsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 54L, value.ePhentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 56L, value.ePhnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 58L, value.eShentsize)
                    (PrimitiveLayouts.U16).writeNative(addr + 60L, value.eShnum)
                    (PrimitiveLayouts.U16).writeNative(addr + 62L, value.eShstrndx)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Ehdr> = TYPE_LAYOUT
    }
}

public open class Elf64Shdr(
    public var shName: Elf64Word,
    public var shType: Elf64Word,
    public var shFlags: Elf64Xword,
    public var shAddr: Elf64Addr,
    public var shOffset: Elf64Off,
    public var shSize: Elf64Xword,
    public var shLink: Elf64Word,
    public var shInfo: Elf64Word,
    public var shAddralign: Elf64Xword,
    public var shEntsize: Elf64Xword,
) {
    public open fun clone(): Elf64Shdr = Elf64Shdr(shName, shType, shFlags, shAddr, shOffset, shSize, shLink, shInfo, shAddralign, shEntsize)

    override fun toString(): String = "Elf64_Shdr { sh_name: $shName, sh_type: $shType, sh_flags: $shFlags, sh_addr: $shAddr, sh_offset: $shOffset, sh_size: $shSize, sh_link: $shLink, sh_info: $shInfo, sh_addralign: $shAddralign, sh_entsize: $shEntsize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Shdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Shdr",
                    fields =
                        listOf(
                            FieldSpec("shName", 4L, 4L),
                            FieldSpec("shType", 4L, 4L),
                            FieldSpec("shFlags", 8L, 8L),
                            FieldSpec("shAddr", 8L, 8L),
                            FieldSpec("shOffset", 8L, 8L),
                            FieldSpec("shSize", 8L, 8L),
                            FieldSpec("shLink", 4L, 4L),
                            FieldSpec("shInfo", 4L, 4L),
                            FieldSpec("shAddralign", 8L, 8L),
                            FieldSpec("shEntsize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Shdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.shName)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.shType)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.shFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.shAddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.shOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.shSize)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.shLink)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.shInfo)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.shAddralign)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.shEntsize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Shdr> = TYPE_LAYOUT
    }
}

public open class Elf64Sym(
    public var stName: Elf64Word,
    public var stInfo: CUchar,
    public var stOther: CUchar,
    public var stShndx: Elf64Section,
    public var stValue: Elf64Addr,
    public var stSize: Elf64Xword,
) {
    public open fun clone(): Elf64Sym = Elf64Sym(stName, stInfo, stOther, stShndx, stValue, stSize)

    override fun toString(): String = "Elf64_Sym { st_name: $stName, st_info: $stInfo, st_other: $stOther, st_shndx: $stShndx, st_value: $stValue, st_size: $stSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Sym> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Sym",
                    fields =
                        listOf(
                            FieldSpec("stName", 4L, 4L),
                            FieldSpec("stInfo", 1L, 1L),
                            FieldSpec("stOther", 1L, 1L),
                            FieldSpec("stShndx", 2L, 2L),
                            FieldSpec("stValue", 8L, 8L),
                            FieldSpec("stSize", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Sym(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 4L),
                        (PrimitiveLayouts.C_UCHAR).readNative(addr + 5L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stName)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 4L, value.stInfo)
                    (PrimitiveLayouts.C_UCHAR).writeNative(addr + 5L, value.stOther)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.stShndx)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.stValue)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.stSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Sym> = TYPE_LAYOUT
    }
}

public open class Elf64Phdr(
    public var pType: Elf64Word,
    public var pFlags: Elf64Word,
    public var pOffset: Elf64Off,
    public var pVaddr: Elf64Addr,
    public var pPaddr: Elf64Addr,
    public var pFilesz: Elf64Xword,
    public var pMemsz: Elf64Xword,
    public var pAlign: Elf64Xword,
) {
    public open fun clone(): Elf64Phdr = Elf64Phdr(pType, pFlags, pOffset, pVaddr, pPaddr, pFilesz, pMemsz, pAlign)

    override fun toString(): String = "Elf64_Phdr { p_type: $pType, p_flags: $pFlags, p_offset: $pOffset, p_vaddr: $pVaddr, p_paddr: $pPaddr, p_filesz: $pFilesz, p_memsz: $pMemsz, p_align: $pAlign }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<Elf64Phdr> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "Elf64Phdr",
                    fields =
                        listOf(
                            FieldSpec("pType", 4L, 4L),
                            FieldSpec("pFlags", 4L, 4L),
                            FieldSpec("pOffset", 8L, 8L),
                            FieldSpec("pVaddr", 8L, 8L),
                            FieldSpec("pPaddr", 8L, 8L),
                            FieldSpec("pFilesz", 8L, 8L),
                            FieldSpec("pMemsz", 8L, 8L),
                            FieldSpec("pAlign", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    Elf64Phdr(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.pType)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.pFlags)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.pOffset)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.pVaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.pPaddr)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.pFilesz)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.pMemsz)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.pAlign)
                },
            )

        public fun typeLayout(): StructTypeLayout<Elf64Phdr> = TYPE_LAYOUT
    }
}
