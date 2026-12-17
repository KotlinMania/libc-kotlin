@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.uclibc.mips.mips32

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl(p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Long): Int

public actual fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl(name.rawAddress.toInt(), namelen.toInt(), oldp.rawAddress.toInt(), oldlenp.rawAddress.toInt(), newp.rawAddress.toInt(), newlen.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcMipsMips32Glob64")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32Glob64(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun glob64(pattern: ConstPtr, flags: CInt, errfunc: CFnPtr?, pglob: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32Glob64(pattern.rawAddress.toInt(), flags.toInt(), (errfunc?.rawAddress ?: 0L).toInt(), pglob.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64(p0: Int)

public actual fun globfree64(pglob: MutPtr) {
    wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64(pglob.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadAttrGetaffinityNp(attr: ConstPtr, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp(attr.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp")
private external fun wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp(p0: Int, p1: Long, p2: Int): Int

public actual fun pthreadAttrSetaffinityNp(attr: MutPtr, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    wasiLibcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp(attr.rawAddress.toInt(), cpusetsize.toLong(), cpuset.rawAddress.toInt()).toCInt()
