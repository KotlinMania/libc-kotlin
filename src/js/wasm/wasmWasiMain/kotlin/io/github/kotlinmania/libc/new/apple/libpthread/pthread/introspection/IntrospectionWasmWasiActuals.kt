@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall")
private external fun wasiLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall(p0: Int): Int

public actual fun pthreadIntrospectionHookInstall(hook: CFnPtr): CFnPtr =
    CFnPtr.fromRawAddress(wasiLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall(hook.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp")
private external fun wasiLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp(p0: Long, p1: Long, p2: Int): Int

public actual fun pthreadIntrospectionSetspecificNp(thread: PthreadT, key: PthreadKeyT, value: ConstPtr): CInt =
    wasiLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp(thread.toLong(), key.toLong(), value.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp")
private external fun wasiLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp(p0: Long, p1: Long): Int

public actual fun pthreadIntrospectionGetspecificNp(thread: PthreadT, key: PthreadKeyT): MutPtr =
    MutPtr(wasiLibcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp(thread.toLong(), key.toLong()).toUInt().toLong())
