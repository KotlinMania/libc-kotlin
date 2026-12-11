// port-lint: source new/common/linux_like/pthread.rs
package io.github.kotlinmania.libc.new.common.linuxlike.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.android.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt = externPthreadGetattrNp(native, attr)

public fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt = externPthreadSetnameNp(thread, name)
