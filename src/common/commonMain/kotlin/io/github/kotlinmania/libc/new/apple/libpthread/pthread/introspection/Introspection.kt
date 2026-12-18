// port-lint: source new/apple/libpthread/pthread_/introspection.rs
package io.github.kotlinmania.libc.new.apple.libpthread.pthread.introspection

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.new.apple.libpthread.sys.pthread.pthreadtypes.PthreadKeyT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `pthread / introspection.h`
//
// <https://github.com/apple-oss-distributions/libpthread/blob/main/include/pthread/introspection.h>

public fun interface FnCallback {
    public operator fun invoke(event: CUint, thread: PthreadT, addr: MutPtr, size: SizeT)
}

public val PTHREAD_INTROSPECTION_THREAD_CREATE: CUint =
    run {
        val r1 = 1u
        r1.toCUint()
    }

public val PTHREAD_INTROSPECTION_THREAD_START: CUint =
    run {
        val r = PTHREAD_INTROSPECTION_THREAD_CREATE + 1u.toCUint()
        r.toCUint()
    }

public val PTHREAD_INTROSPECTION_THREAD_TERMINATE: CUint =
    run {
        val r = PTHREAD_INTROSPECTION_THREAD_START + 1u.toCUint()
        r.toCUint()
    }

public val PTHREAD_INTROSPECTION_THREAD_DESTROY: CUint =
    run {
        val r = PTHREAD_INTROSPECTION_THREAD_TERMINATE + 1u.toCUint()
        r.toCUint()
    }

public fun interface PthreadIntrospectionHookT {
    public operator fun invoke(event: CUint, thread: PthreadT, addr: MutPtr, size: SizeT)
}

// Available from Big Sur
public expect fun pthreadIntrospectionHookInstall(hook: CFnPtr): CFnPtr

public expect fun pthreadIntrospectionSetspecificNp(thread: PthreadT, key: PthreadKeyT, value: ConstPtr): CInt

public expect fun pthreadIntrospectionGetspecificNp(thread: PthreadT, key: PthreadKeyT): MutPtr
