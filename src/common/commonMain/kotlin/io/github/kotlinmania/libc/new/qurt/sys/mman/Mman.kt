// port-lint: source new/qurt/sys/mman.rs
package io.github.kotlinmania.libc.new.qurt.sys.mman

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.OffT
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `sys / mman.h`
//
// Memory mapping functions and constants from Hexagon toolchain.

// Memory protection constants
public val PROT_NONE: CInt = 0x00.toCInt()

public val PROT_READ: CInt = 0x01.toCInt()

public val PROT_WRITE: CInt = 0x02.toCInt()

public val PROT_EXEC: CInt = 0x04.toCInt()

// Memory mapping constants
public val MAP_SHARED: CInt = 0x0001.toCInt()

public val MAP_PRIVATE: CInt = 0x0002.toCInt()

public val MAP_FIXED: CInt = 0x0010.toCInt()

public val MAP_ANON: CInt = 0x1000.toCInt()

public val MAP_ANONYMOUS: CInt = MAP_ANON

public val MAP_FILE: CInt = 0x0000.toCInt()

public val MAP_RENAME: CInt = 0x0020.toCInt()

public val MAP_NORESERVE: CInt = 0x0040.toCInt()

public val MAP_INHERIT: CInt = 0x0080.toCInt()

public val MAP_HASSEMAPHORE: CInt = 0x0200.toCInt()

public val MAP_TRYFIXED: CInt = 0x0400.toCInt()

public val MAP_WIRED: CInt = 0x0800.toCInt()

public val MAP_FAILED: MutPtr = MutPtr((0.inv()).toLong())

// Memory sync constants
public val MS_ASYNC: CInt = 0x01.toCInt()

public val MS_INVALIDATE: CInt = 0x02.toCInt()

public val MS_SYNC: CInt = 0x04.toCInt()

// Memory lock constants
public val MCL_CURRENT: CInt = 0x01.toCInt()

public val MCL_FUTURE: CInt = 0x02.toCInt()

public expect fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr

public expect fun munmap(addr: MutPtr, len: SizeT): CInt

public expect fun mprotect(addr: MutPtr, len: SizeT, prot: CInt): CInt

public expect fun mlock(addr: ConstPtr, len: SizeT): CInt

public expect fun munlock(addr: ConstPtr, len: SizeT): CInt

public expect fun mlockall(flags: CInt): CInt

public expect fun munlockall(): CInt

public expect fun msync(addr: MutPtr, len: SizeT, flags: CInt): CInt
