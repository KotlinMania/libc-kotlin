// port-lint: source unix/bsd/netbsdlike/netbsd/sparc64.rs
package io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd.sparc64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.toUsize

public typealias CpuSimpleLockNvT = CUchar

// should be pub(crate), but that requires Rust 1.18.0
public val ALIGNBYTES: Usize = 0xfu.toUsize()
