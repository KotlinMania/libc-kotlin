package io.github.kotlinmania.libc.windows.msvc

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

// POSIX Supplement (from errno.h)
// This particular error code is only currently available in msvc toolchain
public val EOTHER: CInt = 131.toCInt()
