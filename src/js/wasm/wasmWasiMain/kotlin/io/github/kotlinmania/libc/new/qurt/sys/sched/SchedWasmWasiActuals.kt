@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.sys.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtSysSchedSchedYield")
private external fun wasiLibcNewQurtSysSchedSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcNewQurtSysSchedSchedYield().toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysSchedSchedGetPriorityMax")
private external fun wasiLibcNewQurtSysSchedSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcNewQurtSysSchedSchedGetPriorityMax(policy.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysSchedSchedGetPriorityMin")
private external fun wasiLibcNewQurtSysSchedSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcNewQurtSysSchedSchedGetPriorityMin(policy.toInt()).toCInt()
