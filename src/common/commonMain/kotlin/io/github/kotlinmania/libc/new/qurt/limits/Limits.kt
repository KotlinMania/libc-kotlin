// port-lint: source new/qurt/limits.rs
package io.github.kotlinmania.libc.new.qurt.limits

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CShort
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUshort
import io.github.kotlinmania.libc.new.qurt.CSchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCChar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCSchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCShort
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUshort

// Header: `limits.h`

// Character properties
public val CHAR_BIT: CUint = 8u.toCUint()

public val CHAR_MAX: CChar = 255.toCChar()

// unsigned char on Hexagon
public val CHAR_MIN: CChar = 0.toCChar()

public val SCHAR_MAX: CSchar = 127.toCSchar()

public val SCHAR_MIN: CSchar = -128.toCSchar()

public val UCHAR_MAX: CUchar = 255u.toCUchar()

// Integer properties
public val INT_MAX: CInt = 2147483647.toCInt()

public val INT_MIN: CInt = (-2147483647.toCInt() - 1.toCInt())

public val UINT_MAX: CUint = 4294967295u.toCUint()

public val LONG_MAX: CLong = 2147483647.toCLong()

public val LONG_MIN: CLong = (-2147483647.toCLong() - 1.toCLong())

public val ULONG_MAX: CUlong = 4294967295u.toCUlong()

public val SHRT_MAX: CShort = 32767.toCShort()

public val SHRT_MIN: CShort = (-32768.toCShort())

public val USHRT_MAX: CUshort = 65535u.toCUshort()

// POSIX Limits
public val ARG_MAX: CInt = 4096.toCInt()

public val CHILD_MAX: CInt = 25.toCInt()

public val LINK_MAX: CInt = 8.toCInt()

public val MAX_CANON: CInt = 255.toCInt()

public val MAX_INPUT: CInt = 255.toCInt()

public val NAME_MAX: CInt = 255.toCInt()

public val OPEN_MAX: CInt = 20.toCInt()

public val PATH_MAX: CInt = 260.toCInt()

public val PIPE_BUF: CInt = 512.toCInt()

public val STREAM_MAX: CInt = 20.toCInt()

public val TZNAME_MAX: CInt = 50.toCInt()

// Additional limits
public val IOV_MAX: CInt = 16.toCInt()
