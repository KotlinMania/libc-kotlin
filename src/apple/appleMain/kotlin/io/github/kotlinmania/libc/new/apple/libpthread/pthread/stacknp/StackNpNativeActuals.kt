@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.stacknp

import io.github.kotlinmania.libc.new.apple.libpthread.pthread.stacknp.cinterop.libcNewAppleLibpthreadPthreadStackNpAppleMainExternPthreadStackFrameDecodeNp
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externPthreadStackFrameDecodeNp(frameAddr: UintptrT, returnAddr: MutPtr): UintptrT =
    libcNewAppleLibpthreadPthreadStackNpAppleMainExternPthreadStackFrameDecodeNp(frameAddr, returnAddr.rawAddress.toCPointer<ByteVar>())
