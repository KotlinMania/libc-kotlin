@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection.cinterop.libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection.cinterop.libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection.cinterop.libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp
import io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun pthreadIntrospectionHookInstall(hook: CFnPtr): CFnPtr =
    CFnPtr.fromRawAddress(libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionHookInstall(hook.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun pthreadIntrospectionSetspecificNp(thread: PthreadT, key: PthreadKeyT, value: ConstPtr): CInt =
    libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionSetspecificNp(thread.toULong(), key.toULong(), value.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun pthreadIntrospectionGetspecificNp(thread: PthreadT, key: PthreadKeyT): MutPtr =
    MutPtr(libcNewAppleLibpthreadPthreadIntrospectionPthreadIntrospectionGetspecificNp(thread.toULong(), key.toULong())?.toLong() ?: 0L)
