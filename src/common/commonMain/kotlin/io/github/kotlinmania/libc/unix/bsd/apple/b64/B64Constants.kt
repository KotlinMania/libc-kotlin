package io.github.kotlinmania.libc.unix.bsd.apple.b64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong

public val NET_RT_MAXID: CInt = 11.toCInt()

public val TIOCTIMESTAMP: CUlong = 0x40107459u.toCUlong()

public val TIOCDCDTIMESTAMP: CUlong = 0x40107458u.toCUlong()

public val BIOCSETF: CUlong = 0x80104267u.toCUlong()

public val BIOCSRTIMEOUT: CUlong = 0x8010426du.toCUlong()

public val BIOCGRTIMEOUT: CUlong = 0x4010426eu.toCUlong()

public val BIOCSETFNR: CUlong = 0x8010427eu.toCUlong()
