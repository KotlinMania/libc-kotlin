@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.sys.sched

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.sys.sched.cinterop.libcNewQurtSysSchedSchedGetPriorityMax
import io.github.kotlinmania.libc.new.qurt.sys.sched.cinterop.libcNewQurtSysSchedSchedGetPriorityMin
import io.github.kotlinmania.libc.new.qurt.sys.sched.cinterop.libcNewQurtSysSchedSchedYield
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import kotlinx.cinterop.ExperimentalForeignApi

public actual fun schedYield(): CInt =
    libcNewQurtSysSchedSchedYield().toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    libcNewQurtSysSchedSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    libcNewQurtSysSchedSchedGetPriorityMin(policy.toInt()).toCInt()
