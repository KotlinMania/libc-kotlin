#ifndef LIBC_FUCHSIA_FUCHSIA_WRAPPER_H
#define LIBC_FUCHSIA_FUCHSIA_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Group {
    void* grName;
    void* grPasswd;
    uint32_t grGid;
    void* grMem;
} km_c_Group_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Group_t) == 32, "km_c_Group_t size mismatch");
_Static_assert(offsetof(km_c_Group_t, grName) == 0, "km_c_Group_t.grName offset mismatch");
_Static_assert(offsetof(km_c_Group_t, grPasswd) == 8, "km_c_Group_t.grPasswd offset mismatch");
_Static_assert(offsetof(km_c_Group_t, grGid) == 16, "km_c_Group_t.grGid offset mismatch");
_Static_assert(offsetof(km_c_Group_t, grMem) == 24, "km_c_Group_t.grMem offset mismatch");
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

typedef struct km_c_Timeval {
    int64_t tvSec;
    int64_t tvUsec;
} km_c_Timeval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval_t) == 16, "km_c_Timeval_t size mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvSec) == 0, "km_c_Timeval_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvUsec) == 8, "km_c_Timeval_t.tvUsec offset mismatch");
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

typedef struct km_c_Rlimit {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit_t) == 16, "km_c_Rlimit_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit_t, rlimCur) == 0, "km_c_Rlimit_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit_t, rlimMax) == 8, "km_c_Rlimit_t.rlimMax offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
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

typedef struct km_c_Iovec {
    void* iovBase;
    uint64_t iovLen;
} km_c_Iovec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Iovec_t) == 16, "km_c_Iovec_t size mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovBase) == 0, "km_c_Iovec_t.iovBase offset mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovLen) == 8, "km_c_Iovec_t.iovLen offset mismatch");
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

typedef struct km_c_Linger {
    int32_t lOnoff;
    int32_t lLinger;
} km_c_Linger_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Linger_t) == 8, "km_c_Linger_t size mismatch");
_Static_assert(offsetof(km_c_Linger_t, lOnoff) == 0, "km_c_Linger_t.lOnoff offset mismatch");
_Static_assert(offsetof(km_c_Linger_t, lLinger) == 4, "km_c_Linger_t.lLinger offset mismatch");
#endif

typedef struct km_c_Sigval {
    void* sivalPtr;
} km_c_Sigval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sigval_t) == 8, "km_c_Sigval_t size mismatch");
_Static_assert(offsetof(km_c_Sigval_t, sivalPtr) == 0, "km_c_Sigval_t.sivalPtr offset mismatch");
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

typedef struct km_c_Ucred {
    int32_t pid;
    uint32_t uid;
    uint32_t gid;
} km_c_Ucred_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ucred_t) == 12, "km_c_Ucred_t size mismatch");
_Static_assert(offsetof(km_c_Ucred_t, pid) == 0, "km_c_Ucred_t.pid offset mismatch");
_Static_assert(offsetof(km_c_Ucred_t, uid) == 4, "km_c_Ucred_t.uid offset mismatch");
_Static_assert(offsetof(km_c_Ucred_t, gid) == 8, "km_c_Ucred_t.gid offset mismatch");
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

typedef struct km_c_EpollEvent {
    uint32_t events;
    uint64_t u64;
} km_c_EpollEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_EpollEvent_t) == 16, "km_c_EpollEvent_t size mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, events) == 0, "km_c_EpollEvent_t.events offset mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, u64) == 8, "km_c_EpollEvent_t.u64 offset mismatch");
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

typedef struct km_c_Rlimit64 {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit64_t) == 16, "km_c_Rlimit64_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimCur) == 0, "km_c_Rlimit64_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimMax) == 8, "km_c_Rlimit64_t.rlimMax offset mismatch");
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

typedef struct km_c_Dqblk {
    uint64_t dqbBhardlimit;
    uint64_t dqbBsoftlimit;
    uint64_t dqbCurspace;
    uint64_t dqbIhardlimit;
    uint64_t dqbIsoftlimit;
    uint64_t dqbCurinodes;
    uint64_t dqbBtime;
    uint64_t dqbItime;
    uint32_t dqbValid;
} km_c_Dqblk_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Dqblk_t) == 72, "km_c_Dqblk_t size mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBhardlimit) == 0, "km_c_Dqblk_t.dqbBhardlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBsoftlimit) == 8, "km_c_Dqblk_t.dqbBsoftlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbCurspace) == 16, "km_c_Dqblk_t.dqbCurspace offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbIhardlimit) == 24, "km_c_Dqblk_t.dqbIhardlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbIsoftlimit) == 32, "km_c_Dqblk_t.dqbIsoftlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbCurinodes) == 40, "km_c_Dqblk_t.dqbCurinodes offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBtime) == 48, "km_c_Dqblk_t.dqbBtime offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbItime) == 56, "km_c_Dqblk_t.dqbItime offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbValid) == 64, "km_c_Dqblk_t.dqbValid offset mismatch");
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

typedef struct km_c_InputId {
    uint16_t bustype;
    uint16_t vendor;
    uint16_t product;
    uint16_t version;
} km_c_InputId_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InputId_t) == 8, "km_c_InputId_t size mismatch");
_Static_assert(offsetof(km_c_InputId_t, bustype) == 0, "km_c_InputId_t.bustype offset mismatch");
_Static_assert(offsetof(km_c_InputId_t, vendor) == 2, "km_c_InputId_t.vendor offset mismatch");
_Static_assert(offsetof(km_c_InputId_t, product) == 4, "km_c_InputId_t.product offset mismatch");
_Static_assert(offsetof(km_c_InputId_t, version) == 6, "km_c_InputId_t.version offset mismatch");
#endif

typedef struct km_c_InputAbsinfo {
    int32_t value;
    int32_t minimum;
    int32_t maximum;
    int32_t fuzz;
    int32_t flat;
    int32_t resolution;
} km_c_InputAbsinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InputAbsinfo_t) == 24, "km_c_InputAbsinfo_t size mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, value) == 0, "km_c_InputAbsinfo_t.value offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, minimum) == 4, "km_c_InputAbsinfo_t.minimum offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, maximum) == 8, "km_c_InputAbsinfo_t.maximum offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, fuzz) == 12, "km_c_InputAbsinfo_t.fuzz offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, flat) == 16, "km_c_InputAbsinfo_t.flat offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, resolution) == 20, "km_c_InputAbsinfo_t.resolution offset mismatch");
#endif

typedef struct km_c_InputMask {
    uint32_t type;
    uint32_t codesSize;
    uint64_t codesPtr;
} km_c_InputMask_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InputMask_t) == 16, "km_c_InputMask_t size mismatch");
_Static_assert(offsetof(km_c_InputMask_t, type) == 0, "km_c_InputMask_t.type offset mismatch");
_Static_assert(offsetof(km_c_InputMask_t, codesSize) == 4, "km_c_InputMask_t.codesSize offset mismatch");
_Static_assert(offsetof(km_c_InputMask_t, codesPtr) == 8, "km_c_InputMask_t.codesPtr offset mismatch");
#endif

typedef struct km_c_FfReplay {
    uint16_t length;
    uint16_t delay;
} km_c_FfReplay_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfReplay_t) == 4, "km_c_FfReplay_t size mismatch");
_Static_assert(offsetof(km_c_FfReplay_t, length) == 0, "km_c_FfReplay_t.length offset mismatch");
_Static_assert(offsetof(km_c_FfReplay_t, delay) == 2, "km_c_FfReplay_t.delay offset mismatch");
#endif

typedef struct km_c_FfTrigger {
    uint16_t button;
    uint16_t interval;
} km_c_FfTrigger_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfTrigger_t) == 4, "km_c_FfTrigger_t size mismatch");
_Static_assert(offsetof(km_c_FfTrigger_t, button) == 0, "km_c_FfTrigger_t.button offset mismatch");
_Static_assert(offsetof(km_c_FfTrigger_t, interval) == 2, "km_c_FfTrigger_t.interval offset mismatch");
#endif

typedef struct km_c_FfEnvelope {
    uint16_t attackLength;
    uint16_t attackLevel;
    uint16_t fadeLength;
    uint16_t fadeLevel;
} km_c_FfEnvelope_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfEnvelope_t) == 8, "km_c_FfEnvelope_t size mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, attackLength) == 0, "km_c_FfEnvelope_t.attackLength offset mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, attackLevel) == 2, "km_c_FfEnvelope_t.attackLevel offset mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, fadeLength) == 4, "km_c_FfEnvelope_t.fadeLength offset mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, fadeLevel) == 6, "km_c_FfEnvelope_t.fadeLevel offset mismatch");
#endif

typedef struct km_c_FfConditionEffect {
    uint16_t rightSaturation;
    uint16_t leftSaturation;
    int16_t rightCoeff;
    int16_t leftCoeff;
    uint16_t deadband;
    int16_t center;
} km_c_FfConditionEffect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfConditionEffect_t) == 12, "km_c_FfConditionEffect_t size mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, rightSaturation) == 0, "km_c_FfConditionEffect_t.rightSaturation offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, leftSaturation) == 2, "km_c_FfConditionEffect_t.leftSaturation offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, rightCoeff) == 4, "km_c_FfConditionEffect_t.rightCoeff offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, leftCoeff) == 6, "km_c_FfConditionEffect_t.leftCoeff offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, deadband) == 8, "km_c_FfConditionEffect_t.deadband offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, center) == 10, "km_c_FfConditionEffect_t.center offset mismatch");
#endif

typedef struct km_c_FfRumbleEffect {
    uint16_t strongMagnitude;
    uint16_t weakMagnitude;
} km_c_FfRumbleEffect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfRumbleEffect_t) == 4, "km_c_FfRumbleEffect_t size mismatch");
_Static_assert(offsetof(km_c_FfRumbleEffect_t, strongMagnitude) == 0, "km_c_FfRumbleEffect_t.strongMagnitude offset mismatch");
_Static_assert(offsetof(km_c_FfRumbleEffect_t, weakMagnitude) == 2, "km_c_FfRumbleEffect_t.weakMagnitude offset mismatch");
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

typedef struct km_c_Elf32Phdr {
    uint32_t pType;
    uint32_t pOffset;
    uint32_t pVaddr;
    uint32_t pPaddr;
    uint32_t pFilesz;
    uint32_t pMemsz;
    uint32_t pFlags;
    uint32_t pAlign;
} km_c_Elf32Phdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf32Phdr_t) == 32, "km_c_Elf32Phdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pType) == 0, "km_c_Elf32Phdr_t.pType offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pOffset) == 4, "km_c_Elf32Phdr_t.pOffset offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pVaddr) == 8, "km_c_Elf32Phdr_t.pVaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pPaddr) == 12, "km_c_Elf32Phdr_t.pPaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pFilesz) == 16, "km_c_Elf32Phdr_t.pFilesz offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pMemsz) == 20, "km_c_Elf32Phdr_t.pMemsz offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pFlags) == 24, "km_c_Elf32Phdr_t.pFlags offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pAlign) == 28, "km_c_Elf32Phdr_t.pAlign offset mismatch");
#endif

typedef struct km_c_Elf64Phdr {
    uint32_t pType;
    uint32_t pFlags;
    uint64_t pOffset;
    uint64_t pVaddr;
    uint64_t pPaddr;
    uint64_t pFilesz;
    uint64_t pMemsz;
    uint64_t pAlign;
} km_c_Elf64Phdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf64Phdr_t) == 56, "km_c_Elf64Phdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pType) == 0, "km_c_Elf64Phdr_t.pType offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pFlags) == 4, "km_c_Elf64Phdr_t.pFlags offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pOffset) == 8, "km_c_Elf64Phdr_t.pOffset offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pVaddr) == 16, "km_c_Elf64Phdr_t.pVaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pPaddr) == 24, "km_c_Elf64Phdr_t.pPaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pFilesz) == 32, "km_c_Elf64Phdr_t.pFilesz offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pMemsz) == 40, "km_c_Elf64Phdr_t.pMemsz offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pAlign) == 48, "km_c_Elf64Phdr_t.pAlign offset mismatch");
#endif

typedef struct km_c_StackT {
    void* ssSp;
    int32_t ssFlags;
    uint64_t ssSize;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 24, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 8, "km_c_StackT_t.ssFlags offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 16, "km_c_StackT_t.ssSize offset mismatch");
#endif

typedef struct km_c_Msghdr {
    void* msgName;
    uint32_t msgNamelen;
    void* msgIov;
    int32_t msgIovlen;
    int32_t pad1;
    void* msgControl;
    uint32_t msgControllen;
    uint32_t pad2;
    int32_t msgFlags;
} km_c_Msghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msghdr_t) == 56, "km_c_Msghdr_t size mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgName) == 0, "km_c_Msghdr_t.msgName offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgNamelen) == 8, "km_c_Msghdr_t.msgNamelen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIov) == 16, "km_c_Msghdr_t.msgIov offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIovlen) == 24, "km_c_Msghdr_t.msgIovlen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, pad1) == 28, "km_c_Msghdr_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControl) == 32, "km_c_Msghdr_t.msgControl offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControllen) == 40, "km_c_Msghdr_t.msgControllen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, pad2) == 44, "km_c_Msghdr_t.pad2 offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgFlags) == 48, "km_c_Msghdr_t.msgFlags offset mismatch");
#endif

typedef struct km_c_Cmsghdr {
    uint32_t cmsgLen;
    int32_t pad1;
    int32_t cmsgLevel;
    int32_t cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 16, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, pad1) == 4, "km_c_Cmsghdr_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 8, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 12, "km_c_Cmsghdr_t.cmsgType offset mismatch");
#endif

typedef struct km_c_SockaddrNl {
    uint16_t nlFamily;
    uint16_t nlPad;
    uint32_t nlPid;
    uint32_t nlGroups;
} km_c_SockaddrNl_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrNl_t) == 12, "km_c_SockaddrNl_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrNl_t, nlFamily) == 0, "km_c_SockaddrNl_t.nlFamily offset mismatch");
_Static_assert(offsetof(km_c_SockaddrNl_t, nlPad) == 2, "km_c_SockaddrNl_t.nlPad offset mismatch");
_Static_assert(offsetof(km_c_SockaddrNl_t, nlPid) == 4, "km_c_SockaddrNl_t.nlPid offset mismatch");
_Static_assert(offsetof(km_c_SockaddrNl_t, nlGroups) == 8, "km_c_SockaddrNl_t.nlGroups offset mismatch");
#endif

int32_t libcFuchsiaIsalnum(int32_t c);
int32_t libcFuchsiaIsalpha(int32_t c);
int32_t libcFuchsiaIscntrl(int32_t c);
int32_t libcFuchsiaIsdigit(int32_t c);
int32_t libcFuchsiaIsgraph(int32_t c);
int32_t libcFuchsiaIslower(int32_t c);
int32_t libcFuchsiaIsprint(int32_t c);
int32_t libcFuchsiaIspunct(int32_t c);
int32_t libcFuchsiaIsspace(int32_t c);
int32_t libcFuchsiaIsupper(int32_t c);
int32_t libcFuchsiaIsxdigit(int32_t c);
int32_t libcFuchsiaIsblank(int32_t c);
int32_t libcFuchsiaTolower(int32_t c);
int32_t libcFuchsiaToupper(int32_t c);
void* libcFuchsiaFopen(const char* filename, const char* mode);
void* libcFuchsiaFreopen(const char* filename, const char* mode, void* file);
int32_t libcFuchsiaFflush(void* file);
int32_t libcFuchsiaFclose(void* file);
int32_t libcFuchsiaRemove(const char* filename);
int32_t libcFuchsiaRename(const char* oldname, const char* newname);
void* libcFuchsiaTmpfile(void);
int32_t libcFuchsiaSetvbuf(void* stream, char* buffer, int32_t mode, uint64_t size);
void libcFuchsiaSetbuf(void* stream, char* buf);
int32_t libcFuchsiaGetchar(void);
int32_t libcFuchsiaPutchar(int32_t c);
int32_t libcFuchsiaFgetc(void* stream);
char* libcFuchsiaFgets(char* buf, int32_t n, void* stream);
int32_t libcFuchsiaFputc(int32_t c, void* stream);
int32_t libcFuchsiaFputs(const char* s, void* stream);
int32_t libcFuchsiaPuts(const char* s);
int32_t libcFuchsiaUngetc(int32_t c, void* stream);
uint64_t libcFuchsiaFread(void* ptr, uint64_t size, uint64_t nobj, void* stream);
uint64_t libcFuchsiaFwrite(void* ptr, uint64_t size, uint64_t nobj, void* stream);
int32_t libcFuchsiaFseek(void* stream, int64_t offset, int32_t whence);
int64_t libcFuchsiaFtell(void* stream);
void libcFuchsiaRewind(void* stream);
int32_t libcFuchsiaFgetpos(void* stream, void* ptr);
int32_t libcFuchsiaFsetpos(void* stream, void* ptr);
int32_t libcFuchsiaFeof(void* stream);
int32_t libcFuchsiaFerror(void* stream);
void libcFuchsiaPerror(const char* s);
double libcFuchsiaAtof(const char* s);
int32_t libcFuchsiaAtoi(const char* s);
int64_t libcFuchsiaAtol(const char* s);
int64_t libcFuchsiaAtoll(const char* s);
double libcFuchsiaStrtod(const char* s, void* endp);
float libcFuchsiaStrtof(const char* s, void* endp);
int64_t libcFuchsiaStrtol(const char* s, void* endp, int32_t base);
int64_t libcFuchsiaStrtoll(const char* s, void* endp, int32_t base);
uint64_t libcFuchsiaStrtoul(const char* s, void* endp, int32_t base);
uint64_t libcFuchsiaStrtoull(const char* s, void* endp, int32_t base);
void* libcFuchsiaCalloc(uint64_t nobj, uint64_t size);
void* libcFuchsiaMalloc(uint64_t size);
void* libcFuchsiaRealloc(void* p, uint64_t size);
void libcFuchsiaFree(void* p);
void libcFuchsiaAbort(void);
void libcFuchsiaExit(int32_t status);
int32_t libcFuchsiaAtexit(void* cb);
int32_t libcFuchsiaSystem(const char* s);
char* libcFuchsiaGetenv(const char* s);
char* libcFuchsiaStrcpy(char* dst, const char* src);
char* libcFuchsiaStrncpy(char* dst, const char* src, uint64_t n);
char* libcFuchsiaStrcat(char* s, const char* ct);
char* libcFuchsiaStrncat(char* s, const char* ct, uint64_t n);
int32_t libcFuchsiaStrcmp(const char* cs, const char* ct);
int32_t libcFuchsiaStrncmp(const char* cs, const char* ct, uint64_t n);
int32_t libcFuchsiaStrcoll(const char* cs, const char* ct);
char* libcFuchsiaStrchr(const char* cs, int32_t c);
char* libcFuchsiaStrrchr(const char* cs, int32_t c);
uint64_t libcFuchsiaStrspn(const char* cs, const char* ct);
uint64_t libcFuchsiaStrcspn(const char* cs, const char* ct);
char* libcFuchsiaStrdup(const char* cs);
char* libcFuchsiaStrpbrk(const char* cs, const char* ct);
char* libcFuchsiaStrstr(const char* cs, const char* ct);
uint64_t libcFuchsiaStrlen(const char* cs);
uint64_t libcFuchsiaStrnlen(const char* cs, uint64_t maxlen);
char* libcFuchsiaStrerror(int32_t n);
char* libcFuchsiaStrtok(char* s, const char* t);
uint64_t libcFuchsiaStrxfrm(char* s, const char* ct, uint64_t n);
uint64_t libcFuchsiaWcslen(void* buf);
uint64_t libcFuchsiaWcstombs(char* dest, void* src, uint64_t n);
void* libcFuchsiaMemchr(void* cx, int32_t c, uint64_t n);
void* libcFuchsiaWmemchr(void* cx, uint32_t c, uint64_t n);
int32_t libcFuchsiaMemcmp(void* cx, void* ct, uint64_t n);
void* libcFuchsiaMemcpy(void* dest, void* src, uint64_t n);
void* libcFuchsiaMemmove(void* dest, void* src, uint64_t n);
void* libcFuchsiaMemset(void* dest, int32_t c, uint64_t n);
int32_t libcFuchsiaAbs(int32_t i);
int64_t libcFuchsiaLabs(int64_t i);
int32_t libcFuchsiaRand(void);
void libcFuchsiaSrand(uint32_t seed);
void* libcFuchsiaGetpwnam(const char* name);
void* libcFuchsiaGetpwuid(uint32_t uid);
int32_t libcFuchsiaFprintf(void* stream, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaPrintf(const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaSnprintf(char* s, uint64_t n, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaSprintf(char* s, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaFscanf(void* stream, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaScanf(const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaSscanf(const char* s, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaGetcharUnlocked(void);
int32_t libcFuchsiaPutcharUnlocked(int32_t c);
int32_t libcFuchsiaSocket(int32_t domain, int32_t ty, int32_t protocol);
int32_t libcFuchsiaConnect(int32_t arg0Socket, void* address, uint32_t len);
int32_t libcFuchsiaListen(int32_t arg0Socket, int32_t backlog);
int32_t libcFuchsiaAccept(int32_t arg0Socket, void* address, void* addressLen);
int32_t libcFuchsiaGetpeername(int32_t arg0Socket, void* address, void* addressLen);
int32_t libcFuchsiaGetsockname(int32_t arg0Socket, void* address, void* addressLen);
int32_t libcFuchsiaSetsockopt(int32_t arg0Socket, int32_t level, int32_t name, void* value, uint32_t optionLen);
int32_t libcFuchsiaSocketpair(int32_t domain, int32_t type, int32_t protocol, void* socketVector);
int64_t libcFuchsiaSendto(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, uint32_t addrlen);
int32_t libcFuchsiaShutdown(int32_t arg0Socket, int32_t how);
int32_t libcFuchsiaChmod(const char* path, uint32_t mode);
int32_t libcFuchsiaFchmod(int32_t fd, uint32_t mode);
int32_t libcFuchsiaFstat(int32_t fildes, void* buf);
int32_t libcFuchsiaMkdir(const char* path, uint32_t mode);
int32_t libcFuchsiaStat(const char* path, void* buf);
int32_t libcFuchsiaPclose(void* stream);
void* libcFuchsiaFdopen(int32_t fd, const char* mode);
int32_t libcFuchsiaFileno(void* stream);
int32_t libcFuchsiaOpen(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaCreat(const char* path, uint32_t mode);
int32_t libcFuchsiaFcntl(int32_t fd, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcFuchsiaOpendir(const char* dirname);
void* libcFuchsiaReaddir(void* dirp);
int32_t libcFuchsiaReaddirR(void* dirp, void* entry, void* result);
int32_t libcFuchsiaClosedir(void* dirp);
void libcFuchsiaRewinddir(void* dirp);
int32_t libcFuchsiaOpenat(int32_t dirfd, const char* pathname, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaFchmodat(int32_t dirfd, const char* pathname, uint32_t mode, int32_t flags);
int32_t libcFuchsiaFchown(int32_t fd, uint32_t owner, uint32_t group);
int32_t libcFuchsiaFchownat(int32_t dirfd, const char* pathname, uint32_t owner, uint32_t group, int32_t flags);
int32_t libcFuchsiaFstatat(int32_t dirfd, const char* pathname, void* buf, int32_t flags);
int32_t libcFuchsiaLinkat(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, int32_t flags);
int32_t libcFuchsiaMkdirat(int32_t dirfd, const char* pathname, uint32_t mode);
int64_t libcFuchsiaReadlinkat(int32_t dirfd, const char* pathname, char* buf, uint64_t bufsiz);
int32_t libcFuchsiaRenameat(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath);
int32_t libcFuchsiaSymlinkat(const char* target, int32_t newdirfd, const char* linkpath);
int32_t libcFuchsiaUnlinkat(int32_t dirfd, const char* pathname, int32_t flags);
int32_t libcFuchsiaAccess(const char* path, int32_t amode);
uint32_t libcFuchsiaAlarm(uint32_t seconds);
int32_t libcFuchsiaChdir(const char* dir);
int32_t libcFuchsiaChown(const char* path, uint32_t uid, uint32_t gid);
int32_t libcFuchsiaLchown(const char* path, uint32_t uid, uint32_t gid);
int32_t libcFuchsiaClose(int32_t fd);
int32_t libcFuchsiaDup(int32_t fd);
int32_t libcFuchsiaDup2(int32_t src, int32_t dst);
int32_t libcFuchsiaExecl(const char* path, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaExecle(const char* path, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaExeclp(const char* file, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaExecv(const char* prog, void* argv);
int32_t libcFuchsiaExecve(const char* prog, void* argv, void* envp);
int32_t libcFuchsiaExecvp(const char* c, void* argv);
int32_t libcFuchsiaFork(void);
int64_t libcFuchsiaFpathconf(int32_t filedes, int32_t name);
char* libcFuchsiaGetcwd(char* buf, uint64_t size);
uint32_t libcFuchsiaGetegid(void);
uint32_t libcFuchsiaGeteuid(void);
uint32_t libcFuchsiaGetgid(void);
int32_t libcFuchsiaGetgroups(int32_t ngroupsMax, void* groups);
char* libcFuchsiaGetlogin(void);
int32_t libcFuchsiaGetopt(int32_t argc, void* argv, const char* optstr);
int32_t libcFuchsiaGetpgid(int32_t pid);
int32_t libcFuchsiaGetpgrp(void);
int32_t libcFuchsiaGetpid(void);
int32_t libcFuchsiaGetppid(void);
uint32_t libcFuchsiaGetuid(void);
int32_t libcFuchsiaIsatty(int32_t fd);
int32_t libcFuchsiaLink(const char* src, const char* dst);
int64_t libcFuchsiaLseek(int32_t fd, int64_t offset, int32_t whence);
int64_t libcFuchsiaPathconf(const char* path, int32_t name);
int32_t libcFuchsiaPause(void);
int32_t libcFuchsiaPipe(void* fds);
int32_t libcFuchsiaPosixMemalign(void* memptr, uint64_t align, uint64_t size);
int64_t libcFuchsiaRead(int32_t fd, void* buf, uint64_t count);
int32_t libcFuchsiaRmdir(const char* path);
int32_t libcFuchsiaSeteuid(uint32_t uid);
int32_t libcFuchsiaSetegid(uint32_t gid);
int32_t libcFuchsiaSetgid(uint32_t gid);
int32_t libcFuchsiaSetpgid(int32_t pid, int32_t pgid);
int32_t libcFuchsiaSetsid(void);
int32_t libcFuchsiaSetuid(uint32_t uid);
uint32_t libcFuchsiaSleep(uint32_t secs);
int32_t libcFuchsiaNanosleep(void* rqtp, void* rmtp);
int32_t libcFuchsiaTcgetpgrp(int32_t fd);
int32_t libcFuchsiaTcsetpgrp(int32_t fd, int32_t pgrp);
char* libcFuchsiaTtyname(int32_t fd);
int32_t libcFuchsiaUnlink(const char* c);
int32_t libcFuchsiaWait(void* status);
int32_t libcFuchsiaWaitpid(int32_t pid, void* status, int32_t options);
int64_t libcFuchsiaWrite(int32_t fd, void* buf, uint64_t count);
int64_t libcFuchsiaPread(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcFuchsiaPwrite(int32_t fd, void* buf, uint64_t count, int64_t offset);
uint32_t libcFuchsiaUmask(uint32_t mask);
int32_t libcFuchsiaUtime(const char* file, void* buf);
int32_t libcFuchsiaKill(int32_t pid, int32_t sig);
int32_t libcFuchsiaMlock(void* addr, uint64_t len);
int32_t libcFuchsiaMunlock(void* addr, uint64_t len);
int32_t libcFuchsiaMlockall(int32_t flags);
int32_t libcFuchsiaMunlockall(void);
void* libcFuchsiaMmap(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
int32_t libcFuchsiaMunmap(void* addr, uint64_t len);
uint32_t libcFuchsiaIfNametoindex(const char* ifname);
char* libcFuchsiaIfIndextoname(uint32_t ifindex, char* ifname);
int32_t libcFuchsiaLstat(const char* path, void* buf);
int32_t libcFuchsiaFsync(int32_t fd);
int32_t libcFuchsiaSetenv(const char* name, const char* val, int32_t overwrite);
int32_t libcFuchsiaUnsetenv(const char* name);
int32_t libcFuchsiaSymlink(const char* path1, const char* path2);
int32_t libcFuchsiaFtruncate(int32_t fd, int64_t length);
uint64_t libcFuchsiaSignal(int32_t signum, uint64_t handler);
char* libcFuchsiaRealpath(const char* pathname, char* resolved);
int32_t libcFuchsiaFlock(int32_t fd, int32_t operation);
int32_t libcFuchsiaGettimeofday(void* tp, void* tz);
int64_t libcFuchsiaTimes(void* buf);
uint64_t libcFuchsiaPthreadSelf(void);
int32_t libcFuchsiaPthreadJoin(uint64_t native, void* value);
void libcFuchsiaPthreadExit(void* value);
int32_t libcFuchsiaPthreadAttrInit(void* attr);
int32_t libcFuchsiaPthreadAttrDestroy(void* attr);
int32_t libcFuchsiaPthreadAttrGetstacksize(void* attr, void* stacksize);
int32_t libcFuchsiaPthreadAttrSetstacksize(void* attr, uint64_t stackSize);
int32_t libcFuchsiaPthreadAttrSetdetachstate(void* attr, int32_t state);
int32_t libcFuchsiaPthreadDetach(uint64_t thread);
int32_t libcFuchsiaSchedYield(void);
int32_t libcFuchsiaPthreadKeyCreate(void* key, void* dtor);
int32_t libcFuchsiaPthreadKeyDelete(uint32_t key);
void* libcFuchsiaPthreadGetspecific(uint32_t key);
int32_t libcFuchsiaPthreadSetspecific(uint32_t key, void* value);
int32_t libcFuchsiaPthreadMutexInit(void* lock, void* attr);
int32_t libcFuchsiaPthreadMutexDestroy(void* lock);
int32_t libcFuchsiaPthreadMutexLock(void* lock);
int32_t libcFuchsiaPthreadMutexTrylock(void* lock);
int32_t libcFuchsiaPthreadMutexUnlock(void* lock);
int32_t libcFuchsiaPthreadMutexattrInit(void* attr);
int32_t libcFuchsiaPthreadMutexattrDestroy(void* attr);
int32_t libcFuchsiaPthreadMutexattrSettype(void* attr, int32_t type);
int32_t libcFuchsiaPthreadCondInit(void* cond, void* attr);
int32_t libcFuchsiaPthreadCondWait(void* cond, void* lock);
int32_t libcFuchsiaPthreadCondTimedwait(void* cond, void* lock, void* abstime);
int32_t libcFuchsiaPthreadCondSignal(void* cond);
int32_t libcFuchsiaPthreadCondBroadcast(void* cond);
int32_t libcFuchsiaPthreadCondDestroy(void* cond);
int32_t libcFuchsiaPthreadCondattrInit(void* attr);
int32_t libcFuchsiaPthreadCondattrDestroy(void* attr);
int32_t libcFuchsiaPthreadRwlockInit(void* lock, void* attr);
int32_t libcFuchsiaPthreadRwlockDestroy(void* lock);
int32_t libcFuchsiaPthreadRwlockRdlock(void* lock);
int32_t libcFuchsiaPthreadRwlockTryrdlock(void* lock);
int32_t libcFuchsiaPthreadRwlockWrlock(void* lock);
int32_t libcFuchsiaPthreadRwlockTrywrlock(void* lock);
int32_t libcFuchsiaPthreadRwlockUnlock(void* lock);
int32_t libcFuchsiaPthreadRwlockattrInit(void* attr);
int32_t libcFuchsiaPthreadRwlockattrDestroy(void* attr);
int32_t libcFuchsiaPthreadGetnameNp(uint64_t thread, char* name, uint64_t len);
int32_t libcFuchsiaPthreadSetnameNp(uint64_t thread, const char* name);
int32_t libcFuchsiaStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcFuchsiaGetsockopt(int32_t sockfd, int32_t level, int32_t optname, void* optval, void* optlen);
int32_t libcFuchsiaRaise(int32_t signum);
int32_t libcFuchsiaSigaction(int32_t signum, void* act, void* oldact);
int32_t libcFuchsiaUtimes(const char* filename, void* times);
void* libcFuchsiaDlopen(const char* filename, int32_t flag);
char* libcFuchsiaDlerror(void);
void* libcFuchsiaDlsym(void* handle, const char* symbol);
int32_t libcFuchsiaDlclose(void* handle);
int32_t libcFuchsiaDladdr(void* addr, void* info);
int32_t libcFuchsiaGetaddrinfo(const char* node, const char* service, void* hints, void* res);
void libcFuchsiaFreeaddrinfo(void* res);
const char* libcFuchsiaGaiStrerror(int32_t errcode);
int32_t libcFuchsiaResInit(void);
void* libcFuchsiaGmtimeR(void* timeP, void* result);
void* libcFuchsiaLocaltimeR(void* timeP, void* result);
int64_t libcFuchsiaMktime(void* tm);
int64_t libcFuchsiaTime(void* arg0Time);
void* libcFuchsiaGmtime(void* timeP);
void* libcFuchsiaLocaltime(void* timeP);
int32_t libcFuchsiaMknod(const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcFuchsiaUname(void* buf);
int32_t libcFuchsiaGethostname(char* name, uint64_t len);
void* libcFuchsiaGetservbyname(const char* name, const char* proto);
void* libcFuchsiaGetprotobyname(const char* name);
void* libcFuchsiaGetprotobynumber(int32_t proto);
int32_t libcFuchsiaUsleep(uint32_t secs);
int64_t libcFuchsiaSend(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags);
int64_t libcFuchsiaRecv(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags);
int32_t libcFuchsiaPutenv(char* string);
int32_t libcFuchsiaPoll(void* fds, uint64_t nfds, int32_t timeout);
int32_t libcFuchsiaSelect(int32_t nfds, void* readfds, void* writefds, void* errorfds, void* timeout);
char* libcFuchsiaSetlocale(int32_t category, const char* locale);
void* libcFuchsiaLocaleconv(void);
int32_t libcFuchsiaSemDestroy(void* sem);
int32_t libcFuchsiaSemWait(void* sem);
int32_t libcFuchsiaSemTrywait(void* sem);
int32_t libcFuchsiaSemPost(void* sem);
int32_t libcFuchsiaSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcFuchsiaStatvfs(const char* path, void* buf);
int32_t libcFuchsiaFstatvfs(int32_t fd, void* buf);
int64_t libcFuchsiaReadlink(const char* path, char* buf, uint64_t bufsz);
int32_t libcFuchsiaSigemptyset(void* set);
int32_t libcFuchsiaSigaddset(void* set, int32_t signum);
int32_t libcFuchsiaSigfillset(void* set);
int32_t libcFuchsiaSigdelset(void* set, int32_t signum);
int32_t libcFuchsiaSigismember(void* set, int32_t signum);
int32_t libcFuchsiaSigprocmask(int32_t how, void* set, void* oldset);
int32_t libcFuchsiaSigpending(void* set);
int64_t libcFuchsiaTimegm(void* tm);
int32_t libcFuchsiaGetsid(int32_t pid);
int64_t libcFuchsiaSysconf(int32_t name);
int32_t libcFuchsiaMkfifo(const char* path, uint32_t mode);
int32_t libcFuchsiaPselect(int32_t nfds, void* readfds, void* writefds, void* errorfds, void* timeout, void* sigmask);
int32_t libcFuchsiaFseeko(void* stream, int64_t offset, int32_t whence);
int64_t libcFuchsiaFtello(void* stream);
int32_t libcFuchsiaTcdrain(int32_t fd);
uint32_t libcFuchsiaCfgetispeed(void* termios);
uint32_t libcFuchsiaCfgetospeed(void* termios);
void libcFuchsiaCfmakeraw(void* termios);
int32_t libcFuchsiaCfsetispeed(void* termios, uint32_t speed);
int32_t libcFuchsiaCfsetospeed(void* termios, uint32_t speed);
int32_t libcFuchsiaCfsetspeed(void* termios, uint32_t speed);
int32_t libcFuchsiaTcgetattr(int32_t fd, void* termios);
int32_t libcFuchsiaTcsetattr(int32_t fd, int32_t optionalActions, void* termios);
int32_t libcFuchsiaTcflow(int32_t fd, int32_t action);
int32_t libcFuchsiaTcflush(int32_t fd, int32_t action);
int32_t libcFuchsiaTcgetsid(int32_t fd);
int32_t libcFuchsiaTcsendbreak(int32_t fd, int32_t duration);
int32_t libcFuchsiaMkstemp(char* arg0Template);
char* libcFuchsiaMkdtemp(char* arg0Template);
char* libcFuchsiaTmpnam(char* ptr);
void libcFuchsiaOpenlog(const char* ident, int32_t logopt, int32_t facility);
void libcFuchsiaCloselog(void);
int32_t libcFuchsiaSetlogmask(int32_t maskpri);
void libcFuchsiaSyslog(int32_t priority, const char* message, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaGrantpt(int32_t fd);
int32_t libcFuchsiaPosixOpenpt(int32_t flags);
char* libcFuchsiaPtsname(int32_t fd);
int32_t libcFuchsiaUnlockpt(int32_t fd);
int32_t libcFuchsiaFdatasync(int32_t fd);
int32_t libcFuchsiaClockGetres(int32_t clkId, void* tp);
int32_t libcFuchsiaClockGettime(int32_t clkId, void* tp);
int32_t libcFuchsiaClockSettime(int32_t clkId, void* tp);
int32_t libcFuchsiaDirfd(void* dirp);
int32_t libcFuchsiaPthreadGetattrNp(uint64_t native, void* attr);
int32_t libcFuchsiaPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
void* libcFuchsiaMemalign(uint64_t align, uint64_t size);
int32_t libcFuchsiaSetgroups(uint64_t ngroups, void* ptr);
int32_t libcFuchsiaPipe2(void* fds, int32_t flags);
int32_t libcFuchsiaStatfs(const char* path, void* buf);
int32_t libcFuchsiaFstatfs(int32_t fd, void* buf);
void* libcFuchsiaMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcFuchsiaPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcFuchsiaFutimens(int32_t fd, void* times);
int32_t libcFuchsiaUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
void* libcFuchsiaDuplocale(void* base);
void libcFuchsiaFreelocale(void* loc);
void* libcFuchsiaNewlocale(int32_t mask, const char* locale, void* base);
void* libcFuchsiaUselocale(void* loc);
void* libcFuchsiaFdopendir(int32_t fd);
int32_t libcFuchsiaMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcFuchsiaPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcFuchsiaPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcFuchsiaAccept4(int32_t fd, void* addr, void* len, int32_t flg);
int32_t libcFuchsiaPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcFuchsiaClearenv(void);
int32_t libcFuchsiaWaitid(uint32_t idtype, uint32_t id, void* infop, int32_t options);
int32_t libcFuchsiaSetreuid(uint32_t ruid, uint32_t euid);
int32_t libcFuchsiaSetregid(uint32_t rgid, uint32_t egid);
int32_t libcFuchsiaGetresuid(void* ruid, void* euid, void* suid);
int32_t libcFuchsiaGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcFuchsiaAcct(const char* filename);
int32_t libcFuchsiaBrk(void* addr);
int32_t libcFuchsiaSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcFuchsiaSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcFuchsiaOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcFuchsiaExecvpe(const char* file, void* argv, void* envp);
int32_t libcFuchsiaFexecve(int32_t fd, void* argv, void* envp);
int32_t libcFuchsiaIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaLutimes(const char* file, void* times);
void libcFuchsiaSetpwent(void);
void libcFuchsiaEndpwent(void);
void* libcFuchsiaGetpwent(void);
int32_t libcFuchsiaShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcFuchsiaShmget(int32_t key, uint64_t size, int32_t shmflg);
void* libcFuchsiaShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcFuchsiaShmdt(void* shmaddr);
int32_t libcFuchsiaShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcFuchsiaFtok(const char* pathname, int32_t projId);
int32_t libcFuchsiaSemget(int32_t key, int32_t nsems, int32_t semflag);
int32_t libcFuchsiaSemop(int32_t semid, void* sops, uint64_t nsops);
int32_t libcFuchsiaSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaMsgctl(int32_t msqid, int32_t cmd, void* buf);
int32_t libcFuchsiaMsgget(int32_t key, int32_t msgflg);
int64_t libcFuchsiaMsgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
int32_t libcFuchsiaMsgsnd(int32_t msqid, void* msgp, uint64_t msgsz, int32_t msgflg);
int32_t libcFuchsiaMprotect(void* addr, uint64_t len, int32_t prot);
void* libcFuchsiaErrnoLocation(void);
int32_t libcFuchsiaFallocate(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcFuchsiaPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int64_t libcFuchsiaReadahead(int32_t fd, int64_t offset, uint64_t count);
int32_t libcFuchsiaSignalfd(int32_t fd, void* mask, int32_t flags);
int32_t libcFuchsiaTimerfdCreate(int32_t clockid, int32_t flags);
int32_t libcFuchsiaTimerfdGettime(int32_t fd, void* currValue);
int32_t libcFuchsiaTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
int64_t libcFuchsiaPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcFuchsiaPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcFuchsiaQuotactl(int32_t cmd, const char* special, int32_t id, char* data);
int32_t libcFuchsiaDup3(int32_t oldfd, int32_t newfd, int32_t flags);
int32_t libcFuchsiaMkostemp(char* arg0Template, int32_t flags);
int32_t libcFuchsiaMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcFuchsiaSigtimedwait(void* set, void* info, void* timeout);
int32_t libcFuchsiaSigwaitinfo(void* set, void* info);
char* libcFuchsiaNlLanginfoL(int32_t item, void* locale);
int32_t libcFuchsiaGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcFuchsiaReboot(int32_t howTo);
int32_t libcFuchsiaSetfsgid(uint32_t gid);
int32_t libcFuchsiaSetfsuid(uint32_t uid);
int32_t libcFuchsiaMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
void* libcFuchsiaIfNameindex(void);
void libcFuchsiaIfFreenameindex(void* ptr);
int32_t libcFuchsiaSyncFileRange(int32_t fd, int64_t offset, int64_t nbytes, uint32_t flags);
int32_t libcFuchsiaGetifaddrs(void* ifap);
void libcFuchsiaFreeifaddrs(void* ifa);
int32_t libcFuchsiaGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcFuchsiaGlobfree(void* pglob);
int32_t libcFuchsiaPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcFuchsiaShmUnlink(const char* name);
void libcFuchsiaSeekdir(void* dirp, int64_t loc);
int64_t libcFuchsiaTelldir(void* dirp);
int32_t libcFuchsiaMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcFuchsiaMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcFuchsiaRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcFuchsiaMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcFuchsiaFutimes(int32_t fd, void* times);
char* libcFuchsiaNlLanginfo(int32_t item);
int32_t libcFuchsiaBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcFuchsiaWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcFuchsiaReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcFuchsiaSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcFuchsiaRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcFuchsiaGetdomainname(char* name, uint64_t len);
int32_t libcFuchsiaSetdomainname(const char* name, uint64_t len);
int32_t libcFuchsiaVhangup(void);
int32_t libcFuchsiaSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags);
int32_t libcFuchsiaRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags, void* timeout);
void libcFuchsiaSync(void);
int64_t libcFuchsiaSyscall(int64_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaSchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcFuchsiaSchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcFuchsiaUmount(const char* target);
int32_t libcFuchsiaSchedGetPriorityMax(int32_t policy);
int64_t libcFuchsiaTee(int32_t fdIn, int32_t fdOut, uint64_t len, uint32_t flags);
int32_t libcFuchsiaSettimeofday(void* tv, void* tz);
int64_t libcFuchsiaSplice(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
int32_t libcFuchsiaEventfd(uint32_t initval, int32_t flags);
int32_t libcFuchsiaSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcFuchsiaSemTimedwait(void* sem, void* abstime);
int32_t libcFuchsiaSemGetvalue(void* sem, void* sval);
int32_t libcFuchsiaSchedSetparam(int32_t pid, void* param);
int32_t libcFuchsiaSwapoff(const char* puath);
int64_t libcFuchsiaVmsplice(int32_t fd, void* iov, uint64_t nrSegs, uint32_t flags);
int32_t libcFuchsiaMount(const char* src, const char* target, const char* fstype, uint64_t flags, void* data);
int32_t libcFuchsiaPersonality(uint64_t persona);
int32_t libcFuchsiaSchedGetparam(int32_t pid, void* param);
int32_t libcFuchsiaPpoll(void* fds, uint64_t nfds, void* timeout, void* sigmask);
int32_t libcFuchsiaPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcFuchsiaClone(void* cb, void* childStack, int32_t flags, void* arg, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcFuchsiaSchedGetscheduler(int32_t pid);
int32_t libcFuchsiaClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcFuchsiaPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcFuchsiaPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcFuchsiaSethostname(const char* name, uint64_t len);
int32_t libcFuchsiaSchedGetPriorityMin(int32_t policy);
int32_t libcFuchsiaUmount2(const char* target, int32_t flags);
int32_t libcFuchsiaSwapon(const char* path, int32_t swapflags);
int32_t libcFuchsiaSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcFuchsiaSigsuspend(void* mask);
int32_t libcFuchsiaGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcFuchsiaSigaltstack(void* ss, void* oss);
int32_t libcFuchsiaSemClose(void* sem);
int32_t libcFuchsiaGetdtablesize(void);
int32_t libcFuchsiaGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcFuchsiaInitgroups(const char* user, uint32_t group);
int32_t libcFuchsiaPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcFuchsiaSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcFuchsiaGetgrnam(const char* name);
int32_t libcFuchsiaPthreadCancel(uint64_t thread);
int32_t libcFuchsiaPthreadKill(uint64_t thread, int32_t sig);
int32_t libcFuchsiaSemUnlink(const char* name);
int32_t libcFuchsiaDaemon(int32_t nochdir, int32_t noclose);
int32_t libcFuchsiaGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcFuchsiaGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcFuchsiaSigwait(void* set, void* sig);
int32_t libcFuchsiaPthreadAtfork(void* prepare, void* parent, void* child);
void* libcFuchsiaGetgrgid(uint32_t gid);
void libcFuchsiaSetgrent(void);
void libcFuchsiaEndgrent(void);
void* libcFuchsiaGetgrent(void);
int32_t libcFuchsiaGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
void* libcFuchsiaPopen(const char* command, const char* mode);
int32_t libcFuchsiaFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcFuchsiaPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcFuchsiaDlIteratePhdr(void* callback, void* data);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_FUCHSIA_FUCHSIA_WRAPPER_H */
