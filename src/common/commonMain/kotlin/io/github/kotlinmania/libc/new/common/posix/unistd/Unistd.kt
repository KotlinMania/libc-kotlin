// port-lint: source new/common/posix/unistd.rs
package io.github.kotlinmania.libc.new.common.posix.unistd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

// Header: `unistd.h`
//
// <https://pubs.opengroup.org/onlinepubs/007904975/basedefs/unistd.h.html>

public val STDIN_FILENO: CInt = 0.toCInt()

public val STDOUT_FILENO: CInt = 1.toCInt()

public val STDERR_FILENO: CInt = 2.toCInt()
