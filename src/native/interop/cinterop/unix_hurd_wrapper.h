#ifndef LIBC_UNIX_HURD_UNIX_HURD_WRAPPER_H
#define LIBC_UNIX_HURD_UNIX_HURD_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_SockaddrAt {
    uint8_t address;
} km_c_SockaddrAt_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrAt_t) == 1, "km_c_SockaddrAt_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrAt_t, address) == 0, "km_c_SockaddrAt_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrAx25 {
    uint8_t address;
} km_c_SockaddrAx25_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrAx25_t) == 1, "km_c_SockaddrAx25_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrAx25_t, address) == 0, "km_c_SockaddrAx25_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrX25 {
    uint8_t address;
} km_c_SockaddrX25_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrX25_t) == 1, "km_c_SockaddrX25_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrX25_t, address) == 0, "km_c_SockaddrX25_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrDl {
    uint8_t address;
} km_c_SockaddrDl_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrDl_t) == 1, "km_c_SockaddrDl_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrDl_t, address) == 0, "km_c_SockaddrDl_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrEon {
    uint8_t address;
} km_c_SockaddrEon_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrEon_t) == 1, "km_c_SockaddrEon_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrEon_t, address) == 0, "km_c_SockaddrEon_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrInarp {
    uint8_t address;
} km_c_SockaddrInarp_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrInarp_t) == 1, "km_c_SockaddrInarp_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrInarp_t, address) == 0, "km_c_SockaddrInarp_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrIpx {
    uint8_t address;
} km_c_SockaddrIpx_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrIpx_t) == 1, "km_c_SockaddrIpx_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrIpx_t, address) == 0, "km_c_SockaddrIpx_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrIso {
    uint8_t address;
} km_c_SockaddrIso_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrIso_t) == 1, "km_c_SockaddrIso_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrIso_t, address) == 0, "km_c_SockaddrIso_t.address offset mismatch");
#endif

typedef struct km_c_SockaddrNs {
    uint8_t address;
} km_c_SockaddrNs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrNs_t) == 1, "km_c_SockaddrNs_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrNs_t, address) == 0, "km_c_SockaddrNs_t.address offset mismatch");
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint32_t aiAddrlen;
    void* aiAddr;
    void* aiCanonname;
    void* aiNext;
} km_c_Addrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Addrinfo_t) == 48, "km_c_Addrinfo_t size mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFlags) == 0, "km_c_Addrinfo_t.aiFlags offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFamily) == 4, "km_c_Addrinfo_t.aiFamily offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiSocktype) == 8, "km_c_Addrinfo_t.aiSocktype offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiProtocol) == 12, "km_c_Addrinfo_t.aiProtocol offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 16, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 24, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 32, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
#endif

typedef struct km_c_Msghdr {
    void* msgName;
    uint32_t msgNamelen;
    void* msgIov;
    int32_t msgIovlen;
    void* msgControl;
    uint32_t msgControllen;
    int32_t msgFlags;
} km_c_Msghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msghdr_t) == 48, "km_c_Msghdr_t size mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgName) == 0, "km_c_Msghdr_t.msgName offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgNamelen) == 8, "km_c_Msghdr_t.msgNamelen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIov) == 16, "km_c_Msghdr_t.msgIov offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIovlen) == 24, "km_c_Msghdr_t.msgIovlen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControl) == 32, "km_c_Msghdr_t.msgControl offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControllen) == 40, "km_c_Msghdr_t.msgControllen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgFlags) == 44, "km_c_Msghdr_t.msgFlags offset mismatch");
#endif

typedef struct km_c_Cmsghdr {
    uint32_t cmsgLen;
    int32_t cmsgLevel;
    int32_t cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 12, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 4, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 8, "km_c_Cmsghdr_t.cmsgType offset mismatch");
#endif

typedef struct km_c_Mallinfo {
    int32_t arena;
    int32_t ordblks;
    int32_t smblks;
    int32_t hblks;
    int32_t hblkhd;
    int32_t usmblks;
    int32_t fsmblks;
    int32_t uordblks;
    int32_t fordblks;
    int32_t keepcost;
} km_c_Mallinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mallinfo_t) == 40, "km_c_Mallinfo_t size mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, arena) == 0, "km_c_Mallinfo_t.arena offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, ordblks) == 4, "km_c_Mallinfo_t.ordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, smblks) == 8, "km_c_Mallinfo_t.smblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblks) == 12, "km_c_Mallinfo_t.hblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblkhd) == 16, "km_c_Mallinfo_t.hblkhd offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, usmblks) == 20, "km_c_Mallinfo_t.usmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fsmblks) == 24, "km_c_Mallinfo_t.fsmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, uordblks) == 28, "km_c_Mallinfo_t.uordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fordblks) == 32, "km_c_Mallinfo_t.fordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, keepcost) == 36, "km_c_Mallinfo_t.keepcost offset mismatch");
#endif

typedef struct km_c_Mallinfo2 {
    uint64_t arena;
    uint64_t ordblks;
    uint64_t smblks;
    uint64_t hblks;
    uint64_t hblkhd;
    uint64_t usmblks;
    uint64_t fsmblks;
    uint64_t uordblks;
    uint64_t fordblks;
    uint64_t keepcost;
} km_c_Mallinfo2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mallinfo2_t) == 80, "km_c_Mallinfo2_t size mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, arena) == 0, "km_c_Mallinfo2_t.arena offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, ordblks) == 8, "km_c_Mallinfo2_t.ordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, smblks) == 16, "km_c_Mallinfo2_t.smblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, hblks) == 24, "km_c_Mallinfo2_t.hblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, hblkhd) == 32, "km_c_Mallinfo2_t.hblkhd offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, usmblks) == 40, "km_c_Mallinfo2_t.usmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, fsmblks) == 48, "km_c_Mallinfo2_t.fsmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, uordblks) == 56, "km_c_Mallinfo2_t.uordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, fordblks) == 64, "km_c_Mallinfo2_t.fordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo2_t, keepcost) == 72, "km_c_Mallinfo2_t.keepcost offset mismatch");
#endif

typedef struct km_c_Sigaction {
    uint64_t saSigaction;
    uint64_t saMask;
    int32_t saFlags;
} km_c_Sigaction_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sigaction_t) == 24, "km_c_Sigaction_t size mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saSigaction) == 0, "km_c_Sigaction_t.saSigaction offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saMask) == 8, "km_c_Sigaction_t.saMask offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saFlags) == 16, "km_c_Sigaction_t.saFlags offset mismatch");
#endif

typedef struct km_c_Timespec {
    int64_t tvSec;
    int64_t tvNsec;
} km_c_Timespec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timespec_t) == 16, "km_c_Timespec_t size mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvSec) == 0, "km_c_Timespec_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvNsec) == 8, "km_c_Timespec_t.tvNsec offset mismatch");
#endif

typedef struct km_c_Timeval {
    int32_t tvSec;
    int32_t tvUsec;
} km_c_Timeval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval_t) == 8, "km_c_Timeval_t size mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvSec) == 0, "km_c_Timeval_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvUsec) == 4, "km_c_Timeval_t.tvUsec offset mismatch");
#endif

typedef struct km_c_LocaleData {
    uint8_t address;
} km_c_LocaleData_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LocaleData_t) == 1, "km_c_LocaleData_t size mismatch");
_Static_assert(offsetof(km_c_LocaleData_t, address) == 0, "km_c_LocaleData_t.address offset mismatch");
#endif

typedef struct km_c_MqAttr {
    int64_t mqFlags;
    int64_t mqMaxmsg;
    int64_t mqMsgsize;
    int64_t mqCurmsgs;
} km_c_MqAttr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MqAttr_t) == 32, "km_c_MqAttr_t size mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqFlags) == 0, "km_c_MqAttr_t.mqFlags offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMaxmsg) == 8, "km_c_MqAttr_t.mqMaxmsg offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMsgsize) == 16, "km_c_MqAttr_t.mqMsgsize offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqCurmsgs) == 24, "km_c_MqAttr_t.mqCurmsgs offset mismatch");
#endif

typedef struct km_c_ExitStatus {
    int16_t eTermination;
    int16_t eExit;
} km_c_ExitStatus_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ExitStatus_t) == 4, "km_c_ExitStatus_t size mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eTermination) == 0, "km_c_ExitStatus_t.eTermination offset mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eExit) == 2, "km_c_ExitStatus_t.eExit offset mismatch");
#endif

typedef struct km_c_Pthread {
    uint8_t address;
} km_c_Pthread_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Pthread_t) == 1, "km_c_Pthread_t size mismatch");
_Static_assert(offsetof(km_c_Pthread_t, address) == 0, "km_c_Pthread_t.address offset mismatch");
#endif

typedef struct km_c_PthreadMutexattr {
    int32_t prioceiling;
    uint32_t protocol;
    uint32_t pshared;
    uint32_t mutexType;
} km_c_PthreadMutexattr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexattr_t) == 16, "km_c_PthreadMutexattr_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattr_t, prioceiling) == 0, "km_c_PthreadMutexattr_t.prioceiling offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattr_t, protocol) == 4, "km_c_PthreadMutexattr_t.protocol offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattr_t, pshared) == 8, "km_c_PthreadMutexattr_t.pshared offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattr_t, mutexType) == 12, "km_c_PthreadMutexattr_t.mutexType offset mismatch");
#endif

typedef struct km_c_PthreadMutex {
    uint32_t lock;
    uint32_t ownerId;
    uint32_t cnt;
    int32_t shpid;
    int32_t type;
    int32_t flags;
    uint32_t reserved1;
    uint32_t reserved2;
} km_c_PthreadMutex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutex_t) == 32, "km_c_PthreadMutex_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, lock) == 0, "km_c_PthreadMutex_t.lock offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, ownerId) == 4, "km_c_PthreadMutex_t.ownerId offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, cnt) == 8, "km_c_PthreadMutex_t.cnt offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, shpid) == 12, "km_c_PthreadMutex_t.shpid offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, type) == 16, "km_c_PthreadMutex_t.type offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, flags) == 20, "km_c_PthreadMutex_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, reserved1) == 24, "km_c_PthreadMutex_t.reserved1 offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutex_t, reserved2) == 28, "km_c_PthreadMutex_t.reserved2 offset mismatch");
#endif

typedef struct km_c_PthreadCondattr {
    uint32_t pshared;
    int32_t clock;
} km_c_PthreadCondattr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondattr_t) == 8, "km_c_PthreadCondattr_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondattr_t, pshared) == 0, "km_c_PthreadCondattr_t.pshared offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondattr_t, clock) == 4, "km_c_PthreadCondattr_t.clock offset mismatch");
#endif

typedef struct km_c_PthreadRwlockattr {
    uint32_t pshared;
} km_c_PthreadRwlockattr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadRwlockattr_t) == 4, "km_c_PthreadRwlockattr_t size mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattr_t, pshared) == 0, "km_c_PthreadRwlockattr_t.pshared offset mismatch");
#endif

typedef struct km_c_PthreadBarrierattr {
    uint32_t pshared;
} km_c_PthreadBarrierattr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadBarrierattr_t) == 4, "km_c_PthreadBarrierattr_t size mismatch");
_Static_assert(offsetof(km_c_PthreadBarrierattr_t, pshared) == 0, "km_c_PthreadBarrierattr_t.pshared offset mismatch");
#endif

typedef struct km_c_PthreadOnce {
    int32_t run;
    int32_t lock;
} km_c_PthreadOnce_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadOnce_t) == 8, "km_c_PthreadOnce_t size mismatch");
_Static_assert(offsetof(km_c_PthreadOnce_t, run) == 0, "km_c_PthreadOnce_t.run offset mismatch");
_Static_assert(offsetof(km_c_PthreadOnce_t, lock) == 4, "km_c_PthreadOnce_t.lock offset mismatch");
#endif

typedef struct km_c_PthreadCond {
    int32_t lock;
    void* queue;
    void* attr;
    uint32_t wrefs;
    void* data;
} km_c_PthreadCond_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCond_t) == 40, "km_c_PthreadCond_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCond_t, lock) == 0, "km_c_PthreadCond_t.lock offset mismatch");
_Static_assert(offsetof(km_c_PthreadCond_t, queue) == 8, "km_c_PthreadCond_t.queue offset mismatch");
_Static_assert(offsetof(km_c_PthreadCond_t, attr) == 16, "km_c_PthreadCond_t.attr offset mismatch");
_Static_assert(offsetof(km_c_PthreadCond_t, wrefs) == 24, "km_c_PthreadCond_t.wrefs offset mismatch");
_Static_assert(offsetof(km_c_PthreadCond_t, data) == 32, "km_c_PthreadCond_t.data offset mismatch");
#endif

typedef struct km_c_PthreadRwlock {
    int32_t held;
    int32_t lock;
    int32_t readers;
    void* readerqueue;
    void* writerqueue;
    void* attr;
    void* data;
} km_c_PthreadRwlock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadRwlock_t) == 48, "km_c_PthreadRwlock_t size mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, held) == 0, "km_c_PthreadRwlock_t.held offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, lock) == 4, "km_c_PthreadRwlock_t.lock offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, readers) == 8, "km_c_PthreadRwlock_t.readers offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, readerqueue) == 16, "km_c_PthreadRwlock_t.readerqueue offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, writerqueue) == 24, "km_c_PthreadRwlock_t.writerqueue offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, attr) == 32, "km_c_PthreadRwlock_t.attr offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlock_t, data) == 40, "km_c_PthreadRwlock_t.data offset mismatch");
#endif

typedef struct km_c_PthreadBarrier {
    int32_t lock;
    void* queue;
    uint32_t pending;
    uint32_t count;
    void* attr;
    void* data;
} km_c_PthreadBarrier_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadBarrier_t) == 40, "km_c_PthreadBarrier_t size mismatch");
_Static_assert(offsetof(km_c_PthreadBarrier_t, lock) == 0, "km_c_PthreadBarrier_t.lock offset mismatch");
_Static_assert(offsetof(km_c_PthreadBarrier_t, queue) == 8, "km_c_PthreadBarrier_t.queue offset mismatch");
_Static_assert(offsetof(km_c_PthreadBarrier_t, pending) == 16, "km_c_PthreadBarrier_t.pending offset mismatch");
_Static_assert(offsetof(km_c_PthreadBarrier_t, count) == 20, "km_c_PthreadBarrier_t.count offset mismatch");
_Static_assert(offsetof(km_c_PthreadBarrier_t, attr) == 24, "km_c_PthreadBarrier_t.attr offset mismatch");
_Static_assert(offsetof(km_c_PthreadBarrier_t, data) == 32, "km_c_PthreadBarrier_t.data offset mismatch");
#endif

typedef struct km_c_Seminfo {
    int32_t semmap;
    int32_t semmni;
    int32_t semmns;
    int32_t semmnu;
    int32_t semmsl;
    int32_t semopm;
    int32_t semume;
    int32_t semusz;
    int32_t semvmx;
    int32_t semaem;
} km_c_Seminfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Seminfo_t) == 40, "km_c_Seminfo_t size mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmap) == 0, "km_c_Seminfo_t.semmap offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmni) == 4, "km_c_Seminfo_t.semmni offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmns) == 8, "km_c_Seminfo_t.semmns offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmnu) == 12, "km_c_Seminfo_t.semmnu offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmsl) == 16, "km_c_Seminfo_t.semmsl offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semopm) == 20, "km_c_Seminfo_t.semopm offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semume) == 24, "km_c_Seminfo_t.semume offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semusz) == 28, "km_c_Seminfo_t.semusz offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semvmx) == 32, "km_c_Seminfo_t.semvmx offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semaem) == 36, "km_c_Seminfo_t.semaem offset mismatch");
#endif

typedef struct km_c_SchedParam {
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 4, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 0, "km_c_SchedParam_t.schedPriority offset mismatch");
#endif

typedef struct km_c_Iovec {
    void* iovBase;
    uint64_t iovLen;
} km_c_Iovec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Iovec_t) == 16, "km_c_Iovec_t size mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovBase) == 0, "km_c_Iovec_t.iovBase offset mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovLen) == 8, "km_c_Iovec_t.iovLen offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    uint32_t pwUid;
    uint32_t pwGid;
    void* pwGecos;
    void* pwDir;
    void* pwShell;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 48, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGecos) == 24, "km_c_Passwd_t.pwGecos offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 32, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 40, "km_c_Passwd_t.pwShell offset mismatch");
#endif

typedef struct km_c_Spwd {
    void* spNamp;
    void* spPwdp;
    int64_t spLstchg;
    int64_t spMin;
    int64_t spMax;
    int64_t spWarn;
    int64_t spInact;
    int64_t spExpire;
    uint64_t spFlag;
} km_c_Spwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Spwd_t) == 72, "km_c_Spwd_t size mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spNamp) == 0, "km_c_Spwd_t.spNamp offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spPwdp) == 8, "km_c_Spwd_t.spPwdp offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spLstchg) == 16, "km_c_Spwd_t.spLstchg offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spMin) == 24, "km_c_Spwd_t.spMin offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spMax) == 32, "km_c_Spwd_t.spMax offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spWarn) == 40, "km_c_Spwd_t.spWarn offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spInact) == 48, "km_c_Spwd_t.spInact offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spExpire) == 56, "km_c_Spwd_t.spExpire offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spFlag) == 64, "km_c_Spwd_t.spFlag offset mismatch");
#endif

typedef struct km_c_Tm {
    int32_t tmSec;
    int32_t tmMin;
    int32_t tmHour;
    int32_t tmMday;
    int32_t tmMon;
    int32_t tmYear;
    int32_t tmWday;
    int32_t tmYday;
    int32_t tmIsdst;
    int64_t tmGmtoff;
    void* tmZone;
} km_c_Tm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tm_t) == 56, "km_c_Tm_t size mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmSec) == 0, "km_c_Tm_t.tmSec offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMin) == 4, "km_c_Tm_t.tmMin offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmHour) == 8, "km_c_Tm_t.tmHour offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMday) == 12, "km_c_Tm_t.tmMday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMon) == 16, "km_c_Tm_t.tmMon offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYear) == 20, "km_c_Tm_t.tmYear offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmWday) == 24, "km_c_Tm_t.tmWday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYday) == 28, "km_c_Tm_t.tmYday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmIsdst) == 32, "km_c_Tm_t.tmIsdst offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmGmtoff) == 40, "km_c_Tm_t.tmGmtoff offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmZone) == 48, "km_c_Tm_t.tmZone offset mismatch");
#endif

typedef struct km_c_Lconv {
    void* decimalPoint;
    void* thousandsSep;
    void* grouping;
    void* intCurrSymbol;
    void* currencySymbol;
    void* monDecimalPoint;
    void* monThousandsSep;
    void* monGrouping;
    void* positiveSign;
    void* negativeSign;
    uint8_t intFracDigits;
    uint8_t fracDigits;
    uint8_t pCsPrecedes;
    uint8_t pSepBySpace;
    uint8_t nCsPrecedes;
    uint8_t nSepBySpace;
    uint8_t pSignPosn;
    uint8_t nSignPosn;
    uint8_t intPCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intNCsPrecedes;
    uint8_t intNSepBySpace;
    uint8_t intPSignPosn;
    uint8_t intNSignPosn;
} km_c_Lconv_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Lconv_t) == 96, "km_c_Lconv_t size mismatch");
_Static_assert(offsetof(km_c_Lconv_t, decimalPoint) == 0, "km_c_Lconv_t.decimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, thousandsSep) == 8, "km_c_Lconv_t.thousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, grouping) == 16, "km_c_Lconv_t.grouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intCurrSymbol) == 24, "km_c_Lconv_t.intCurrSymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, currencySymbol) == 32, "km_c_Lconv_t.currencySymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monDecimalPoint) == 40, "km_c_Lconv_t.monDecimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monThousandsSep) == 48, "km_c_Lconv_t.monThousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monGrouping) == 56, "km_c_Lconv_t.monGrouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, positiveSign) == 64, "km_c_Lconv_t.positiveSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, negativeSign) == 72, "km_c_Lconv_t.negativeSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intFracDigits) == 80, "km_c_Lconv_t.intFracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracDigits) == 81, "km_c_Lconv_t.fracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pCsPrecedes) == 82, "km_c_Lconv_t.pCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSepBySpace) == 83, "km_c_Lconv_t.pSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nCsPrecedes) == 84, "km_c_Lconv_t.nCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSepBySpace) == 85, "km_c_Lconv_t.nSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSignPosn) == 86, "km_c_Lconv_t.pSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSignPosn) == 87, "km_c_Lconv_t.nSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 88, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 89, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 90, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 91, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 92, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 93, "km_c_Lconv_t.intNSignPosn offset mismatch");
#endif

typedef struct km_c_DlInfo {
    void* dliFname;
    void* dliFbase;
    void* dliSname;
    void* dliSaddr;
} km_c_DlInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DlInfo_t) == 32, "km_c_DlInfo_t size mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliFname) == 0, "km_c_DlInfo_t.dliFname offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliFbase) == 8, "km_c_DlInfo_t.dliFbase offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliSname) == 16, "km_c_DlInfo_t.dliSname offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliSaddr) == 24, "km_c_DlInfo_t.dliSaddr offset mismatch");
#endif

typedef struct km_c_Ifaddrs {
    void* ifaNext;
    void* ifaName;
    uint32_t ifaFlags;
    void* ifaAddr;
    void* ifaNetmask;
    void* ifaIfu;
    void* ifaData;
} km_c_Ifaddrs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ifaddrs_t) == 56, "km_c_Ifaddrs_t size mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNext) == 0, "km_c_Ifaddrs_t.ifaNext offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaName) == 8, "km_c_Ifaddrs_t.ifaName offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaFlags) == 16, "km_c_Ifaddrs_t.ifaFlags offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaAddr) == 24, "km_c_Ifaddrs_t.ifaAddr offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNetmask) == 32, "km_c_Ifaddrs_t.ifaNetmask offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaIfu) == 40, "km_c_Ifaddrs_t.ifaIfu offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaData) == 48, "km_c_Ifaddrs_t.ifaData offset mismatch");
#endif

typedef struct km_c_Arphdr {
    uint16_t arHrd;
    uint16_t arPro;
    uint8_t arHln;
    uint8_t arPln;
    uint16_t arOp;
} km_c_Arphdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Arphdr_t) == 8, "km_c_Arphdr_t size mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arHrd) == 0, "km_c_Arphdr_t.arHrd offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arPro) == 2, "km_c_Arphdr_t.arPro offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arHln) == 4, "km_c_Arphdr_t.arHln offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arPln) == 5, "km_c_Arphdr_t.arPln offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arOp) == 6, "km_c_Arphdr_t.arOp offset mismatch");
#endif

typedef struct km_c_Rlimit64 {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit64_t) == 16, "km_c_Rlimit64_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimCur) == 0, "km_c_Rlimit64_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimMax) == 8, "km_c_Rlimit64_t.rlimMax offset mismatch");
#endif

typedef struct km_c_StackT {
    void* ssSp;
    uint64_t ssSize;
    int32_t ssFlags;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 24, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 8, "km_c_StackT_t.ssSize offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 16, "km_c_StackT_t.ssFlags offset mismatch");
#endif

typedef struct km_c_DlPhdrInfo {
    uint64_t dlpiAddr;
    void* dlpiName;
    void* dlpiPhdr;
    uint16_t dlpiPhnum;
    uint64_t dlpiAdds;
    uint64_t dlpiSubs;
    uint64_t dlpiTlsModid;
    void* dlpiTlsData;
} km_c_DlPhdrInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DlPhdrInfo_t) == 64, "km_c_DlPhdrInfo_t size mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiAddr) == 0, "km_c_DlPhdrInfo_t.dlpiAddr offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiName) == 8, "km_c_DlPhdrInfo_t.dlpiName offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiPhdr) == 16, "km_c_DlPhdrInfo_t.dlpiPhdr offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiPhnum) == 24, "km_c_DlPhdrInfo_t.dlpiPhnum offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiAdds) == 32, "km_c_DlPhdrInfo_t.dlpiAdds offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiSubs) == 40, "km_c_DlPhdrInfo_t.dlpiSubs offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiTlsModid) == 48, "km_c_DlPhdrInfo_t.dlpiTlsModid offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiTlsData) == 56, "km_c_DlPhdrInfo_t.dlpiTlsData offset mismatch");
#endif

typedef struct km_c_Flock {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 32, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 0, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 2, "km_c_Flock_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 8, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 16, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 24, "km_c_Flock_t.lPid offset mismatch");
#endif

typedef struct km_c_Flock64 {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
} km_c_Flock64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock64_t) == 32, "km_c_Flock64_t size mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lType) == 0, "km_c_Flock64_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lWhence) == 2, "km_c_Flock64_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lStart) == 8, "km_c_Flock64_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lLen) == 16, "km_c_Flock64_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lPid) == 24, "km_c_Flock64_t.lPid offset mismatch");
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    void* glPathv;
    uint64_t glOffs;
    int32_t glFlags;
    void* unused1;
    void* unused2;
    void* unused3;
    void* unused4;
    void* unused5;
} km_c_GlobT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GlobT_t) == 72, "km_c_GlobT_t size mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathc) == 0, "km_c_GlobT_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathv) == 8, "km_c_GlobT_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glOffs) == 16, "km_c_GlobT_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glFlags) == 24, "km_c_GlobT_t.glFlags offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused1) == 32, "km_c_GlobT_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused2) == 40, "km_c_GlobT_t.unused2 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused3) == 48, "km_c_GlobT_t.unused3 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused4) == 56, "km_c_GlobT_t.unused4 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused5) == 64, "km_c_GlobT_t.unused5 offset mismatch");
#endif

typedef struct km_c_Glob64T {
    uint64_t glPathc;
    void* glPathv;
    uint64_t glOffs;
    int32_t glFlags;
    void* unused1;
    void* unused2;
    void* unused3;
    void* unused4;
    void* unused5;
} km_c_Glob64T_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Glob64T_t) == 72, "km_c_Glob64T_t size mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glPathc) == 0, "km_c_Glob64T_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glPathv) == 8, "km_c_Glob64T_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glOffs) == 16, "km_c_Glob64T_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glFlags) == 24, "km_c_Glob64T_t.glFlags offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused1) == 32, "km_c_Glob64T_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused2) == 40, "km_c_Glob64T_t.unused2 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused3) == 48, "km_c_Glob64T_t.unused3 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused4) == 56, "km_c_Glob64T_t.unused4 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused5) == 64, "km_c_Glob64T_t.unused5 offset mismatch");
#endif

typedef struct km_c_RegexT {
    void* buffer;
    uint64_t allocated;
    uint64_t used;
    uint64_t syntax;
    void* fastmap;
    void* translate;
    uint64_t reNsub;
    uint8_t bitfield;
} km_c_RegexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegexT_t) == 64, "km_c_RegexT_t size mismatch");
_Static_assert(offsetof(km_c_RegexT_t, buffer) == 0, "km_c_RegexT_t.buffer offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, allocated) == 8, "km_c_RegexT_t.allocated offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, used) == 16, "km_c_RegexT_t.used offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, syntax) == 24, "km_c_RegexT_t.syntax offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, fastmap) == 32, "km_c_RegexT_t.fastmap offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, translate) == 40, "km_c_RegexT_t.translate offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reNsub) == 48, "km_c_RegexT_t.reNsub offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, bitfield) == 56, "km_c_RegexT_t.bitfield offset mismatch");
#endif

typedef struct km_c_IfNameindex {
    uint32_t ifIndex;
    void* ifName;
} km_c_IfNameindex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfNameindex_t) == 16, "km_c_IfNameindex_t size mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifIndex) == 0, "km_c_IfNameindex_t.ifIndex offset mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifName) == 8, "km_c_IfNameindex_t.ifName offset mismatch");
#endif

typedef struct km_c_Msginfo {
    int32_t msgpool;
    int32_t msgmap;
    int32_t msgmax;
    int32_t msgmnb;
    int32_t msgmni;
    int32_t msgssz;
    int32_t msgtql;
    uint16_t msgseg;
} km_c_Msginfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msginfo_t) == 32, "km_c_Msginfo_t size mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgpool) == 0, "km_c_Msginfo_t.msgpool offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmap) == 4, "km_c_Msginfo_t.msgmap offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmax) == 8, "km_c_Msginfo_t.msgmax offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmnb) == 12, "km_c_Msginfo_t.msgmnb offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmni) == 16, "km_c_Msginfo_t.msgmni offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgssz) == 20, "km_c_Msginfo_t.msgssz offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgtql) == 24, "km_c_Msginfo_t.msgtql offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgseg) == 28, "km_c_Msginfo_t.msgseg offset mismatch");
#endif

typedef struct km_c_Sembuf {
    uint16_t semNum;
    int16_t semOp;
    int16_t semFlg;
} km_c_Sembuf_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sembuf_t) == 6, "km_c_Sembuf_t size mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semNum) == 0, "km_c_Sembuf_t.semNum offset mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semOp) == 2, "km_c_Sembuf_t.semOp offset mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semFlg) == 4, "km_c_Sembuf_t.semFlg offset mismatch");
#endif

typedef struct km_c_Mntent {
    void* mntFsname;
    void* mntDir;
    void* mntType;
    void* mntOpts;
    int32_t mntFreq;
    int32_t mntPassno;
} km_c_Mntent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mntent_t) == 40, "km_c_Mntent_t size mismatch");
_Static_assert(offsetof(km_c_Mntent_t, mntFsname) == 0, "km_c_Mntent_t.mntFsname offset mismatch");
_Static_assert(offsetof(km_c_Mntent_t, mntDir) == 8, "km_c_Mntent_t.mntDir offset mismatch");
_Static_assert(offsetof(km_c_Mntent_t, mntType) == 16, "km_c_Mntent_t.mntType offset mismatch");
_Static_assert(offsetof(km_c_Mntent_t, mntOpts) == 24, "km_c_Mntent_t.mntOpts offset mismatch");
_Static_assert(offsetof(km_c_Mntent_t, mntFreq) == 32, "km_c_Mntent_t.mntFreq offset mismatch");
_Static_assert(offsetof(km_c_Mntent_t, mntPassno) == 36, "km_c_Mntent_t.mntPassno offset mismatch");
#endif

typedef struct km_c_RegmatchT {
    int32_t rmSo;
    int32_t rmEo;
} km_c_RegmatchT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegmatchT_t) == 8, "km_c_RegmatchT_t size mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmSo) == 0, "km_c_RegmatchT_t.rmSo offset mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmEo) == 4, "km_c_RegmatchT_t.rmEo offset mismatch");
#endif

typedef struct km_c_Option {
    void* name;
    int32_t hasArg;
    void* flag;
    int32_t value;
} km_c_Option_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Option_t) == 32, "km_c_Option_t size mismatch");
_Static_assert(offsetof(km_c_Option_t, name) == 0, "km_c_Option_t.name offset mismatch");
_Static_assert(offsetof(km_c_Option_t, hasArg) == 8, "km_c_Option_t.hasArg offset mismatch");
_Static_assert(offsetof(km_c_Option_t, flag) == 16, "km_c_Option_t.flag offset mismatch");
_Static_assert(offsetof(km_c_Option_t, value) == 24, "km_c_Option_t.value offset mismatch");
#endif

typedef struct km_v_Mallinfo {
    int m0;
    int m1;
    int m2;
    int m3;
    int m4;
    int m5;
    int m6;
    int m7;
    int m8;
    int m9;
} km_v_Mallinfo_t;

typedef struct km_v_Mallinfo2 {
    uint64_t m0;
    uint64_t m1;
    uint64_t m2;
    uint64_t m3;
    uint64_t m4;
    uint64_t m5;
    uint64_t m6;
    uint64_t m7;
    uint64_t m8;
    uint64_t m9;
} km_v_Mallinfo2_t;

int32_t libcUnixHurdLutimes(const char* file, void* times);
int32_t libcUnixHurdFutimes(int32_t fd, void* times);
int32_t libcUnixHurdFutimens(int32_t fd, void* times);
int32_t libcUnixHurdUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixHurdMkfifoat(int32_t fd, const char* path, uint32_t mode);
int32_t libcUnixHurdMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcUnixHurdLibcCurrentSigrtmin(void);
int32_t libcUnixHurdLibcCurrentSigrtmax(void);
int32_t libcUnixHurdWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixHurdWaitid(uint32_t idtype, uint32_t id, void* infop, int32_t options);
int32_t libcUnixHurdSigwait(void* set, void* sig);
int32_t libcUnixHurdSigsuspend(void* mask);
int32_t libcUnixHurdSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixHurdSigwaitinfo(void* set, void* info);
int32_t libcUnixHurdSigaltstack(void* ss, void* oss);
int32_t libcUnixHurdIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHurdPipe2(void* fds, int32_t flags);
int32_t libcUnixHurdDup3(int32_t oldfd, int32_t newfd, int32_t flags);
int64_t libcUnixHurdPread64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixHurdPwrite64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixHurdReadv(int32_t fd, void* iovec, int32_t count);
int64_t libcUnixHurdWritev(int32_t fd, void* iovec, int32_t count);
int64_t libcUnixHurdPreadv(int32_t fd, void* iovec, int32_t count, int64_t offset);
int64_t libcUnixHurdPwritev(int32_t fd, void* iovec, int32_t count, int64_t offset);
int64_t libcUnixHurdPreadv64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixHurdPwritev64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
uint64_t libcUnixHurdFreadUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
int32_t libcUnixHurdAioRead(void* aiocbp);
int32_t libcUnixHurdAioWrite(void* aiocbp);
int32_t libcUnixHurdAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixHurdAioError(void* aiocbp);
int64_t libcUnixHurdAioReturn(void* aiocbp);
int32_t libcUnixHurdAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixHurdAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixHurdLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
int32_t libcUnixHurdMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHurdMqClose(int32_t mqd);
int32_t libcUnixHurdMqUnlink(const char* name);
int64_t libcUnixHurdMqReceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int64_t libcUnixHurdMqTimedreceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixHurdMqSend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixHurdMqTimedsend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixHurdMqGetattr(int32_t mqd, void* attr);
int32_t libcUnixHurdMqSetattr(int32_t mqd, void* newattr, void* oldattr);
int64_t libcUnixHurdLseek64(int32_t fd, int64_t offset, int32_t whence);
int64_t libcUnixHurdLseek(int32_t fd, int64_t offset, int32_t whence);
int32_t libcUnixHurdFgetpos64(void* stream, void* ptr);
int32_t libcUnixHurdFseeko64(void* stream, int64_t offset, int32_t whence);
int32_t libcUnixHurdFsetpos64(void* stream, void* ptr);
int64_t libcUnixHurdFtello64(void* stream);
int32_t libcUnixHurdBind(int32_t fd, void* addr, uint32_t len);
int32_t libcUnixHurdAccept4(int32_t fd, void* addr, void* len, int32_t flg);
int32_t libcUnixHurdPpoll(void* fds, uint64_t nfds, void* timeout, void* sigmask);
int64_t libcUnixHurdRecvmsg(int32_t fd, void* message, int32_t flags);
int64_t libcUnixHurdSendmsg(int32_t fd, void* message, int32_t flags);
int64_t libcUnixHurdRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int64_t libcUnixHurdSendfile(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int64_t libcUnixHurdSendfile64(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int32_t libcUnixHurdShutdown(int32_t fd, int32_t how);
int32_t libcUnixHurdSethostname(const char* name, uint64_t len);
int32_t libcUnixHurdGetdomainname(char* name, uint64_t len);
int32_t libcUnixHurdSetdomainname(const char* name, uint64_t len);
void* libcUnixHurdIfNameindex(void);
void libcUnixHurdIfFreenameindex(void* ptr);
int32_t libcUnixHurdGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixHurdGetifaddrs(void* ifap);
void libcUnixHurdFreeifaddrs(void* ifa);
int32_t libcUnixHurdUname(void* buf);
int64_t libcUnixHurdGethostid(void);
int32_t libcUnixHurdSethostid(int64_t hostid);
void libcUnixHurdSetpwent(void);
void libcUnixHurdEndpwent(void);
void* libcUnixHurdGetpwent(void);
void libcUnixHurdSetgrent(void);
void libcUnixHurdEndgrent(void);
void* libcUnixHurdGetgrent(void);
void libcUnixHurdSetspent(void);
void libcUnixHurdEndspent(void);
void* libcUnixHurdGetspent(void);
void* libcUnixHurdGetspnam(const char* name);
int32_t libcUnixHurdGetpwentR(void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdGetgrentR(void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdFgetpwentR(void* stream, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdFgetgrentR(void* stream, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdPutpwent(void* p, void* stream);
int32_t libcUnixHurdPutgrent(void* grp, void* stream);
int32_t libcUnixHurdGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdFgetspentR(void* fp, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixHurdSgetspentR(const char* s, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixHurdGetspentR(void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixHurdGetspnamR(const char* name, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
void* libcUnixHurdGetmntentR(void* stream, void* mntbuf, char* buf, int32_t buflen);
int32_t libcUnixHurdUtmpname(const char* file);
int32_t libcUnixHurdUtmpxname(const char* file);
void* libcUnixHurdGetutxent(void);
void* libcUnixHurdGetutxid(void* ut);
void* libcUnixHurdGetutxline(void* ut);
void* libcUnixHurdPututxline(void* ut);
void libcUnixHurdSetutxent(void);
void libcUnixHurdEndutxent(void);
int32_t libcUnixHurdGetresuid(void* ruid, void* euid, void* suid);
int32_t libcUnixHurdGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixHurdSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcUnixHurdSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcUnixHurdInitgroups(const char* user, uint32_t group);
void* libcUnixHurdGetgrgid(uint32_t gid);
int32_t libcUnixHurdGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
void* libcUnixHurdGetgrnam(const char* name);
int32_t libcUnixHurdGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHurdGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
int32_t libcUnixHurdSetgroups(uint64_t ngroups, void* ptr);
int32_t libcUnixHurdAcct(const char* filename);
void* libcUnixHurdSetmntent(const char* filename, const char* ty);
void* libcUnixHurdGetmntent(void* stream);
int32_t libcUnixHurdAddmntent(void* stream, void* mnt);
int32_t libcUnixHurdEndmntent(void* streamp);
char* libcUnixHurdHasmntopt(void* mnt, const char* opt);
int32_t libcUnixHurdPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixHurdPthreadKill(int64_t threadid, int32_t signo);
int32_t libcUnixHurdPthreadCancel(int64_t thread);
int32_t libcUnixHurdPthreadEqual(int64_t t1, int64_t t2);
int32_t libcUnixHurdPthreadGetattrNp(int64_t thr, void* attr);
int32_t libcUnixHurdPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixHurdPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixHurdPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixHurdPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcUnixHurdPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixHurdPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixHurdPthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcUnixHurdPthreadRwlockattrSetpshared(void* attr, int32_t val);
int32_t libcUnixHurdPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixHurdPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixHurdPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcUnixHurdPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixHurdPthreadOnce(void* control, void* routine);
int32_t libcUnixHurdPthreadBarrierattrInit(void* attr);
int32_t libcUnixHurdPthreadBarrierattrDestroy(void* attr);
int32_t libcUnixHurdPthreadBarrierattrGetpshared(void* attr, void* shared);
int32_t libcUnixHurdPthreadBarrierattrSetpshared(void* attr, int32_t shared);
int32_t libcUnixHurdPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcUnixHurdPthreadBarrierDestroy(void* barrier);
int32_t libcUnixHurdPthreadBarrierWait(void* barrier);
int32_t libcUnixHurdPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixHurdPthreadSpinDestroy(void* lock);
int32_t libcUnixHurdPthreadSpinLock(void* lock);
int32_t libcUnixHurdPthreadSpinTrylock(void* lock);
int32_t libcUnixHurdPthreadSpinUnlock(void* lock);
int32_t libcUnixHurdPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcUnixHurdPthreadSigmask(int32_t how, void* newmask, void* oldmask);
int32_t libcUnixHurdSchedGetparam(int32_t pid, void* param);
int32_t libcUnixHurdSchedSetparam(int32_t pid, void* param);
int32_t libcUnixHurdSchedGetscheduler(int32_t pid);
int32_t libcUnixHurdSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixHurdPthreadGetschedparam(int64_t native, void* policy, void* param);
int32_t libcUnixHurdPthreadSetschedparam(int64_t native, int32_t policy, void* param);
int32_t libcUnixHurdPthreadGetcpuclockid(int64_t thread, void* clkId);
int32_t libcUnixHurdSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixHurdSemDestroy(void* sem);
int32_t libcUnixHurdSemTimedwait(void* sem, void* abstime);
int32_t libcUnixHurdSemGetvalue(void* sem, void* sval);
int32_t libcUnixHurdClockGetres(int32_t clockId, void* res);
int32_t libcUnixHurdClockGettime(int32_t clockId, void* tp);
int32_t libcUnixHurdClockSettime(int32_t clockId, void* tp);
int32_t libcUnixHurdClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixHurdClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixHurdGettimeofday(void* tp, void* tz);
int32_t libcUnixHurdSettimeofday(void* tv, void* tz);
char* libcUnixHurdAsctimeR(void* tm, char* buf);
char* libcUnixHurdCtimeR(void* timep, char* buf);
uint64_t libcUnixHurdStrftime(char* s, uint64_t max, const char* format, void* tm);
char* libcUnixHurdStrptime(const char* s, const char* format, void* tm);
int32_t libcUnixHurdTimerCreate(int32_t clockid, void* sevp, void* timerid);
int32_t libcUnixHurdTimerDelete(uint64_t timerid);
int32_t libcUnixHurdTimerGetoverrun(uint64_t timerid);
int32_t libcUnixHurdTimerGettime(uint64_t timerid, void* currValue);
int32_t libcUnixHurdTimerSettime(uint64_t timerid, int32_t flags, void* newValue, void* oldValue);
int32_t libcUnixHurdFstat(int32_t fd, void* buf);
int32_t libcUnixHurdFstat64(int32_t fd, void* buf);
int32_t libcUnixHurdFstatat(int32_t fd, const char* file, void* buf, int32_t flag);
int32_t libcUnixHurdFstatat64(int32_t fd, const char* file, void* buf, int32_t flag);
int32_t libcUnixHurdStatx(int32_t dirfd, const char* pathname, int32_t flags, uint32_t mask, void* statxbuf);
int32_t libcUnixHurdFtruncate(int32_t fd, int64_t length);
int32_t libcUnixHurdFtruncate64(int32_t fd, int64_t length);
int32_t libcUnixHurdTruncate64(const char* file, int64_t length);
int32_t libcUnixHurdLstat(const char* file, void* buf);
int32_t libcUnixHurdLstat64(const char* file, void* buf);
int32_t libcUnixHurdStatfs(const char* path, void* buf);
int32_t libcUnixHurdStatfs64(const char* file, void* buf);
int32_t libcUnixHurdFstatfs(int32_t fd, void* buf);
int32_t libcUnixHurdFstatfs64(int32_t fildes, void* buf);
int32_t libcUnixHurdStatvfs(const char* file, void* buf);
int32_t libcUnixHurdStatvfs64(const char* file, void* buf);
int32_t libcUnixHurdFstatvfs(int32_t fildes, void* buf);
int32_t libcUnixHurdFstatvfs64(int32_t fildes, void* buf);
int32_t libcUnixHurdOpen(const char* file, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHurdOpen64(const char* file, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHurdOpenat(int32_t fd, const char* file, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHurdOpenat64(int32_t fd, const char* file, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixHurdFopen64(const char* filename, const char* mode);
void* libcUnixHurdFreopen64(const char* filename, const char* mode, void* file);
int32_t libcUnixHurdCreat64(const char* path, uint32_t mode);
int32_t libcUnixHurdMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixHurdMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixHurdMkstemps(char* arg0Template, int32_t suffixlen);
void* libcUnixHurdTmpfile64(void);
void* libcUnixHurdPopen(const char* command, const char* mode);
int32_t libcUnixHurdGetdtablesize(void);
int32_t libcUnixHurdCloseRange(uint32_t first, uint32_t last, int32_t flags);
int32_t libcUnixHurdOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixHurdForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixHurdGetpt(void);
int32_t libcUnixHurdPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixHurdLoginTty(int32_t fd);
char* libcUnixHurdCtermid(char* s);
int32_t libcUnixHurdClearenv(void);
int32_t libcUnixHurdExecveat(int32_t dirfd, const char* pathname, void* argv, void* envp, int32_t flags);
int32_t libcUnixHurdExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixHurdFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixHurdDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixHurdPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixHurdPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixHurdPosixSpawnattrInit(void* attr);
int32_t libcUnixHurdPosixSpawnattrDestroy(void* attr);
int32_t libcUnixHurdPosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixHurdPosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixHurdPosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixHurdPosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixHurdPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixHurdPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixHurdPosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixHurdPosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixHurdPosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixHurdPosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixHurdPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixHurdPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixHurdPosixSpawnFileActionsInit(void* actions);
int32_t libcUnixHurdPosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixHurdPosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixHurdPosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixHurdPosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
int32_t libcUnixHurdPosixSpawnFileActionsAddchdirNp(void* actions, const char* path);
int32_t libcUnixHurdPosixSpawnFileActionsAddfchdirNp(void* actions, int32_t fd);
int32_t libcUnixHurdPosixSpawnFileActionsAddclosefromNp(void* actions, int32_t from);
int32_t libcUnixHurdPosixSpawnFileActionsAddtcsetpgrpNp(void* actions, int32_t tcfd);
int32_t libcUnixHurdShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixHurdShmUnlink(const char* name);
int32_t libcUnixHurdEuidaccess(const char* pathname, int32_t mode);
int32_t libcUnixHurdEaccess(const char* pathname, int32_t mode);
int32_t libcUnixHurdFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixHurdStat(const char* file, void* buf);
int32_t libcUnixHurdStat64(const char* file, void* buf);
void* libcUnixHurdReaddir(void* dirp);
void* libcUnixHurdReaddir64(void* dirp);
int32_t libcUnixHurdReaddirR(void* dirp, void* entry, void* result);
int32_t libcUnixHurdReaddir64R(void* dirp, void* entry, void* result);
void libcUnixHurdSeekdir(void* dirp, int64_t loc);
int64_t libcUnixHurdTelldir(void* dirp);
int32_t libcUnixHurdDirfd(void* dirp);
int32_t libcUnixHurdStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
void* libcUnixHurdErrnoLocation(void);
void* libcUnixHurdMmap64(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
void* libcUnixHurdMremap(void* addr, uint64_t len, uint64_t newLen, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHurdMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixHurdMsync(void* addr, uint64_t len, int32_t flags);
void libcUnixHurdSync(void);
int32_t libcUnixHurdSyncfs(int32_t fd);
int32_t libcUnixHurdFdatasync(int32_t fd);
int32_t libcUnixHurdFallocate64(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixHurdPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixHurdPosixFallocate64(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixHurdPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixHurdPosixFadvise64(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixHurdMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixHurdPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixHurdGetrlimit(uint32_t resource, void* rlim);
int32_t libcUnixHurdGetrlimit64(uint32_t resource, void* rlim);
int32_t libcUnixHurdSetrlimit(uint32_t resource, void* rlim);
int32_t libcUnixHurdSetrlimit64(uint32_t resource, void* rlim);
int32_t libcUnixHurdGetpriority(uint32_t which, uint32_t who);
int32_t libcUnixHurdSetpriority(uint32_t which, uint32_t who, int32_t prio);
int64_t libcUnixHurdGetrandom(void* buffer, uint64_t length, uint32_t flags);
int32_t libcUnixHurdGetentropy(void* buffer, uint64_t length);
void* libcUnixHurdMemrchr(void* cx, int32_t c, uint64_t n);
void* libcUnixHurdMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
char* libcUnixHurdStrchrnul(const char* s, int32_t c);
int32_t libcUnixHurdAbs(int32_t i);
int64_t libcUnixHurdLabs(int64_t i);
int32_t libcUnixHurdRand(void);
void libcUnixHurdSrand(uint32_t seed);
double libcUnixHurdDrand48(void);
double libcUnixHurdErand48(void* xseed);
int64_t libcUnixHurdLrand48(void);
int64_t libcUnixHurdNrand48(void* xseed);
int64_t libcUnixHurdMrand48(void);
int64_t libcUnixHurdJrand48(void* xseed);
void libcUnixHurdSrand48(int64_t seed);
void* libcUnixHurdSeed48(void* xseed);
void libcUnixHurdLcong48(void* p);
void libcUnixHurdQsortR(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
int32_t libcUnixHurdBrk(void* addr);
void* libcUnixHurdSbrk(int64_t increment);
void* libcUnixHurdMemalign(uint64_t align, uint64_t size);
int32_t libcUnixHurdMallopt(int32_t param, int32_t value);
void libcUnixHurdMallinfo(void* km_ret);
void libcUnixHurdMallinfo2(void* km_ret);
int32_t libcUnixHurdMallocInfo(int32_t options, void* stream);
uint64_t libcUnixHurdMallocUsableSize(void* ptr);
int32_t libcUnixHurdMallocTrim(uint64_t pad);
void* libcUnixHurdIconvOpen(const char* tocode, const char* fromcode);
uint64_t libcUnixHurdIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixHurdIconvClose(void* cd);
int32_t libcUnixHurdGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
int32_t libcUnixHurdBacktrace(void* buf, int32_t sz);
int32_t libcUnixHurdReboot(int32_t howTo);
int32_t libcUnixHurdGetloadavg(void* loadavg, int32_t nelem);
int32_t libcUnixHurdRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixHurdRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixHurdRegfree(void* preg);
int32_t libcUnixHurdGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixHurdGlobfree(void* pglob);
int32_t libcUnixHurdGlob64(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixHurdGlobfree64(void* pglob);
int64_t libcUnixHurdGetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixHurdLgetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixHurdFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size);
int32_t libcUnixHurdSetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixHurdLsetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixHurdFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, int32_t flags);
int64_t libcUnixHurdListxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixHurdLlistxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixHurdFlistxattr(int32_t filedes, char* list, uint64_t size);
int32_t libcUnixHurdRemovexattr(const char* path, const char* name);
int32_t libcUnixHurdLremovexattr(const char* path, const char* name);
int32_t libcUnixHurdFremovexattr(int32_t filedes, const char* name);
char* libcUnixHurdDirname(char* path);
char* libcUnixHurdPosixBasename(char* path);
char* libcUnixHurdGnuBasename(const char* path);
void* libcUnixHurdDlmopen(int64_t lmid, const char* filename, int32_t flag);
int32_t libcUnixHurdDlinfo(void* handle, int32_t request, void* info);
int32_t libcUnixHurdDladdr1(void* addr, void* info, void* extraInfo, int32_t flags);
void* libcUnixHurdDuplocale(void* base);
void libcUnixHurdFreelocale(void* loc);
void* libcUnixHurdNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixHurdUselocale(void* loc);
char* libcUnixHurdNlLanginfo(int32_t item);
char* libcUnixHurdNlLanginfoL(int32_t item, void* locale);
int32_t libcUnixHurdDlIteratePhdr(void* callback, void* data);
const char* libcUnixHurdGnuGetLibcRelease(void);
const char* libcUnixHurdGnuGetLibcVersion(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_HURD_UNIX_HURD_WRAPPER_H */
