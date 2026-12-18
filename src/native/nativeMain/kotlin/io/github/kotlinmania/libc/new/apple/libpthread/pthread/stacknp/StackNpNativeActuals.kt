@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.stacknp

import io.github.kotlinmania.libc.new.apple.libpthread.pthread.stacknp.cinterop.libcNewAppleLibpthreadPthreadStackNpPthreadStackFrameDecodeNp
import io.github.kotlinmania.libc.unix.UintptrT
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun pthreadStackFrameDecodeNp(frameAddr: UintptrT, returnAddr: MutPtr): UintptrT =
    libcNewAppleLibpthreadPthreadStackNpPthreadStackFrameDecodeNp(frameAddr.toULong(), returnAddr.rawAddress.toCPointer<ByteVar>()).toUsize()
