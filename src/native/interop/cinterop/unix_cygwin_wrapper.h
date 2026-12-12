#ifndef LIBC_UNIX_CYGWIN_UNIX_CYGWIN_WRAPPER_H
#define LIBC_UNIX_CYGWIN_UNIX_CYGWIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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

typedef struct km_c_Bintime {
    int64_t sec;
    uint64_t frac;
} km_c_Bintime_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Bintime_t) == 16, "km_c_Bintime_t size mismatch");
_Static_assert(offsetof(km_c_Bintime_t, sec) == 0, "km_c_Bintime_t.sec offset mismatch");
_Static_assert(offsetof(km_c_Bintime_t, frac) == 8, "km_c_Bintime_t.frac offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    uint32_t pwUid;
    uint32_t pwGid;
    void* pwComment;
    void* pwGecos;
    void* pwDir;
    void* pwShell;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 56, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwComment) == 24, "km_c_Passwd_t.pwComment offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGecos) == 32, "km_c_Passwd_t.pwGecos offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 40, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 48, "km_c_Passwd_t.pwShell offset mismatch");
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

typedef struct km_c_Msghdr {
    void* msgName;
    int32_t msgNamelen;
    void* msgIov;
    int32_t msgIovlen;
    void* msgControl;
    int32_t msgControllen;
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
    uint64_t cmsgLen;
    int32_t cmsgLevel;
    int32_t cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 16, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 8, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 12, "km_c_Cmsghdr_t.cmsgType offset mismatch");
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    int32_t aiAddrlen;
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
    uint8_t intNCsPrecedes;
    uint8_t intNSepBySpace;
    uint8_t intNSignPosn;
    uint8_t intPCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intPSignPosn;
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
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 88, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 89, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 90, "km_c_Lconv_t.intNSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 91, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 92, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 93, "km_c_Lconv_t.intPSignPosn offset mismatch");
#endif

typedef struct km_c_SchedParam {
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 4, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 0, "km_c_SchedParam_t.schedPriority offset mismatch");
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

typedef struct km_c_Hostent {
    void* hName;
    void* hAliases;
    int16_t hAddrtype;
    int16_t hLength;
    void* hAddrList;
} km_c_Hostent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Hostent_t) == 32, "km_c_Hostent_t size mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hName) == 0, "km_c_Hostent_t.hName offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAliases) == 8, "km_c_Hostent_t.hAliases offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAddrtype) == 16, "km_c_Hostent_t.hAddrtype offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hLength) == 18, "km_c_Hostent_t.hLength offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAddrList) == 24, "km_c_Hostent_t.hAddrList offset mismatch");
#endif

typedef struct km_c_Linger {
    uint16_t lOnoff;
    uint16_t lLinger;
} km_c_Linger_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Linger_t) == 4, "km_c_Linger_t size mismatch");
_Static_assert(offsetof(km_c_Linger_t, lOnoff) == 0, "km_c_Linger_t.lOnoff offset mismatch");
_Static_assert(offsetof(km_c_Linger_t, lLinger) == 2, "km_c_Linger_t.lLinger offset mismatch");
#endif

typedef struct km_c_Stat {
    uint32_t stDev;
    uint64_t stIno;
    uint32_t stMode;
    uint16_t stNlink;
    uint32_t stUid;
    uint32_t stGid;
    uint32_t stRdev;
    int64_t stSize;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int64_t stCtime;
    int64_t stCtimeNsec;
    int32_t stBlksize;
    int64_t stBlocks;
    int64_t stBirthtime;
    int64_t stBirthtimeNsec;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 128, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 8, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 16, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 20, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 24, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 28, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 32, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 40, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 48, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtimeNsec) == 56, "km_c_Stat_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 64, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtimeNsec) == 72, "km_c_Stat_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 80, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtimeNsec) == 88, "km_c_Stat_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 96, "km_c_Stat_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlocks) == 104, "km_c_Stat_t.stBlocks offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBirthtime) == 112, "km_c_Stat_t.stBirthtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBirthtimeNsec) == 120, "km_c_Stat_t.stBirthtimeNsec offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Statvfs {
    uint64_t fBsize;
    uint64_t fFrsize;
    uint64_t fBlocks;
    uint64_t fBfree;
    uint64_t fBavail;
    uint64_t fFiles;
    uint64_t fFfree;
    uint64_t fFavail;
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

typedef struct km_v_Sigval {
    void* m0;
} km_v_Sigval_t;

int32_t libcUnixCygwinSigwait(void* set, void* sig);
int32_t libcUnixCygwinSigwaitinfo(void* set, void* info);
int32_t libcUnixCygwinPthreadSigmask(int32_t how, void* set, void* oldset);
int32_t libcUnixCygwinSigsuspend(void* mask);
int32_t libcUnixCygwinSigaltstack(void* ss, void* oss);
int32_t libcUnixCygwinPthreadKill(void* thread, int32_t sig);
int32_t libcUnixCygwinSigtimedwait(void* set, void* info, void* timeout);
uint64_t libcUnixCygwinStrftime(char* s, uint64_t max, const char* format, void* tm);
char* libcUnixCygwinAsctimeR(void* tm, char* buf);
char* libcUnixCygwinCtimeR(void* timep, char* buf);
char* libcUnixCygwinStrptime(const char* s, const char* format, void* tm);
int32_t libcUnixCygwinClockSettime(uint64_t clkId, void* tp);
int32_t libcUnixCygwinClockGettime(uint64_t clkId, void* tp);
int32_t libcUnixCygwinClockGetres(uint64_t clkId, void* tp);
int32_t libcUnixCygwinTimerCreate(uint64_t clockid, void* sevp, void* timerid);
int32_t libcUnixCygwinTimerDelete(uint64_t timerid);
int32_t libcUnixCygwinTimerSettime(uint64_t timerid, int32_t flags, void* newValue, void* oldValue);
int32_t libcUnixCygwinTimerGettime(uint64_t timerid, void* currValue);
int32_t libcUnixCygwinTimerGetoverrun(uint64_t timerid);
int32_t libcUnixCygwinClockNanosleep(uint64_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixCygwinClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixCygwinFutimes(int32_t fd, void* times);
int32_t libcUnixCygwinLutimes(const char* file, void* times);
int32_t libcUnixCygwinSettimeofday(void* tv, void* tz);
int32_t libcUnixCygwinGetitimer(int32_t which, void* currValue);
int32_t libcUnixCygwinSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixCygwinGettimeofday(void* tp, void* tz);
int32_t libcUnixCygwinFutimesat(int32_t fd, const char* path, void* times);
int32_t libcUnixCygwinGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixCygwinSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixCygwinGetpriority(int32_t which, uint32_t who);
int32_t libcUnixCygwinSetpriority(int32_t which, uint32_t who, int32_t prio);
int32_t libcUnixCygwinGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixCygwinGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
void* libcUnixCygwinGetpwent(void);
void libcUnixCygwinSetpwent(void);
void libcUnixCygwinEndpwent(void);
void* libcUnixCygwinIfNameindex(void);
void libcUnixCygwinIfFreenameindex(void* ptr);
int64_t libcUnixCygwinReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixCygwinWritev(int32_t fd, void* iov, int32_t iovcnt);
int32_t libcUnixCygwinMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixCygwinMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint32_t dev);
int32_t libcUnixCygwinUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixCygwinFutimens(int32_t fd, void* times);
void libcUnixCygwinDlfork(int32_t val);
int32_t libcUnixCygwinAccept4(int32_t s, void* addr, void* addrlen, int32_t flags);
int32_t libcUnixCygwinBind(int32_t arg0Socket, void* address, int32_t addressLen);
int64_t libcUnixCygwinRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int64_t libcUnixCygwinRecvmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixCygwinSendmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixCygwinGetnameinfo(void* sa, int32_t salen, char* host, int32_t hostlen, char* serv, int32_t sevlen, int32_t flags);
int32_t libcUnixCygwinPpoll(void* fds, uint32_t nfds, void* timeout, void* sigmask);
void* libcUnixCygwinNewlocale(int32_t mask, const char* locale, void* base);
void libcUnixCygwinFreelocale(void* loc);
void* libcUnixCygwinDuplocale(void* base);
void* libcUnixCygwinUselocale(void* loc);
int32_t libcUnixCygwinSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixCygwinSemDestroy(void* sem);
void* libcUnixCygwinSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixCygwinSemClose(void* sem);
int32_t libcUnixCygwinSemUnlink(const char* name);
int32_t libcUnixCygwinSemTimedwait(void* sem, void* abstime);
int32_t libcUnixCygwinSemGetvalue(void* sem, void* sval);
int32_t libcUnixCygwinClearenv(void);
int32_t libcUnixCygwinPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixCygwinGetpt(void);
void* libcUnixCygwinMemalign(uint64_t align, uint64_t size);
int32_t libcUnixCygwinGetloadavg(void* loadavg, int32_t nelem);
int32_t libcUnixCygwinAbs(int32_t i);
uint32_t libcUnixCygwinArc4random(void);
uint32_t libcUnixCygwinArc4randomUniform(uint32_t l);
void libcUnixCygwinArc4randomBuf(void* buf, uint64_t size);
int64_t libcUnixCygwinLabs(int64_t i);
int32_t libcUnixCygwinMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixCygwinMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixCygwinMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixCygwinRand(void);
void* libcUnixCygwinReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
void* libcUnixCygwinReallocf(void* ptr, uint64_t size);
void libcUnixCygwinSrand(uint32_t seed);
double libcUnixCygwinDrand48(void);
double libcUnixCygwinErand48(void* xseed);
int64_t libcUnixCygwinJrand48(void* xseed);
void libcUnixCygwinLcong48(void* p);
int64_t libcUnixCygwinLrand48(void);
int64_t libcUnixCygwinMrand48(void);
int64_t libcUnixCygwinNrand48(void* xseed);
void* libcUnixCygwinSeed48(void* xseed);
void libcUnixCygwinSrand48(int64_t seed);
void libcUnixCygwinQsortR(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
int32_t libcUnixCygwinMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixCygwinMsync(void* addr, uint64_t len, int32_t flags);
int32_t libcUnixCygwinPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixCygwinMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixCygwinShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixCygwinShmUnlink(const char* name);
void libcUnixCygwinExplicitBzero(void* s, uint64_t len);
int32_t libcUnixCygwinFfs(int32_t value);
int32_t libcUnixCygwinFfsl(int64_t value);
int32_t libcUnixCygwinFfsll(int64_t value);
int32_t libcUnixCygwinFls(int32_t value);
int32_t libcUnixCygwinFlsl(int64_t value);
int32_t libcUnixCygwinFlsll(int64_t value);
int32_t libcUnixCygwinStrcasecmpL(const char* s1, const char* s2, void* loc);
int32_t libcUnixCygwinStrncasecmpL(const char* s1, const char* s2, uint64_t n, void* loc);
int32_t libcUnixCygwinTimingsafeBcmp(void* a, void* b, uint64_t len);
int32_t libcUnixCygwinTimingsafeMemcmp(void* a, void* b, uint64_t len);
void* libcUnixCygwinMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
void* libcUnixCygwinMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcUnixCygwinStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
char* libcUnixCygwinStrsep(void* string, const char* delim);
char* libcUnixCygwinBasename(const char* path);
int32_t libcUnixCygwinDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixCygwinDup3(int32_t src, int32_t dst, int32_t flags);
int32_t libcUnixCygwinEaccess(const char* pathname, int32_t mode);
int32_t libcUnixCygwinEuidaccess(const char* pathname, int32_t mode);
int32_t libcUnixCygwinExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixCygwinFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixCygwinFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixCygwinFdatasync(int32_t fd);
int32_t libcUnixCygwinGetdomainname(char* name, uint64_t len);
int32_t libcUnixCygwinGetentropy(void* buf, uint64_t buflen);
int64_t libcUnixCygwinGethostid(void);
int32_t libcUnixCygwinGetpagesize(void);
int32_t libcUnixCygwinGetpeereid(int32_t arg0Socket, void* euid, void* egid);
int32_t libcUnixCygwinPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcUnixCygwinPipe2(void* fds, int32_t flags);
void* libcUnixCygwinSbrk(int64_t increment);
int32_t libcUnixCygwinSetgroups(int32_t ngroups, void* ptr);
int32_t libcUnixCygwinSethostname(const char* name, uint64_t len);
int32_t libcUnixCygwinVhangup(void);
int32_t libcUnixCygwinGetdtablesize(void);
void libcUnixCygwinSync(void);
void* libcUnixCygwinErrno(void);
int32_t libcUnixCygwinSchedSetparam(int32_t pid, void* param);
int32_t libcUnixCygwinSchedGetparam(int32_t pid, void* param);
int32_t libcUnixCygwinSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixCygwinSchedGetscheduler(int32_t pid);
int32_t libcUnixCygwinSchedGetPriorityMax(int32_t policy);
int32_t libcUnixCygwinSchedGetPriorityMin(int32_t policy);
int32_t libcUnixCygwinSchedRrGetInterval(int32_t pid, void* t);
int32_t libcUnixCygwinSchedGetcpu(void);
int32_t libcUnixCygwinSchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* mask);
int32_t libcUnixCygwinSchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixCygwinPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixCygwinPthreadAttrGetschedparam(void* attr, void* param);
int32_t libcUnixCygwinPthreadAttrSetschedparam(void* attr, void* param);
int32_t libcUnixCygwinPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixCygwinPthreadCancel(void* thread);
int32_t libcUnixCygwinPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixCygwinPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcUnixCygwinPthreadCondattrSetclock(void* attr, uint64_t clockId);
int32_t libcUnixCygwinPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixCygwinPthreadBarrierattrInit(void* attr);
int32_t libcUnixCygwinPthreadBarrierattrSetpshared(void* attr, int32_t shared);
int32_t libcUnixCygwinPthreadBarrierattrGetpshared(void* attr, void* shared);
int32_t libcUnixCygwinPthreadBarrierattrDestroy(void* attr);
int32_t libcUnixCygwinPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcUnixCygwinPthreadBarrierDestroy(void* barrier);
int32_t libcUnixCygwinPthreadBarrierWait(void* barrier);
int32_t libcUnixCygwinPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixCygwinPthreadGetcpuclockid(void* thread, void* clkId);
int32_t libcUnixCygwinPthreadGetschedparam(void* native, void* policy, void* param);
int32_t libcUnixCygwinPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixCygwinPthreadMutexattrGetprotocol(void* attr, void* protocol);
int32_t libcUnixCygwinPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcUnixCygwinPthreadMutexattrSetprotocol(void* attr, int32_t protocol);
int32_t libcUnixCygwinPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixCygwinPthreadSpinDestroy(void* lock);
int32_t libcUnixCygwinPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixCygwinPthreadSpinLock(void* lock);
int32_t libcUnixCygwinPthreadSpinTrylock(void* lock);
int32_t libcUnixCygwinPthreadSpinUnlock(void* lock);
int32_t libcUnixCygwinPthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcUnixCygwinPthreadRwlockattrSetpshared(void* attr, int32_t val);
int32_t libcUnixCygwinPthreadSetschedparam(void* native, int32_t policy, void* param);
int32_t libcUnixCygwinPthreadSetschedprio(void* native, int32_t priority);
int32_t libcUnixCygwinPthreadGetaffinityNp(void* thread, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixCygwinPthreadGetattrNp(void* native, void* attr);
int32_t libcUnixCygwinPthreadGetnameNp(void* thread, char* name, uint64_t len);
int32_t libcUnixCygwinPthreadSetaffinityNp(void* thread, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixCygwinPthreadSetnameNp(void* thread, const char* name);
int32_t libcUnixCygwinPthreadSigqueue(void* thread, int32_t sig, void* value);
int32_t libcUnixCygwinIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcUnixCygwinGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int32_t libcUnixCygwinMount(const char* src, const char* target, uint32_t flags);
int32_t libcUnixCygwinUmount(const char* target);
int32_t libcUnixCygwinCygwinUmount(const char* target, uint32_t flags);
int32_t libcUnixCygwinDirfd(void* dirp);
void libcUnixCygwinSeekdir(void* dirp, int64_t loc);
int64_t libcUnixCygwinTelldir(void* dirp);
int32_t libcUnixCygwinUname(void* buf);
int32_t libcUnixCygwinPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixCygwinPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixCygwinPosixSpawnattrInit(void* attr);
int32_t libcUnixCygwinPosixSpawnattrDestroy(void* attr);
int32_t libcUnixCygwinPosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixCygwinPosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixCygwinPosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixCygwinPosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixCygwinPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixCygwinPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixCygwinPosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixCygwinPosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixCygwinPosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixCygwinPosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixCygwinPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixCygwinPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixCygwinPosixSpawnFileActionsInit(void* actions);
int32_t libcUnixCygwinPosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixCygwinPosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixCygwinPosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixCygwinPosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
int32_t libcUnixCygwinPosixSpawnFileActionsAddchdir(void* actions, const char* path);
int32_t libcUnixCygwinPosixSpawnFileActionsAddfchdir(void* actions, int32_t fd);
int32_t libcUnixCygwinPosixSpawnFileActionsAddchdirNp(void* actions, const char* path);
int32_t libcUnixCygwinPosixSpawnFileActionsAddfchdirNp(void* actions, int32_t fd);
int32_t libcUnixCygwinForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixCygwinOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
void* libcUnixCygwinGetgrgid(uint32_t gid);
int32_t libcUnixCygwinGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixCygwinGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
void* libcUnixCygwinGetgrnam(const char* name);
int32_t libcUnixCygwinGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixCygwinInitgroups(const char* user, uint32_t group);
int32_t libcUnixCygwinStatfs(const char* path, void* buf);
int32_t libcUnixCygwinFstatfs(int32_t fd, void* buf);
int32_t libcUnixCygwinPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixCygwinPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixCygwinFallocate(int32_t fd, int32_t mode, int64_t offset, int64_t len);
void libcUnixCygwinEndutxent(void);
void* libcUnixCygwinGetutxent(void);
void* libcUnixCygwinGetutxid(void* id);
void* libcUnixCygwinGetutxline(void* line);
void* libcUnixCygwinPututxline(void* utmpx);
void libcUnixCygwinSetutxent(void);
int32_t libcUnixCygwinUtmpxname(const char* file);
void libcUnixCygwinUpdwtmpx(const char* file, void* utmpx);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_CYGWIN_UNIX_CYGWIN_WRAPPER_H */
