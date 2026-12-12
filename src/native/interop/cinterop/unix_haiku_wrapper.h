#ifndef LIBC_UNIX_HAIKU_UNIX_HAIKU_WRAPPER_H
#define LIBC_UNIX_HAIKU_UNIX_HAIKU_WRAPPER_H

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

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint32_t aiAddrlen;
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

typedef struct km_c_Ifaddrs {
    void* ifaNext;
    void* ifaName;
    uint32_t ifaFlags;
    void* ifaAddr;
    void* ifaNetmask;
    void* ifaDstaddr;
    void* ifaData;
} km_c_Ifaddrs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ifaddrs_t) == 56, "km_c_Ifaddrs_t size mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNext) == 0, "km_c_Ifaddrs_t.ifaNext offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaName) == 8, "km_c_Ifaddrs_t.ifaName offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaFlags) == 16, "km_c_Ifaddrs_t.ifaFlags offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaAddr) == 24, "km_c_Ifaddrs_t.ifaAddr offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNetmask) == 32, "km_c_Ifaddrs_t.ifaNetmask offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaDstaddr) == 40, "km_c_Ifaddrs_t.ifaDstaddr offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaData) == 48, "km_c_Ifaddrs_t.ifaData offset mismatch");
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
    int32_t tmGmtoff;
    void* tmZone;
} km_c_Tm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tm_t) == 48, "km_c_Tm_t size mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmSec) == 0, "km_c_Tm_t.tmSec offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMin) == 4, "km_c_Tm_t.tmMin offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmHour) == 8, "km_c_Tm_t.tmHour offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMday) == 12, "km_c_Tm_t.tmMday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMon) == 16, "km_c_Tm_t.tmMon offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYear) == 20, "km_c_Tm_t.tmYear offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmWday) == 24, "km_c_Tm_t.tmWday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYday) == 28, "km_c_Tm_t.tmYday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmIsdst) == 32, "km_c_Tm_t.tmIsdst offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmGmtoff) == 36, "km_c_Tm_t.tmGmtoff offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmZone) == 40, "km_c_Tm_t.tmZone offset mismatch");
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

typedef struct km_c_Stat {
    int32_t stDev;
    int64_t stIno;
    uint32_t stMode;
    int32_t stNlink;
    uint32_t stUid;
    uint32_t stGid;
    int64_t stSize;
    int32_t stRdev;
    int32_t stBlksize;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int64_t stCtime;
    int64_t stCtimeNsec;
    int64_t stCrtime;
    int64_t stCrtimeNsec;
    uint32_t stType;
    int64_t stBlocks;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 128, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 8, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 16, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 20, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 24, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 28, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 32, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 40, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 44, "km_c_Stat_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 48, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtimeNsec) == 56, "km_c_Stat_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 64, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtimeNsec) == 72, "km_c_Stat_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 80, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtimeNsec) == 88, "km_c_Stat_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCrtime) == 96, "km_c_Stat_t.stCrtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCrtimeNsec) == 104, "km_c_Stat_t.stCrtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stType) == 112, "km_c_Stat_t.stType offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlocks) == 120, "km_c_Stat_t.stBlocks offset mismatch");
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    uint64_t unused1;
    uint64_t glOffs;
    uint64_t unused2;
    void* glPathv;
    void* unused3;
    void* unused4;
    void* unused5;
    void* unused6;
    void* unused7;
    void* unused8;
} km_c_GlobT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GlobT_t) == 88, "km_c_GlobT_t size mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathc) == 0, "km_c_GlobT_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused1) == 8, "km_c_GlobT_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glOffs) == 16, "km_c_GlobT_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused2) == 24, "km_c_GlobT_t.unused2 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathv) == 32, "km_c_GlobT_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused3) == 40, "km_c_GlobT_t.unused3 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused4) == 48, "km_c_GlobT_t.unused4 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused5) == 56, "km_c_GlobT_t.unused5 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused6) == 64, "km_c_GlobT_t.unused6 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused7) == 72, "km_c_GlobT_t.unused7 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused8) == 80, "km_c_GlobT_t.unused8 offset mismatch");
#endif

typedef struct km_c_PthreadMutexT {
    uint32_t flags;
    int32_t lock;
    int32_t unused;
    int32_t owner;
    int32_t ownerCount;
} km_c_PthreadMutexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexT_t) == 20, "km_c_PthreadMutexT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, flags) == 0, "km_c_PthreadMutexT_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, lock) == 4, "km_c_PthreadMutexT_t.lock offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, unused) == 8, "km_c_PthreadMutexT_t.unused offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, owner) == 12, "km_c_PthreadMutexT_t.owner offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, ownerCount) == 16, "km_c_PthreadMutexT_t.ownerCount offset mismatch");
#endif

typedef struct km_c_PthreadCondT {
    uint32_t flags;
    int32_t unused;
    void* mutex;
    int32_t waiterCount;
    int32_t lock;
} km_c_PthreadCondT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondT_t) == 24, "km_c_PthreadCondT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, flags) == 0, "km_c_PthreadCondT_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, unused) == 4, "km_c_PthreadCondT_t.unused offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, mutex) == 8, "km_c_PthreadCondT_t.mutex offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, waiterCount) == 16, "km_c_PthreadCondT_t.waiterCount offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, lock) == 20, "km_c_PthreadCondT_t.lock offset mismatch");
#endif

typedef struct km_c_PthreadSpinlockT {
    uint32_t lock;
} km_c_PthreadSpinlockT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadSpinlockT_t) == 4, "km_c_PthreadSpinlockT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadSpinlockT_t, lock) == 0, "km_c_PthreadSpinlockT_t.lock offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    uint32_t pwUid;
    uint32_t pwGid;
    void* pwDir;
    void* pwShell;
    void* pwGecos;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 48, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 24, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 32, "km_c_Passwd_t.pwShell offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGecos) == 40, "km_c_Passwd_t.pwGecos offset mismatch");
#endif

typedef struct km_c_Statvfs {
    uint64_t fBsize;
    uint64_t fFrsize;
    int64_t fBlocks;
    int64_t fBfree;
    int64_t fBavail;
    int64_t fFiles;
    int64_t fFfree;
    int64_t fFavail;
    uint64_t fFsid;
    uint64_t fFlag;
    uint64_t fNamemax;
} km_c_Statvfs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Statvfs_t) == 88, "km_c_Statvfs_t size mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBsize) == 0, "km_c_Statvfs_t.fBsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFrsize) == 8, "km_c_Statvfs_t.fFrsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBlocks) == 16, "km_c_Statvfs_t.fBlocks offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBfree) == 24, "km_c_Statvfs_t.fBfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBavail) == 32, "km_c_Statvfs_t.fBavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFiles) == 40, "km_c_Statvfs_t.fFiles offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFfree) == 48, "km_c_Statvfs_t.fFfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFavail) == 56, "km_c_Statvfs_t.fFavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFsid) == 64, "km_c_Statvfs_t.fFsid offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFlag) == 72, "km_c_Statvfs_t.fFlag offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fNamemax) == 80, "km_c_Statvfs_t.fNamemax offset mismatch");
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

typedef struct km_c_SiginfoT {
    int32_t siSigno;
    int32_t siCode;
    int32_t siErrno;
    int32_t siPid;
    uint32_t siUid;
    void* siAddr;
    int32_t siStatus;
    int64_t siBand;
    void* sigval;
} km_c_SiginfoT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SiginfoT_t) == 56, "km_c_SiginfoT_t size mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siSigno) == 0, "km_c_SiginfoT_t.siSigno offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siCode) == 4, "km_c_SiginfoT_t.siCode offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siErrno) == 8, "km_c_SiginfoT_t.siErrno offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siPid) == 12, "km_c_SiginfoT_t.siPid offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siUid) == 16, "km_c_SiginfoT_t.siUid offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siAddr) == 24, "km_c_SiginfoT_t.siAddr offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siStatus) == 32, "km_c_SiginfoT_t.siStatus offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, siBand) == 40, "km_c_SiginfoT_t.siBand offset mismatch");
_Static_assert(offsetof(km_c_SiginfoT_t, sigval) == 48, "km_c_SiginfoT_t.sigval offset mismatch");
#endif

typedef struct km_c_Sigaction {
    uint64_t saSigaction;
    uint64_t saMask;
    int32_t saFlags;
    void* saUserdata;
} km_c_Sigaction_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sigaction_t) == 32, "km_c_Sigaction_t size mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saSigaction) == 0, "km_c_Sigaction_t.saSigaction offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saMask) == 8, "km_c_Sigaction_t.saMask offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saFlags) == 16, "km_c_Sigaction_t.saFlags offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saUserdata) == 24, "km_c_Sigaction_t.saUserdata offset mismatch");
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

typedef struct km_c_Spwd {
    void* spNamp;
    void* spPwdp;
    int32_t spLstchg;
    int32_t spMin;
    int32_t spMax;
    int32_t spWarn;
    int32_t spInact;
    int32_t spExpire;
    int32_t spFlag;
} km_c_Spwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Spwd_t) == 48, "km_c_Spwd_t size mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spNamp) == 0, "km_c_Spwd_t.spNamp offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spPwdp) == 8, "km_c_Spwd_t.spPwdp offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spLstchg) == 16, "km_c_Spwd_t.spLstchg offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spMin) == 20, "km_c_Spwd_t.spMin offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spMax) == 24, "km_c_Spwd_t.spMax offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spWarn) == 28, "km_c_Spwd_t.spWarn offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spInact) == 32, "km_c_Spwd_t.spInact offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spExpire) == 36, "km_c_Spwd_t.spExpire offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spFlag) == 40, "km_c_Spwd_t.spFlag offset mismatch");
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

typedef struct km_c_RegmatchT {
    int32_t rmSo;
    int32_t rmEo;
} km_c_RegmatchT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegmatchT_t) == 8, "km_c_RegmatchT_t size mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmSo) == 0, "km_c_RegmatchT_t.rmSo offset mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmEo) == 4, "km_c_RegmatchT_t.rmEo offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    int32_t key;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
} km_c_IpcPerm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IpcPerm_t) == 24, "km_c_IpcPerm_t size mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, key) == 0, "km_c_IpcPerm_t.key offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, uid) == 4, "km_c_IpcPerm_t.uid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, gid) == 8, "km_c_IpcPerm_t.gid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cuid) == 12, "km_c_IpcPerm_t.cuid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cgid) == 16, "km_c_IpcPerm_t.cgid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, mode) == 20, "km_c_IpcPerm_t.mode offset mismatch");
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

typedef struct km_c_Entry {
    void* key;
    void* data;
} km_c_Entry_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Entry_t) == 16, "km_c_Entry_t size mismatch");
_Static_assert(offsetof(km_c_Entry_t, key) == 0, "km_c_Entry_t.key offset mismatch");
_Static_assert(offsetof(km_c_Entry_t, data) == 8, "km_c_Entry_t.data offset mismatch");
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

typedef struct km_v_Sigval {
    void* m0;
} km_v_Sigval_t;

typedef struct km_v_Entry {
    void* m0;
    void* m1;
} km_v_Entry_t;

int32_t libcUnixHaikuGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixHaikuSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixHaikuGetpriority(int32_t which, int32_t who);
int32_t libcUnixHaikuSetpriority(int32_t which, int32_t who, int32_t priority);
void libcUnixHaikuEndusershell(void);
char* libcUnixHaikuGetpass(const char* prompt);
char* libcUnixHaikuGetusershell(void);
int32_t libcUnixHaikuIssetugid(void);
void libcUnixHaikuSetusershell(void);
int32_t libcUnixHaikuUtimensat(int32_t fd, const char* path, void* times, int32_t flag);
int32_t libcUnixHaikuFutimens(int32_t fd, void* times);
int32_t libcUnixHaikuStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
void* libcUnixHaikuErrnop(void);
int32_t libcUnixHaikuAbs(int32_t i);
int64_t libcUnixHaikuLabs(int64_t i);
int32_t libcUnixHaikuRand(void);
void libcUnixHaikuSrand(uint32_t seed);
int32_t libcUnixHaikuGetifaddrs(void* ifap);
void libcUnixHaikuFreeifaddrs(void* ifa);
int32_t libcUnixHaikuPpoll(void* fds, uint64_t numfds, void* timeout, void* sigMask);
void* libcUnixHaikuGetspent(void);
int32_t libcUnixHaikuGetspentR(void* pwd, char* buf, uint64_t bufferSize, void* res);
void libcUnixHaikuSetspent(void);
void libcUnixHaikuEndspent(void);
void* libcUnixHaikuGetspnam(const char* name);
int32_t libcUnixHaikuGetspnamR(const char* name, void* spwd, char* buffer, uint64_t bufferSize, void* res);
void* libcUnixHaikuSgetspent(const char* line);
int32_t libcUnixHaikuSgetspentR(const char* line, void* spwd, char* buffer, uint64_t bufferSize, void* res);
void* libcUnixHaikuFgetspent(void* file);
int32_t libcUnixHaikuFgetspentR(void* file, void* spwd, char* buffer, uint64_t bufferSize, void* res);
int32_t libcUnixHaikuMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixHaikuMknodat(int32_t dirfd, const char* pathname, uint32_t mode, int32_t dev);
int32_t libcUnixHaikuSemDestroy(void* sem);
int32_t libcUnixHaikuSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixHaikuClockGetres(int32_t clkId, void* tp);
int32_t libcUnixHaikuClockGettime(int32_t clkId, void* tp);
int32_t libcUnixHaikuClockSettime(int32_t clkId, void* tp);
int32_t libcUnixHaikuClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixHaikuPthreadCreate(void* thread, void* attr, void* f, void* value);
int32_t libcUnixHaikuPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixHaikuPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixHaikuPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixHaikuPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixHaikuPthreadCondattrSetclock(void* attr, int32_t clockId);
void* libcUnixHaikuValloc(uint64_t numBytes);
uint64_t libcUnixHaikuMallocUsableSize(void* ptr);
void* libcUnixHaikuMemalign(uint64_t align, uint64_t size);
int32_t libcUnixHaikuSetgroups(int32_t ngroups, void* ptr);
int32_t libcUnixHaikuInitgroups(const char* name, uint32_t basegid);
int32_t libcUnixHaikuIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHaikuMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixHaikuDirfd(void* dirp);
int32_t libcUnixHaikuGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixHaikuPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixHaikuPthreadSigqueue(uint64_t thread, int32_t sig, void* value);
int32_t libcUnixHaikuPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixHaikuPthreadSpinDestroy(void* lock);
int32_t libcUnixHaikuPthreadSpinLock(void* lock);
int32_t libcUnixHaikuPthreadSpinTrylock(void* lock);
int32_t libcUnixHaikuPthreadSpinUnlock(void* lock);
int32_t libcUnixHaikuWaitid(int32_t idtype, int32_t id, void* infop, int32_t options);
int32_t libcUnixHaikuGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixHaikuGlobfree(void* pglob);
int32_t libcUnixHaikuGettimeofday(void* tp, void* tz);
int32_t libcUnixHaikuPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixHaikuPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advice);
int32_t libcUnixHaikuPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixHaikuShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixHaikuShmUnlink(const char* name);
void libcUnixHaikuSeekdir(void* dirp, int64_t loc);
int64_t libcUnixHaikuTelldir(void* dirp);
int32_t libcUnixHaikuMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixHaikuMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixHaikuRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
char* libcUnixHaikuNlLanginfo(int32_t item);
int32_t libcUnixHaikuBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int32_t libcUnixHaikuAccept4(int32_t arg0Socket, void* address, void* addressLength, int32_t flags);
int64_t libcUnixHaikuWritev(int32_t fd, void* iov, int32_t count);
int64_t libcUnixHaikuReadv(int32_t fd, void* iov, int32_t count);
int64_t libcUnixHaikuSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixHaikuRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixHaikuExecvpe(const char* file, void* argv, void* environment);
int32_t libcUnixHaikuGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHaikuGetgrouplist(const char* user, uint32_t basegroup, void* grouplist, void* groupcount);
int32_t libcUnixHaikuSigaltstack(void* ss, void* oss);
int32_t libcUnixHaikuSigsuspend(void* mask);
int32_t libcUnixHaikuSemClose(void* sem);
int32_t libcUnixHaikuGetdtablesize(void);
int32_t libcUnixHaikuGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHaikuPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcUnixHaikuSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixHaikuGetgrnam(const char* name);
int32_t libcUnixHaikuPthreadKill(uint64_t thread, int32_t sig);
int32_t libcUnixHaikuSemUnlink(const char* name);
int32_t libcUnixHaikuGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixHaikuGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
void* libcUnixHaikuGetpwent(void);
void libcUnixHaikuSetpwent(void);
void libcUnixHaikuEndpwent(void);
void libcUnixHaikuEndgrent(void);
void* libcUnixHaikuGetgrent(void);
void libcUnixHaikuSetgrent(void);
int32_t libcUnixHaikuSigwait(void* set, void* sig);
int32_t libcUnixHaikuPthreadAtfork(void* prepare, void* parent, void* child);
void* libcUnixHaikuGetgrgid(uint32_t gid);
void* libcUnixHaikuPopen(const char* command, const char* mode);
int32_t libcUnixHaikuSethostname(const char* name, uint64_t len);
int32_t libcUnixHaikuUname(void* buf);
void* libcUnixHaikuGetutxent(void);
void* libcUnixHaikuGetutxid(void* ut);
void* libcUnixHaikuGetutxline(void* ut);
void* libcUnixHaikuPututxline(void* ut);
void libcUnixHaikuSetutxent(void);
void libcUnixHaikuEndutxent(void);
int32_t libcUnixHaikuFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixHaikuSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixHaikuSigwaitinfo(void* set, void* info);
int32_t libcUnixHaikuGetitimer(int32_t which, void* currValue);
int32_t libcUnixHaikuSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixHaikuRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixHaikuRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixHaikuRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixHaikuRegfree(void* preg);
int32_t libcUnixHaikuMsgctl(int32_t msqid, int32_t cmd, void* buf);
int32_t libcUnixHaikuMsgget(int32_t key, int32_t msgflg);
int64_t libcUnixHaikuMsgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtype, int32_t msgflg);
int32_t libcUnixHaikuMsgsnd(int32_t msqid, void* msgp, uint64_t msgsz, int32_t msgflg);
int32_t libcUnixHaikuSemget(int32_t key, int32_t nsems, int32_t semflg);
int32_t libcUnixHaikuSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixHaikuSemop(int32_t semid, void* sops, uint64_t nsops);
int32_t libcUnixHaikuFtok(const char* pathname, int32_t projId);
void* libcUnixHaikuMemrchr(void* cx, int32_t c, uint64_t n);
void* libcUnixHaikuLsearch(void* key, void* base, void* nelp, uint64_t width, void* compar);
void* libcUnixHaikuLfind(void* key, void* base, void* nelp, uint64_t width, void* compar);
int32_t libcUnixHaikuHcreate(uint64_t nelt);
void libcUnixHaikuHdestroy(void);
void* libcUnixHaikuHsearch(void* entry, int32_t action);
double libcUnixHaikuDrand48(void);
double libcUnixHaikuErand48(void* xseed);
int64_t libcUnixHaikuLrand48(void);
int64_t libcUnixHaikuNrand48(void* xseed);
int64_t libcUnixHaikuMrand48(void);
int64_t libcUnixHaikuJrand48(void* xseed);
void libcUnixHaikuSrand48(int64_t seed);
void* libcUnixHaikuSeed48(void* xseed);
void libcUnixHaikuLcong48(void* p);
int32_t libcUnixHaikuClearenv(void);
char* libcUnixHaikuCtermid(char* s);
void libcUnixHaikuSync(void);
int32_t libcUnixHaikuGetpagesize(void);
int32_t libcUnixHaikuBrk(void* addr);
void* libcUnixHaikuSbrk(int64_t increment);
int32_t libcUnixHaikuPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixHaikuPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixHaikuPosixSpawnFileActionsInit(void* fileActions);
int32_t libcUnixHaikuPosixSpawnFileActionsDestroy(void* fileActions);
int32_t libcUnixHaikuPosixSpawnFileActionsAddopen(void* fileActions, int32_t fildes, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixHaikuPosixSpawnFileActionsAddclose(void* fileActions, int32_t fildes);
int32_t libcUnixHaikuPosixSpawnFileActionsAdddup2(void* fileActions, int32_t fildes, int32_t newfildes);
int32_t libcUnixHaikuPosixSpawnattrInit(void* attr);
int32_t libcUnixHaikuPosixSpawnattrDestroy(void* attr);
int32_t libcUnixHaikuPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixHaikuPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixHaikuPosixSpawnattrGetpgroup(void* attr, void* pgroup);
int32_t libcUnixHaikuPosixSpawnattrSetpgroup(void* attr, int32_t pgroup);
int32_t libcUnixHaikuPosixSpawnattrGetsigdefault(void* attr, void* sigdefault);
int32_t libcUnixHaikuPosixSpawnattrSetsigdefault(void* attr, void* sigdefault);
int32_t libcUnixHaikuPosixSpawnattrGetsigmask(void* attr, void* sigmask);
int32_t libcUnixHaikuPosixSpawnattrSetsigmask(void* attr, void* sigmask);
int32_t libcUnixHaikuGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
int32_t libcUnixHaikuStrcasecmpL(const char* string1, const char* string2, void* locale);
int32_t libcUnixHaikuStrncasecmpL(const char* string1, const char* string2, uint64_t length, void* locale);
int32_t libcUnixHaikuGetentropy(void* buf, uint64_t buflen);
void* libcUnixHaikuMemmem(void* source, uint64_t sourceLength, void* search, uint64_t searchLength);
int32_t libcUnixHaikuPthreadGetattrNp(uint64_t thread, void* attr);
int32_t libcUnixHaikuPthreadGetnameNp(uint64_t thread, char* buffer, uint64_t length);
int32_t libcUnixHaikuPthreadSetnameNp(uint64_t thread, const char* name);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_HAIKU_UNIX_HAIKU_WRAPPER_H */
