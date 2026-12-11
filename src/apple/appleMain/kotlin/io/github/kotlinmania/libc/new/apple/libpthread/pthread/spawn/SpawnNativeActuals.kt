@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.spawn

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.spawn.cinterop.libcNewAppleLibpthreadPthreadSpawnAppleMainExternPosixSpawnattrGetQosClassNp
import io.github.kotlinmania.libc.new.apple.libpthread.sys.qos.QosClassT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

internal fun externPosixSpawnattrSetQosClassNp(attr: MutPtr, qosClass: QosClassT): CInt =
    throw UnsupportedOperationException("Unsupported C ABI bridge for externPosixSpawnattrSetQosClassNp")

internal fun externPosixSpawnattrGetQosClassNp(attr: ConstPtr, qosClass: MutPtr): CInt =
    libcNewAppleLibpthreadPthreadSpawnAppleMainExternPosixSpawnattrGetQosClassNp(attr.rawAddress.toCPointer<ByteVar>(), qosClass.rawAddress.toCPointer<ByteVar>())
