@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.common.linuxlike.pthread

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.common.linuxlike.pthread.cinterop.libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetaffinityNp
import io.github.kotlinmania.libc.new.common.linuxlike.pthread.cinterop.libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetattrNp
import io.github.kotlinmania.libc.new.common.linuxlike.pthread.cinterop.libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetnameNp
import io.github.kotlinmania.libc.new.common.linuxlike.pthread.cinterop.libcNewCommonLinuxlikePthreadLinuxMainExternPthreadSetaffinityNp
import io.github.kotlinmania.libc.new.common.linuxlike.pthread.cinterop.libcNewCommonLinuxlikePthreadLinuxMainExternPthreadSetnameNp
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externPthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt =
    libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetaffinityNp(thread, cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt =
    libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetattrNp(native, attr.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt =
    libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetnameNp(thread, name.rawAddress.toCPointer<ByteVar>(), len)

internal fun externPthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt =
    libcNewCommonLinuxlikePthreadLinuxMainExternPthreadSetaffinityNp(thread, cpusetsize, cpuset.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt =
    libcNewCommonLinuxlikePthreadLinuxMainExternPthreadSetnameNp(thread, name.rawAddress.toCPointer<ByteVar>())
