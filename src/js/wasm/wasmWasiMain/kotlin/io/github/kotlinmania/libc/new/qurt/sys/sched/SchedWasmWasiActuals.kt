@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.sys.sched

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtSysSchedSchedYield")
private external fun wasiLibcNewQurtSysSchedSchedYield(): Int

public actual fun schedYield(): CInt =
    wasiLibcNewQurtSysSchedSchedYield()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysSchedSchedGetPriorityMax")
private external fun wasiLibcNewQurtSysSchedSchedGetPriorityMax(p0: Int): Int

public actual fun schedGetPriorityMax(policy: CInt): CInt =
    wasiLibcNewQurtSysSchedSchedGetPriorityMax(policy)

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysSchedSchedGetPriorityMin")
private external fun wasiLibcNewQurtSysSchedSchedGetPriorityMin(p0: Int): Int

public actual fun schedGetPriorityMin(policy: CInt): CInt =
    wasiLibcNewQurtSysSchedSchedGetPriorityMin(policy)
