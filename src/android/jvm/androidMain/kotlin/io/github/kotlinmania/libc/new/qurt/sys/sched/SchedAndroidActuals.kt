@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.sys.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

private object NewQurtSysSchedJniBridge {
    init {
        System.loadLibrary("libc_jni")
    }

    @JvmStatic
    external fun libcNewQurtSysSchedSchedYield(): Int

    @JvmStatic
    external fun libcNewQurtSysSchedSchedGetPriorityMax(policy: Int): Int

    @JvmStatic
    external fun libcNewQurtSysSchedSchedGetPriorityMin(policy: Int): Int
}

public actual fun schedYield(): CInt =
    NewQurtSysSchedJniBridge.libcNewQurtSysSchedSchedYield().toCInt()

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    NewQurtSysSchedJniBridge.libcNewQurtSysSchedSchedGetPriorityMax(policy.toInt()).toCInt()

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    NewQurtSysSchedJniBridge.libcNewQurtSysSchedSchedGetPriorityMin(policy.toInt()).toCInt()
