@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.sys.stat

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.sys.stat.cinterop.libcNewQurtSysStatFstat
import io.github.kotlinmania.libc.new.qurt.sys.stat.cinterop.libcNewQurtSysStatStat
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun stat(pathname: ConstPtr, statbuf: MutPtr): CInt =
    libcNewQurtSysStatStat(pathname.rawAddress.toCPointer<ByteVar>(), statbuf.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fstat(fd: CInt, statbuf: MutPtr): CInt =
    libcNewQurtSysStatFstat(fd.toInt(), statbuf.rawAddress.toCPointer<ByteVar>()).toCInt()
