package io.github.kotlinmania.libc.windows.gnu

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.windows.SizeT
import io.github.kotlinmania.libc.windows.WcharT
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt = externStrcasecmp(s1, s2)

public fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt = externStrncasecmp(s1, s2, n)

// NOTE: For MSVC target, `wmemchr` is only a inline function in `<wchar.h>`
// header file. We cannot find a way to link to that symbol from Rust.
public fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr = externWmemchr(cx, c, n)
