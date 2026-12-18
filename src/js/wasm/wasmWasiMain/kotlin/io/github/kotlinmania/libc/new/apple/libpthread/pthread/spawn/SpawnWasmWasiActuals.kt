@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.spawn

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.sys.qos.QosClassT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadSpawnPosixSpawnattrSetQosClassNp")
private external fun wasiLibcNewAppleLibpthreadPthreadSpawnPosixSpawnattrSetQosClassNp(p0: Int, p1: Int): Int

public actual fun posixSpawnattrSetQosClassNp(attr: MutPtr, qosClass: QosClassT): CInt =
    wasiLibcNewAppleLibpthreadPthreadSpawnPosixSpawnattrSetQosClassNp(attr.rawAddress.toInt(), qosClass.value.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadSpawnPosixSpawnattrGetQosClassNp")
private external fun wasiLibcNewAppleLibpthreadPthreadSpawnPosixSpawnattrGetQosClassNp(p0: Int, p1: Int): Int

public actual fun posixSpawnattrGetQosClassNp(attr: ConstPtr, qosClass: MutPtr): CInt =
    wasiLibcNewAppleLibpthreadPthreadSpawnPosixSpawnattrGetQosClassNp(attr.rawAddress.toInt(), qosClass.rawAddress.toInt()).toCInt()
