// port-lint: source new/qurt/fcntl.rs
package io.github.kotlinmania.libc.new.qurt.fcntl

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.new.qurt.ModeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr

// Header: `fcntl.h`

// File access modes
public val O_RDONLY: CInt = 0x0000.toCInt()

public val O_WRONLY: CInt = 0x0001.toCInt()

public val O_RDWR: CInt = 0x0002.toCInt()

public val O_ACCMODE: CInt = 0x0003.toCInt()

// File creation flags
public val O_CREAT: CInt = 0x0040.toCInt()

public val O_EXCL: CInt = 0x0080.toCInt()

public val O_NOCTTY: CInt = 0x0100.toCInt()

public val O_TRUNC: CInt = 0x0200.toCInt()

// File status flags
public val O_APPEND: CInt = 0x0400.toCInt()

public val O_NONBLOCK: CInt = 0x0800.toCInt()

public val O_SYNC: CInt = 0x1000.toCInt()

public val O_FSYNC: CInt = O_SYNC

public val O_DSYNC: CInt = 0x1000.toCInt()

public val O_DIRECTORY: CInt = 0x10000.toCInt()

public val O_NOFOLLOW: CInt = 0x20000.toCInt()

public val O_CLOEXEC: CInt = 0x80000.toCInt()

// fcntl() commands
public val F_DUPFD: CInt = 0.toCInt()

public val F_GETFD: CInt = 1.toCInt()

public val F_SETFD: CInt = 2.toCInt()

public val F_GETFL: CInt = 3.toCInt()

public val F_SETFL: CInt = 4.toCInt()

public val F_GETLK: CInt = 5.toCInt()

public val F_SETLK: CInt = 6.toCInt()

public val F_SETLKW: CInt = 7.toCInt()

public val F_DUPFD_CLOEXEC: CInt = 1030.toCInt()

// File descriptor flags
public val FD_CLOEXEC: CInt = 1.toCInt()

// Lock types for fcntl()
public val F_RDLCK: CInt = 0.toCInt()

public val F_WRLCK: CInt = 1.toCInt()

public val F_UNLCK: CInt = 2.toCInt()

// Functions
public expect fun open(pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt

public expect fun creat(pathname: ConstPtr, mode: ModeT): CInt

public expect fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt
