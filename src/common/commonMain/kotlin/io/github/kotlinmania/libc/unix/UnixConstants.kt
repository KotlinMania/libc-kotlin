@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.toUsize

public val INT_MIN: CInt = -2147483648L.toCInt()

public val INT_MAX: CInt = 2147483647.toCInt()

public val SIG_DFL: SighandlerT = 0.toUsize()

public val SIG_IGN: SighandlerT = 1.toUsize()

public val SIG_ERR: SighandlerT = (0.inv()).toUsize()

public val DT_UNKNOWN: UByte = 0u.toUByte()

public val DT_FIFO: UByte = 1u.toUByte()

public val DT_CHR: UByte = 2u.toUByte()

public val DT_DIR: UByte = 4u.toUByte()

public val DT_BLK: UByte = 6u.toUByte()

public val DT_REG: UByte = 8u.toUByte()

public val DT_LNK: UByte = 10u.toUByte()

public val DT_SOCK: UByte = 12u.toUByte()

public val FD_CLOEXEC: CInt = 0x1.toCInt()

public val USRQUOTA: CInt = 0.toCInt()

public val GRPQUOTA: CInt = 1.toCInt()

public val SIGIOT: CInt = 6.toCInt()

public val S_ISUID: ModeT = 2048u

public val S_ISGID: ModeT = 1024u

public val S_ISVTX: ModeT = 512u

public val IF_NAMESIZE: SizeT = 16u.toUsize()

public val IFNAMSIZ: SizeT = IF_NAMESIZE

public val LOG_EMERG: CInt = 0.toCInt()

public val LOG_ALERT: CInt = 1.toCInt()

public val LOG_CRIT: CInt = 2.toCInt()

public val LOG_ERR: CInt = 3.toCInt()

public val LOG_WARNING: CInt = 4.toCInt()

public val LOG_NOTICE: CInt = 5.toCInt()

public val LOG_INFO: CInt = 6.toCInt()

public val LOG_DEBUG: CInt = 7.toCInt()

public val LOG_KERN: CInt = 0.toCInt()

public val LOG_USER: CInt = 1.toCInt() shl 3

public val LOG_MAIL: CInt = 2.toCInt() shl 3

public val LOG_DAEMON: CInt = 3.toCInt() shl 3

public val LOG_AUTH: CInt = 4.toCInt() shl 3

public val LOG_SYSLOG: CInt = 5.toCInt() shl 3

public val LOG_LPR: CInt = 6.toCInt() shl 3

public val LOG_NEWS: CInt = 7.toCInt() shl 3

public val LOG_UUCP: CInt = 8.toCInt() shl 3

public val LOG_LOCAL0: CInt = 16.toCInt() shl 3

public val LOG_LOCAL1: CInt = 17.toCInt() shl 3

public val LOG_LOCAL2: CInt = 18.toCInt() shl 3

public val LOG_LOCAL3: CInt = 19.toCInt() shl 3

public val LOG_LOCAL4: CInt = 20.toCInt() shl 3

public val LOG_LOCAL5: CInt = 21.toCInt() shl 3

public val LOG_LOCAL6: CInt = 22.toCInt() shl 3

public val LOG_LOCAL7: CInt = 23.toCInt() shl 3

public val LOG_PID: CInt = 0x01.toCInt()

public val LOG_CONS: CInt = 0x02.toCInt()

public val LOG_ODELAY: CInt = 0x04.toCInt()

public val LOG_NDELAY: CInt = 0x08.toCInt()

public val LOG_NOWAIT: CInt = 0x10.toCInt()

public val LOG_PRIMASK: CInt = 7.toCInt()

public val LOG_FACMASK: CInt = 0x3f8.toCInt()

public val PRIO_MIN: CInt = -20.toCInt()

public val PRIO_MAX: CInt = 20.toCInt()

public val IPPROTO_ICMP: CInt = 1.toCInt()

public val IPPROTO_ICMPV6: CInt = 58.toCInt()

public val IPPROTO_TCP: CInt = 6.toCInt()

public val IPPROTO_UDP: CInt = 17.toCInt()

public val IPPROTO_IP: CInt = 0.toCInt()

public val IPPROTO_IPV6: CInt = 41.toCInt()

public val INADDR_LOOPBACK: InAddrT = 2130706433u

public val INADDR_ANY: InAddrT = 0u

public val INADDR_BROADCAST: InAddrT = 4294967295u

public val INADDR_NONE: InAddrT = 4294967295u

public val IN6ADDR_LOOPBACK_INIT: In6Addr
    get() = In6Addr(s6Addr = ubyteArrayOf(0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 1u.toUByte()), fieldLayout = PrimitiveArrayLayouts.uByteArray(16))

public val IN6ADDR_ANY_INIT: In6Addr
    get() = In6Addr(s6Addr = ubyteArrayOf(0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte(), 0u.toUByte()), fieldLayout = PrimitiveArrayLayouts.uByteArray(16))

public val ARPOP_REQUEST: UShort = 1u.toUShort()

public val ARPOP_REPLY: UShort = 2u.toUShort()

public val ATF_COM: CInt = 0x02.toCInt()

public val ATF_PERM: CInt = 0x04.toCInt()

public val ATF_PUBL: CInt = 0x08.toCInt()

public val ATF_USETRAILERS: CInt = 0x10.toCInt()

public val FNM_PERIOD: CInt = 1.toCInt() shl 2

public val FNM_NOMATCH: CInt = 1.toCInt()

public val FNM_CASEFOLD: CInt = 1.toCInt() shl 4

public val FNM_PATHNAME: CInt = 1.toCInt() shl 1

public val FNM_NOESCAPE: CInt = 1.toCInt() shl 0
