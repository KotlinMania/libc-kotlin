// port-lint: source new/common/linux_like/pthread.rs
package io.github.kotlinmania.libc.new.common.linuxlike.pthread

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun pthreadGetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: MutPtr): CInt = externPthreadGetaffinityNp(thread, cpusetsize, cpuset)

public fun pthreadGetattrNp(native: PthreadT, attr: MutPtr): CInt = externPthreadGetattrNp(native, attr)

public fun pthreadGetnameNp(thread: PthreadT, name: MutPtr, len: SizeT): CInt = externPthreadGetnameNp(thread, name, len)

public fun pthreadSetaffinityNp(thread: PthreadT, cpusetsize: SizeT, cpuset: ConstPtr): CInt = externPthreadSetaffinityNp(thread, cpusetsize, cpuset)

public fun pthreadSetnameNp(thread: PthreadT, name: ConstPtr): CInt = externPthreadSetnameNp(thread, name)
