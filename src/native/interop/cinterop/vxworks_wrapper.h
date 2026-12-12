#ifndef LIBC_VXWORKS_VXWORKS_WRAPPER_H
#define LIBC_VXWORKS_VXWORKS_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_PthreadCondattrT {
    int32_t condAttrStatus;
    int32_t condAttrPshared;
    int32_t condAttrClockId;
} km_c_PthreadCondattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondattrT_t) == 12, "km_c_PthreadCondattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondattrT_t, condAttrStatus) == 0, "km_c_PthreadCondattrT_t.condAttrStatus offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondattrT_t, condAttrPshared) == 4, "km_c_PthreadCondattrT_t.condAttrPshared offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondattrT_t, condAttrClockId) == 8, "km_c_PthreadCondattrT_t.condAttrClockId offset mismatch");
#endif

typedef struct km_c_PthreadRwlockattrT {
    int32_t rwlockAttrStatus;
    int32_t rwlockAttrPshared;
    uint32_t rwlockAttrMaxReaders;
    uint32_t rwlockAttrConformOpt;
} km_c_PthreadRwlockattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadRwlockattrT_t) == 16, "km_c_PthreadRwlockattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, rwlockAttrStatus) == 0, "km_c_PthreadRwlockattrT_t.rwlockAttrStatus offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, rwlockAttrPshared) == 4, "km_c_PthreadRwlockattrT_t.rwlockAttrPshared offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, rwlockAttrMaxReaders) == 8, "km_c_PthreadRwlockattrT_t.rwlockAttrMaxReaders offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, rwlockAttrConformOpt) == 12, "km_c_PthreadRwlockattrT_t.rwlockAttrConformOpt offset mismatch");
#endif

typedef struct km_c_Timeval {
    int64_t tvSec;
    int64_t tvUsec;
} km_c_Timeval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval_t) == 16, "km_c_Timeval_t size mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvSec) == 0, "km_c_Timeval_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvUsec) == 8, "km_c_Timeval_t.tvUsec offset mismatch");
#endif

typedef struct km_c_Linger {
    int32_t lOnoff;
    int32_t lLinger;
} km_c_Linger_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Linger_t) == 8, "km_c_Linger_t size mismatch");
_Static_assert(offsetof(km_c_Linger_t, lOnoff) == 0, "km_c_Linger_t.lOnoff offset mismatch");
_Static_assert(offsetof(km_c_Linger_t, lLinger) == 4, "km_c_Linger_t.lLinger offset mismatch");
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

typedef struct km_c_Pollfd {
    int32_t fd;
    int16_t events;
    int16_t revents;
} km_c_Pollfd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Pollfd_t) == 8, "km_c_Pollfd_t size mismatch");
_Static_assert(offsetof(km_c_Pollfd_t, fd) == 0, "km_c_Pollfd_t.fd offset mismatch");
_Static_assert(offsetof(km_c_Pollfd_t, events) == 4, "km_c_Pollfd_t.events offset mismatch");
_Static_assert(offsetof(km_c_Pollfd_t, revents) == 6, "km_c_Pollfd_t.revents offset mismatch");
#endif

typedef struct km_c_Rlimit {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit_t) == 16, "km_c_Rlimit_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit_t, rlimCur) == 0, "km_c_Rlimit_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit_t, rlimMax) == 8, "km_c_Rlimit_t.rlimMax offset mismatch");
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

typedef struct km_c_PthreadMutexattrT {
    int32_t mutexAttrStatus;
    int32_t mutexAttrPshared;
    int32_t mutexAttrProtocol;
    int32_t mutexAttrPrioceiling;
    int32_t mutexAttrType;
} km_c_PthreadMutexattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexattrT_t) == 20, "km_c_PthreadMutexattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, mutexAttrStatus) == 0, "km_c_PthreadMutexattrT_t.mutexAttrStatus offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, mutexAttrPshared) == 4, "km_c_PthreadMutexattrT_t.mutexAttrPshared offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, mutexAttrProtocol) == 8, "km_c_PthreadMutexattrT_t.mutexAttrProtocol offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, mutexAttrPrioceiling) == 12, "km_c_PthreadMutexattrT_t.mutexAttrPrioceiling offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, mutexAttrType) == 16, "km_c_PthreadMutexattrT_t.mutexAttrType offset mismatch");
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
} km_c_Tm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tm_t) == 36, "km_c_Tm_t size mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmSec) == 0, "km_c_Tm_t.tmSec offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMin) == 4, "km_c_Tm_t.tmMin offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmHour) == 8, "km_c_Tm_t.tmHour offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMday) == 12, "km_c_Tm_t.tmMday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMon) == 16, "km_c_Tm_t.tmMon offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYear) == 20, "km_c_Tm_t.tmYear offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmWday) == 24, "km_c_Tm_t.tmWday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYday) == 28, "km_c_Tm_t.tmYday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmIsdst) == 32, "km_c_Tm_t.tmIsdst offset mismatch");
#endif

typedef struct km_c_Tms {
    int64_t tmsUtime;
    int64_t tmsStime;
    int64_t tmsCutime;
    int64_t tmsCstime;
} km_c_Tms_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tms_t) == 32, "km_c_Tms_t size mismatch");
_Static_assert(offsetof(km_c_Tms_t, tmsUtime) == 0, "km_c_Tms_t.tmsUtime offset mismatch");
_Static_assert(offsetof(km_c_Tms_t, tmsStime) == 8, "km_c_Tms_t.tmsStime offset mismatch");
_Static_assert(offsetof(km_c_Tms_t, tmsCutime) == 16, "km_c_Tms_t.tmsCutime offset mismatch");
_Static_assert(offsetof(km_c_Tms_t, tmsCstime) == 24, "km_c_Tms_t.tmsCstime offset mismatch");
#endif

typedef struct km_c_Utimbuf {
    int64_t actime;
    int64_t modtime;
} km_c_Utimbuf_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Utimbuf_t) == 16, "km_c_Utimbuf_t size mismatch");
_Static_assert(offsetof(km_c_Utimbuf_t, actime) == 0, "km_c_Utimbuf_t.actime offset mismatch");
_Static_assert(offsetof(km_c_Utimbuf_t, modtime) == 8, "km_c_Utimbuf_t.modtime offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint64_t aiAddrlen;
    void* aiCanonname;
    void* aiAddr;
    void* aiNext;
} km_c_Addrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Addrinfo_t) == 48, "km_c_Addrinfo_t size mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFlags) == 0, "km_c_Addrinfo_t.aiFlags offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFamily) == 4, "km_c_Addrinfo_t.aiFamily offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiSocktype) == 8, "km_c_Addrinfo_t.aiSocktype offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiProtocol) == 12, "km_c_Addrinfo_t.aiProtocol offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 16, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 24, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 32, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
#endif

typedef struct km_c_Servent {
    void* sName;
    void* sAliases;
    int32_t sPort;
    void* sProto;
} km_c_Servent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Servent_t) == 32, "km_c_Servent_t size mismatch");
_Static_assert(offsetof(km_c_Servent_t, sName) == 0, "km_c_Servent_t.sName offset mismatch");
_Static_assert(offsetof(km_c_Servent_t, sAliases) == 8, "km_c_Servent_t.sAliases offset mismatch");
_Static_assert(offsetof(km_c_Servent_t, sPort) == 16, "km_c_Servent_t.sPort offset mismatch");
_Static_assert(offsetof(km_c_Servent_t, sProto) == 24, "km_c_Servent_t.sProto offset mismatch");
#endif

typedef struct km_c_Protoent {
    void* pName;
    void* pAliases;
    int32_t pProto;
} km_c_Protoent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Protoent_t) == 24, "km_c_Protoent_t size mismatch");
_Static_assert(offsetof(km_c_Protoent_t, pName) == 0, "km_c_Protoent_t.pName offset mismatch");
_Static_assert(offsetof(km_c_Protoent_t, pAliases) == 8, "km_c_Protoent_t.pAliases offset mismatch");
_Static_assert(offsetof(km_c_Protoent_t, pProto) == 16, "km_c_Protoent_t.pProto offset mismatch");
#endif

typedef struct km_c_Hostent {
    void* hName;
    void* hAliases;
    int32_t hAddrtype;
    int32_t hLength;
    void* hAddrList;
} km_c_Hostent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Hostent_t) == 32, "km_c_Hostent_t size mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hName) == 0, "km_c_Hostent_t.hName offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAliases) == 8, "km_c_Hostent_t.hAliases offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAddrtype) == 16, "km_c_Hostent_t.hAddrtype offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hLength) == 20, "km_c_Hostent_t.hLength offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAddrList) == 24, "km_c_Hostent_t.hAddrList offset mismatch");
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

typedef struct km_c_MqAttr {
    int64_t mqMaxmsg;
    int64_t mqMsgsize;
    int64_t mqFlags;
    int64_t mqCurmsgs;
} km_c_MqAttr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MqAttr_t) == 32, "km_c_MqAttr_t size mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMaxmsg) == 0, "km_c_MqAttr_t.mqMaxmsg offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMsgsize) == 8, "km_c_MqAttr_t.mqMsgsize offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqFlags) == 16, "km_c_MqAttr_t.mqFlags offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqCurmsgs) == 24, "km_c_MqAttr_t.mqCurmsgs offset mismatch");
#endif

typedef struct km_c_Winsize {
    uint16_t wsRow;
    uint16_t wsCol;
    uint16_t wsXpixel;
    uint16_t wsYpixel;
} km_c_Winsize_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Winsize_t) == 8, "km_c_Winsize_t size mismatch");
_Static_assert(offsetof(km_c_Winsize_t, wsRow) == 0, "km_c_Winsize_t.wsRow offset mismatch");
_Static_assert(offsetof(km_c_Winsize_t, wsCol) == 2, "km_c_Winsize_t.wsCol offset mismatch");
_Static_assert(offsetof(km_c_Winsize_t, wsXpixel) == 4, "km_c_Winsize_t.wsXpixel offset mismatch");
_Static_assert(offsetof(km_c_Winsize_t, wsYpixel) == 6, "km_c_Winsize_t.wsYpixel offset mismatch");
#endif

typedef struct km_c_Lconv {
    void* currencySymbol;
    void* intCurrSymbol;
    void* monDecimalPoint;
    void* monGrouping;
    void* monThousandsSep;
    void* negativeSign;
    void* positiveSign;
    uint8_t fracDigits;
    uint8_t nCsPrecedes;
    uint8_t nSepBySpace;
    uint8_t nSignPosn;
    uint8_t pCsPrecedes;
    uint8_t pSepBySpace;
    uint8_t pSignPosn;
    uint8_t intFracDigits;
    uint8_t intNCsPrecedes;
    uint8_t intNSepBySpace;
    uint8_t intNSignPosn;
    uint8_t intPCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intPSignPosn;
    void* decimalPoint;
    void* grouping;
    void* thousandsSep;
    void* fracGrouping;
    void* fracSep;
    void* falseVal;
    void* trueVal;
    void* no;
    void* yes;
} km_c_Lconv_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Lconv_t) == 144, "km_c_Lconv_t size mismatch");
_Static_assert(offsetof(km_c_Lconv_t, currencySymbol) == 0, "km_c_Lconv_t.currencySymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intCurrSymbol) == 8, "km_c_Lconv_t.intCurrSymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monDecimalPoint) == 16, "km_c_Lconv_t.monDecimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monGrouping) == 24, "km_c_Lconv_t.monGrouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monThousandsSep) == 32, "km_c_Lconv_t.monThousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, negativeSign) == 40, "km_c_Lconv_t.negativeSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, positiveSign) == 48, "km_c_Lconv_t.positiveSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracDigits) == 56, "km_c_Lconv_t.fracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nCsPrecedes) == 57, "km_c_Lconv_t.nCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSepBySpace) == 58, "km_c_Lconv_t.nSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSignPosn) == 59, "km_c_Lconv_t.nSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pCsPrecedes) == 60, "km_c_Lconv_t.pCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSepBySpace) == 61, "km_c_Lconv_t.pSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSignPosn) == 62, "km_c_Lconv_t.pSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intFracDigits) == 63, "km_c_Lconv_t.intFracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 64, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 65, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 66, "km_c_Lconv_t.intNSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 67, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 68, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 69, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, decimalPoint) == 72, "km_c_Lconv_t.decimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, grouping) == 80, "km_c_Lconv_t.grouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, thousandsSep) == 88, "km_c_Lconv_t.thousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracGrouping) == 96, "km_c_Lconv_t.fracGrouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracSep) == 104, "km_c_Lconv_t.fracSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, falseVal) == 112, "km_c_Lconv_t.falseVal offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, trueVal) == 120, "km_c_Lconv_t.trueVal offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, no) == 128, "km_c_Lconv_t.no offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, yes) == 136, "km_c_Lconv_t.yes offset mismatch");
#endif

typedef struct km_c_Group {
    void* grName;
    void* grPasswd;
    int32_t grGid;
    void* grMem;
} km_c_Group_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Group_t) == 32, "km_c_Group_t size mismatch");
_Static_assert(offsetof(km_c_Group_t, grName) == 0, "km_c_Group_t.grName offset mismatch");
_Static_assert(offsetof(km_c_Group_t, grPasswd) == 8, "km_c_Group_t.grPasswd offset mismatch");
_Static_assert(offsetof(km_c_Group_t, grGid) == 16, "km_c_Group_t.grGid offset mismatch");
_Static_assert(offsetof(km_c_Group_t, grMem) == 24, "km_c_Group_t.grMem offset mismatch");
#endif

typedef union km_v_Sigval {
    int m0;
    void* m1;
} km_v_Sigval_t;

int32_t libcVxworksIsalnum(int32_t c);
int32_t libcVxworksIsalpha(int32_t c);
int32_t libcVxworksIscntrl(int32_t c);
int32_t libcVxworksIsdigit(int32_t c);
int32_t libcVxworksIsgraph(int32_t c);
int32_t libcVxworksIslower(int32_t c);
int32_t libcVxworksIsprint(int32_t c);
int32_t libcVxworksIspunct(int32_t c);
int32_t libcVxworksIsspace(int32_t c);
int32_t libcVxworksIsupper(int32_t c);
int32_t libcVxworksIsxdigit(int32_t c);
int32_t libcVxworksIsblank(int32_t c);
int32_t libcVxworksTolower(int32_t c);
int32_t libcVxworksToupper(int32_t c);
void* libcVxworksFopen(const char* filename, const char* mode);
void* libcVxworksFreopen(const char* filename, const char* mode, void* file);
int32_t libcVxworksFflush(void* file);
int32_t libcVxworksFclose(void* file);
int32_t libcVxworksRemove(const char* filename);
int32_t libcVxworksRename(const char* oldname, const char* newname);
void* libcVxworksTmpfile(void);
int32_t libcVxworksSetvbuf(void* stream, char* buffer, int32_t mode, uint64_t size);
void libcVxworksSetbuf(void* stream, char* buf);
int32_t libcVxworksGetchar(void);
int32_t libcVxworksPutchar(int32_t c);
int32_t libcVxworksFgetc(void* stream);
char* libcVxworksFgets(char* buf, int32_t n, void* stream);
int32_t libcVxworksFputc(int32_t c, void* stream);
int32_t libcVxworksFputs(const char* s, void* stream);
int32_t libcVxworksPuts(const char* s);
int32_t libcVxworksUngetc(int32_t c, void* stream);
uint64_t libcVxworksFread(void* ptr, uint64_t size, uint64_t nobj, void* stream);
uint64_t libcVxworksFwrite(void* ptr, uint64_t size, uint64_t nobj, void* stream);
int32_t libcVxworksFseek(void* stream, int64_t offset, int32_t whence);
int64_t libcVxworksFtell(void* stream);
void libcVxworksRewind(void* stream);
int32_t libcVxworksFgetpos(void* stream, void* ptr);
int32_t libcVxworksFsetpos(void* stream, void* ptr);
int32_t libcVxworksFeof(void* stream);
int32_t libcVxworksFerror(void* stream);
void libcVxworksPerror(const char* s);
double libcVxworksAtof(const char* s);
int32_t libcVxworksAtoi(const char* s);
int64_t libcVxworksAtol(const char* s);
int64_t libcVxworksAtoll(const char* s);
double libcVxworksStrtod(const char* s, void* endp);
float libcVxworksStrtof(const char* s, void* endp);
int64_t libcVxworksStrtol(const char* s, void* endp, int32_t base);
int64_t libcVxworksStrtoll(const char* s, void* endp, int32_t base);
uint64_t libcVxworksStrtoul(const char* s, void* endp, int32_t base);
uint64_t libcVxworksStrtoull(const char* s, void* endp, int32_t base);
void* libcVxworksCalloc(uint64_t nobj, uint64_t size);
void* libcVxworksMalloc(uint64_t size);
void* libcVxworksRealloc(void* p, uint64_t size);
void libcVxworksFree(void* p);
void libcVxworksAbort(void);
void libcVxworksExit(int32_t status);
int32_t libcVxworksAtexit(void* cb);
int32_t libcVxworksSystem(const char* s);
char* libcVxworksGetenv(const char* s);
uint32_t libcVxworksCfgetospeed(void* termios);
int32_t libcVxworksCfmakeraw(void* termios);
int32_t libcVxworksCfsetispeed(void* termios, uint32_t speed);
int32_t libcVxworksCfsetospeed(void* termios, uint32_t speed);
char* libcVxworksStrcpy(char* dst, const char* src);
char* libcVxworksStrncpy(char* dst, const char* src, uint64_t n);
char* libcVxworksStrcat(char* s, const char* ct);
char* libcVxworksStrncat(char* s, const char* ct, uint64_t n);
int32_t libcVxworksStrcmp(const char* cs, const char* ct);
int32_t libcVxworksStrncmp(const char* cs, const char* ct, uint64_t n);
int32_t libcVxworksStrcoll(const char* cs, const char* ct);
char* libcVxworksStrchr(const char* cs, int32_t c);
char* libcVxworksStrrchr(const char* cs, int32_t c);
uint64_t libcVxworksStrspn(const char* cs, const char* ct);
uint64_t libcVxworksStrcspn(const char* cs, const char* ct);
char* libcVxworksStrdup(const char* cs);
char* libcVxworksStrpbrk(const char* cs, const char* ct);
char* libcVxworksStrstr(const char* cs, const char* ct);
int32_t libcVxworksStrcasecmp(const char* s1, const char* s2);
int32_t libcVxworksStrncasecmp(const char* s1, const char* s2, uint64_t n);
uint64_t libcVxworksStrlen(const char* cs);
uint64_t libcVxworksStrnlen(const char* cs, uint64_t n);
char* libcVxworksStrerror(int32_t n);
char* libcVxworksStrtok(char* s, const char* t);
uint64_t libcVxworksStrxfrm(char* s, const char* ct, uint64_t n);
uint64_t libcVxworksWcslen(void* buf);
uint64_t libcVxworksWcstombs(char* dest, void* src, uint64_t n);
void* libcVxworksMemchr(void* cx, int32_t c, uint64_t n);
void* libcVxworksWmemchr(void* cx, uint32_t c, uint64_t n);
int32_t libcVxworksMemcmp(void* cx, void* ct, uint64_t n);
void* libcVxworksMemcpy(void* dest, void* src, uint64_t n);
void* libcVxworksMemccpy(void* dest, void* src, int32_t c, uint64_t n);
void* libcVxworksMemmove(void* dest, void* src, uint64_t n);
void* libcVxworksMemset(void* dest, int32_t c, uint64_t n);
void* libcVxworksAlignedAlloc(uint64_t alignment, uint64_t size);
int32_t libcVxworksUname(void* buf);
int64_t libcVxworksTimes(void* buf);
int32_t libcVxworksTcflush(int32_t fd, int32_t action);
int32_t libcVxworksPclose(void* stream);
char* libcVxworksMkdtemp(char* arg0Template);
int32_t libcVxworksLinkat(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, int32_t flags);
int32_t libcVxworksUnlinkat(int32_t dirfd, const char* pathname, int32_t flags);
void* libcVxworksGetprotobyname(const char* name);
void* libcVxworksGetprotobynumber(int32_t proto);
void* libcVxworksGetservbyname(const char* name, const char* proto);
int32_t libcVxworksFchownat(int32_t dirfd, const char* pathname, uint16_t owner, uint16_t group, int32_t flags);
int32_t libcVxworksFprintf(void* stream, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksPrintf(const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksSnprintf(char* s, uint64_t n, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksSprintf(char* s, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksFscanf(void* stream, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksScanf(const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksSscanf(const char* s, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksGetcharUnlocked(void);
int32_t libcVxworksPutcharUnlocked(int32_t c);
int32_t libcVxworksStat(const char* path, void* buf);
void* libcVxworksFdopen(int32_t fd, const char* mode);
int32_t libcVxworksFileno(void* stream);
int32_t libcVxworksCreat(const char* path, int32_t mode);
void libcVxworksRewinddir(void* dirp);
int32_t libcVxworksFchown(int32_t fd, uint16_t owner, uint16_t group);
int32_t libcVxworksAccess(const char* path, int32_t amode);
uint32_t libcVxworksAlarm(uint32_t seconds);
int32_t libcVxworksFchdir(int32_t dirfd);
int32_t libcVxworksChown(const char* path, uint16_t uid, uint16_t gid);
int64_t libcVxworksFpathconf(int32_t filedes, int32_t name);
uint16_t libcVxworksGetegid(void);
uint16_t libcVxworksGeteuid(void);
int32_t libcVxworksGetgroups(int32_t ngroupsMax, void* groups);
char* libcVxworksGetlogin(void);
int32_t libcVxworksGetopt(int32_t argc, void* argv, const char* optstr);
int64_t libcVxworksPathconf(const char* path, int32_t name);
int32_t libcVxworksPause(void);
int32_t libcVxworksSeteuid(uint16_t uid);
int32_t libcVxworksSetegid(uint16_t gid);
uint32_t libcVxworksSleep(uint32_t secs);
char* libcVxworksTtyname(int32_t fd);
int32_t libcVxworksWait(void* status);
int32_t libcVxworksUmask(int32_t mask);
int32_t libcVxworksMlock(void* addr, uint64_t len);
int32_t libcVxworksMlockall(int32_t flags);
int32_t libcVxworksMunlock(void* addr, uint64_t len);
int32_t libcVxworksMunlockall(void);
void* libcVxworksMmap(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
int32_t libcVxworksMunmap(void* addr, uint64_t len);
int32_t libcVxworksMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcVxworksMsync(void* addr, uint64_t len, int32_t flags);
int32_t libcVxworksTruncate(const char* path, int64_t length);
int32_t libcVxworksShmOpen(const char* name, int32_t oflag, int32_t mode);
int32_t libcVxworksShmUnlink(const char* name);
int32_t libcVxworksGettimeofday(void* tp, void* tz);
void libcVxworksPthreadExit(void* value);
int32_t libcVxworksPthreadAttrSetdetachstate(void* attr, int32_t state);
int32_t libcVxworksPthreadEqual(uint64_t t1, uint64_t t2);
int32_t libcVxworksStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcVxworksSigaddset(void* set, int32_t signum);
int32_t libcVxworksSigaction(int32_t signum, void* act, void* oldact);
int32_t libcVxworksUtimes(const char* filename, void* times);
int32_t libcVxworksFutimens(int32_t fd, void* times);
int32_t libcVxworksUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
void* libcVxworksDlopen(const char* filename, int32_t flag);
char* libcVxworksDlerror(void);
void* libcVxworksDlsym(void* handle, const char* symbol);
int32_t libcVxworksDlclose(void* handle);
int32_t libcVxworksDladdr(void* addr, void* info);
void* libcVxworksGmtimeR(void* timeP, void* result);
void* libcVxworksLocaltimeR(void* timeP, void* result);
int64_t libcVxworksMktime(void* tm);
int64_t libcVxworksTime(void* arg0Time);
void* libcVxworksGmtime(void* timeP);
void* libcVxworksLocaltime(void* timeP);
int64_t libcVxworksTimegm(void* tm);
double libcVxworksDifftime(int64_t time1, int64_t time0);
int32_t libcVxworksGethostname(char* name, uint64_t len);
int32_t libcVxworksUsleep(uint64_t secs);
int32_t libcVxworksPutenv(char* string);
char* libcVxworksSetlocale(int32_t category, const char* locale);
void* libcVxworksLocaleconv(void);
int32_t libcVxworksSigprocmask(int32_t how, void* set, void* oldset);
int32_t libcVxworksSigpending(void* set);
int32_t libcVxworksMkfifo(const char* path, int32_t mode);
int32_t libcVxworksFseeko(void* stream, int64_t offset, int32_t whence);
int64_t libcVxworksFtello(void* stream);
int32_t libcVxworksMkstemp(char* arg0Template);
char* libcVxworksTmpnam(char* ptr);
void libcVxworksOpenlog(const char* ident, int32_t logopt, int32_t facility);
void libcVxworksCloselog(void);
int32_t libcVxworksSetlogmask(int32_t maskpri);
void libcVxworksSyslog(int32_t priority, const char* message, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcVxworksGetline(void* lineptr, void* n, void* stream);
int32_t libcVxworksTcsetattr(int32_t fd, int32_t optionalActions, void* termios);
int32_t libcVxworksTcgetattr(int32_t fd, void* termios);
int32_t libcVxworksTcsendbreak(int32_t fd, int32_t duration);
uint64_t libcVxworksConfstr(int32_t name, char* buf, uint64_t len);
int32_t libcVxworksFnmatch(const char* pattern, const char* name, int32_t flags);
int32_t libcVxworksSymlinkat(const char* target, int32_t newdirfd, const char* linkpath);
int32_t libcVxworksFchmodat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcVxworksUtime(const char* file, void* buf);
void* libcVxworksMemalign(uint64_t blockSize, uint64_t sizeArg);
char* libcVxworksGetcwd(char* buf, uint64_t size);
int32_t libcVxworksChdir(const char* attr);
int32_t libcVxworksPthreadMutexattrInit(void* attr);
int32_t libcVxworksPthreadMutexattrDestroy(void* attr);
int32_t libcVxworksPthreadMutexattrSettype(void* pAttr, int32_t pType);
int32_t libcVxworksPthreadMutexInit(void* mutex, void* attr);
int32_t libcVxworksPthreadMutexDestroy(void* mutex);
int32_t libcVxworksPthreadMutexLock(void* mutex);
int32_t libcVxworksPthreadMutexTrylock(void* mutex);
int32_t libcVxworksPthreadMutexTimedlock(void* attr, void* spec);
int32_t libcVxworksPthreadMutexUnlock(void* mutex);
int32_t libcVxworksPthreadAttrSetname(void* pAttr, char* name);
int32_t libcVxworksPthreadAttrSetstacksize(void* attr, uint64_t stacksize);
int32_t libcVxworksPthreadAttrGetstacksize(void* attr, void* size);
int32_t libcVxworksPthreadAttrInit(void* attr);
int32_t libcVxworksPthreadCreate(void* pThread, void* pAttr, void* startRoutine, void* value);
int32_t libcVxworksPthreadSetschedparam(uint64_t native, int32_t policy, void* param);
int32_t libcVxworksPthreadGetschedparam(uint64_t native, void* policy, void* param);
int32_t libcVxworksPthreadAttrSetinheritsched(void* attr, int32_t inheritsched);
int32_t libcVxworksPthreadAttrSetschedpolicy(void* attr, int32_t policy);
int32_t libcVxworksPthreadAttrDestroy(void* thread);
int32_t libcVxworksPthreadDetach(uint64_t thread);
int32_t libcVxworksPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcVxworksFstat(int32_t fildes, void* buf);
int32_t libcVxworksLstat(const char* path, void* buf);
int32_t libcVxworksFtruncate(int32_t fd, int64_t length);
int32_t libcVxworksReaddirR(void* pDir, void* entry, void* result);
void* libcVxworksReaddir(void* pDir);
int32_t libcVxworksOpen(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksPoll(void* fds, uint32_t nfds, int32_t timeout);
int32_t libcVxworksPthreadCondattrInit(void* attr);
int32_t libcVxworksPthreadCondattrDestroy(void* attr);
int32_t libcVxworksPthreadCondattrGetclock(void* pAttr, void* pClockId);
int32_t libcVxworksPthreadCondattrSetclock(void* pAttr, int32_t clockId);
int32_t libcVxworksPthreadCondInit(void* cond, void* attr);
int32_t libcVxworksPthreadCondDestroy(void* cond);
int32_t libcVxworksPthreadCondSignal(void* cond);
int32_t libcVxworksPthreadCondBroadcast(void* cond);
int32_t libcVxworksPthreadCondWait(void* cond, void* mutex);
int32_t libcVxworksPthreadRwlockattrInit(void* attr);
int32_t libcVxworksPthreadRwlockattrDestroy(void* attr);
int32_t libcVxworksPthreadRwlockattrSetmaxreaders(void* attr, uint32_t attr2);
int32_t libcVxworksPthreadRwlockInit(void* attr, void* host);
int32_t libcVxworksPthreadRwlockDestroy(void* attr);
int32_t libcVxworksPthreadRwlockRdlock(void* attr);
int32_t libcVxworksPthreadRwlockTryrdlock(void* attr);
int32_t libcVxworksPthreadRwlockTimedrdlock(void* attr, void* host);
int32_t libcVxworksPthreadRwlockWrlock(void* attr);
int32_t libcVxworksPthreadRwlockTrywrlock(void* attr);
int32_t libcVxworksPthreadRwlockTimedwrlock(void* attr, void* host);
int32_t libcVxworksPthreadRwlockUnlock(void* attr);
int32_t libcVxworksPthreadKeyCreate(void* key, void* dtor);
int32_t libcVxworksPthreadKeyDelete(uint64_t key);
int32_t libcVxworksPthreadSetspecific(uint64_t key, void* value);
void* libcVxworksPthreadGetspecific(uint64_t key);
int32_t libcVxworksPthreadCondTimedwait(void* cond, void* mutex, void* abstime);
int32_t libcVxworksPthreadAttrGetname(void* attr, void* name);
int32_t libcVxworksPthreadJoin(uint64_t thread, void* status);
uint64_t libcVxworksPthreadSelf(void);
int32_t libcVxworksClockGettime(int32_t clockId, void* tp);
int32_t libcVxworksClockSettime(int32_t clockId, void* tp);
int32_t libcVxworksClockGetres(int32_t clockId, void* res);
int32_t libcVxworksClockNanosleep(int32_t clockId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcVxworksNanosleep(void* rqtp, void* rmtp);
int32_t libcVxworksAccept(int32_t s, void* addr, void* addrlen);
int32_t libcVxworksBind(int32_t fd, void* addr, uint32_t len);
int32_t libcVxworksConnect(int32_t s, void* name, uint32_t namelen);
int32_t libcVxworksGetpeername(int32_t s, void* name, void* namelen);
int32_t libcVxworksGetsockname(int32_t arg0Socket, void* address, void* addressLen);
int32_t libcVxworksGetsockopt(int32_t sockfd, int32_t level, int32_t optname, void* optval, void* optlen);
int32_t libcVxworksListen(int32_t arg0Socket, int32_t backlog);
int64_t libcVxworksRecv(int32_t s, void* buf, uint64_t bufLen, int32_t flags);
int64_t libcVxworksRecvfrom(int32_t s, void* buf, uint64_t bufLen, int32_t flags, void* from, void* pFromLen);
int64_t libcVxworksRecvmsg(int32_t arg0Socket, void* mp, int32_t flags);
int64_t libcVxworksSend(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags);
int64_t libcVxworksSendmsg(int32_t arg0Socket, void* mp, int32_t flags);
int64_t libcVxworksSendto(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, uint32_t addrlen);
int32_t libcVxworksSetsockopt(int32_t arg0Socket, int32_t level, int32_t name, void* value, uint32_t optionLen);
int32_t libcVxworksShutdown(int32_t s, int32_t how);
int32_t libcVxworksSocket(int32_t domain, int32_t type, int32_t protocol);
int32_t libcVxworksIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksFcntl(int32_t fd, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
char* libcVxworksGaiStrerror(int32_t errcode);
int32_t libcVxworksClose(int32_t fd);
int64_t libcVxworksRead(int32_t fd, void* buf, uint64_t count);
int64_t libcVxworksWrite(int32_t fd, void* buf, uint64_t count);
int32_t libcVxworksIsatty(int32_t fd);
int32_t libcVxworksDup(int32_t src);
int32_t libcVxworksDup2(int32_t src, int32_t dst);
int32_t libcVxworksPipe(void* fds);
int32_t libcVxworksUnlink(const char* pathname);
int64_t libcVxworksLseek(int32_t fd, int64_t offset, int32_t whence);
int32_t libcVxworksGetaddrinfo(const char* node, const char* service, void* hints, void* res);
void libcVxworksFreeaddrinfo(void* res);
uint64_t libcVxworksSignal(int32_t signum, uint64_t handler);
int32_t libcVxworksGetpid(void);
int32_t libcVxworksGetppid(void);
int32_t libcVxworksSetpgid(int32_t pid, int32_t pgid);
int32_t libcVxworksWaitpid(int32_t pid, void* status, int32_t options);
int64_t libcVxworksSysconf(int32_t attr);
int32_t libcVxworksSetenv(const char* envVarName, const char* envVarValue, int32_t overwrite);
int32_t libcVxworksUnsetenv(const char* envVarName);
char* libcVxworksRealpath(const char* fileName, char* resolvedName);
int32_t libcVxworksLink(const char* src, const char* dst);
int64_t libcVxworksReadlink(const char* path, char* buf, uint64_t bufsize);
int32_t libcVxworksSymlink(const char* path1, const char* path2);
void* libcVxworksOpendir(const char* name);
int32_t libcVxworksRmdir(const char* path);
int32_t libcVxworksMkdir(const char* dirName, int32_t mode);
int32_t libcVxworksChmod(const char* path, int32_t mode);
int32_t libcVxworksFchmod(int32_t attr1, int32_t attr2);
int32_t libcVxworksFsync(int32_t fd);
int32_t libcVxworksClosedir(void* ptr);
int32_t libcVxworksSchedGetPriorityMax(int32_t policy);
int32_t libcVxworksSchedGetPriorityMin(int32_t policy);
int32_t libcVxworksSchedSetparam(int32_t pid, void* param);
int32_t libcVxworksSchedGetparam(int32_t pid, void* param);
int32_t libcVxworksSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcVxworksSchedGetscheduler(int32_t pid);
int32_t libcVxworksSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcVxworksSchedYield(void);
int32_t libcVxworksErrnoSet(int32_t err);
int32_t libcVxworksErrnoGet(void);
int32_t libcVxworksSetgid(uint16_t gid);
uint16_t libcVxworksGetgid(void);
int32_t libcVxworksSetuid(uint16_t uid);
uint16_t libcVxworksGetuid(void);
int32_t libcVxworksSigemptyset(void* set);
int32_t libcVxworksSigfillset(void* set);
int32_t libcVxworksSigdelset(void* set, int32_t signum);
int32_t libcVxworksSigismember(void* set, int32_t signum);
int32_t libcVxworksPthreadSigmask(int32_t how, void* set, void* oset);
int32_t libcVxworksKill(int32_t pid, int32_t signo);
int32_t libcVxworksSigqueue(int32_t pid, int32_t signo, void* value);
int32_t libcVxworksTaskKill(int32_t taskId, int32_t signo);
int32_t libcVxworksRaise(int32_t signo);
int32_t libcVxworksTaskIdSelf(void);
int32_t libcVxworksTaskDelay(uint32_t ticks);
int32_t libcVxworksTaskNameSet(int32_t taskId, char* taskName);
int32_t libcVxworksTaskNameGet(int32_t taskId, char* bufName, uint64_t bufsize);
int32_t libcVxworksRtpInfoGet(int32_t rtpId, void* rtpStruct);
int32_t libcVxworksRtpSpawn(const char* pubrtpFileName, void* argv, void* envp, int32_t priority, uint64_t uStackSize, int32_t options, int32_t taskOptions);
int32_t libcVxworksPathIsAbsolute(const char* filepath, void* pNameTail);
int64_t libcVxworksWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcVxworksReadv(int32_t fd, void* iov, int32_t iovcnt);
int32_t libcVxworksRandBytes(void* buf, int32_t length);
int32_t libcVxworksRandABytes(void* buf, int32_t length);
int32_t libcVxworksRandUBytes(void* buf, int32_t length);
int32_t libcVxworksRandSecure(void);
int32_t libcVxworksMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcVxworksMqClose(int32_t mqd);
int32_t libcVxworksMqUnlink(const char* name);
int64_t libcVxworksMqReceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int64_t libcVxworksMqTimedreceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcVxworksMqSend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcVxworksMqTimedsend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcVxworksMqGetattr(int32_t mqd, void* attr);
int32_t libcVxworksMqSetattr(int32_t mqd, void* newattr, void* oldattr);
uint32_t libcVxworksVxCpuEnabledGet(void);
uint32_t libcVxworksVxCpuConfiguredGet(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_VXWORKS_VXWORKS_WRAPPER_H */
