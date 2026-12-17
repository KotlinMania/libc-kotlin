// port-lint: source new/linux_uapi/linux/membarrier.rs
package io.github.kotlinmania.libc.new.linuxuapi.linux.membarrier

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.toUsize

// Header: `uapi / linux / membarrier.h`

public typealias MembarrierCmd = CInt

public val MEMBARRIER_CMD_QUERY: MembarrierCmd =
    run {
        val r1 = 0
        r1.toCInt()
    }

public val MEMBARRIER_CMD_GLOBAL: MembarrierCmd =
    run {
        MEMBARRIER_CMD_QUERY + 1.toCInt()
        val r1 = (1u.toUsize() shl 0).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_GLOBAL_EXPEDITED: MembarrierCmd =
    run {
        MEMBARRIER_CMD_GLOBAL + 1.toCInt()
        val r1 = (1u.toUsize() shl 1).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_REGISTER_GLOBAL_EXPEDITED: MembarrierCmd =
    run {
        MEMBARRIER_CMD_GLOBAL_EXPEDITED + 1.toCInt()
        val r1 = (1u.toUsize() shl 2).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_PRIVATE_EXPEDITED: MembarrierCmd =
    run {
        MEMBARRIER_CMD_REGISTER_GLOBAL_EXPEDITED + 1.toCInt()
        val r1 = (1u.toUsize() shl 3).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED: MembarrierCmd =
    run {
        MEMBARRIER_CMD_PRIVATE_EXPEDITED + 1.toCInt()
        val r1 = (1u.toUsize() shl 4).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_PRIVATE_EXPEDITED_SYNC_CORE: MembarrierCmd =
    run {
        MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED + 1.toCInt()
        val r1 = (1u.toUsize() shl 5).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED_SYNC_CORE: MembarrierCmd =
    run {
        MEMBARRIER_CMD_PRIVATE_EXPEDITED_SYNC_CORE + 1.toCInt()
        val r1 = (1u.toUsize() shl 6).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_PRIVATE_EXPEDITED_RSEQ: MembarrierCmd =
    run {
        MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED_SYNC_CORE + 1.toCInt()
        val r1 = (1u.toUsize() shl 7).toIndex()
        r1.toCInt()
    }

public val MEMBARRIER_CMD_REGISTER_PRIVATE_EXPEDITED_RSEQ: MembarrierCmd =
    run {
        MEMBARRIER_CMD_PRIVATE_EXPEDITED_RSEQ + 1.toCInt()
        val r1 = (1u.toUsize() shl 8).toIndex()
        r1.toCInt()
    }
