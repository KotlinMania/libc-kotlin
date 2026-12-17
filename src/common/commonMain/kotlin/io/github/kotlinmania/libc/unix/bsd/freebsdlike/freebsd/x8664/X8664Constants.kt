package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd.x8664

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.toUsize

public val BIOCSRTIMEOUT: CUlong = 0x8010426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4010426eu.toCUlong()

public val MAP_32BIT: CInt = 0x00080000.toCInt()

public val MINSIGSTKSZ: SizeT = 2048u.toUsize()

// 512 * 4
public val MC_HASSEGS: UInt = 0x1u

public val MC_HASBASES: UInt = 0x2u

public val MC_HASFPXSTATE: UInt = 0x4u

public val MC_FPFMT_NODEV: CLong = 0x10000.toCLong()

public val MC_FPFMT_XMM: CLong = 0x10002.toCLong()

public val MC_FPOWNED_NONE: CLong = 0x20000.toCLong()

public val MC_FPOWNED_FPU: CLong = 0x20001.toCLong()

public val MC_FPOWNED_PCB: CLong = 0x20002.toCLong()

public val KINFO_FILE_SIZE: CInt = 1392.toCInt()

public val TIOCTIMESTAMP: CUlong = 0x40107459u.toCUlong()

public val ALIGNBYTES: Usize = sizeOf<CLong>(typeLayoutT = PrimitiveLayouts.C_LONG) - 1u
