package io.github.kotlinmania.libc.unix.bsd.apple.b32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong

public val NET_RT_MAXID: CInt = 10.toCInt()

public val TIOCTIMESTAMP: CUlong = 0x40087459u.toCUlong()

public val TIOCDCDTIMESTAMP: CUlong = 0x40087458u.toCUlong()

public val BIOCSETF: CUlong = 0x80084267u.toCUlong()

public val BIOCSRTIMEOUT: CUlong = 0x8008426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4008426eu.toCUlong()

public val BIOCSETFNR: CUlong = 0x8008427eu.toCUlong()
