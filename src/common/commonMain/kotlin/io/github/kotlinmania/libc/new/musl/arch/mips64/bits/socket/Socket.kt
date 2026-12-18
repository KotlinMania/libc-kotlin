// port-lint: source new/musl/arch/mips64/bits/socket.rs
package io.github.kotlinmania.libc.new.musl.arch.mips64.bits.socket

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

public val SOCK_STREAM: CInt = 2.toCInt()

public val SOCK_DGRAM: CInt = 1.toCInt()
