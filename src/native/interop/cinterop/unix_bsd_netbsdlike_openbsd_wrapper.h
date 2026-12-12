#ifndef LIBC_UNIX_BSD_NETBSDLIKE_OPENBSD_UNIX_BSD_NETBSDLIKE_OPENBSD_WRAPPER_H
#define LIBC_UNIX_BSD_NETBSDLIKE_OPENBSD_UNIX_BSD_NETBSDLIKE_OPENBSD_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    uint64_t glMatchc;
    uint64_t glOffs;
    int32_t glFlags;
    void* glPathv;
    void* unused1;
    void* unused2;
    void* unused3;
    void* unused4;
    void* unused5;
    void* unused6;
    void* unused7;
} km_c_GlobT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GlobT_t) == 96, "km_c_GlobT_t size mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathc) == 0, "km_c_GlobT_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glMatchc) == 8, "km_c_GlobT_t.glMatchc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glOffs) == 16, "km_c_GlobT_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glFlags) == 24, "km_c_GlobT_t.glFlags offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathv) == 32, "km_c_GlobT_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused1) == 40, "km_c_GlobT_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused2) == 48, "km_c_GlobT_t.unused2 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused3) == 56, "km_c_GlobT_t.unused3 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused4) == 64, "km_c_GlobT_t.unused4 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused5) == 72, "km_c_GlobT_t.unused5 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused6) == 80, "km_c_GlobT_t.unused6 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused7) == 88, "km_c_GlobT_t.unused7 offset mismatch");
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

typedef struct km_c_NfsArgs {
    int32_t version;
    void* addr;
    int32_t addrlen;
    int32_t sotype;
    int32_t proto;
    void* fh;
    int32_t fhsize;
    int32_t flags;
    int32_t wsize;
    int32_t rsize;
    int32_t readdirsize;
    int32_t timeo;
    int32_t retrans;
    int32_t maxgrouplist;
    int32_t readahead;
    int32_t leaseterm;
    int32_t deadthresh;
    void* hostname;
    int32_t acregmin;
    int32_t acregmax;
    int32_t acdirmin;
    int32_t acdirmax;
} km_c_NfsArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_NfsArgs_t) == 112, "km_c_NfsArgs_t size mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, version) == 0, "km_c_NfsArgs_t.version offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, addr) == 8, "km_c_NfsArgs_t.addr offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, addrlen) == 16, "km_c_NfsArgs_t.addrlen offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, sotype) == 20, "km_c_NfsArgs_t.sotype offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, proto) == 24, "km_c_NfsArgs_t.proto offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, fh) == 32, "km_c_NfsArgs_t.fh offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, fhsize) == 40, "km_c_NfsArgs_t.fhsize offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, flags) == 44, "km_c_NfsArgs_t.flags offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, wsize) == 48, "km_c_NfsArgs_t.wsize offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, rsize) == 52, "km_c_NfsArgs_t.rsize offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, readdirsize) == 56, "km_c_NfsArgs_t.readdirsize offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, timeo) == 60, "km_c_NfsArgs_t.timeo offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, retrans) == 64, "km_c_NfsArgs_t.retrans offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, maxgrouplist) == 68, "km_c_NfsArgs_t.maxgrouplist offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, readahead) == 72, "km_c_NfsArgs_t.readahead offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, leaseterm) == 76, "km_c_NfsArgs_t.leaseterm offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, deadthresh) == 80, "km_c_NfsArgs_t.deadthresh offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, hostname) == 88, "km_c_NfsArgs_t.hostname offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, acregmin) == 96, "km_c_NfsArgs_t.acregmin offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, acregmax) == 100, "km_c_NfsArgs_t.acregmax offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, acdirmin) == 104, "km_c_NfsArgs_t.acdirmin offset mismatch");
_Static_assert(offsetof(km_c_NfsArgs_t, acdirmax) == 108, "km_c_NfsArgs_t.acdirmax offset mismatch");
#endif

typedef struct km_c_UdfArgs {
    void* fspec;
    uint32_t lastblock;
} km_c_UdfArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_UdfArgs_t) == 16, "km_c_UdfArgs_t size mismatch");
_Static_assert(offsetof(km_c_UdfArgs_t, fspec) == 0, "km_c_UdfArgs_t.fspec offset mismatch");
_Static_assert(offsetof(km_c_UdfArgs_t, lastblock) == 8, "km_c_UdfArgs_t.lastblock offset mismatch");
#endif

typedef struct km_c_TmpfsArgs {
    int32_t taVersion;
    uint64_t taNodesMax;
    int64_t taSizeMax;
    uint32_t taRootUid;
    uint32_t taRootGid;
    uint32_t taRootMode;
} km_c_TmpfsArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TmpfsArgs_t) == 40, "km_c_TmpfsArgs_t size mismatch");
_Static_assert(offsetof(km_c_TmpfsArgs_t, taVersion) == 0, "km_c_TmpfsArgs_t.taVersion offset mismatch");
_Static_assert(offsetof(km_c_TmpfsArgs_t, taNodesMax) == 8, "km_c_TmpfsArgs_t.taNodesMax offset mismatch");
_Static_assert(offsetof(km_c_TmpfsArgs_t, taSizeMax) == 16, "km_c_TmpfsArgs_t.taSizeMax offset mismatch");
_Static_assert(offsetof(km_c_TmpfsArgs_t, taRootUid) == 24, "km_c_TmpfsArgs_t.taRootUid offset mismatch");
_Static_assert(offsetof(km_c_TmpfsArgs_t, taRootGid) == 28, "km_c_TmpfsArgs_t.taRootGid offset mismatch");
_Static_assert(offsetof(km_c_TmpfsArgs_t, taRootMode) == 32, "km_c_TmpfsArgs_t.taRootMode offset mismatch");
#endif

typedef struct km_c_FusefsArgs {
    void* name;
    int32_t fd;
    int32_t maxRead;
    int32_t allowOther;
} km_c_FusefsArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FusefsArgs_t) == 24, "km_c_FusefsArgs_t size mismatch");
_Static_assert(offsetof(km_c_FusefsArgs_t, name) == 0, "km_c_FusefsArgs_t.name offset mismatch");
_Static_assert(offsetof(km_c_FusefsArgs_t, fd) == 8, "km_c_FusefsArgs_t.fd offset mismatch");
_Static_assert(offsetof(km_c_FusefsArgs_t, maxRead) == 12, "km_c_FusefsArgs_t.maxRead offset mismatch");
_Static_assert(offsetof(km_c_FusefsArgs_t, allowOther) == 16, "km_c_FusefsArgs_t.allowOther offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Kevent {
    uint64_t ident;
    int16_t filter;
    uint16_t flags;
    uint32_t fflags;
    int64_t data;
    void* udata;
} km_c_Kevent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Kevent_t) == 32, "km_c_Kevent_t size mismatch");
_Static_assert(offsetof(km_c_Kevent_t, ident) == 0, "km_c_Kevent_t.ident offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, filter) == 8, "km_c_Kevent_t.filter offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, flags) == 10, "km_c_Kevent_t.flags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, fflags) == 12, "km_c_Kevent_t.fflags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, data) == 16, "km_c_Kevent_t.data offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, udata) == 24, "km_c_Kevent_t.udata offset mismatch");
#endif

typedef struct km_c_Stat {
    uint32_t stMode;
    int32_t stDev;
    uint64_t stIno;
    uint32_t stNlink;
    uint32_t stUid;
    uint32_t stGid;
    int32_t stRdev;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int64_t stCtime;
    int64_t stCtimeNsec;
    int64_t stSize;
    int64_t stBlocks;
    int32_t stBlksize;
    uint32_t stFlags;
    uint32_t stGen;
    int64_t stBirthtime;
    int64_t stBirthtimeNsec;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 128, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 0, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 4, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 8, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 16, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 20, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 24, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 28, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 32, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtimeNsec) == 40, "km_c_Stat_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 48, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtimeNsec) == 56, "km_c_Stat_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 64, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtimeNsec) == 72, "km_c_Stat_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 80, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlocks) == 88, "km_c_Stat_t.stBlocks offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 96, "km_c_Stat_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stFlags) == 100, "km_c_Stat_t.stFlags offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGen) == 104, "km_c_Stat_t.stGen offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBirthtime) == 112, "km_c_Stat_t.stBirthtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBirthtimeNsec) == 120, "km_c_Stat_t.stBirthtimeNsec offset mismatch");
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

typedef struct km_c_Sockpeercred {
    uint32_t uid;
    uint32_t gid;
    int32_t pid;
} km_c_Sockpeercred_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sockpeercred_t) == 12, "km_c_Sockpeercred_t size mismatch");
_Static_assert(offsetof(km_c_Sockpeercred_t, uid) == 0, "km_c_Sockpeercred_t.uid offset mismatch");
_Static_assert(offsetof(km_c_Sockpeercred_t, gid) == 4, "km_c_Sockpeercred_t.gid offset mismatch");
_Static_assert(offsetof(km_c_Sockpeercred_t, pid) == 8, "km_c_Sockpeercred_t.pid offset mismatch");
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

typedef struct km_c_DlPhdrInfo {
    uint64_t dlpiAddr;
    void* dlpiName;
    void* dlpiPhdr;
    uint16_t dlpiPhnum;
} km_c_DlPhdrInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DlPhdrInfo_t) == 32, "km_c_DlPhdrInfo_t size mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiAddr) == 0, "km_c_DlPhdrInfo_t.dlpiAddr offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiName) == 8, "km_c_DlPhdrInfo_t.dlpiName offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiPhdr) == 16, "km_c_DlPhdrInfo_t.dlpiPhdr offset mismatch");
_Static_assert(offsetof(km_c_DlPhdrInfo_t, dlpiPhnum) == 24, "km_c_DlPhdrInfo_t.dlpiPhnum offset mismatch");
#endif

typedef struct km_c_KinfoVmentry {
    uint64_t kveStart;
    uint64_t kveEnd;
    uint64_t kveGuard;
    uint64_t kveFspace;
    uint64_t kveFspaceAugment;
    uint64_t kveOffset;
    int32_t kveWiredCount;
    int32_t kveEtype;
    int32_t kveProtection;
    int32_t kveMaxProtection;
    int32_t kveAdvice;
    int32_t kveInheritance;
    uint8_t kveFlags;
} km_c_KinfoVmentry_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_KinfoVmentry_t) == 80, "km_c_KinfoVmentry_t size mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveStart) == 0, "km_c_KinfoVmentry_t.kveStart offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveEnd) == 8, "km_c_KinfoVmentry_t.kveEnd offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveGuard) == 16, "km_c_KinfoVmentry_t.kveGuard offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveFspace) == 24, "km_c_KinfoVmentry_t.kveFspace offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveFspaceAugment) == 32, "km_c_KinfoVmentry_t.kveFspaceAugment offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveOffset) == 40, "km_c_KinfoVmentry_t.kveOffset offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveWiredCount) == 48, "km_c_KinfoVmentry_t.kveWiredCount offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveEtype) == 52, "km_c_KinfoVmentry_t.kveEtype offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveProtection) == 56, "km_c_KinfoVmentry_t.kveProtection offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveMaxProtection) == 60, "km_c_KinfoVmentry_t.kveMaxProtection offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveAdvice) == 64, "km_c_KinfoVmentry_t.kveAdvice offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveInheritance) == 68, "km_c_KinfoVmentry_t.kveInheritance offset mismatch");
_Static_assert(offsetof(km_c_KinfoVmentry_t, kveFlags) == 72, "km_c_KinfoVmentry_t.kveFlags offset mismatch");
#endif

typedef struct km_c_PtraceState {
    int32_t peReportEvent;
    int32_t peOtherPid;
    int32_t peTid;
} km_c_PtraceState_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceState_t) == 12, "km_c_PtraceState_t size mismatch");
_Static_assert(offsetof(km_c_PtraceState_t, peReportEvent) == 0, "km_c_PtraceState_t.peReportEvent offset mismatch");
_Static_assert(offsetof(km_c_PtraceState_t, peOtherPid) == 4, "km_c_PtraceState_t.peOtherPid offset mismatch");
_Static_assert(offsetof(km_c_PtraceState_t, peTid) == 8, "km_c_PtraceState_t.peTid offset mismatch");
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

typedef struct km_c_TcpInfo {
    uint8_t tcpiState;
    uint8_t tcpiCaState;
    uint8_t tcpiRetransmits;
    uint8_t tcpiProbes;
    uint8_t tcpiBackoff;
    uint8_t tcpiOptions;
    uint8_t tcpiSndWscale;
    uint8_t tcpiRcvWscale;
    uint32_t tcpiRto;
    uint32_t tcpiAto;
    uint32_t tcpiSndMss;
    uint32_t tcpiRcvMss;
    uint32_t tcpiUnacked;
    uint32_t tcpiSacked;
    uint32_t tcpiLost;
    uint32_t tcpiRetrans;
    uint32_t tcpiFackets;
    uint32_t tcpiLastDataSent;
    uint32_t tcpiLastAckSent;
    uint32_t tcpiLastDataRecv;
    uint32_t tcpiLastAckRecv;
    uint32_t tcpiPmtu;
    uint32_t tcpiRcvSsthresh;
    uint32_t tcpiRtt;
    uint32_t tcpiRttvar;
    uint32_t tcpiSndSsthresh;
    uint32_t tcpiSndCwnd;
    uint32_t tcpiAdvmss;
    uint32_t tcpiReordering;
    uint32_t tcpiRcvRtt;
    uint32_t tcpiRcvSpace;
    uint32_t tcpiSndWnd;
    uint32_t tcpiSndNxt;
    uint32_t tcpiRcvNxt;
    uint32_t tcpiToeTid;
    uint32_t tcpiSndRexmitpack;
    uint32_t tcpiRcvOoopack;
    uint32_t tcpiSndZerowin;
    uint32_t tcpiRttmin;
    uint32_t tcpiMaxSndwnd;
    uint32_t tcpiRcvAdv;
    uint32_t tcpiRcvUp;
    uint32_t tcpiSndUna;
    uint32_t tcpiSndUp;
    uint32_t tcpiSndWl1;
    uint32_t tcpiSndWl2;
    uint32_t tcpiSndMax;
    uint32_t tcpiTsRecent;
    uint32_t tcpiTsRecentAge;
    uint32_t tcpiRfbufCnt;
    uint32_t tcpiRfbufTs;
    uint32_t tcpiSoRcvSbCc;
    uint32_t tcpiSoRcvSbHiwat;
    uint32_t tcpiSoRcvSbLowat;
    uint32_t tcpiSoRcvSbWat;
    uint32_t tcpiSoSndSbCc;
    uint32_t tcpiSoSndSbHiwat;
    uint32_t tcpiSoSndSbLowat;
    uint32_t tcpiSoSndSbWat;
} km_c_TcpInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TcpInfo_t) == 212, "km_c_TcpInfo_t size mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiState) == 0, "km_c_TcpInfo_t.tcpiState offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiCaState) == 1, "km_c_TcpInfo_t.tcpiCaState offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRetransmits) == 2, "km_c_TcpInfo_t.tcpiRetransmits offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiProbes) == 3, "km_c_TcpInfo_t.tcpiProbes offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBackoff) == 4, "km_c_TcpInfo_t.tcpiBackoff offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiOptions) == 5, "km_c_TcpInfo_t.tcpiOptions offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndWscale) == 6, "km_c_TcpInfo_t.tcpiSndWscale offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvWscale) == 7, "km_c_TcpInfo_t.tcpiRcvWscale offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRto) == 8, "km_c_TcpInfo_t.tcpiRto offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiAto) == 12, "km_c_TcpInfo_t.tcpiAto offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndMss) == 16, "km_c_TcpInfo_t.tcpiSndMss offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvMss) == 20, "km_c_TcpInfo_t.tcpiRcvMss offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiUnacked) == 24, "km_c_TcpInfo_t.tcpiUnacked offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSacked) == 28, "km_c_TcpInfo_t.tcpiSacked offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLost) == 32, "km_c_TcpInfo_t.tcpiLost offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRetrans) == 36, "km_c_TcpInfo_t.tcpiRetrans offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiFackets) == 40, "km_c_TcpInfo_t.tcpiFackets offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastDataSent) == 44, "km_c_TcpInfo_t.tcpiLastDataSent offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastAckSent) == 48, "km_c_TcpInfo_t.tcpiLastAckSent offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastDataRecv) == 52, "km_c_TcpInfo_t.tcpiLastDataRecv offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastAckRecv) == 56, "km_c_TcpInfo_t.tcpiLastAckRecv offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiPmtu) == 60, "km_c_TcpInfo_t.tcpiPmtu offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvSsthresh) == 64, "km_c_TcpInfo_t.tcpiRcvSsthresh offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRtt) == 68, "km_c_TcpInfo_t.tcpiRtt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRttvar) == 72, "km_c_TcpInfo_t.tcpiRttvar offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndSsthresh) == 76, "km_c_TcpInfo_t.tcpiSndSsthresh offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndCwnd) == 80, "km_c_TcpInfo_t.tcpiSndCwnd offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiAdvmss) == 84, "km_c_TcpInfo_t.tcpiAdvmss offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiReordering) == 88, "km_c_TcpInfo_t.tcpiReordering offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvRtt) == 92, "km_c_TcpInfo_t.tcpiRcvRtt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvSpace) == 96, "km_c_TcpInfo_t.tcpiRcvSpace offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndWnd) == 100, "km_c_TcpInfo_t.tcpiSndWnd offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndNxt) == 104, "km_c_TcpInfo_t.tcpiSndNxt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvNxt) == 108, "km_c_TcpInfo_t.tcpiRcvNxt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiToeTid) == 112, "km_c_TcpInfo_t.tcpiToeTid offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndRexmitpack) == 116, "km_c_TcpInfo_t.tcpiSndRexmitpack offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvOoopack) == 120, "km_c_TcpInfo_t.tcpiRcvOoopack offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndZerowin) == 124, "km_c_TcpInfo_t.tcpiSndZerowin offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRttmin) == 128, "km_c_TcpInfo_t.tcpiRttmin offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiMaxSndwnd) == 132, "km_c_TcpInfo_t.tcpiMaxSndwnd offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvAdv) == 136, "km_c_TcpInfo_t.tcpiRcvAdv offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvUp) == 140, "km_c_TcpInfo_t.tcpiRcvUp offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndUna) == 144, "km_c_TcpInfo_t.tcpiSndUna offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndUp) == 148, "km_c_TcpInfo_t.tcpiSndUp offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndWl1) == 152, "km_c_TcpInfo_t.tcpiSndWl1 offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndWl2) == 156, "km_c_TcpInfo_t.tcpiSndWl2 offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndMax) == 160, "km_c_TcpInfo_t.tcpiSndMax offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiTsRecent) == 164, "km_c_TcpInfo_t.tcpiTsRecent offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiTsRecentAge) == 168, "km_c_TcpInfo_t.tcpiTsRecentAge offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRfbufCnt) == 172, "km_c_TcpInfo_t.tcpiRfbufCnt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRfbufTs) == 176, "km_c_TcpInfo_t.tcpiRfbufTs offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoRcvSbCc) == 180, "km_c_TcpInfo_t.tcpiSoRcvSbCc offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoRcvSbHiwat) == 184, "km_c_TcpInfo_t.tcpiSoRcvSbHiwat offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoRcvSbLowat) == 188, "km_c_TcpInfo_t.tcpiSoRcvSbLowat offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoRcvSbWat) == 192, "km_c_TcpInfo_t.tcpiSoRcvSbWat offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoSndSbCc) == 196, "km_c_TcpInfo_t.tcpiSoSndSbCc offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoSndSbHiwat) == 200, "km_c_TcpInfo_t.tcpiSoSndSbHiwat offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoSndSbLowat) == 204, "km_c_TcpInfo_t.tcpiSoSndSbLowat offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSoSndSbWat) == 208, "km_c_TcpInfo_t.tcpiSoSndSbWat offset mismatch");
#endif

typedef struct km_v_Entry {
    void* m0;
    void* m1;
} km_v_Entry_t;

int32_t libcUnixBsdNetbsdlikeOpenbsdGettimeofday(void* tp, void* tz);
int32_t libcUnixBsdNetbsdlikeOpenbsdSettimeofday(void* tp, void* tz);
int32_t libcUnixBsdNetbsdlikeOpenbsdPledge(const char* promises, const char* execpromises);
int32_t libcUnixBsdNetbsdlikeOpenbsdUnveil(const char* path, const char* permissions);
int64_t libcUnixBsdNetbsdlikeOpenbsdStrtonum(const char* nptr, int64_t minval, int64_t maxval, void* errstr);
int32_t libcUnixBsdNetbsdlikeOpenbsdDup3(int32_t src, int32_t dst, int32_t flags);
int32_t libcUnixBsdNetbsdlikeOpenbsdChflags(const char* path, uint32_t flags);
int32_t libcUnixBsdNetbsdlikeOpenbsdFchflags(int32_t fd, uint32_t flags);
int32_t libcUnixBsdNetbsdlikeOpenbsdChflagsat(int32_t fd, const char* path, uint32_t flags, int32_t atflag);
int32_t libcUnixBsdNetbsdlikeOpenbsdDirfd(void* dirp);
int32_t libcUnixBsdNetbsdlikeOpenbsdGetnameinfo(void* sa, uint32_t salen, char* host, uint64_t hostlen, char* serv, uint64_t servlen, int32_t flags);
int32_t libcUnixBsdNetbsdlikeOpenbsdGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixBsdNetbsdlikeOpenbsdGetresuid(void* ruid, void* euid, void* suid);
int32_t libcUnixBsdNetbsdlikeOpenbsdKevent(int32_t kq, void* changelist, int32_t nchanges, void* eventlist, int32_t nevents, void* timeout);
int32_t libcUnixBsdNetbsdlikeOpenbsdMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixBsdNetbsdlikeOpenbsdGetthrid(void);
int32_t libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixBsdNetbsdlikeOpenbsdPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixBsdNetbsdlikeOpenbsdPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixBsdNetbsdlikeOpenbsdPthreadMainNp(void);
void libcUnixBsdNetbsdlikeOpenbsdPthreadGetNameNp(uint64_t tid, char* name, uint64_t len);
void libcUnixBsdNetbsdlikeOpenbsdPthreadSetNameNp(uint64_t tid, const char* name);
int32_t libcUnixBsdNetbsdlikeOpenbsdPthreadStacksegNp(uint64_t thread, void* sinfo);
int32_t libcUnixBsdNetbsdlikeOpenbsdOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixBsdNetbsdlikeOpenbsdForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixBsdNetbsdlikeOpenbsdSysctl(void* name, uint32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdNetbsdlikeOpenbsdSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcUnixBsdNetbsdlikeOpenbsdSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcUnixBsdNetbsdlikeOpenbsdPtrace(int32_t request, int32_t pid, char* addr, int32_t data);
int32_t libcUnixBsdNetbsdlikeOpenbsdUtrace(const char* label, void* addr, uint64_t len);
void* libcUnixBsdNetbsdlikeOpenbsdMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixBsdNetbsdlikeOpenbsdDlIteratePhdr(void* callback, void* data);
void* libcUnixBsdNetbsdlikeOpenbsdUselocale(void* loc);
void libcUnixBsdNetbsdlikeOpenbsdFreelocale(void* loc);
void* libcUnixBsdNetbsdlikeOpenbsdNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixBsdNetbsdlikeOpenbsdDuplocale(void* base);
void libcUnixBsdNetbsdlikeOpenbsdExplicitBzero(void* s, uint64_t len);
void libcUnixBsdNetbsdlikeOpenbsdSetproctitle(const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void libcUnixBsdNetbsdlikeOpenbsdFreezero(void* ptr, uint64_t size);
void* libcUnixBsdNetbsdlikeOpenbsdMallocConceal(uint64_t size);
void* libcUnixBsdNetbsdlikeOpenbsdCallocConceal(uint64_t nmemb, uint64_t size);
void libcUnixBsdNetbsdlikeOpenbsdSrand48Deterministic(int64_t seed);
void* libcUnixBsdNetbsdlikeOpenbsdSeed48Deterministic(void* xseed);
void libcUnixBsdNetbsdlikeOpenbsdLcong48Deterministic(void* p);
void* libcUnixBsdNetbsdlikeOpenbsdLsearch(void* key, void* base, void* nelp, uint64_t width, void* compar);
void* libcUnixBsdNetbsdlikeOpenbsdLfind(void* key, void* base, void* nelp, uint64_t width, void* compar);
int32_t libcUnixBsdNetbsdlikeOpenbsdHcreate(uint64_t nelt);
void libcUnixBsdNetbsdlikeOpenbsdHdestroy(void);
void* libcUnixBsdNetbsdlikeOpenbsdHsearch(void* entry, uint32_t action);
int32_t libcUnixBsdNetbsdlikeOpenbsdFutex(void* uaddr, int32_t op, int32_t val, void* timeout, void* uaddr2);
int32_t libcUnixBsdNetbsdlikeOpenbsdMimmutable(void* addr, uint64_t len);
int32_t libcUnixBsdNetbsdlikeOpenbsdReboot(int32_t mode);
int32_t libcUnixBsdNetbsdlikeOpenbsdStatfs(const char* path, void* buf);
int32_t libcUnixBsdNetbsdlikeOpenbsdFstatfs(int32_t fd, void* buf);
int32_t libcUnixBsdNetbsdlikeOpenbsdGetmntinfo(void* mntbufp, int32_t flags);
int32_t libcUnixBsdNetbsdlikeOpenbsdGetfsstat(void* buf, uint64_t bufsize, int32_t flags);
int32_t libcUnixBsdNetbsdlikeOpenbsdElfAuxInfo(int32_t aux, void* buf, int32_t buflen);
uint64_t libcUnixBsdNetbsdlikeOpenbsdBacktrace(void* addrlist, uint64_t len);
void* libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbols(void* addrlist, uint64_t len);
int32_t libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFd(void* addrlist, uint64_t len, int32_t fd);
void* libcUnixBsdNetbsdlikeOpenbsdBacktraceSymbolsFmt(void* addrlist, uint64_t len, const char* fmt);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_NETBSDLIKE_OPENBSD_UNIX_BSD_NETBSDLIKE_OPENBSD_WRAPPER_H */
