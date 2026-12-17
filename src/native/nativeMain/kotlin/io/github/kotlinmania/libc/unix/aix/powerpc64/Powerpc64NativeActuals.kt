@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.aix.powerpc64

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.unix.aix.powerpc64.cinterop.libcUnixAixPowerpc64Getsystemcfg
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import kotlinx.cinterop.ExperimentalForeignApi

public actual fun getsystemcfg(label: CInt): CUlong =
    libcUnixAixPowerpc64Getsystemcfg(label.toInt()).toCUlong()
