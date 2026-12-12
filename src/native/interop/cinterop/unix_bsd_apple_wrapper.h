#ifndef LIBC_UNIX_BSD_APPLE_UNIX_BSD_APPLE_WRAPPER_H
#define LIBC_UNIX_BSD_APPLE_UNIX_BSD_APPLE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    int32_t unused1;
    uint64_t glOffs;
    int32_t unused2;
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

typedef struct km_c_MachTimebaseInfo {
    uint32_t numer;
    uint32_t denom;
} km_c_MachTimebaseInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MachTimebaseInfo_t) == 8, "km_c_MachTimebaseInfo_t size mismatch");
_Static_assert(offsetof(km_c_MachTimebaseInfo_t, numer) == 0, "km_c_MachTimebaseInfo_t.numer offset mismatch");
_Static_assert(offsetof(km_c_MachTimebaseInfo_t, denom) == 4, "km_c_MachTimebaseInfo_t.denom offset mismatch");
#endif

typedef struct km_c_Sigaction {
    uint64_t saSigaction;
    uint32_t saMask;
    int32_t saFlags;
} km_c_Sigaction_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sigaction_t) == 16, "km_c_Sigaction_t size mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saSigaction) == 0, "km_c_Sigaction_t.saSigaction offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saMask) == 8, "km_c_Sigaction_t.saMask offset mismatch");
_Static_assert(offsetof(km_c_Sigaction_t, saFlags) == 12, "km_c_Sigaction_t.saFlags offset mismatch");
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

typedef struct km_c_FstoreT {
    uint32_t fstFlags;
    int32_t fstPosmode;
    int64_t fstOffset;
    int64_t fstLength;
    int64_t fstBytesalloc;
} km_c_FstoreT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FstoreT_t) == 32, "km_c_FstoreT_t size mismatch");
_Static_assert(offsetof(km_c_FstoreT_t, fstFlags) == 0, "km_c_FstoreT_t.fstFlags offset mismatch");
_Static_assert(offsetof(km_c_FstoreT_t, fstPosmode) == 4, "km_c_FstoreT_t.fstPosmode offset mismatch");
_Static_assert(offsetof(km_c_FstoreT_t, fstOffset) == 8, "km_c_FstoreT_t.fstOffset offset mismatch");
_Static_assert(offsetof(km_c_FstoreT_t, fstLength) == 16, "km_c_FstoreT_t.fstLength offset mismatch");
_Static_assert(offsetof(km_c_FstoreT_t, fstBytesalloc) == 24, "km_c_FstoreT_t.fstBytesalloc offset mismatch");
#endif

typedef struct km_c_FpunchholeT {
    uint32_t fpFlags;
    uint32_t reserved;
    int64_t fpOffset;
    int64_t fpLength;
} km_c_FpunchholeT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FpunchholeT_t) == 24, "km_c_FpunchholeT_t size mismatch");
_Static_assert(offsetof(km_c_FpunchholeT_t, fpFlags) == 0, "km_c_FpunchholeT_t.fpFlags offset mismatch");
_Static_assert(offsetof(km_c_FpunchholeT_t, reserved) == 4, "km_c_FpunchholeT_t.reserved offset mismatch");
_Static_assert(offsetof(km_c_FpunchholeT_t, fpOffset) == 8, "km_c_FpunchholeT_t.fpOffset offset mismatch");
_Static_assert(offsetof(km_c_FpunchholeT_t, fpLength) == 16, "km_c_FpunchholeT_t.fpLength offset mismatch");
#endif

typedef struct km_c_FtrimactivefileT {
    int64_t ftaOffset;
    int64_t ftaLength;
} km_c_FtrimactivefileT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FtrimactivefileT_t) == 16, "km_c_FtrimactivefileT_t size mismatch");
_Static_assert(offsetof(km_c_FtrimactivefileT_t, ftaOffset) == 0, "km_c_FtrimactivefileT_t.ftaOffset offset mismatch");
_Static_assert(offsetof(km_c_FtrimactivefileT_t, ftaLength) == 8, "km_c_FtrimactivefileT_t.ftaLength offset mismatch");
#endif

typedef struct km_c_FspecreadT {
    uint32_t fsrFlags;
    uint32_t reserved;
    int64_t fsrOffset;
    int64_t fsrLength;
} km_c_FspecreadT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FspecreadT_t) == 24, "km_c_FspecreadT_t size mismatch");
_Static_assert(offsetof(km_c_FspecreadT_t, fsrFlags) == 0, "km_c_FspecreadT_t.fsrFlags offset mismatch");
_Static_assert(offsetof(km_c_FspecreadT_t, reserved) == 4, "km_c_FspecreadT_t.reserved offset mismatch");
_Static_assert(offsetof(km_c_FspecreadT_t, fsrOffset) == 8, "km_c_FspecreadT_t.fsrOffset offset mismatch");
_Static_assert(offsetof(km_c_FspecreadT_t, fsrLength) == 16, "km_c_FspecreadT_t.fsrLength offset mismatch");
#endif

typedef struct km_c_Radvisory {
    int64_t raOffset;
    int32_t raCount;
} km_c_Radvisory_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Radvisory_t) == 16, "km_c_Radvisory_t size mismatch");
_Static_assert(offsetof(km_c_Radvisory_t, raOffset) == 0, "km_c_Radvisory_t.raOffset offset mismatch");
_Static_assert(offsetof(km_c_Radvisory_t, raCount) == 8, "km_c_Radvisory_t.raCount offset mismatch");
#endif

typedef struct km_c_Statvfs {
    uint64_t fBsize;
    uint64_t fFrsize;
    uint32_t fBlocks;
    uint32_t fBfree;
    uint32_t fBavail;
    uint32_t fFiles;
    uint32_t fFfree;
    uint32_t fFavail;
    uint64_t fFsid;
    uint64_t fFlag;
    uint64_t fNamemax;
} km_c_Statvfs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Statvfs_t) == 64, "km_c_Statvfs_t size mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBsize) == 0, "km_c_Statvfs_t.fBsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFrsize) == 8, "km_c_Statvfs_t.fFrsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBlocks) == 16, "km_c_Statvfs_t.fBlocks offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBfree) == 20, "km_c_Statvfs_t.fBfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBavail) == 24, "km_c_Statvfs_t.fBavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFiles) == 28, "km_c_Statvfs_t.fFiles offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFfree) == 32, "km_c_Statvfs_t.fFfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFavail) == 36, "km_c_Statvfs_t.fFavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFsid) == 40, "km_c_Statvfs_t.fFsid offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFlag) == 48, "km_c_Statvfs_t.fFlag offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fNamemax) == 56, "km_c_Statvfs_t.fNamemax offset mismatch");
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

typedef struct km_c_IfaMsghdr {
    uint16_t ifamMsglen;
    uint8_t ifamVersion;
    uint8_t ifamType;
    int32_t ifamAddrs;
    int32_t ifamFlags;
    uint16_t ifamIndex;
    int32_t ifamMetric;
} km_c_IfaMsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfaMsghdr_t) == 20, "km_c_IfaMsghdr_t size mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamMsglen) == 0, "km_c_IfaMsghdr_t.ifamMsglen offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamVersion) == 2, "km_c_IfaMsghdr_t.ifamVersion offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamType) == 3, "km_c_IfaMsghdr_t.ifamType offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamAddrs) == 4, "km_c_IfaMsghdr_t.ifamAddrs offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamFlags) == 8, "km_c_IfaMsghdr_t.ifamFlags offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamIndex) == 12, "km_c_IfaMsghdr_t.ifamIndex offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamMetric) == 16, "km_c_IfaMsghdr_t.ifamMetric offset mismatch");
#endif

typedef struct km_c_IfmaMsghdr {
    uint16_t ifmamMsglen;
    uint8_t ifmamVersion;
    uint8_t ifmamType;
    int32_t ifmamAddrs;
    int32_t ifmamFlags;
    uint16_t ifmamIndex;
} km_c_IfmaMsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfmaMsghdr_t) == 16, "km_c_IfmaMsghdr_t size mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamMsglen) == 0, "km_c_IfmaMsghdr_t.ifmamMsglen offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamVersion) == 2, "km_c_IfmaMsghdr_t.ifmamVersion offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamType) == 3, "km_c_IfmaMsghdr_t.ifmamType offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamAddrs) == 4, "km_c_IfmaMsghdr_t.ifmamAddrs offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamFlags) == 8, "km_c_IfmaMsghdr_t.ifmamFlags offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamIndex) == 12, "km_c_IfmaMsghdr_t.ifmamIndex offset mismatch");
#endif

typedef struct km_c_IfmaMsghdr2 {
    uint16_t ifmamMsglen;
    uint8_t ifmamVersion;
    uint8_t ifmamType;
    int32_t ifmamAddrs;
    int32_t ifmamFlags;
    uint16_t ifmamIndex;
    int32_t ifmamRefcount;
} km_c_IfmaMsghdr2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfmaMsghdr2_t) == 20, "km_c_IfmaMsghdr2_t size mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamMsglen) == 0, "km_c_IfmaMsghdr2_t.ifmamMsglen offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamVersion) == 2, "km_c_IfmaMsghdr2_t.ifmamVersion offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamType) == 3, "km_c_IfmaMsghdr2_t.ifmamType offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamAddrs) == 4, "km_c_IfmaMsghdr2_t.ifmamAddrs offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamFlags) == 8, "km_c_IfmaMsghdr2_t.ifmamFlags offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamIndex) == 12, "km_c_IfmaMsghdr2_t.ifmamIndex offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr2_t, ifmamRefcount) == 16, "km_c_IfmaMsghdr2_t.ifmamRefcount offset mismatch");
#endif

typedef struct km_c_Flock {
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
    int16_t lType;
    int16_t lWhence;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 24, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 0, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 8, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 16, "km_c_Flock_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 20, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 22, "km_c_Flock_t.lWhence offset mismatch");
#endif

typedef struct km_c_SfHdtr {
    void* headers;
    int32_t hdrCnt;
    void* trailers;
    int32_t trlCnt;
} km_c_SfHdtr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SfHdtr_t) == 32, "km_c_SfHdtr_t size mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, headers) == 0, "km_c_SfHdtr_t.headers offset mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, hdrCnt) == 8, "km_c_SfHdtr_t.hdrCnt offset mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, trailers) == 16, "km_c_SfHdtr_t.trailers offset mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, trlCnt) == 24, "km_c_SfHdtr_t.trlCnt offset mismatch");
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
    uint8_t intNCsPrecedes;
    uint8_t intPSepBySpace;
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
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 89, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 90, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 91, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 92, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 93, "km_c_Lconv_t.intNSignPosn offset mismatch");
#endif

typedef struct km_c_ProcTaskinfo {
    uint64_t ptiVirtualSize;
    uint64_t ptiResidentSize;
    uint64_t ptiTotalUser;
    uint64_t ptiTotalSystem;
    uint64_t ptiThreadsUser;
    uint64_t ptiThreadsSystem;
    int32_t ptiPolicy;
    int32_t ptiFaults;
    int32_t ptiPageins;
    int32_t ptiCowFaults;
    int32_t ptiMessagesSent;
    int32_t ptiMessagesReceived;
    int32_t ptiSyscallsMach;
    int32_t ptiSyscallsUnix;
    int32_t ptiCsw;
    int32_t ptiThreadnum;
    int32_t ptiNumrunning;
    int32_t ptiPriority;
} km_c_ProcTaskinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ProcTaskinfo_t) == 96, "km_c_ProcTaskinfo_t size mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiVirtualSize) == 0, "km_c_ProcTaskinfo_t.ptiVirtualSize offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiResidentSize) == 8, "km_c_ProcTaskinfo_t.ptiResidentSize offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiTotalUser) == 16, "km_c_ProcTaskinfo_t.ptiTotalUser offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiTotalSystem) == 24, "km_c_ProcTaskinfo_t.ptiTotalSystem offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiThreadsUser) == 32, "km_c_ProcTaskinfo_t.ptiThreadsUser offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiThreadsSystem) == 40, "km_c_ProcTaskinfo_t.ptiThreadsSystem offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiPolicy) == 48, "km_c_ProcTaskinfo_t.ptiPolicy offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiFaults) == 52, "km_c_ProcTaskinfo_t.ptiFaults offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiPageins) == 56, "km_c_ProcTaskinfo_t.ptiPageins offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiCowFaults) == 60, "km_c_ProcTaskinfo_t.ptiCowFaults offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiMessagesSent) == 64, "km_c_ProcTaskinfo_t.ptiMessagesSent offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiMessagesReceived) == 68, "km_c_ProcTaskinfo_t.ptiMessagesReceived offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiSyscallsMach) == 72, "km_c_ProcTaskinfo_t.ptiSyscallsMach offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiSyscallsUnix) == 76, "km_c_ProcTaskinfo_t.ptiSyscallsUnix offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiCsw) == 80, "km_c_ProcTaskinfo_t.ptiCsw offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiThreadnum) == 84, "km_c_ProcTaskinfo_t.ptiThreadnum offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiNumrunning) == 88, "km_c_ProcTaskinfo_t.ptiNumrunning offset mismatch");
_Static_assert(offsetof(km_c_ProcTaskinfo_t, ptiPriority) == 92, "km_c_ProcTaskinfo_t.ptiPriority offset mismatch");
#endif

typedef struct km_c_XswUsage {
    uint64_t xsuTotal;
    uint64_t xsuAvail;
    uint64_t xsuUsed;
    uint32_t xsuPagesize;
    int32_t xsuEncrypted;
} km_c_XswUsage_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XswUsage_t) == 32, "km_c_XswUsage_t size mismatch");
_Static_assert(offsetof(km_c_XswUsage_t, xsuTotal) == 0, "km_c_XswUsage_t.xsuTotal offset mismatch");
_Static_assert(offsetof(km_c_XswUsage_t, xsuAvail) == 8, "km_c_XswUsage_t.xsuAvail offset mismatch");
_Static_assert(offsetof(km_c_XswUsage_t, xsuUsed) == 16, "km_c_XswUsage_t.xsuUsed offset mismatch");
_Static_assert(offsetof(km_c_XswUsage_t, xsuPagesize) == 24, "km_c_XswUsage_t.xsuPagesize offset mismatch");
_Static_assert(offsetof(km_c_XswUsage_t, xsuEncrypted) == 28, "km_c_XswUsage_t.xsuEncrypted offset mismatch");
#endif

typedef struct km_c_MachHeader {
    uint32_t magic;
    int32_t cputype;
    int32_t cpusubtype;
    uint32_t filetype;
    uint32_t ncmds;
    uint32_t sizeofcmds;
    uint32_t flags;
} km_c_MachHeader_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MachHeader_t) == 28, "km_c_MachHeader_t size mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, magic) == 0, "km_c_MachHeader_t.magic offset mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, cputype) == 4, "km_c_MachHeader_t.cputype offset mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, cpusubtype) == 8, "km_c_MachHeader_t.cpusubtype offset mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, filetype) == 12, "km_c_MachHeader_t.filetype offset mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, ncmds) == 16, "km_c_MachHeader_t.ncmds offset mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, sizeofcmds) == 20, "km_c_MachHeader_t.sizeofcmds offset mismatch");
_Static_assert(offsetof(km_c_MachHeader_t, flags) == 24, "km_c_MachHeader_t.flags offset mismatch");
#endif

typedef struct km_c_MachHeader64 {
    uint32_t magic;
    int32_t cputype;
    int32_t cpusubtype;
    uint32_t filetype;
    uint32_t ncmds;
    uint32_t sizeofcmds;
    uint32_t flags;
    uint32_t reserved;
} km_c_MachHeader64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MachHeader64_t) == 32, "km_c_MachHeader64_t size mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, magic) == 0, "km_c_MachHeader64_t.magic offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, cputype) == 4, "km_c_MachHeader64_t.cputype offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, cpusubtype) == 8, "km_c_MachHeader64_t.cpusubtype offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, filetype) == 12, "km_c_MachHeader64_t.filetype offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, ncmds) == 16, "km_c_MachHeader64_t.ncmds offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, sizeofcmds) == 20, "km_c_MachHeader64_t.sizeofcmds offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, flags) == 24, "km_c_MachHeader64_t.flags offset mismatch");
_Static_assert(offsetof(km_c_MachHeader64_t, reserved) == 28, "km_c_MachHeader64_t.reserved offset mismatch");
#endif

typedef struct km_c_LoadCommand {
    uint32_t cmd;
    uint32_t cmdsize;
} km_c_LoadCommand_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LoadCommand_t) == 8, "km_c_LoadCommand_t size mismatch");
_Static_assert(offsetof(km_c_LoadCommand_t, cmd) == 0, "km_c_LoadCommand_t.cmd offset mismatch");
_Static_assert(offsetof(km_c_LoadCommand_t, cmdsize) == 4, "km_c_LoadCommand_t.cmdsize offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint16_t mode;
    uint16_t seq;
    int32_t key;
} km_c_IpcPerm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IpcPerm_t) == 24, "km_c_IpcPerm_t size mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, uid) == 0, "km_c_IpcPerm_t.uid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, gid) == 4, "km_c_IpcPerm_t.gid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cuid) == 8, "km_c_IpcPerm_t.cuid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cgid) == 12, "km_c_IpcPerm_t.cgid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, mode) == 16, "km_c_IpcPerm_t.mode offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 18, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, key) == 20, "km_c_IpcPerm_t.key offset mismatch");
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

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_SaEndpointsT {
    uint32_t saeSrcif;
    void* saeSrcaddr;
    uint32_t saeSrcaddrlen;
    void* saeDstaddr;
    uint32_t saeDstaddrlen;
} km_c_SaEndpointsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SaEndpointsT_t) == 40, "km_c_SaEndpointsT_t size mismatch");
_Static_assert(offsetof(km_c_SaEndpointsT_t, saeSrcif) == 0, "km_c_SaEndpointsT_t.saeSrcif offset mismatch");
_Static_assert(offsetof(km_c_SaEndpointsT_t, saeSrcaddr) == 8, "km_c_SaEndpointsT_t.saeSrcaddr offset mismatch");
_Static_assert(offsetof(km_c_SaEndpointsT_t, saeSrcaddrlen) == 16, "km_c_SaEndpointsT_t.saeSrcaddrlen offset mismatch");
_Static_assert(offsetof(km_c_SaEndpointsT_t, saeDstaddr) == 24, "km_c_SaEndpointsT_t.saeDstaddr offset mismatch");
_Static_assert(offsetof(km_c_SaEndpointsT_t, saeDstaddrlen) == 32, "km_c_SaEndpointsT_t.saeDstaddrlen offset mismatch");
#endif

typedef struct km_c_Timex {
    uint32_t modes;
    int64_t offset;
    int64_t freq;
    int64_t maxerror;
    int64_t esterror;
    int32_t status;
    int64_t constant;
    int64_t precision;
    int64_t tolerance;
    int64_t ppsfreq;
    int64_t jitter;
    int32_t shift;
    int64_t stabil;
    int64_t jitcnt;
    int64_t calcnt;
    int64_t errcnt;
    int64_t stbcnt;
} km_c_Timex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timex_t) == 136, "km_c_Timex_t size mismatch");
_Static_assert(offsetof(km_c_Timex_t, modes) == 0, "km_c_Timex_t.modes offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, offset) == 8, "km_c_Timex_t.offset offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, freq) == 16, "km_c_Timex_t.freq offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, maxerror) == 24, "km_c_Timex_t.maxerror offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, esterror) == 32, "km_c_Timex_t.esterror offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, status) == 40, "km_c_Timex_t.status offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, constant) == 48, "km_c_Timex_t.constant offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, precision) == 56, "km_c_Timex_t.precision offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, tolerance) == 64, "km_c_Timex_t.tolerance offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, ppsfreq) == 72, "km_c_Timex_t.ppsfreq offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, jitter) == 80, "km_c_Timex_t.jitter offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, shift) == 88, "km_c_Timex_t.shift offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, stabil) == 96, "km_c_Timex_t.stabil offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, jitcnt) == 104, "km_c_Timex_t.jitcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, calcnt) == 112, "km_c_Timex_t.calcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, errcnt) == 120, "km_c_Timex_t.errcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, stbcnt) == 128, "km_c_Timex_t.stbcnt offset mismatch");
#endif

typedef struct km_c_ThreadStandardPolicy {
    uint32_t noData;
} km_c_ThreadStandardPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadStandardPolicy_t) == 4, "km_c_ThreadStandardPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadStandardPolicy_t, noData) == 0, "km_c_ThreadStandardPolicy_t.noData offset mismatch");
#endif

typedef struct km_c_ThreadExtendedPolicy {
    int32_t timeshare;
} km_c_ThreadExtendedPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadExtendedPolicy_t) == 4, "km_c_ThreadExtendedPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadExtendedPolicy_t, timeshare) == 0, "km_c_ThreadExtendedPolicy_t.timeshare offset mismatch");
#endif

typedef struct km_c_ThreadTimeConstraintPolicy {
    uint32_t period;
    uint32_t computation;
    uint32_t constraint;
    int32_t preemptible;
} km_c_ThreadTimeConstraintPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadTimeConstraintPolicy_t) == 16, "km_c_ThreadTimeConstraintPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadTimeConstraintPolicy_t, period) == 0, "km_c_ThreadTimeConstraintPolicy_t.period offset mismatch");
_Static_assert(offsetof(km_c_ThreadTimeConstraintPolicy_t, computation) == 4, "km_c_ThreadTimeConstraintPolicy_t.computation offset mismatch");
_Static_assert(offsetof(km_c_ThreadTimeConstraintPolicy_t, constraint) == 8, "km_c_ThreadTimeConstraintPolicy_t.constraint offset mismatch");
_Static_assert(offsetof(km_c_ThreadTimeConstraintPolicy_t, preemptible) == 12, "km_c_ThreadTimeConstraintPolicy_t.preemptible offset mismatch");
#endif

typedef struct km_c_ThreadPrecedencePolicy {
    int32_t importance;
} km_c_ThreadPrecedencePolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadPrecedencePolicy_t) == 4, "km_c_ThreadPrecedencePolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadPrecedencePolicy_t, importance) == 0, "km_c_ThreadPrecedencePolicy_t.importance offset mismatch");
#endif

typedef struct km_c_ThreadAffinityPolicy {
    int32_t affinityTag;
} km_c_ThreadAffinityPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadAffinityPolicy_t) == 4, "km_c_ThreadAffinityPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadAffinityPolicy_t, affinityTag) == 0, "km_c_ThreadAffinityPolicy_t.affinityTag offset mismatch");
#endif

typedef struct km_c_ThreadBackgroundPolicy {
    int32_t priority;
} km_c_ThreadBackgroundPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadBackgroundPolicy_t) == 4, "km_c_ThreadBackgroundPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadBackgroundPolicy_t, priority) == 0, "km_c_ThreadBackgroundPolicy_t.priority offset mismatch");
#endif

typedef struct km_c_ThreadLatencyQosPolicy {
    int32_t threadLatencyQosTier;
} km_c_ThreadLatencyQosPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadLatencyQosPolicy_t) == 4, "km_c_ThreadLatencyQosPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadLatencyQosPolicy_t, threadLatencyQosTier) == 0, "km_c_ThreadLatencyQosPolicy_t.threadLatencyQosTier offset mismatch");
#endif

typedef struct km_c_ThreadThroughputQosPolicy {
    int32_t threadThroughputQosTier;
} km_c_ThreadThroughputQosPolicy_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadThroughputQosPolicy_t) == 4, "km_c_ThreadThroughputQosPolicy_t size mismatch");
_Static_assert(offsetof(km_c_ThreadThroughputQosPolicy_t, threadThroughputQosTier) == 0, "km_c_ThreadThroughputQosPolicy_t.threadThroughputQosTier offset mismatch");
#endif

typedef struct km_c_MallocStatisticsT {
    uint32_t blocksInUse;
    uint64_t sizeInUse;
    uint64_t maxSizeInUse;
    uint64_t sizeAllocated;
} km_c_MallocStatisticsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MallocStatisticsT_t) == 32, "km_c_MallocStatisticsT_t size mismatch");
_Static_assert(offsetof(km_c_MallocStatisticsT_t, blocksInUse) == 0, "km_c_MallocStatisticsT_t.blocksInUse offset mismatch");
_Static_assert(offsetof(km_c_MallocStatisticsT_t, sizeInUse) == 8, "km_c_MallocStatisticsT_t.sizeInUse offset mismatch");
_Static_assert(offsetof(km_c_MallocStatisticsT_t, maxSizeInUse) == 16, "km_c_MallocStatisticsT_t.maxSizeInUse offset mismatch");
_Static_assert(offsetof(km_c_MallocStatisticsT_t, sizeAllocated) == 24, "km_c_MallocStatisticsT_t.sizeAllocated offset mismatch");
#endif

typedef struct km_c_Mstats {
    uint64_t bytesTotal;
    uint64_t chunksUsed;
    uint64_t bytesUsed;
    uint64_t chunksFree;
    uint64_t bytesFree;
} km_c_Mstats_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mstats_t) == 40, "km_c_Mstats_t size mismatch");
_Static_assert(offsetof(km_c_Mstats_t, bytesTotal) == 0, "km_c_Mstats_t.bytesTotal offset mismatch");
_Static_assert(offsetof(km_c_Mstats_t, chunksUsed) == 8, "km_c_Mstats_t.chunksUsed offset mismatch");
_Static_assert(offsetof(km_c_Mstats_t, bytesUsed) == 16, "km_c_Mstats_t.bytesUsed offset mismatch");
_Static_assert(offsetof(km_c_Mstats_t, chunksFree) == 24, "km_c_Mstats_t.chunksFree offset mismatch");
_Static_assert(offsetof(km_c_Mstats_t, bytesFree) == 32, "km_c_Mstats_t.bytesFree offset mismatch");
#endif

typedef struct km_c_VmRangeT {
    uint64_t address;
    uint64_t size;
} km_c_VmRangeT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_VmRangeT_t) == 16, "km_c_VmRangeT_t size mismatch");
_Static_assert(offsetof(km_c_VmRangeT_t, address) == 0, "km_c_VmRangeT_t.address offset mismatch");
_Static_assert(offsetof(km_c_VmRangeT_t, size) == 8, "km_c_VmRangeT_t.size offset mismatch");
#endif

typedef struct km_c_VmStatistics {
    uint32_t freeCount;
    uint32_t activeCount;
    uint32_t inactiveCount;
    uint32_t wireCount;
    uint32_t zeroFillCount;
    uint32_t reactivations;
    uint32_t pageins;
    uint32_t pageouts;
    uint32_t faults;
    uint32_t cowFaults;
    uint32_t lookups;
    uint32_t hits;
    uint32_t purgeableCount;
    uint32_t purges;
    uint32_t speculativeCount;
} km_c_VmStatistics_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_VmStatistics_t) == 60, "km_c_VmStatistics_t size mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, freeCount) == 0, "km_c_VmStatistics_t.freeCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, activeCount) == 4, "km_c_VmStatistics_t.activeCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, inactiveCount) == 8, "km_c_VmStatistics_t.inactiveCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, wireCount) == 12, "km_c_VmStatistics_t.wireCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, zeroFillCount) == 16, "km_c_VmStatistics_t.zeroFillCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, reactivations) == 20, "km_c_VmStatistics_t.reactivations offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, pageins) == 24, "km_c_VmStatistics_t.pageins offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, pageouts) == 28, "km_c_VmStatistics_t.pageouts offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, faults) == 32, "km_c_VmStatistics_t.faults offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, cowFaults) == 36, "km_c_VmStatistics_t.cowFaults offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, lookups) == 40, "km_c_VmStatistics_t.lookups offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, hits) == 44, "km_c_VmStatistics_t.hits offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, purgeableCount) == 48, "km_c_VmStatistics_t.purgeableCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, purges) == 52, "km_c_VmStatistics_t.purges offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics_t, speculativeCount) == 56, "km_c_VmStatistics_t.speculativeCount offset mismatch");
#endif

typedef struct km_c_Attrlist {
    uint16_t bitmapcount;
    uint16_t reserved;
    uint32_t commonattr;
    uint32_t volattr;
    uint32_t dirattr;
    uint32_t fileattr;
    uint32_t forkattr;
} km_c_Attrlist_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Attrlist_t) == 24, "km_c_Attrlist_t size mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, bitmapcount) == 0, "km_c_Attrlist_t.bitmapcount offset mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, reserved) == 2, "km_c_Attrlist_t.reserved offset mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, commonattr) == 4, "km_c_Attrlist_t.commonattr offset mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, volattr) == 8, "km_c_Attrlist_t.volattr offset mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, dirattr) == 12, "km_c_Attrlist_t.dirattr offset mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, fileattr) == 16, "km_c_Attrlist_t.fileattr offset mismatch");
_Static_assert(offsetof(km_c_Attrlist_t, forkattr) == 20, "km_c_Attrlist_t.forkattr offset mismatch");
#endif

typedef struct km_c_AttrreferenceT {
    int32_t attrDataoffset;
    uint32_t attrLength;
} km_c_AttrreferenceT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AttrreferenceT_t) == 8, "km_c_AttrreferenceT_t size mismatch");
_Static_assert(offsetof(km_c_AttrreferenceT_t, attrDataoffset) == 0, "km_c_AttrreferenceT_t.attrDataoffset offset mismatch");
_Static_assert(offsetof(km_c_AttrreferenceT_t, attrLength) == 4, "km_c_AttrreferenceT_t.attrLength offset mismatch");
#endif

typedef struct km_c_AttributeSetT {
    uint32_t commonattr;
    uint32_t volattr;
    uint32_t dirattr;
    uint32_t fileattr;
    uint32_t forkattr;
} km_c_AttributeSetT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AttributeSetT_t) == 20, "km_c_AttributeSetT_t size mismatch");
_Static_assert(offsetof(km_c_AttributeSetT_t, commonattr) == 0, "km_c_AttributeSetT_t.commonattr offset mismatch");
_Static_assert(offsetof(km_c_AttributeSetT_t, volattr) == 4, "km_c_AttributeSetT_t.volattr offset mismatch");
_Static_assert(offsetof(km_c_AttributeSetT_t, dirattr) == 8, "km_c_AttributeSetT_t.dirattr offset mismatch");
_Static_assert(offsetof(km_c_AttributeSetT_t, fileattr) == 12, "km_c_AttributeSetT_t.fileattr offset mismatch");
_Static_assert(offsetof(km_c_AttributeSetT_t, forkattr) == 16, "km_c_AttributeSetT_t.forkattr offset mismatch");
#endif

typedef struct __attribute__((aligned(8))) km_c_TcpConnectionInfo {
    uint8_t tcpiState;
    uint8_t tcpiSndWscale;
    uint8_t tcpiRcvWscale;
    uint8_t pad1;
    uint32_t tcpiOptions;
    uint32_t tcpiFlags;
    uint32_t tcpiRto;
    uint32_t tcpiMaxseg;
    uint32_t tcpiSndSsthresh;
    uint32_t tcpiSndCwnd;
    uint32_t tcpiSndWnd;
    uint32_t tcpiSndSbbytes;
    uint32_t tcpiRcvWnd;
    uint32_t tcpiRttcur;
    uint32_t tcpiSrtt;
    uint32_t tcpiRttvar;
    uint32_t tcpiTfoCookieReq;
    uint32_t tcpiTfoCookieRcv;
    uint32_t tcpiTfoSynLoss;
    uint32_t tcpiTfoSynDataSent;
    uint32_t tcpiTfoSynDataAcked;
    uint32_t tcpiTfoSynDataRcv;
    uint32_t tcpiTfoCookieReqRcv;
    uint32_t tcpiTfoCookieSent;
    uint32_t tcpiTfoCookieInvalid;
    uint32_t tcpiTfoCookieWrong;
    uint32_t tcpiTfoNoCookieRcv;
    uint32_t tcpiTfoHeuristicsDisable;
    uint32_t tcpiTfoSendBlackhole;
    uint32_t tcpiTfoRecvBlackhole;
    uint32_t tcpiTfoOnebyteProxy;
    uint32_t pad2;
    uint64_t tcpiTxpackets;
    uint64_t tcpiTxbytes;
    uint64_t tcpiTxretransmitbytes;
    uint64_t tcpiRxpackets;
    uint64_t tcpiRxbytes;
    uint64_t tcpiRxoutoforderbytes;
    uint64_t tcpiRxretransmitpackets;
} km_c_TcpConnectionInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TcpConnectionInfo_t) == 176, "km_c_TcpConnectionInfo_t size mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiState) == 0, "km_c_TcpConnectionInfo_t.tcpiState offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiSndWscale) == 1, "km_c_TcpConnectionInfo_t.tcpiSndWscale offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRcvWscale) == 2, "km_c_TcpConnectionInfo_t.tcpiRcvWscale offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, pad1) == 3, "km_c_TcpConnectionInfo_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiOptions) == 4, "km_c_TcpConnectionInfo_t.tcpiOptions offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiFlags) == 8, "km_c_TcpConnectionInfo_t.tcpiFlags offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRto) == 12, "km_c_TcpConnectionInfo_t.tcpiRto offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiMaxseg) == 16, "km_c_TcpConnectionInfo_t.tcpiMaxseg offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiSndSsthresh) == 20, "km_c_TcpConnectionInfo_t.tcpiSndSsthresh offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiSndCwnd) == 24, "km_c_TcpConnectionInfo_t.tcpiSndCwnd offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiSndWnd) == 28, "km_c_TcpConnectionInfo_t.tcpiSndWnd offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiSndSbbytes) == 32, "km_c_TcpConnectionInfo_t.tcpiSndSbbytes offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRcvWnd) == 36, "km_c_TcpConnectionInfo_t.tcpiRcvWnd offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRttcur) == 40, "km_c_TcpConnectionInfo_t.tcpiRttcur offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiSrtt) == 44, "km_c_TcpConnectionInfo_t.tcpiSrtt offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRttvar) == 48, "km_c_TcpConnectionInfo_t.tcpiRttvar offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoCookieReq) == 52, "km_c_TcpConnectionInfo_t.tcpiTfoCookieReq offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoCookieRcv) == 56, "km_c_TcpConnectionInfo_t.tcpiTfoCookieRcv offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoSynLoss) == 60, "km_c_TcpConnectionInfo_t.tcpiTfoSynLoss offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoSynDataSent) == 64, "km_c_TcpConnectionInfo_t.tcpiTfoSynDataSent offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoSynDataAcked) == 68, "km_c_TcpConnectionInfo_t.tcpiTfoSynDataAcked offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoSynDataRcv) == 72, "km_c_TcpConnectionInfo_t.tcpiTfoSynDataRcv offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoCookieReqRcv) == 76, "km_c_TcpConnectionInfo_t.tcpiTfoCookieReqRcv offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoCookieSent) == 80, "km_c_TcpConnectionInfo_t.tcpiTfoCookieSent offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoCookieInvalid) == 84, "km_c_TcpConnectionInfo_t.tcpiTfoCookieInvalid offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoCookieWrong) == 88, "km_c_TcpConnectionInfo_t.tcpiTfoCookieWrong offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoNoCookieRcv) == 92, "km_c_TcpConnectionInfo_t.tcpiTfoNoCookieRcv offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoHeuristicsDisable) == 96, "km_c_TcpConnectionInfo_t.tcpiTfoHeuristicsDisable offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoSendBlackhole) == 100, "km_c_TcpConnectionInfo_t.tcpiTfoSendBlackhole offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoRecvBlackhole) == 104, "km_c_TcpConnectionInfo_t.tcpiTfoRecvBlackhole offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTfoOnebyteProxy) == 108, "km_c_TcpConnectionInfo_t.tcpiTfoOnebyteProxy offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, pad2) == 112, "km_c_TcpConnectionInfo_t.pad2 offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTxpackets) == 120, "km_c_TcpConnectionInfo_t.tcpiTxpackets offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTxbytes) == 128, "km_c_TcpConnectionInfo_t.tcpiTxbytes offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiTxretransmitbytes) == 136, "km_c_TcpConnectionInfo_t.tcpiTxretransmitbytes offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRxpackets) == 144, "km_c_TcpConnectionInfo_t.tcpiRxpackets offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRxbytes) == 152, "km_c_TcpConnectionInfo_t.tcpiRxbytes offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRxoutoforderbytes) == 160, "km_c_TcpConnectionInfo_t.tcpiRxoutoforderbytes offset mismatch");
_Static_assert(offsetof(km_c_TcpConnectionInfo_t, tcpiRxretransmitpackets) == 168, "km_c_TcpConnectionInfo_t.tcpiRxretransmitpackets offset mismatch");
#endif

typedef struct km_c_In6Addrlifetime {
    int64_t ia6tExpire;
    int64_t ia6tPreferred;
    uint32_t ia6tVltime;
    uint32_t ia6tPltime;
} km_c_In6Addrlifetime_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_In6Addrlifetime_t) == 24, "km_c_In6Addrlifetime_t size mismatch");
_Static_assert(offsetof(km_c_In6Addrlifetime_t, ia6tExpire) == 0, "km_c_In6Addrlifetime_t.ia6tExpire offset mismatch");
_Static_assert(offsetof(km_c_In6Addrlifetime_t, ia6tPreferred) == 8, "km_c_In6Addrlifetime_t.ia6tPreferred offset mismatch");
_Static_assert(offsetof(km_c_In6Addrlifetime_t, ia6tVltime) == 16, "km_c_In6Addrlifetime_t.ia6tVltime offset mismatch");
_Static_assert(offsetof(km_c_In6Addrlifetime_t, ia6tPltime) == 20, "km_c_In6Addrlifetime_t.ia6tPltime offset mismatch");
#endif

typedef struct km_c_In6Ifstat {
    uint64_t ifs6InReceive;
    uint64_t ifs6InHdrerr;
    uint64_t ifs6InToobig;
    uint64_t ifs6InNoroute;
    uint64_t ifs6InAddrerr;
    uint64_t ifs6InProtounknown;
    uint64_t ifs6InTruncated;
    uint64_t ifs6InDiscard;
    uint64_t ifs6InDeliver;
    uint64_t ifs6OutForward;
    uint64_t ifs6OutRequest;
    uint64_t ifs6OutDiscard;
    uint64_t ifs6OutFragok;
    uint64_t ifs6OutFragfail;
    uint64_t ifs6OutFragcreat;
    uint64_t ifs6ReassReqd;
    uint64_t ifs6ReassOk;
    uint64_t ifs6AtmfragRcvd;
    uint64_t ifs6ReassFail;
    uint64_t ifs6InMcast;
    uint64_t ifs6OutMcast;
    uint64_t ifs6CantfowardIcmp6;
    uint64_t ifs6AddrExpiryCnt;
    uint64_t ifs6PfxExpiryCnt;
    uint64_t ifs6DefrtrExpiryCnt;
} km_c_In6Ifstat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_In6Ifstat_t) == 200, "km_c_In6Ifstat_t size mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InReceive) == 0, "km_c_In6Ifstat_t.ifs6InReceive offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InHdrerr) == 8, "km_c_In6Ifstat_t.ifs6InHdrerr offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InToobig) == 16, "km_c_In6Ifstat_t.ifs6InToobig offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InNoroute) == 24, "km_c_In6Ifstat_t.ifs6InNoroute offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InAddrerr) == 32, "km_c_In6Ifstat_t.ifs6InAddrerr offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InProtounknown) == 40, "km_c_In6Ifstat_t.ifs6InProtounknown offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InTruncated) == 48, "km_c_In6Ifstat_t.ifs6InTruncated offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InDiscard) == 56, "km_c_In6Ifstat_t.ifs6InDiscard offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InDeliver) == 64, "km_c_In6Ifstat_t.ifs6InDeliver offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutForward) == 72, "km_c_In6Ifstat_t.ifs6OutForward offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutRequest) == 80, "km_c_In6Ifstat_t.ifs6OutRequest offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutDiscard) == 88, "km_c_In6Ifstat_t.ifs6OutDiscard offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutFragok) == 96, "km_c_In6Ifstat_t.ifs6OutFragok offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutFragfail) == 104, "km_c_In6Ifstat_t.ifs6OutFragfail offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutFragcreat) == 112, "km_c_In6Ifstat_t.ifs6OutFragcreat offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6ReassReqd) == 120, "km_c_In6Ifstat_t.ifs6ReassReqd offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6ReassOk) == 128, "km_c_In6Ifstat_t.ifs6ReassOk offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6AtmfragRcvd) == 136, "km_c_In6Ifstat_t.ifs6AtmfragRcvd offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6ReassFail) == 144, "km_c_In6Ifstat_t.ifs6ReassFail offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6InMcast) == 152, "km_c_In6Ifstat_t.ifs6InMcast offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6OutMcast) == 160, "km_c_In6Ifstat_t.ifs6OutMcast offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6CantfowardIcmp6) == 168, "km_c_In6Ifstat_t.ifs6CantfowardIcmp6 offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6AddrExpiryCnt) == 176, "km_c_In6Ifstat_t.ifs6AddrExpiryCnt offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6PfxExpiryCnt) == 184, "km_c_In6Ifstat_t.ifs6PfxExpiryCnt offset mismatch");
_Static_assert(offsetof(km_c_In6Ifstat_t, ifs6DefrtrExpiryCnt) == 192, "km_c_In6Ifstat_t.ifs6DefrtrExpiryCnt offset mismatch");
#endif

typedef struct km_c_Icmp6Ifstat {
    uint64_t ifs6InMsg;
    uint64_t ifs6InError;
    uint64_t ifs6InDstunreach;
    uint64_t ifs6InAdminprohib;
    uint64_t ifs6InTimeexceed;
    uint64_t ifs6InParamprob;
    uint64_t ifs6InPkttoobig;
    uint64_t ifs6InEcho;
    uint64_t ifs6InEchoreply;
    uint64_t ifs6InRoutersolicit;
    uint64_t ifs6InRouteradvert;
    uint64_t ifs6InNeighborsolicit;
    uint64_t ifs6InNeighboradvert;
    uint64_t ifs6InRedirect;
    uint64_t ifs6InMldquery;
    uint64_t ifs6InMldreport;
    uint64_t ifs6InMlddone;
    uint64_t ifs6OutMsg;
    uint64_t ifs6OutError;
    uint64_t ifs6OutDstunreach;
    uint64_t ifs6OutAdminprohib;
    uint64_t ifs6OutTimeexceed;
    uint64_t ifs6OutParamprob;
    uint64_t ifs6OutPkttoobig;
    uint64_t ifs6OutEcho;
    uint64_t ifs6OutEchoreply;
    uint64_t ifs6OutRoutersolicit;
    uint64_t ifs6OutRouteradvert;
    uint64_t ifs6OutNeighborsolicit;
    uint64_t ifs6OutNeighboradvert;
    uint64_t ifs6OutRedirect;
    uint64_t ifs6OutMldquery;
    uint64_t ifs6OutMldreport;
    uint64_t ifs6OutMlddone;
} km_c_Icmp6Ifstat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Icmp6Ifstat_t) == 272, "km_c_Icmp6Ifstat_t size mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InMsg) == 0, "km_c_Icmp6Ifstat_t.ifs6InMsg offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InError) == 8, "km_c_Icmp6Ifstat_t.ifs6InError offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InDstunreach) == 16, "km_c_Icmp6Ifstat_t.ifs6InDstunreach offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InAdminprohib) == 24, "km_c_Icmp6Ifstat_t.ifs6InAdminprohib offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InTimeexceed) == 32, "km_c_Icmp6Ifstat_t.ifs6InTimeexceed offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InParamprob) == 40, "km_c_Icmp6Ifstat_t.ifs6InParamprob offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InPkttoobig) == 48, "km_c_Icmp6Ifstat_t.ifs6InPkttoobig offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InEcho) == 56, "km_c_Icmp6Ifstat_t.ifs6InEcho offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InEchoreply) == 64, "km_c_Icmp6Ifstat_t.ifs6InEchoreply offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InRoutersolicit) == 72, "km_c_Icmp6Ifstat_t.ifs6InRoutersolicit offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InRouteradvert) == 80, "km_c_Icmp6Ifstat_t.ifs6InRouteradvert offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InNeighborsolicit) == 88, "km_c_Icmp6Ifstat_t.ifs6InNeighborsolicit offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InNeighboradvert) == 96, "km_c_Icmp6Ifstat_t.ifs6InNeighboradvert offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InRedirect) == 104, "km_c_Icmp6Ifstat_t.ifs6InRedirect offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InMldquery) == 112, "km_c_Icmp6Ifstat_t.ifs6InMldquery offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InMldreport) == 120, "km_c_Icmp6Ifstat_t.ifs6InMldreport offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6InMlddone) == 128, "km_c_Icmp6Ifstat_t.ifs6InMlddone offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutMsg) == 136, "km_c_Icmp6Ifstat_t.ifs6OutMsg offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutError) == 144, "km_c_Icmp6Ifstat_t.ifs6OutError offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutDstunreach) == 152, "km_c_Icmp6Ifstat_t.ifs6OutDstunreach offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutAdminprohib) == 160, "km_c_Icmp6Ifstat_t.ifs6OutAdminprohib offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutTimeexceed) == 168, "km_c_Icmp6Ifstat_t.ifs6OutTimeexceed offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutParamprob) == 176, "km_c_Icmp6Ifstat_t.ifs6OutParamprob offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutPkttoobig) == 184, "km_c_Icmp6Ifstat_t.ifs6OutPkttoobig offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutEcho) == 192, "km_c_Icmp6Ifstat_t.ifs6OutEcho offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutEchoreply) == 200, "km_c_Icmp6Ifstat_t.ifs6OutEchoreply offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutRoutersolicit) == 208, "km_c_Icmp6Ifstat_t.ifs6OutRoutersolicit offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutRouteradvert) == 216, "km_c_Icmp6Ifstat_t.ifs6OutRouteradvert offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutNeighborsolicit) == 224, "km_c_Icmp6Ifstat_t.ifs6OutNeighborsolicit offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutNeighboradvert) == 232, "km_c_Icmp6Ifstat_t.ifs6OutNeighboradvert offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutRedirect) == 240, "km_c_Icmp6Ifstat_t.ifs6OutRedirect offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutMldquery) == 248, "km_c_Icmp6Ifstat_t.ifs6OutMldquery offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutMldreport) == 256, "km_c_Icmp6Ifstat_t.ifs6OutMldreport offset mismatch");
_Static_assert(offsetof(km_c_Icmp6Ifstat_t, ifs6OutMlddone) == 264, "km_c_Icmp6Ifstat_t.ifs6OutMlddone offset mismatch");
#endif

typedef struct km_c_ProcFdinfo {
    int32_t procFd;
    uint32_t procFdtype;
} km_c_ProcFdinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ProcFdinfo_t) == 8, "km_c_ProcFdinfo_t size mismatch");
_Static_assert(offsetof(km_c_ProcFdinfo_t, procFd) == 0, "km_c_ProcFdinfo_t.procFd offset mismatch");
_Static_assert(offsetof(km_c_ProcFdinfo_t, procFdtype) == 4, "km_c_ProcFdinfo_t.procFdtype offset mismatch");
#endif

#pragma pack(push, 4)
typedef struct km_c_Kevent {
    uint64_t ident;
    int16_t filter;
    uint16_t flags;
    uint32_t fflags;
    int64_t data;
    void* udata;
} km_c_Kevent_t;
#pragma pack(pop)
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Kevent_t) == 32, "km_c_Kevent_t size mismatch");
_Static_assert(offsetof(km_c_Kevent_t, ident) == 0, "km_c_Kevent_t.ident offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, filter) == 8, "km_c_Kevent_t.filter offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, flags) == 10, "km_c_Kevent_t.flags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, fflags) == 12, "km_c_Kevent_t.fflags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, data) == 16, "km_c_Kevent_t.data offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, udata) == 24, "km_c_Kevent_t.udata offset mismatch");
#endif

typedef struct km_c_ProcessorBasicInfo {
    int32_t cpuType;
    int32_t cpuSubtype;
    int32_t running;
    int32_t slotNum;
    int32_t isMaster;
} km_c_ProcessorBasicInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ProcessorBasicInfo_t) == 20, "km_c_ProcessorBasicInfo_t size mismatch");
_Static_assert(offsetof(km_c_ProcessorBasicInfo_t, cpuType) == 0, "km_c_ProcessorBasicInfo_t.cpuType offset mismatch");
_Static_assert(offsetof(km_c_ProcessorBasicInfo_t, cpuSubtype) == 4, "km_c_ProcessorBasicInfo_t.cpuSubtype offset mismatch");
_Static_assert(offsetof(km_c_ProcessorBasicInfo_t, running) == 8, "km_c_ProcessorBasicInfo_t.running offset mismatch");
_Static_assert(offsetof(km_c_ProcessorBasicInfo_t, slotNum) == 12, "km_c_ProcessorBasicInfo_t.slotNum offset mismatch");
_Static_assert(offsetof(km_c_ProcessorBasicInfo_t, isMaster) == 16, "km_c_ProcessorBasicInfo_t.isMaster offset mismatch");
#endif

typedef struct km_c_ProcessorSetBasicInfo {
    int32_t processorCount;
    int32_t defaultPolicy;
} km_c_ProcessorSetBasicInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ProcessorSetBasicInfo_t) == 8, "km_c_ProcessorSetBasicInfo_t size mismatch");
_Static_assert(offsetof(km_c_ProcessorSetBasicInfo_t, processorCount) == 0, "km_c_ProcessorSetBasicInfo_t.processorCount offset mismatch");
_Static_assert(offsetof(km_c_ProcessorSetBasicInfo_t, defaultPolicy) == 4, "km_c_ProcessorSetBasicInfo_t.defaultPolicy offset mismatch");
#endif

typedef struct km_c_ProcessorSetLoadInfo {
    int32_t taskCount;
    int32_t threadCount;
    int32_t loadAverage;
    int32_t machFactor;
} km_c_ProcessorSetLoadInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ProcessorSetLoadInfo_t) == 16, "km_c_ProcessorSetLoadInfo_t size mismatch");
_Static_assert(offsetof(km_c_ProcessorSetLoadInfo_t, taskCount) == 0, "km_c_ProcessorSetLoadInfo_t.taskCount offset mismatch");
_Static_assert(offsetof(km_c_ProcessorSetLoadInfo_t, threadCount) == 4, "km_c_ProcessorSetLoadInfo_t.threadCount offset mismatch");
_Static_assert(offsetof(km_c_ProcessorSetLoadInfo_t, loadAverage) == 8, "km_c_ProcessorSetLoadInfo_t.loadAverage offset mismatch");
_Static_assert(offsetof(km_c_ProcessorSetLoadInfo_t, machFactor) == 12, "km_c_ProcessorSetLoadInfo_t.machFactor offset mismatch");
#endif

typedef struct km_c_TimeValueT {
    int32_t seconds;
    int32_t microseconds;
} km_c_TimeValueT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TimeValueT_t) == 8, "km_c_TimeValueT_t size mismatch");
_Static_assert(offsetof(km_c_TimeValueT_t, seconds) == 0, "km_c_TimeValueT_t.seconds offset mismatch");
_Static_assert(offsetof(km_c_TimeValueT_t, microseconds) == 4, "km_c_TimeValueT_t.microseconds offset mismatch");
#endif

typedef struct km_c_ThreadIdentifierInfo {
    uint64_t threadId;
    uint64_t threadHandle;
    uint64_t dispatchQaddr;
} km_c_ThreadIdentifierInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ThreadIdentifierInfo_t) == 24, "km_c_ThreadIdentifierInfo_t size mismatch");
_Static_assert(offsetof(km_c_ThreadIdentifierInfo_t, threadId) == 0, "km_c_ThreadIdentifierInfo_t.threadId offset mismatch");
_Static_assert(offsetof(km_c_ThreadIdentifierInfo_t, threadHandle) == 8, "km_c_ThreadIdentifierInfo_t.threadHandle offset mismatch");
_Static_assert(offsetof(km_c_ThreadIdentifierInfo_t, dispatchQaddr) == 16, "km_c_ThreadIdentifierInfo_t.dispatchQaddr offset mismatch");
#endif

#pragma pack(push, 8)
typedef struct km_c_VmStatistics64 {
    uint32_t freeCount;
    uint32_t activeCount;
    uint32_t inactiveCount;
    uint32_t wireCount;
    uint64_t zeroFillCount;
    uint64_t reactivations;
    uint64_t pageins;
    uint64_t pageouts;
    uint64_t faults;
    uint64_t cowFaults;
    uint64_t lookups;
    uint64_t hits;
    uint64_t purges;
    uint32_t purgeableCount;
    uint32_t speculativeCount;
    uint64_t decompressions;
    uint64_t compressions;
    uint64_t swapins;
    uint64_t swapouts;
    uint32_t compressorPageCount;
    uint32_t throttledCount;
    uint32_t externalPageCount;
    uint32_t internalPageCount;
    uint64_t totalUncompressedPagesInCompressor;
} km_c_VmStatistics64_t;
#pragma pack(pop)
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_VmStatistics64_t) == 152, "km_c_VmStatistics64_t size mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, freeCount) == 0, "km_c_VmStatistics64_t.freeCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, activeCount) == 4, "km_c_VmStatistics64_t.activeCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, inactiveCount) == 8, "km_c_VmStatistics64_t.inactiveCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, wireCount) == 12, "km_c_VmStatistics64_t.wireCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, zeroFillCount) == 16, "km_c_VmStatistics64_t.zeroFillCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, reactivations) == 24, "km_c_VmStatistics64_t.reactivations offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, pageins) == 32, "km_c_VmStatistics64_t.pageins offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, pageouts) == 40, "km_c_VmStatistics64_t.pageouts offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, faults) == 48, "km_c_VmStatistics64_t.faults offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, cowFaults) == 56, "km_c_VmStatistics64_t.cowFaults offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, lookups) == 64, "km_c_VmStatistics64_t.lookups offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, hits) == 72, "km_c_VmStatistics64_t.hits offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, purges) == 80, "km_c_VmStatistics64_t.purges offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, purgeableCount) == 88, "km_c_VmStatistics64_t.purgeableCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, speculativeCount) == 92, "km_c_VmStatistics64_t.speculativeCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, decompressions) == 96, "km_c_VmStatistics64_t.decompressions offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, compressions) == 104, "km_c_VmStatistics64_t.compressions offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, swapins) == 112, "km_c_VmStatistics64_t.swapins offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, swapouts) == 120, "km_c_VmStatistics64_t.swapouts offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, compressorPageCount) == 128, "km_c_VmStatistics64_t.compressorPageCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, throttledCount) == 132, "km_c_VmStatistics64_t.throttledCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, externalPageCount) == 136, "km_c_VmStatistics64_t.externalPageCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, internalPageCount) == 140, "km_c_VmStatistics64_t.internalPageCount offset mismatch");
_Static_assert(offsetof(km_c_VmStatistics64_t, totalUncompressedPagesInCompressor) == 144, "km_c_VmStatistics64_t.totalUncompressedPagesInCompressor offset mismatch");
#endif

#pragma pack(push, 4)
typedef struct km_c_Log2phys {
    uint32_t l2pFlags;
    int64_t l2pContigbytes;
    int64_t l2pDevoffset;
} km_c_Log2phys_t;
#pragma pack(pop)
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Log2phys_t) == 20, "km_c_Log2phys_t size mismatch");
_Static_assert(offsetof(km_c_Log2phys_t, l2pFlags) == 0, "km_c_Log2phys_t.l2pFlags offset mismatch");
_Static_assert(offsetof(km_c_Log2phys_t, l2pContigbytes) == 4, "km_c_Log2phys_t.l2pContigbytes offset mismatch");
_Static_assert(offsetof(km_c_Log2phys_t, l2pDevoffset) == 12, "km_c_Log2phys_t.l2pDevoffset offset mismatch");
#endif

typedef struct km_c_OsUnfairLockS {
    uint32_t osUnfairLockOpaque;
} km_c_OsUnfairLockS_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_OsUnfairLockS_t) == 4, "km_c_OsUnfairLockS_t size mismatch");
_Static_assert(offsetof(km_c_OsUnfairLockS_t, osUnfairLockOpaque) == 0, "km_c_OsUnfairLockS_t.osUnfairLockOpaque offset mismatch");
#endif

typedef struct __attribute__((packed)) km_c_SockaddrVm {
    uint8_t svmLen;
    uint8_t svmFamily;
    uint16_t svmReserved1;
    uint32_t svmPort;
    uint32_t svmCid;
} km_c_SockaddrVm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrVm_t) == 12, "km_c_SockaddrVm_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrVm_t, svmLen) == 0, "km_c_SockaddrVm_t.svmLen offset mismatch");
_Static_assert(offsetof(km_c_SockaddrVm_t, svmFamily) == 1, "km_c_SockaddrVm_t.svmFamily offset mismatch");
_Static_assert(offsetof(km_c_SockaddrVm_t, svmReserved1) == 2, "km_c_SockaddrVm_t.svmReserved1 offset mismatch");
_Static_assert(offsetof(km_c_SockaddrVm_t, svmPort) == 4, "km_c_SockaddrVm_t.svmPort offset mismatch");
_Static_assert(offsetof(km_c_SockaddrVm_t, svmCid) == 8, "km_c_SockaddrVm_t.svmCid offset mismatch");
#endif

typedef struct km_c_Ifdevmtu {
    int32_t ifdmCurrent;
    int32_t ifdmMin;
    int32_t ifdmMax;
} km_c_Ifdevmtu_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ifdevmtu_t) == 12, "km_c_Ifdevmtu_t size mismatch");
_Static_assert(offsetof(km_c_Ifdevmtu_t, ifdmCurrent) == 0, "km_c_Ifdevmtu_t.ifdmCurrent offset mismatch");
_Static_assert(offsetof(km_c_Ifdevmtu_t, ifdmMin) == 4, "km_c_Ifdevmtu_t.ifdmMin offset mismatch");
_Static_assert(offsetof(km_c_Ifdevmtu_t, ifdmMax) == 8, "km_c_Ifdevmtu_t.ifdmMax offset mismatch");
#endif

typedef struct km_v_Mstats {
    uint64_t m0;
    uint64_t m1;
    uint64_t m2;
    uint64_t m3;
    uint64_t m4;
} km_v_Mstats_t;

uint32_t libcUnixBsdAppleGetMACHTASKSELF(void);
void libcUnixBsdAppleSetMACHTASKSELF(uint32_t km_val);
uint64_t libcUnixBsdAppleGetVMPAGESIZE(void);
void libcUnixBsdAppleSetgrent(void);
int32_t libcUnixBsdAppleDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixBsdAppleSemDestroy(void* sem);
int32_t libcUnixBsdAppleSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixBsdAppleAioRead(void* aiocbp);
int32_t libcUnixBsdAppleAioWrite(void* aiocbp);
int32_t libcUnixBsdAppleAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixBsdAppleAioError(void* aiocbp);
int64_t libcUnixBsdAppleAioReturn(void* aiocbp);
int32_t libcUnixBsdAppleAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixBsdAppleAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixBsdAppleChflags(const char* path, uint32_t flags);
int32_t libcUnixBsdAppleFchflags(int32_t fd, uint32_t flags);
int32_t libcUnixBsdAppleClockGetres(uint32_t clkId, void* tp);
int32_t libcUnixBsdAppleClockGettime(uint32_t clkId, void* tp);
int32_t libcUnixBsdAppleLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
int32_t libcUnixBsdAppleDirfd(void* dirp);
int32_t libcUnixBsdAppleLutimes(const char* file, void* times);
int32_t libcUnixBsdAppleGettimeofday(void* tp, void* tz);
void* libcUnixBsdAppleGetutxent(void);
void* libcUnixBsdAppleGetutxid(void* ut);
void* libcUnixBsdAppleGetutxline(void* ut);
void* libcUnixBsdApplePututxline(void* ut);
void libcUnixBsdAppleSetutxent(void);
void libcUnixBsdAppleEndutxent(void);
int32_t libcUnixBsdAppleUtmpxname(const char* file);
char* libcUnixBsdAppleAsctime(void* tm);
char* libcUnixBsdAppleCtime(void* clock);
void* libcUnixBsdAppleGetdate(const char* datestr);
char* libcUnixBsdAppleStrptime(const char* buf, const char* format, void* timeptr);
char* libcUnixBsdAppleAsctimeR(void* tm, char* result);
char* libcUnixBsdAppleCtimeR(void* clock, char* result);
int32_t libcUnixBsdAppleGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixBsdAppleMincore(void* addr, uint64_t len, char* vec);
int32_t libcUnixBsdAppleSysctlnametomib(const char* name, void* mibp, void* sizep);
int32_t libcUnixBsdAppleMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixBsdAppleSemget(int32_t key, int32_t nsems, int32_t semflg);
int32_t libcUnixBsdAppleSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdAppleSemop(int32_t semid, void* sops, uint64_t nsops);
int32_t libcUnixBsdAppleShmOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdAppleFtok(const char* pathname, int32_t projId);
void* libcUnixBsdAppleShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixBsdAppleShmdt(void* shmaddr);
int32_t libcUnixBsdAppleShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixBsdAppleShmget(int32_t key, uint64_t size, int32_t shmflg);
int32_t libcUnixBsdAppleSysctl(void* name, uint32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdAppleSysctlbyname(const char* name, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
uint64_t libcUnixBsdAppleMachAbsoluteTime(void);
int32_t libcUnixBsdAppleMachTimebaseInfo(void* info);
uint32_t libcUnixBsdAppleMachHostSelf(void);
uint32_t libcUnixBsdAppleMachThreadSelf(void);
int32_t libcUnixBsdApplePthreadCondTimedwaitRelativeNp(void* cond, void* lock, void* timeout);
int32_t libcUnixBsdApplePthreadAttrGetscope(void* attr, void* contentionscope);
int32_t libcUnixBsdApplePthreadAttrGetstackaddr(void* attr, void* stackaddr);
int32_t libcUnixBsdApplePthreadAttrGetdetachstate(void* attr, void* detachstate);
int32_t libcUnixBsdApplePthreadAttrSetscope(void* attr, int32_t contentionscope);
int32_t libcUnixBsdApplePthreadAttrSetstackaddr(void* attr, void* stackaddr);
int32_t libcUnixBsdApplePthreadSetnameNp(const char* name);
int32_t libcUnixBsdApplePthreadGetnameNp(uint64_t thread, char* name, uint64_t len);
uint32_t libcUnixBsdApplePthreadMachThreadNp(uint64_t thread);
uint64_t libcUnixBsdApplePthreadFromMachThreadNp(uint32_t port);
void* libcUnixBsdApplePthreadGetStackaddrNp(uint64_t thread);
uint64_t libcUnixBsdApplePthreadGetStacksizeNp(uint64_t thread);
int32_t libcUnixBsdApplePthreadMainNp(void);
int32_t libcUnixBsdApplePthreadThreadidNp(uint64_t thread, void* threadId);
void libcUnixBsdApplePthreadJitWriteProtectNp(int32_t enabled);
int32_t libcUnixBsdApplePthreadJitWriteProtectSupportedNp(void);
int32_t libcUnixBsdApplePthreadJitWriteWithCallbackNp(void* callback, void* ctx);
void libcUnixBsdApplePthreadJitWriteFreezeCallbacksNp(void);
int32_t libcUnixBsdApplePthreadCpuNumberNp(void* cpuNumberOut);
int32_t libcUnixBsdAppleOsSyncWaitOnAddress(void* addr, uint64_t value, uint64_t size, uint32_t flags);
int32_t libcUnixBsdAppleOsSyncWaitOnAddressWithDeadline(void* addr, uint64_t value, uint64_t size, uint32_t flags, uint32_t clockid, uint64_t deadline);
int32_t libcUnixBsdAppleOsSyncWaitOnAddressWithTimeout(void* addr, uint64_t value, uint64_t size, uint32_t flags, uint32_t clockid, uint64_t timeoutNs);
int32_t libcUnixBsdAppleOsSyncWakeByAddressAny(void* addr, uint64_t size, uint32_t flags);
int32_t libcUnixBsdAppleOsSyncWakeByAddressAll(void* addr, uint64_t size, uint32_t flags);
void libcUnixBsdAppleOsUnfairLockLock(void* lock);
bool libcUnixBsdAppleOsUnfairLockTrylock(void* lock);
void libcUnixBsdAppleOsUnfairLockUnlock(void* lock);
void libcUnixBsdAppleOsUnfairLockAssertOwner(void* lock);
void libcUnixBsdAppleOsUnfairLockAssertNotOwner(void* lock);
void* libcUnixBsdAppleOsLogCreate(const char* subsystem, const char* category);
bool libcUnixBsdAppleOsLogTypeEnabled(void* oslog, uint8_t tpe);
uint64_t libcUnixBsdAppleOsSignpostIdMakeWithPointer(void* arg0Log, void* ptr);
uint64_t libcUnixBsdAppleOsSignpostIdGenerate(void* arg0Log);
bool libcUnixBsdAppleOsSignpostEnabled(void* arg0Log);
int32_t libcUnixBsdAppleThreadPolicySet(uint32_t thread, uint32_t flavor, void* policyInfo, uint32_t count);
int32_t libcUnixBsdAppleThreadPolicyGet(uint32_t thread, uint32_t flavor, void* policyInfo, void* count, void* getDefault);
int32_t libcUnixBsdAppleThreadInfo(uint32_t targetAct, uint32_t flavor, void* threadInfoOut, void* threadInfoOutCnt);
void* libcUnixBsdAppleError(void);
int32_t libcUnixBsdAppleBacktrace(void* buf, int32_t sz);
void* libcUnixBsdAppleBacktraceSymbols(void* addrs, int32_t sz);
void libcUnixBsdAppleBacktraceSymbolsFd(void* addrs, int32_t sz, int32_t fd);
int32_t libcUnixBsdAppleBacktraceFromFp(void* startfp, void* array, int32_t size);
void libcUnixBsdAppleBacktraceImageOffsets(void* array, void* imageOffsets, int32_t size);
uint64_t libcUnixBsdAppleBacktraceAsync(void* array, uint64_t length, void* taskId);
int32_t libcUnixBsdAppleStatfs(const char* path, void* buf);
int32_t libcUnixBsdAppleFstatfs(int32_t fd, void* buf);
int32_t libcUnixBsdAppleKevent(int32_t kq, void* changelist, int32_t nchanges, void* eventlist, int32_t nevents, void* timeout);
int32_t libcUnixBsdAppleKevent64(int32_t kq, void* changelist, int32_t nchanges, void* eventlist, int32_t nevents, uint32_t flags, void* timeout);
int32_t libcUnixBsdAppleMount(const char* src, const char* target, int32_t flags, void* data);
int32_t libcUnixBsdAppleFmount(const char* src, int32_t fd, int32_t flags, void* data);
int32_t libcUnixBsdApplePtrace(int32_t request, int32_t pid, char* addr, int32_t data);
int32_t libcUnixBsdAppleQuotactl(const char* special, int32_t cmd, int32_t id, char* data);
int32_t libcUnixBsdAppleSethostname(const char* name, int32_t len);
int32_t libcUnixBsdAppleSendfile(int32_t fd, int32_t s, int64_t offset, void* len, void* hdtr, int32_t flags);
int32_t libcUnixBsdAppleFutimens(int32_t fd, void* times);
int32_t libcUnixBsdAppleUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixBsdAppleOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixBsdAppleForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixBsdAppleLoginTty(int32_t fd);
void* libcUnixBsdAppleDuplocale(void* base);
int32_t libcUnixBsdAppleFreelocale(void* loc);
void* libcUnixBsdAppleLocaleconvL(void* loc);
void* libcUnixBsdAppleNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixBsdAppleUselocale(void* loc);
const char* libcUnixBsdAppleQuerylocale(int32_t mask, void* loc);
int32_t libcUnixBsdAppleGetpriority(int32_t which, uint32_t who);
int32_t libcUnixBsdAppleSetpriority(int32_t which, uint32_t who, int32_t prio);
int32_t libcUnixBsdAppleGetdomainname(char* name, int32_t len);
int32_t libcUnixBsdAppleSetdomainname(const char* name, int32_t len);
int64_t libcUnixBsdApplePreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixBsdApplePwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixBsdAppleGetxattr(const char* path, const char* name, void* value, uint64_t size, uint32_t position, int32_t flags);
int64_t libcUnixBsdAppleFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size, uint32_t position, int32_t flags);
int32_t libcUnixBsdAppleSetxattr(const char* path, const char* name, void* value, uint64_t size, uint32_t position, int32_t flags);
int32_t libcUnixBsdAppleFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, uint32_t position, int32_t flags);
int64_t libcUnixBsdAppleListxattr(const char* path, char* list, uint64_t size, int32_t flags);
int64_t libcUnixBsdAppleFlistxattr(int32_t filedes, char* list, uint64_t size, int32_t flags);
int32_t libcUnixBsdAppleRemovexattr(const char* path, const char* name, int32_t flags);
int32_t libcUnixBsdAppleRenamexNp(const char* from, const char* to, uint32_t flags);
int32_t libcUnixBsdAppleRenameatxNp(int32_t fromfd, const char* from, int32_t tofd, const char* to, uint32_t flags);
int32_t libcUnixBsdAppleFremovexattr(int32_t filedes, const char* name, int32_t flags);
int32_t libcUnixBsdAppleGetgrouplist(const char* name, int32_t basegid, void* groups, void* ngroups);
int32_t libcUnixBsdAppleInitgroups(const char* user, int32_t basegroup);
int32_t libcUnixBsdAppleWaitid(uint32_t idtype, uint32_t id, void* infop, int32_t options);
void* libcUnixBsdAppleBrk(void* addr);
void* libcUnixBsdAppleSbrk(int32_t increment);
int32_t libcUnixBsdAppleSettimeofday(void* tv, void* tz);
uint32_t libcUnixBsdAppleDyldImageCount(void);
void* libcUnixBsdAppleDyldGetImageHeader(uint32_t imageIndex);
int64_t libcUnixBsdAppleDyldGetImageVmaddrSlide(uint32_t imageIndex);
const char* libcUnixBsdAppleDyldGetImageName(uint32_t imageIndex);
int32_t libcUnixBsdApplePosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixBsdApplePosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixBsdApplePosixSpawnattrInit(void* attr);
int32_t libcUnixBsdApplePosixSpawnattrDestroy(void* attr);
int32_t libcUnixBsdApplePosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixBsdApplePosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixBsdApplePosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixBsdApplePosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixBsdApplePosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixBsdApplePosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixBsdApplePosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixBsdApplePosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixBsdApplePosixSpawnattrSetarchprefNp(void* attr, uint64_t count, void* pref, void* subpref, void* ocount);
int32_t libcUnixBsdApplePosixSpawnattrGetarchprefNp(void* attr, uint64_t count, void* pref, void* subpref, void* ocount);
int32_t libcUnixBsdApplePosixSpawnattrGetbinprefNp(void* attr, uint64_t count, void* pref, void* ocount);
int32_t libcUnixBsdApplePosixSpawnattrSetbinprefNp(void* attr, uint64_t count, void* pref, void* ocount);
int32_t libcUnixBsdApplePosixSpawnFileActionsInit(void* actions);
int32_t libcUnixBsdApplePosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixBsdApplePosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint16_t mode);
int32_t libcUnixBsdApplePosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixBsdApplePosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
int32_t libcUnixBsdAppleUname(void* buf);
int32_t libcUnixBsdAppleConnectx(int32_t arg0Socket, void* endpoints, uint32_t associd, uint32_t flags, void* iov, uint32_t iovcnt, void* len, void* connid);
int32_t libcUnixBsdAppleDisconnectx(int32_t arg0Socket, uint32_t associd, uint32_t connid);
int32_t libcUnixBsdAppleNtpAdjtime(void* buf);
int32_t libcUnixBsdAppleNtpGettime(void* buf);
int32_t libcUnixBsdAppleGetmntinfo(void* mntbufp, int32_t flags);
int32_t libcUnixBsdAppleGetfsstat(void* mntbufp, int32_t bufsize, int32_t flags);
int32_t libcUnixBsdAppleClonefile(const char* src, const char* dst, uint32_t flags);
int32_t libcUnixBsdAppleClonefileat(int32_t srcDirfd, const char* src, int32_t dstDirfd, const char* dst, uint32_t flags);
int32_t libcUnixBsdAppleFclonefileat(int32_t srcfd, int32_t dstDirfd, const char* dst, uint32_t flags);
int32_t libcUnixBsdAppleCopyfile(const char* from, const char* to, void* state, uint32_t flags);
int32_t libcUnixBsdAppleFcopyfile(int32_t from, int32_t to, void* state, uint32_t flags);
int32_t libcUnixBsdAppleCopyfileStateFree(void* s);
void* libcUnixBsdAppleCopyfileStateAlloc(void);
int32_t libcUnixBsdAppleCopyfileStateGet(void* s, uint32_t flags, void* dst);
int32_t libcUnixBsdAppleCopyfileStateSet(void* s, uint32_t flags, void* src);
char* libcUnixBsdAppleMachErrorString(int32_t errorValue);
int32_t libcUnixBsdAppleMemsetS(void* s, uint64_t smax, int32_t c, uint64_t n);
void libcUnixBsdAppleMemsetPattern4(void* b, void* pattern4, uint64_t len);
void libcUnixBsdAppleMemsetPattern8(void* b, void* pattern8, uint64_t len);
void libcUnixBsdAppleMemsetPattern16(void* b, void* pattern16, uint64_t len);
int64_t libcUnixBsdAppleStrtonum(const char* numstr, int64_t minval, int64_t maxval, void* errstrp);
void libcUnixBsdAppleMstats(void* km_ret);
void libcUnixBsdAppleMallocPrintf(const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdAppleMallocZoneCheck(void* zone);
void libcUnixBsdAppleMallocZonePrint(void* zone, int32_t verbose);
void libcUnixBsdAppleMallocZoneStatistics(void* zone, void* stats);
void libcUnixBsdAppleMallocZoneLog(void* zone, void* address);
void libcUnixBsdAppleMallocZonePrintPtrInfo(void* ptr);
void* libcUnixBsdAppleMallocDefaultZone(void);
void* libcUnixBsdAppleMallocZoneFromPtr(void* ptr);
void* libcUnixBsdAppleMallocZoneMalloc(void* zone, uint64_t size);
void* libcUnixBsdAppleMallocZoneValloc(void* zone, uint64_t size);
void* libcUnixBsdAppleMallocZoneCalloc(void* zone, uint64_t numItems, uint64_t size);
void* libcUnixBsdAppleMallocZoneRealloc(void* zone, void* ptr, uint64_t size);
void libcUnixBsdAppleMallocZoneFree(void* zone, void* ptr);
int32_t libcUnixBsdAppleProcListpids(uint32_t t, uint32_t typeinfo, void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcListallpids(void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcListpgrppids(int32_t pgrpid, void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcListchildpids(int32_t ppid, void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcPidinfo(int32_t pid, int32_t flavor, uint64_t arg, void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcPidfdinfo(int32_t pid, int32_t fd, int32_t flavor, void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcPidfileportinfo(int32_t pid, uint32_t fileport, int32_t flavor, void* buffer, int32_t buffersize);
int32_t libcUnixBsdAppleProcPidpath(int32_t pid, void* buffer, uint32_t buffersize);
int32_t libcUnixBsdAppleProcName(int32_t pid, void* buffer, uint32_t buffersize);
int32_t libcUnixBsdAppleProcRegionfilename(int32_t pid, uint64_t address, void* buffer, uint32_t buffersize);
int32_t libcUnixBsdAppleProcKmsgbuf(void* buffer, uint32_t buffersize);
int32_t libcUnixBsdAppleProcLibversion(void* major, void* minor);
int32_t libcUnixBsdAppleProcPidRusage(int32_t pid, int32_t flavor, void* buffer);
int32_t libcUnixBsdAppleProcSetNoSmt(void);
int32_t libcUnixBsdAppleProcSetthreadNoSmt(void);
int32_t libcUnixBsdAppleProcSetCsm(uint32_t flags);
int32_t libcUnixBsdAppleProcSetthreadCsm(uint32_t flags);
int32_t libcUnixBsdAppleGethostuuid(void* id, void* timeout);
int64_t libcUnixBsdAppleGethostid(void);
void libcUnixBsdAppleSethostid(int64_t hostid);
int32_t libcUnixBsdAppleCCRandomGenerateBytes(void* bytes, uint64_t size);
int32_t libcUnixBsdAppleGetentropy(void* buf, uint64_t buflen);
int32_t libcUnixBsdAppleNsgetExecutablePath(char* buf, void* bufsize);
void* libcUnixBsdAppleNsgetArgv(void);
void* libcUnixBsdAppleNsgetArgc(void);
void* libcUnixBsdAppleNsgetEnviron(void);
void* libcUnixBsdAppleNsgetProgname(void);
int32_t libcUnixBsdAppleMachVmMap(uint32_t targetTask, void* address, uint64_t size, uint64_t mask, int32_t flags, uint32_t object, uint64_t offset, int32_t copy, int32_t curProtection, int32_t maxProtection, uint32_t inheritance);
int32_t libcUnixBsdAppleVmAllocate(uint32_t targetTask, void* address, uint64_t size, int32_t flags);
int32_t libcUnixBsdAppleVmDeallocate(uint32_t targetTask, uint64_t address, uint64_t size);
int32_t libcUnixBsdAppleHostStatistics64(uint32_t hostPriv, int32_t flavor, void* hostInfo64Out, void* hostInfo64OutCnt);
int32_t libcUnixBsdAppleHostProcessorInfo(uint32_t host, int32_t flavor, void* outProcessorCount, void* outProcessorInfo, void* outProcessorInfoCnt);
int32_t libcUnixBsdAppleTaskForPid(uint32_t host, int32_t pid, void* task);
int32_t libcUnixBsdAppleTaskInfo(uint32_t host, uint32_t flavor, void* taskInfoOut, void* taskInfoCount);
int32_t libcUnixBsdAppleTaskCreate(uint32_t targetTask, void* ledgers, uint32_t ledgersCnt, int32_t inheritMemory, void* childTask);
int32_t libcUnixBsdAppleTaskTerminate(uint32_t targetTask);
int32_t libcUnixBsdAppleTaskThreads(uint32_t targetTask, void* actList, void* actListCnt);
int32_t libcUnixBsdAppleHostStatistics(uint32_t hostPriv, int32_t flavor, void* hostInfoOut, void* hostInfoOutCnt);
uint32_t libcUnixBsdAppleSysdirStartSearchPathEnumeration(uint32_t dir, uint32_t domainMask);
uint32_t libcUnixBsdAppleSysdirGetNextSearchPathEnumeration(uint32_t state, char* path);
int32_t libcUnixBsdAppleGetattrlist(const char* path, void* attrList, void* attrBuf, uint64_t attrBufSize, uint32_t options);
int32_t libcUnixBsdAppleFgetattrlist(int32_t fd, void* attrList, void* attrBuf, uint64_t attrBufSize, uint32_t options);
int32_t libcUnixBsdAppleGetattrlistat(int32_t fd, const char* path, void* attrList, void* attrBuf, uint64_t attrBufSize, uint64_t options);
int32_t libcUnixBsdAppleSetattrlist(const char* path, void* attrList, void* attrBuf, uint64_t attrBufSize, uint32_t options);
int32_t libcUnixBsdAppleFsetattrlist(int32_t fd, void* attrList, void* attrBuf, uint64_t attrBufSize, uint32_t options);
int32_t libcUnixBsdAppleSetattrlistat(int32_t dirFd, const char* path, void* attrList, void* attrBuf, uint64_t attrBufSize, uint32_t options);
int32_t libcUnixBsdAppleGetattrlistbulk(int32_t dirfd, void* attrList, void* attrBuf, uint64_t attrBufSize, uint64_t options);
uint64_t libcUnixBsdAppleMallocSize(void* ptr);
uint64_t libcUnixBsdAppleMallocGoodSize(uint64_t size);
char* libcUnixBsdAppleDirname(char* path);
char* libcUnixBsdAppleBasename(char* path);
int32_t libcUnixBsdAppleMkfifoat(int32_t dirfd, const char* pathname, uint16_t mode);
int32_t libcUnixBsdAppleMknodat(int32_t dirfd, const char* pathname, uint16_t mode, int32_t dev);
int32_t libcUnixBsdAppleFreadlink(int32_t fd, char* buf, uint64_t size);
int32_t libcUnixBsdAppleExecvP(const char* file, const char* searchPath, void* argv);
void libcUnixBsdAppleQsortR(void* base, uint64_t num, uint64_t size, void* arg, void* compar);
int32_t libcUnixBsdAppleClockSettime(uint32_t clockId, void* tp);
void* libcUnixBsdAppleMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixBsdAppleTaskSetInfo(uint32_t targetTask, uint32_t flavor, void* taskInfoIn, uint32_t taskInfoInCnt);
void* libcUnixBsdAppleIconvOpen(const char* tocode, const char* fromcode);
uint64_t libcUnixBsdAppleIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixBsdAppleIconvClose(void* cd);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_APPLE_UNIX_BSD_APPLE_WRAPPER_H */
