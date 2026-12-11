@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection.cinterop.libcNewAppleLibpthreadPthreadIntrospectionAppleMainExternPthreadIntrospectionGetspecificNp
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection.cinterop.libcNewAppleLibpthreadPthreadIntrospectionAppleMainExternPthreadIntrospectionHookInstall
import io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection.cinterop.libcNewAppleLibpthreadPthreadIntrospectionAppleMainExternPthreadIntrospectionSetspecificNp
import io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externPthreadIntrospectionHookInstall(hook: PthreadIntrospectionHookT): PthreadIntrospectionHookT =
    run {
        libcNewAppleLibpthreadPthreadIntrospectionAppleMainExternPthreadIntrospectionHookInstall(0L.toCPointer<ByteVar>())
        PthreadIntrospectionHookT { _, _, _, _ -> }
    }

internal fun externPthreadIntrospectionSetspecificNp(thread: PthreadT, key: PthreadKeyT, value: ConstPtr): CInt =
    libcNewAppleLibpthreadPthreadIntrospectionAppleMainExternPthreadIntrospectionSetspecificNp(thread.toLong().toCPointer<ByteVar>(), key, value.rawAddress.toCPointer<ByteVar>())

internal fun externPthreadIntrospectionGetspecificNp(thread: PthreadT, key: PthreadKeyT): MutPtr =
    MutPtr(libcNewAppleLibpthreadPthreadIntrospectionAppleMainExternPthreadIntrospectionGetspecificNp(thread.toLong().toCPointer<ByteVar>(), key)?.toLong() ?: 0L)
