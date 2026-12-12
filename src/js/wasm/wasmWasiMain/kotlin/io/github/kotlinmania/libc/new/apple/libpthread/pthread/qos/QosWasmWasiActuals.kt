@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.qos

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.sys.qos.QosClassT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The host provides the C wrapper as import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadQosPthreadAttrSetQosClassNp")
private external fun wasiLibcNewAppleLibpthreadPthreadQosPthreadAttrSetQosClassNp(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrSetQosClassNp(attr: MutPtr, cls: QosClassT, priority: CInt): CInt =
    wasiLibcNewAppleLibpthreadPthreadQosPthreadAttrSetQosClassNp(attr.rawAddress.toInt(), cls.value.toInt(), priority)

@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadQosPthreadAttrGetQosClassNp")
private external fun wasiLibcNewAppleLibpthreadPthreadQosPthreadAttrGetQosClassNp(p0: Int, p1: Int, p2: Int): Int

public actual fun pthreadAttrGetQosClassNp(attr: MutPtr, cls: MutPtr, priority: MutPtr): CInt =
    wasiLibcNewAppleLibpthreadPthreadQosPthreadAttrGetQosClassNp(attr.rawAddress.toInt(), cls.rawAddress.toInt(), priority.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadQosPthreadSetQosClassSelfNp")
private external fun wasiLibcNewAppleLibpthreadPthreadQosPthreadSetQosClassSelfNp(p0: Int, p1: Int): Int

public actual fun pthreadSetQosClassSelfNp(cls: QosClassT, priority: CInt): CInt =
    wasiLibcNewAppleLibpthreadPthreadQosPthreadSetQosClassSelfNp(cls.value.toInt(), priority)

@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadQosPthreadGetQosClassNp")
private external fun wasiLibcNewAppleLibpthreadPthreadQosPthreadGetQosClassNp(p0: Long, p1: Int, p2: Int): Int

public actual fun pthreadGetQosClassNp(thread: PthreadT, cls: MutPtr, priority: MutPtr): CInt =
    wasiLibcNewAppleLibpthreadPthreadQosPthreadGetQosClassNp(thread.toLong(), cls.rawAddress.toInt(), priority.rawAddress.toInt())
