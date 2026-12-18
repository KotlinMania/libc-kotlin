package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.aarch64.CpuSimpleLockNvT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

public typealias BlksizeT = Int

public typealias EventfdT = ULong

public typealias FsblkcntT = ULong

public typealias FsfilcntT = ULong

public typealias IdtypeT = CInt

public typealias PthreadSpinT = CpuSimpleLockNvT

public typealias ShmattT = CUint

public typealias CpusetT = Cpuset

// elf.h
public typealias Elf32Addr = UInt

public typealias Elf32Half = UShort

public typealias Elf32Lword = ULong

public typealias Elf32Off = UInt

public typealias Elf32Sword = Int

public typealias Elf32Word = UInt

public typealias Elf64Addr = ULong

public typealias Elf64Half = UShort

public typealias Elf64Lword = ULong

public typealias Elf64Off = ULong

public typealias Elf64Sword = Int

public typealias Elf64Sxword = Long

public typealias Elf64Word = UInt

public typealias Elf64Xword = ULong

public typealias IconvT = MutPtr

public sealed class FaeAction {
    public data object FaeOpen : FaeAction()
    public data object FaeDup2 : FaeAction()
    public data object FaeClose : FaeAction()

    private fun kmDiscriminant(): Int =
        when (this) {
            FaeOpen -> 0
            FaeDup2 -> 1
            FaeClose -> 2
        }

    public fun toByte(): Byte = kmDiscriminant().toByte()

    public fun toUByte(): UByte = kmDiscriminant().toUByte()

    public fun toShort(): Short = kmDiscriminant().toShort()

    public fun toUShort(): UShort = kmDiscriminant().toUShort()

    public fun toInt(): Int = kmDiscriminant()

    public fun toUInt(): UInt = kmDiscriminant().toUInt()

    public fun toLong(): Long = kmDiscriminant().toLong()

    public fun toULong(): ULong = kmDiscriminant().toULong()

    public fun toIsize(): Isize = kmDiscriminant().toIsize()

    public fun toUsize(): Usize = kmDiscriminant().toUsize()

    final override fun toString(): String =
        when (this) {
            FaeOpen -> "FAE_OPEN"
            FaeDup2 -> "FAE_DUP2"
            FaeClose -> "FAE_CLOSE"
        }
}

public open class Cpuset(
    public val handle: Long = -1L,
) {
    public val ptr: Long get() = handle
}

public typealias ElfAddr = Elf64Addr

public typealias ElfHalf = Elf64Half

public typealias ElfPhdr = Elf64Phdr
