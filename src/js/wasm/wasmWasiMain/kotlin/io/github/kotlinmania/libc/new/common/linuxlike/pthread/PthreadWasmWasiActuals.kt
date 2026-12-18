@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.common.linuxlike.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewCommonLinuxlikePthreadPthreadGetaffinityNp")
private external fun wasiLibcNewCommonLinuxlikePthreadPthreadGetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcNewCommonLinuxlikePthreadPthreadGetaffinityNp(thread.toLong(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonLinuxlikePthreadPthreadGetattrNp")
private external fun wasiLibcNewCommonLinuxlikePthreadPthreadGetattrNp(p0: Long, p1: Int): Int

public actual fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    wasiLibcNewCommonLinuxlikePthreadPthreadGetattrNp(native.toLong(), attr.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonLinuxlikePthreadPthreadGetnameNp")
private external fun wasiLibcNewCommonLinuxlikePthreadPthreadGetnameNp(p0: Long, p1: Int, p2: Long): Int

public actual fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    wasiLibcNewCommonLinuxlikePthreadPthreadGetnameNp(thread.toLong(), name.rawAddress.toInt(), len.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonLinuxlikePthreadPthreadSetaffinityNp")
private external fun wasiLibcNewCommonLinuxlikePthreadPthreadSetaffinityNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcNewCommonLinuxlikePthreadPthreadSetaffinityNp(thread.toLong(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewCommonLinuxlikePthreadPthreadSetnameNp")
private external fun wasiLibcNewCommonLinuxlikePthreadPthreadSetnameNp(p0: Long, p1: Int): Int

public actual fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    wasiLibcNewCommonLinuxlikePthreadPthreadSetnameNp(thread.toLong(), name.rawAddress.toInt()).toCInt()
