@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.spawn

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.spawn.cinterop.libcNewAppleLibpthreadPthreadSpawnPosixSpawnattrGetQosClassNp
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.spawn.cinterop.libcNewAppleLibpthreadPthreadSpawnPosixSpawnattrSetQosClassNp
import io.github.kotlinmania.libc.new.apple.libpthread.sys.qos.QosClassT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer

public actual fun posixSpawnattrSetQosClassNp(attr: MutPtr, qosClass: QosClassT): CInt =
    libcNewAppleLibpthreadPthreadSpawnPosixSpawnattrSetQosClassNp(attr.rawAddress.toCPointer<ByteVar>(), qosClass.value).toCInt()

public actual fun posixSpawnattrGetQosClassNp(attr: ConstPtr, qosClass: MutPtr): CInt =
    libcNewAppleLibpthreadPthreadSpawnPosixSpawnattrGetQosClassNp(attr.rawAddress.toCPointer<ByteVar>(), qosClass.rawAddress.toCPointer<ByteVar>()).toCInt()
