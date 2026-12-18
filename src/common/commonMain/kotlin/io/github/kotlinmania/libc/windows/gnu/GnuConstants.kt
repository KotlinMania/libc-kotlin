package io.github.kotlinmania.libc.windows.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

// stdio file descriptor numbers
public val STDIN_FILENO: CInt = 0.toCInt()

public val STDOUT_FILENO: CInt = 1.toCInt()

public val STDERR_FILENO: CInt = 2.toCInt()
