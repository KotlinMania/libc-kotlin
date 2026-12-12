@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.qurt.sys.mman

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMmap")
private external fun wasiLibcNewQurtSysMmanMmap(p0: Int, p1: Long, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr =
    MutPtr(wasiLibcNewQurtSysMmanMmap(addr.rawAddress.toInt(), len.toLong(), prot, flags, fd, offset).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMunmap")
private external fun wasiLibcNewQurtSysMmanMunmap(p0: Int, p1: Long): Int

public actual fun munmap(addr: MutPtr, len: SizeT): CInt =
    wasiLibcNewQurtSysMmanMunmap(addr.rawAddress.toInt(), len.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMprotect")
private external fun wasiLibcNewQurtSysMmanMprotect(p0: Int, p1: Long, p2: Int): Int

public actual fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt =
    wasiLibcNewQurtSysMmanMprotect(addr.rawAddress.toInt(), len.toLong(), prot)

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMlock")
private external fun wasiLibcNewQurtSysMmanMlock(p0: Int, p1: Long): Int

public actual fun mlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcNewQurtSysMmanMlock(addr.rawAddress.toInt(), len.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMunlock")
private external fun wasiLibcNewQurtSysMmanMunlock(p0: Int, p1: Long): Int

public actual fun munlock(addr: ConstPtr, len: SizeT): CInt =
    wasiLibcNewQurtSysMmanMunlock(addr.rawAddress.toInt(), len.toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMlockall")
private external fun wasiLibcNewQurtSysMmanMlockall(p0: Int): Int

public actual fun mlockall(flags: CInt): CInt =
    wasiLibcNewQurtSysMmanMlockall(flags)

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMunlockall")
private external fun wasiLibcNewQurtSysMmanMunlockall(): Int

public actual fun munlockall(): CInt =
    wasiLibcNewQurtSysMmanMunlockall()

@kotlin.wasm.WasmImport("libc", "libcNewQurtSysMmanMsync")
private external fun wasiLibcNewQurtSysMmanMsync(p0: Int, p1: Long, p2: Int): Int

public actual fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt =
    wasiLibcNewQurtSysMmanMsync(addr.rawAddress.toInt(), len.toLong(), flags)
