// port-lint: source new/qurt/sys/stat.rs
package io.github.kotlinmania.libc.new.qurt.sys.stat

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ModeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

// Header: `sys / stat.h`

// File type constants for stat.stMode
public val S_IFMT: ModeT = 61440u.toCUint()

public val S_IFSOCK: ModeT = 49152u.toCUint()

public val S_IFLNK: ModeT = 40960u.toCUint()

public val S_IFREG: ModeT = 32768u.toCUint()

public val S_IFBLK: ModeT = 24576u.toCUint()

public val S_IFDIR: ModeT = 16384u.toCUint()

public val S_IFCHR: ModeT = 8192u.toCUint()

public val S_IFIFO: ModeT = 4096u.toCUint()

// File permission constants
public val S_ISUID: ModeT = 2048u.toCUint()

public val S_ISGID: ModeT = 1024u.toCUint()

public val S_ISVTX: ModeT = 512u.toCUint()

public val S_IRWXU: ModeT = 448u.toCUint()

public val S_IRUSR: ModeT = 256u.toCUint()

public val S_IWUSR: ModeT = 128u.toCUint()

public val S_IXUSR: ModeT = 64u.toCUint()

public val S_IRWXG: ModeT = 56u.toCUint()

public val S_IRGRP: ModeT = 32u.toCUint()

public val S_IWGRP: ModeT = 16u.toCUint()

public val S_IXGRP: ModeT = 8u.toCUint()

public val S_IRWXO: ModeT = 7u.toCUint()

public val S_IROTH: ModeT = 4u.toCUint()

public val S_IWOTH: ModeT = 2u.toCUint()

public val S_IXOTH: ModeT = 1u.toCUint()

public expect fun stat(pathname: ConstPtr, statbuf: MutPtr): CInt

public expect fun fstat(fd: CInt, statbuf: MutPtr): CInt
