package io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun sysctl(name: MutPtr, namelen: CInt, oldp: MutPtr, oldlenp: MutPtr, newp: MutPtr, newlen: SizeT): CInt = externSysctl(name, namelen, oldp, oldlenp, newp, newlen)

public fun getcontext(ucp: MutPtr): CInt = externGetcontext(ucp)

public fun setcontext(ucp: ConstPtr): CInt = externSetcontext(ucp)

public fun makecontext(ucp: MutPtr, func: SigactionSaRestorerCallback, argc: CInt, vararg variadicArgs: Long) = externMakecontext(ucp, func, argc, *variadicArgs)

public fun swapcontext(uocp: MutPtr, ucp: ConstPtr): CInt = externSwapcontext(uocp, ucp)
