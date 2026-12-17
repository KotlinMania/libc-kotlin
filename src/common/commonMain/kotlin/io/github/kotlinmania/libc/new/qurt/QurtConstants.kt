package io.github.kotlinmania.libc.new.qurt

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

// Additional pthread constants
public val PTHREAD_NAME_LEN: CInt = 16.toCInt()

public val PTHREAD_MAX_THREADS: CUint = 512u.toCUint()

public val PTHREAD_MIN_STACKSIZE: CInt = 512.toCInt()

public val PTHREAD_MAX_STACKSIZE: CInt = 1048576.toCInt()

public val PTHREAD_DEFAULT_STACKSIZE: CInt = 16384.toCInt()

public val PTHREAD_DEFAULT_PRIORITY: CInt = 1.toCInt()

public val PTHREAD_SPINLOCK_UNLOCKED: CInt = 0.toCInt()

public val PTHREAD_SPINLOCK_LOCKED: CInt = 1.toCInt()

// Additional time constants
public val TIME_CONV_SCLK_FREQ: CInt = 19200000.toCInt()

public val CLOCK_MONOTONIC_RAW: ClockidT = 4.toCInt()

public val CLOCK_REALTIME_COARSE: ClockidT = 5.toCInt()

public val CLOCK_MONOTONIC_COARSE: ClockidT = 6.toCInt()

public val CLOCK_BOOTTIME: ClockidT = 7.toCInt()

// Stdio constants
public val L_TMPNAM: CUint = 260u.toCUint()

public val TMP_MAX: CUint = 25u.toCUint()

public val FOPEN_MAX: CUint = 20u.toCUint()

// Error constants
public val EOK: CInt = 0.toCInt()

// Semaphore constants
public val SEM_FAILED: MutPtr = MutPtr(0L)

// Page size constants (hexagon-specific)
public val PAGESIZE: SizeT = 4096u.toUsize()

public val PAGE_SIZE: SizeT = 4096u.toUsize()

// Directory entry types (hexagon-specific)
public val DT_UNKNOWN: CUchar = 0u.toCUchar()

public val DT_FIFO: CUchar = 1u.toCUchar()

public val DT_CHR: CUchar = 2u.toCUchar()

public val DT_DIR: CUchar = 4u.toCUchar()

public val DT_BLK: CUchar = 6u.toCUchar()

public val DT_REG: CUchar = 8u.toCUchar()

public val DT_LNK: CUchar = 10u.toCUchar()

public val DT_SOCK: CUchar = 12u.toCUchar()
