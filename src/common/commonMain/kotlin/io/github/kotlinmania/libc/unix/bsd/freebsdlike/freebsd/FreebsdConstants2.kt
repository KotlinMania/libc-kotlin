package io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUchar
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.bsd.O_NONBLOCK
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.CLOCK_MONOTONIC_FAST
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.CLOCK_REALTIME_FAST
import io.github.kotlinmania.libc.unix.bsd.freebsdlike.CLOCK_UPTIME
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint

public val SIGLIBRT: CInt = 33.toCInt()

// netinet/sctp.h
public val SCTP_FUTURE_ASSOC: CInt = 0.toCInt()

public val SCTP_CURRENT_ASSOC: CInt = 1.toCInt()

public val SCTP_ALL_ASSOC: CInt = 2.toCInt()

public val SCTP_NO_NEXT_MSG: CInt = 0x0000.toCInt()

public val SCTP_NEXT_MSG_AVAIL: CInt = 0x0001.toCInt()

public val SCTP_NEXT_MSG_ISCOMPLETE: CInt = 0x0002.toCInt()

public val SCTP_NEXT_MSG_IS_UNORDERED: CInt = 0x0004.toCInt()

public val SCTP_NEXT_MSG_IS_NOTIFICATION: CInt = 0x0008.toCInt()

public val SCTP_RECVV_NOINFO: CInt = 0.toCInt()

public val SCTP_RECVV_RCVINFO: CInt = 1.toCInt()

public val SCTP_RECVV_NXTINFO: CInt = 2.toCInt()

public val SCTP_RECVV_RN: CInt = 3.toCInt()

public val SCTP_SENDV_NOINFO: CInt = 0.toCInt()

public val SCTP_SENDV_SNDINFO: CInt = 1.toCInt()

public val SCTP_SENDV_PRINFO: CInt = 2.toCInt()

public val SCTP_SENDV_AUTHINFO: CInt = 3.toCInt()

public val SCTP_SENDV_SPA: CInt = 4.toCInt()

public val SCTP_SEND_SNDINFO_VALID: CInt = 0x00000001.toCInt()

public val SCTP_SEND_PRINFO_VALID: CInt = 0x00000002.toCInt()

public val SCTP_SEND_AUTHINFO_VALID: CInt = 0x00000004.toCInt()

public val SCTP_NOTIFICATION: CInt = 0x0010.toCInt()

public val SCTP_COMPLETE: CInt = 0x0020.toCInt()

public val SCTP_EOF: CInt = 0x0100.toCInt()

public val SCTP_ABORT: CInt = 0x0200.toCInt()

public val SCTP_UNORDERED: CInt = 0x0400.toCInt()

public val SCTP_ADDR_OVER: CInt = 0x0800.toCInt()

public val SCTP_SENDALL: CInt = 0x1000.toCInt()

public val SCTP_EOR: CInt = 0x2000.toCInt()

public val SCTP_SACK_IMMEDIATELY: CInt = 0x4000.toCInt()

public val SCTP_PR_SCTP_NONE: CInt = 0x0000.toCInt()

public val SCTP_PR_SCTP_TTL: CInt = 0x0001.toCInt()

public val SCTP_PR_SCTP_PRIO: CInt = 0x0002.toCInt()

public val SCTP_PR_SCTP_BUF: CInt = SCTP_PR_SCTP_PRIO

public val SCTP_PR_SCTP_RTX: CInt = 0x0003.toCInt()

public val SCTP_PR_SCTP_MAX: CInt = SCTP_PR_SCTP_RTX

public val SCTP_PR_SCTP_ALL: CInt = 0x000f.toCInt()

public val SCTP_INIT: CInt = 0x0001.toCInt()

public val SCTP_SNDRCV: CInt = 0x0002.toCInt()

public val SCTP_EXTRCV: CInt = 0x0003.toCInt()

public val SCTP_SNDINFO: CInt = 0x0004.toCInt()

public val SCTP_RCVINFO: CInt = 0x0005.toCInt()

public val SCTP_NXTINFO: CInt = 0x0006.toCInt()

public val SCTP_PRINFO: CInt = 0x0007.toCInt()

public val SCTP_AUTHINFO: CInt = 0x0008.toCInt()

public val SCTP_DSTADDRV4: CInt = 0x0009.toCInt()

public val SCTP_DSTADDRV6: CInt = 0x000a.toCInt()

public val SCTP_RTOINFO: CInt = 0x00000001.toCInt()

public val SCTP_ASSOCINFO: CInt = 0x00000002.toCInt()

public val SCTP_INITMSG: CInt = 0x00000003.toCInt()

public val SCTP_NODELAY: CInt = 0x00000004.toCInt()

public val SCTP_AUTOCLOSE: CInt = 0x00000005.toCInt()

public val SCTP_SET_PEER_PRIMARY_ADDR: CInt = 0x00000006.toCInt()

public val SCTP_PRIMARY_ADDR: CInt = 0x00000007.toCInt()

public val SCTP_ADAPTATION_LAYER: CInt = 0x00000008.toCInt()

public val SCTP_ADAPTION_LAYER: CInt = 0x00000008.toCInt()

public val SCTP_DISABLE_FRAGMENTS: CInt = 0x00000009.toCInt()

public val SCTP_PEER_ADDR_PARAMS: CInt = 0x0000000a.toCInt()

public val SCTP_DEFAULT_SEND_PARAM: CInt = 0x0000000b.toCInt()

public val SCTP_EVENTS: CInt = 0x0000000c.toCInt()

public val SCTP_I_WANT_MAPPED_V4_ADDR: CInt = 0x0000000d.toCInt()

public val SCTP_MAXSEG: CInt = 0x0000000e.toCInt()

public val SCTP_DELAYED_SACK: CInt = 0x0000000f.toCInt()

public val SCTP_FRAGMENT_INTERLEAVE: CInt = 0x00000010.toCInt()

public val SCTP_PARTIAL_DELIVERY_POINT: CInt = 0x00000011.toCInt()

public val SCTP_AUTH_CHUNK: CInt = 0x00000012.toCInt()

public val SCTP_AUTH_KEY: CInt = 0x00000013.toCInt()

public val SCTP_HMAC_IDENT: CInt = 0x00000014.toCInt()

public val SCTP_AUTH_ACTIVE_KEY: CInt = 0x00000015.toCInt()

public val SCTP_AUTH_DELETE_KEY: CInt = 0x00000016.toCInt()

public val SCTP_USE_EXT_RCVINFO: CInt = 0x00000017.toCInt()

public val SCTP_AUTO_ASCONF: CInt = 0x00000018.toCInt()

public val SCTP_MAXBURST: CInt = 0x00000019.toCInt()

public val SCTP_MAX_BURST: CInt = 0x00000019.toCInt()

public val SCTP_CONTEXT: CInt = 0x0000001a.toCInt()

public val SCTP_EXPLICIT_EOR: CInt = 0x00000001b.toCInt()

public val SCTP_REUSE_PORT: CInt = 0x00000001c.toCInt()

public val SCTP_AUTH_DEACTIVATE_KEY: CInt = 0x00000001d.toCInt()

public val SCTP_EVENT: CInt = 0x0000001e.toCInt()

public val SCTP_RECVRCVINFO: CInt = 0x0000001f.toCInt()

public val SCTP_RECVNXTINFO: CInt = 0x00000020.toCInt()

public val SCTP_DEFAULT_SNDINFO: CInt = 0x00000021.toCInt()

public val SCTP_DEFAULT_PRINFO: CInt = 0x00000022.toCInt()

public val SCTP_PEER_ADDR_THLDS: CInt = 0x00000023.toCInt()

public val SCTP_REMOTE_UDP_ENCAPS_PORT: CInt = 0x00000024.toCInt()

public val SCTP_ECN_SUPPORTED: CInt = 0x00000025.toCInt()

public val SCTP_AUTH_SUPPORTED: CInt = 0x00000027.toCInt()

public val SCTP_ASCONF_SUPPORTED: CInt = 0x00000028.toCInt()

public val SCTP_RECONFIG_SUPPORTED: CInt = 0x00000029.toCInt()

public val SCTP_NRSACK_SUPPORTED: CInt = 0x00000030.toCInt()

public val SCTP_PKTDROP_SUPPORTED: CInt = 0x00000031.toCInt()

public val SCTP_MAX_CWND: CInt = 0x00000032.toCInt()

public val SCTP_STATUS: CInt = 0x00000100.toCInt()

public val SCTP_GET_PEER_ADDR_INFO: CInt = 0x00000101.toCInt()

public val SCTP_PEER_AUTH_CHUNKS: CInt = 0x00000102.toCInt()

public val SCTP_LOCAL_AUTH_CHUNKS: CInt = 0x00000103.toCInt()

public val SCTP_GET_ASSOC_NUMBER: CInt = 0x00000104.toCInt()

public val SCTP_GET_ASSOC_ID_LIST: CInt = 0x00000105.toCInt()

public val SCTP_TIMEOUTS: CInt = 0x00000106.toCInt()

public val SCTP_PR_STREAM_STATUS: CInt = 0x00000107.toCInt()

public val SCTP_PR_ASSOC_STATUS: CInt = 0x00000108.toCInt()

public val SCTP_COMM_UP: CInt = 0x0001.toCInt()

public val SCTP_COMM_LOST: CInt = 0x0002.toCInt()

public val SCTP_RESTART: CInt = 0x0003.toCInt()

public val SCTP_SHUTDOWN_COMP: CInt = 0x0004.toCInt()

public val SCTP_CANT_STR_ASSOC: CInt = 0x0005.toCInt()

public val SCTP_ASSOC_SUPPORTS_PR: CInt = 0x01.toCInt()

public val SCTP_ASSOC_SUPPORTS_AUTH: CInt = 0x02.toCInt()

public val SCTP_ASSOC_SUPPORTS_ASCONF: CInt = 0x03.toCInt()

public val SCTP_ASSOC_SUPPORTS_MULTIBUF: CInt = 0x04.toCInt()

public val SCTP_ASSOC_SUPPORTS_RE_CONFIG: CInt = 0x05.toCInt()

public val SCTP_ASSOC_SUPPORTS_INTERLEAVING: CInt = 0x06.toCInt()

public val SCTP_ASSOC_SUPPORTS_MAX: CInt = 0x06.toCInt()

public val SCTP_ADDR_AVAILABLE: CInt = 0x0001.toCInt()

public val SCTP_ADDR_UNREACHABLE: CInt = 0x0002.toCInt()

public val SCTP_ADDR_REMOVED: CInt = 0x0003.toCInt()

public val SCTP_ADDR_ADDED: CInt = 0x0004.toCInt()

public val SCTP_ADDR_MADE_PRIM: CInt = 0x0005.toCInt()

public val SCTP_ADDR_CONFIRMED: CInt = 0x0006.toCInt()

public val SCTP_ACTIVE: CInt = 0x0001.toCInt()

public val SCTP_INACTIVE: CInt = 0x0002.toCInt()

public val SCTP_UNCONFIRMED: CInt = 0x0200.toCInt()

public val SCTP_DATA_UNSENT: CInt = 0x0001.toCInt()

public val SCTP_DATA_SENT: CInt = 0x0002.toCInt()

public val SCTP_PARTIAL_DELIVERY_ABORTED: CInt = 0x0001.toCInt()

public val SCTP_AUTH_NEW_KEY: CInt = 0x0001.toCInt()

public val SCTP_AUTH_NEWKEY: CInt = SCTP_AUTH_NEW_KEY

public val SCTP_AUTH_NO_AUTH: CInt = 0x0002.toCInt()

public val SCTP_AUTH_FREE_KEY: CInt = 0x0003.toCInt()

public val SCTP_STREAM_RESET_INCOMING_SSN: CInt = 0x0001.toCInt()

public val SCTP_STREAM_RESET_OUTGOING_SSN: CInt = 0x0002.toCInt()

public val SCTP_STREAM_RESET_DENIED: CInt = 0x0004.toCInt()

public val SCTP_STREAM_RESET_FAILED: CInt = 0x0008.toCInt()

public val SCTP_ASSOC_RESET_DENIED: CInt = 0x0004.toCInt()

public val SCTP_ASSOC_RESET_FAILED: CInt = 0x0008.toCInt()

public val SCTP_STREAM_CHANGE_DENIED: CInt = 0x0004.toCInt()

public val SCTP_STREAM_CHANGE_FAILED: CInt = 0x0008.toCInt()

public val KENV_DUMP_LOADER: CInt = 4.toCInt()

public val KENV_DUMP_STATIC: CInt = 5.toCInt()

public val RB_PAUSE: CInt = 0x100000.toCInt()

public val RB_REROOT: CInt = 0x200000.toCInt()

public val RB_POWERCYCLE: CInt = 0x400000.toCInt()

public val RB_PROBE: CInt = 0x10000000.toCInt()

public val RB_MULTIPLE: CInt = 0x20000000.toCInt()

// netinet/inPcb.h
public val INC_ISIPV6: CUchar = 0x01u.toCUchar()

public val INC_IPV6MINMTU: CUchar = 0x02u.toCUchar()

// sys/time.h
public val CLOCK_BOOTTIME: ClockidT = CLOCK_UPTIME.toCInt()

public val CLOCK_REALTIME_COARSE: ClockidT = CLOCK_REALTIME_FAST.toCInt()

public val CLOCK_MONOTONIC_COARSE: ClockidT = CLOCK_MONOTONIC_FAST.toCInt()

// sys/timerfd.h
public val TFD_NONBLOCK: CInt = O_NONBLOCK

public val TFD_CLOEXEC: CInt = O_CLOEXEC

public val TFD_TIMER_ABSTIME: CInt = 0x01.toCInt()

public val TFD_TIMER_CANCEL_ON_SET: CInt = 0x02.toCInt()

// sys/unistd.h
public val CLOSE_RANGE_CLOEXEC: CUint = 1u.toCUint() shl 2

public val KCMP_FILE: CInt = 100.toCInt()

public val KCMP_FILEOBJ: CInt = 101.toCInt()

public val KCMP_FILES: CInt = 102.toCInt()

public val KCMP_SIGHAND: CInt = 103.toCInt()

public val KCMP_VM: CInt = 104.toCInt()
