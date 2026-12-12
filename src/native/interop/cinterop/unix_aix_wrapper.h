#ifndef LIBC_UNIX_AIX_UNIX_AIX_WRAPPER_H
#define LIBC_UNIX_AIX_UNIX_AIX_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Timezone {
    int32_t tzMinuteswest;
    int32_t tzDsttime;
} km_c_Timezone_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timezone_t) == 8, "km_c_Timezone_t size mismatch");
_Static_assert(offsetof(km_c_Timezone_t, tzMinuteswest) == 0, "km_c_Timezone_t.tzMinuteswest offset mismatch");
_Static_assert(offsetof(km_c_Timezone_t, tzDsttime) == 4, "km_c_Timezone_t.tzDsttime offset mismatch");
#endif

typedef struct km_c_Flock64 {
    int16_t lType;
    int16_t lWhence;
    uint32_t lSysid;
    int32_t lPid;
    int32_t lVfs;
    int64_t lStart;
    int64_t lLen;
} km_c_Flock64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock64_t) == 32, "km_c_Flock64_t size mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lType) == 0, "km_c_Flock64_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lWhence) == 2, "km_c_Flock64_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lSysid) == 4, "km_c_Flock64_t.lSysid offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lPid) == 8, "km_c_Flock64_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lVfs) == 12, "km_c_Flock64_t.lVfs offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lStart) == 16, "km_c_Flock64_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lLen) == 24, "km_c_Flock64_t.lLen offset mismatch");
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
    void* leftParenthesis;
    void* rightParenthesis;
    uint8_t intPCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intNCsPrecedes;
    uint8_t intNSepBySpace;
    uint8_t intPSignPosn;
    uint8_t intNSignPosn;
} km_c_Lconv_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Lconv_t) == 112, "km_c_Lconv_t size mismatch");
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
_Static_assert(offsetof(km_c_Lconv_t, leftParenthesis) == 88, "km_c_Lconv_t.leftParenthesis offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, rightParenthesis) == 96, "km_c_Lconv_t.rightParenthesis offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 104, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 105, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 106, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 107, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 108, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 109, "km_c_Lconv_t.intNSignPosn offset mismatch");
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

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint64_t aiAddrlen;
    void* aiCanonname;
    void* aiAddr;
    void* aiNext;
    int32_t aiEflags;
} km_c_Addrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Addrinfo_t) == 56, "km_c_Addrinfo_t size mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFlags) == 0, "km_c_Addrinfo_t.aiFlags offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFamily) == 4, "km_c_Addrinfo_t.aiFamily offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiSocktype) == 8, "km_c_Addrinfo_t.aiSocktype offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiProtocol) == 12, "km_c_Addrinfo_t.aiProtocol offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 16, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 24, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 32, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiEflags) == 48, "km_c_Addrinfo_t.aiEflags offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_StTimespec {
    int64_t tvSec;
    int32_t tvNsec;
} km_c_StTimespec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StTimespec_t) == 16, "km_c_StTimespec_t size mismatch");
_Static_assert(offsetof(km_c_StTimespec_t, tvSec) == 0, "km_c_StTimespec_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_StTimespec_t, tvNsec) == 8, "km_c_StTimespec_t.tvNsec offset mismatch");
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

typedef struct km_c_Xutsname {
    uint32_t nid;
    int32_t reserved;
    uint64_t longnid;
} km_c_Xutsname_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Xutsname_t) == 16, "km_c_Xutsname_t size mismatch");
_Static_assert(offsetof(km_c_Xutsname_t, nid) == 0, "km_c_Xutsname_t.nid offset mismatch");
_Static_assert(offsetof(km_c_Xutsname_t, reserved) == 4, "km_c_Xutsname_t.reserved offset mismatch");
_Static_assert(offsetof(km_c_Xutsname_t, longnid) == 8, "km_c_Xutsname_t.longnid offset mismatch");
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

typedef struct km_c_Osigevent {
    void* sevtValue;
    int32_t sevtSigno;
} km_c_Osigevent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Osigevent_t) == 16, "km_c_Osigevent_t size mismatch");
_Static_assert(offsetof(km_c_Osigevent_t, sevtValue) == 0, "km_c_Osigevent_t.sevtValue offset mismatch");
_Static_assert(offsetof(km_c_Osigevent_t, sevtSigno) == 8, "km_c_Osigevent_t.sevtSigno offset mismatch");
#endif

typedef struct km_c_PollCtl {
    int16_t cmd;
    int16_t events;
    int32_t fd;
} km_c_PollCtl_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PollCtl_t) == 8, "km_c_PollCtl_t size mismatch");
_Static_assert(offsetof(km_c_PollCtl_t, cmd) == 0, "km_c_PollCtl_t.cmd offset mismatch");
_Static_assert(offsetof(km_c_PollCtl_t, events) == 2, "km_c_PollCtl_t.events offset mismatch");
_Static_assert(offsetof(km_c_PollCtl_t, fd) == 4, "km_c_PollCtl_t.fd offset mismatch");
#endif

typedef struct km_c_SfParms {
    void* headerData;
    uint32_t headerLength;
    int32_t fileDescriptor;
    uint64_t fileSize;
    uint64_t fileOffset;
    int64_t fileBytes;
    void* trailerData;
    uint32_t trailerLength;
    uint64_t bytesSent;
} km_c_SfParms_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SfParms_t) == 64, "km_c_SfParms_t size mismatch");
_Static_assert(offsetof(km_c_SfParms_t, headerData) == 0, "km_c_SfParms_t.headerData offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, headerLength) == 8, "km_c_SfParms_t.headerLength offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, fileDescriptor) == 12, "km_c_SfParms_t.fileDescriptor offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, fileSize) == 16, "km_c_SfParms_t.fileSize offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, fileOffset) == 24, "km_c_SfParms_t.fileOffset offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, fileBytes) == 32, "km_c_SfParms_t.fileBytes offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, trailerData) == 40, "km_c_SfParms_t.trailerData offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, trailerLength) == 48, "km_c_SfParms_t.trailerLength offset mismatch");
_Static_assert(offsetof(km_c_SfParms_t, bytesSent) == 56, "km_c_SfParms_t.bytesSent offset mismatch");
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    void* glPathv;
    uint64_t glOffs;
    void* glPadr;
    void* glPtx;
} km_c_GlobT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GlobT_t) == 40, "km_c_GlobT_t size mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathc) == 0, "km_c_GlobT_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathv) == 8, "km_c_GlobT_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glOffs) == 16, "km_c_GlobT_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPadr) == 24, "km_c_GlobT_t.glPadr offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPtx) == 32, "km_c_GlobT_t.glPtx offset mismatch");
#endif

typedef struct km_c_Mallinfo {
    uint64_t arena;
    int32_t ordblks;
    int32_t smblks;
    int32_t hblks;
    int32_t hblkhd;
    uint64_t usmblks;
    uint64_t fsmblks;
    uint64_t uordblks;
    uint64_t fordblks;
    int32_t keepcost;
} km_c_Mallinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mallinfo_t) == 64, "km_c_Mallinfo_t size mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, arena) == 0, "km_c_Mallinfo_t.arena offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, ordblks) == 8, "km_c_Mallinfo_t.ordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, smblks) == 12, "km_c_Mallinfo_t.smblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblks) == 16, "km_c_Mallinfo_t.hblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblkhd) == 20, "km_c_Mallinfo_t.hblkhd offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, usmblks) == 24, "km_c_Mallinfo_t.usmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fsmblks) == 32, "km_c_Mallinfo_t.fsmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, uordblks) == 40, "km_c_Mallinfo_t.uordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fordblks) == 48, "km_c_Mallinfo_t.fordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, keepcost) == 56, "km_c_Mallinfo_t.keepcost offset mismatch");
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

typedef struct km_c_RegmatchT {
    int64_t rmSo;
    int64_t rmEo;
} km_c_RegmatchT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegmatchT_t) == 16, "km_c_RegmatchT_t size mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmSo) == 0, "km_c_RegmatchT_t.rmSo offset mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmEo) == 8, "km_c_RegmatchT_t.rmEo offset mismatch");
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

typedef struct km_c_IpcPerm {
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
    uint16_t seq;
    uint16_t reserved;
    int32_t key;
} km_c_IpcPerm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IpcPerm_t) == 28, "km_c_IpcPerm_t size mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, uid) == 0, "km_c_IpcPerm_t.uid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, gid) == 4, "km_c_IpcPerm_t.gid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cuid) == 8, "km_c_IpcPerm_t.cuid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cgid) == 12, "km_c_IpcPerm_t.cgid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, mode) == 16, "km_c_IpcPerm_t.mode offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 20, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, reserved) == 22, "km_c_IpcPerm_t.reserved offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, key) == 24, "km_c_IpcPerm_t.key offset mismatch");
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

typedef struct km_c_IfNameindex {
    uint32_t ifIndex;
    void* ifName;
} km_c_IfNameindex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfNameindex_t) == 16, "km_c_IfNameindex_t size mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifIndex) == 0, "km_c_IfNameindex_t.ifIndex offset mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifName) == 8, "km_c_IfNameindex_t.ifName offset mismatch");
#endif

typedef struct km_v_Entry {
    void* m0;
    void* m1;
} km_v_Entry_t;

typedef struct km_v_Mallinfo {
    uint64_t m0;
    int m1;
    int m2;
    int m3;
    int m4;
    uint64_t m5;
    uint64_t m6;
    uint64_t m7;
    uint64_t m8;
    int m9;
} km_v_Mallinfo_t;

int32_t libcUnixAixThrKill(void* id, int32_t sig);
void* libcUnixAixThrSelf(void);
int32_t libcUnixAixPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcUnixAixPthreadAttrGetdetachstate(void* attr, void* detachstate);
int32_t libcUnixAixPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixAixPthreadAttrGetinheritsched(void* attr, void* inheritsched);
int32_t libcUnixAixPthreadAttrGetschedparam(void* attr, void* param);
int32_t libcUnixAixPthreadAttrGetstackaddr(void* attr, void* stackaddr);
int32_t libcUnixAixPthreadAttrGetschedpolicy(void* attr, void* policy);
int32_t libcUnixAixPthreadAttrGetscope(void* attr, void* contentionscope);
int32_t libcUnixAixPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixAixPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixAixPthreadAttrSetinheritsched(void* attr, int32_t inheritsched);
int32_t libcUnixAixPthreadAttrSetschedparam(void* attr, void* param);
int32_t libcUnixAixPthreadAttrSetschedpolicy(void* attr, int32_t policy);
int32_t libcUnixAixPthreadAttrSetscope(void* attr, int32_t contentionscope);
int32_t libcUnixAixPthreadAttrSetstack(void* attr, void* stackaddr, uint64_t stacksize);
int32_t libcUnixAixPthreadAttrSetstackaddr(void* attr, void* stackaddr);
int32_t libcUnixAixPthreadBarrierattrDestroy(void* attr);
int32_t libcUnixAixPthreadBarrierattrGetpshared(void* attr, void* pshared);
int32_t libcUnixAixPthreadBarrierattrInit(void* attr);
int32_t libcUnixAixPthreadBarrierattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixAixPthreadBarrierDestroy(void* barrier);
int32_t libcUnixAixPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcUnixAixPthreadBarrierWait(void* barrier);
int32_t libcUnixAixPthreadCancel(uint32_t thread);
void libcUnixAixPthreadCleanupPop(int32_t execute);
void libcUnixAixPthreadCleanupPush(void* routine, void* arg);
int32_t libcUnixAixPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixAixPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcUnixAixPthreadCondattrSetclock(void* attr, int64_t clockId);
int32_t libcUnixAixPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixAixPthreadCreate(void* thread, void* attr, void* startRoutine, void* arg);
int32_t libcUnixAixPthreadGetconcurrency(void);
int32_t libcUnixAixPthreadGetcpuclockid(uint32_t threadId, void* clockId);
int32_t libcUnixAixPthreadGetschedparam(uint32_t thread, void* policy, void* param);
int32_t libcUnixAixPthreadKill(uint32_t thread, int32_t sig);
int32_t libcUnixAixPthreadMutexattrGetprioceiling(void* attr, void* prioceiling);
int32_t libcUnixAixPthreadMutexattrGetprotocol(void* attr, void* protocol);
int32_t libcUnixAixPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcUnixAixPthreadMutexattrGetrobust(void* attr, void* robust);
int32_t libcUnixAixPthreadMutexattrGettype(void* attr, void* type);
int32_t libcUnixAixPthreadMutexattrSetprioceiling(void* attr, int32_t prioceiling);
int32_t libcUnixAixPthreadMutexattrSetprotocol(void* attr, int32_t protocol);
int32_t libcUnixAixPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixAixPthreadMutexattrSetrobust(void* attr, int32_t robust);
int32_t libcUnixAixPthreadMutexConsistent(void* mutex);
int32_t libcUnixAixPthreadMutexGetprioceiling(void* mutex, void* prioceiling);
int32_t libcUnixAixPthreadMutexSetprioceiling(void* mutex, int32_t prioceiling, void* oldCeiling);
int32_t libcUnixAixPthreadMutexTimedlock(void* mutex, void* abstime);
int32_t libcUnixAixPthreadOnce(void* onceControl, void* initRoutine);
int32_t libcUnixAixPthreadRwlockattrGetpshared(void* attr, void* pshared);
int32_t libcUnixAixPthreadRwlockattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixAixPthreadRwlockTimedrdlock(void* rwlock, void* abstime);
int32_t libcUnixAixPthreadRwlockTimedwrlock(void* rwlock, void* abstime);
int32_t libcUnixAixPthreadSetcancelstate(int32_t state, void* oldstate);
int32_t libcUnixAixPthreadSetcanceltype(int32_t type, void* oldtype);
int32_t libcUnixAixPthreadSetconcurrency(int32_t newLevel);
int32_t libcUnixAixPthreadSetschedparam(uint32_t thread, int32_t policy, void* param);
int32_t libcUnixAixPthreadSetschedprio(uint32_t thread, int32_t prio);
int32_t libcUnixAixPthreadSigmask(int32_t how, void* set, void* oset);
int32_t libcUnixAixPthreadSpinDestroy(void* lock);
int32_t libcUnixAixPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixAixPthreadSpinLock(void* lock);
int32_t libcUnixAixPthreadSpinTrylock(void* lock);
int32_t libcUnixAixPthreadSpinUnlock(void* lock);
void libcUnixAixPthreadTestcancel(void);
uint64_t libcUnixAixIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixAixIconvClose(void* cd);
void* libcUnixAixIconvOpen(const char* tocode, const char* fromcode);
int32_t libcUnixAixAcct(char* filename);
int32_t libcUnixAixAioCancel(int32_t fildes, void* aiocbp);
int32_t libcUnixAixAioError(void* aiocbp);
int32_t libcUnixAixAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixAixAioRead(void* aiocbp);
int64_t libcUnixAixAioReturn(void* aiocbp);
int32_t libcUnixAixAioSuspend(void* list, int32_t nent, void* timeout);
int32_t libcUnixAixAioWrite(void* aiocbp);
char* libcUnixAixBasename(char* path);
int32_t libcUnixAixBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int32_t libcUnixAixBrk(void* addr);
int32_t libcUnixAixClearenv(void);
int32_t libcUnixAixClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixAixClockGetres(int64_t clkId, void* tp);
int32_t libcUnixAixClockGettime(int64_t clkId, void* tp);
int32_t libcUnixAixClockNanosleep(int64_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixAixClockSettime(int64_t clockId, void* tp);
int32_t libcUnixAixCreat64(const char* path, uint32_t mode);
char* libcUnixAixCtermid(char* s);
int32_t libcUnixAixDirfd(void* dirp);
char* libcUnixAixDirname(char* path);
double libcUnixAixDrand48(void);
void* libcUnixAixDuplocale(void* arg1);
void libcUnixAixEndgrent(void);
int32_t libcUnixAixEndmntent(void* streamp);
void libcUnixAixEndpwent(void);
void libcUnixAixEndutent(void);
void libcUnixAixEndutxent(void);
double libcUnixAixErand48(void* xseed);
int32_t libcUnixAixFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixAixFattach(int32_t fildes, const char* path);
int32_t libcUnixAixFdatasync(int32_t fd);
int32_t libcUnixAixFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixAixFfs(int32_t value);
int32_t libcUnixAixFfsl(int64_t value);
int32_t libcUnixAixFfsll(int64_t value);
void* libcUnixAixFgetgrent(void* file);
int32_t libcUnixAixFgetpos64(void* stream, void* ptr);
void* libcUnixAixFgetpwent(void* file);
void* libcUnixAixFopen64(const char* filename, const char* mode);
void libcUnixAixFreelocale(void* loc);
void* libcUnixAixFreopen64(const char* filename, const char* mode, void* file);
int32_t libcUnixAixFseeko64(void* stream, int64_t offset, int32_t whence);
int32_t libcUnixAixFsetpos64(void* stream, void* ptr);
int32_t libcUnixAixFstat64(int32_t fildes, void* buf);
int32_t libcUnixAixFstatfs(int32_t fd, void* buf);
int32_t libcUnixAixFstatfs64(int32_t fd, void* buf);
int32_t libcUnixAixFstatvfs64(int32_t fd, void* buf);
int64_t libcUnixAixFtello64(void* stream);
int32_t libcUnixAixFtok(const char* path, int32_t id);
int32_t libcUnixAixFtruncate64(int32_t fd, int64_t length);
int32_t libcUnixAixFutimens(int32_t fd, void* times);
int32_t libcUnixAixGetcontext(void* ucp);
int32_t libcUnixAixGetdomainname(char* name, int32_t len);
int32_t libcUnixAixGetdtablesize(void);
void* libcUnixAixGetgrent(void);
void* libcUnixAixGetgrgid(uint32_t gid);
int32_t libcUnixAixGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
void* libcUnixAixGetgrnam(const char* name);
int32_t libcUnixAixGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
char* libcUnixAixGetgrset(const char* user);
int64_t libcUnixAixGethostid(void);
void* libcUnixAixGetmntent(void* stream);
int32_t libcUnixAixGetnameinfo(void* sa, uint64_t salen, char* host, uint64_t hostlen, char* serv, uint64_t servlen, int32_t flags);
int32_t libcUnixAixGetpagesize(void);
int32_t libcUnixAixGetpeereid(int32_t arg0Socket, void* euid, void* egid);
int32_t libcUnixAixGetpriority(int32_t which, uint32_t who);
void* libcUnixAixGetpwent(void);
int32_t libcUnixAixGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixAixGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixAixGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixAixGetrlimit64(int32_t resource, void* rlim);
int32_t libcUnixAixGettimeofday(void* tp, void* tz);
int32_t libcUnixAixGetitimer(int32_t which, void* currValue);
void* libcUnixAixGetutent(void);
void* libcUnixAixGetutid(void* u);
void* libcUnixAixGetutline(void* u);
void* libcUnixAixGetutxent(void);
void* libcUnixAixGetutxid(void* ut);
void* libcUnixAixGetutxline(void* ut);
int32_t libcUnixAixGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixAixGlobfree(void* pglob);
char* libcUnixAixHasmntopt(void* mnt, const char* opt);
int32_t libcUnixAixHcreate(uint64_t nelt);
void libcUnixAixHdestroy(void);
void* libcUnixAixHsearch(void* entry, uint32_t action);
void libcUnixAixIfFreenameindex(void* ptr);
void* libcUnixAixIfNameindex(void);
int32_t libcUnixAixInitgroups(const char* name, uint32_t basegid);
int32_t libcUnixAixIoctl(int32_t fildes, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcUnixAixJrand48(void* xseed);
void libcUnixAixLcong48(void* p);
void* libcUnixAixLfind(void* key, void* base, void* nelp, uint64_t width, void* compar);
int32_t libcUnixAixLioListio(int32_t mode, void* aiocbList, int32_t nent, void* sevp);
int32_t libcUnixAixLoadquery(int32_t flags, void* buf, uint32_t buflen, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixAixLparGetInfo(int32_t command, void* buf, uint64_t bufsize);
int32_t libcUnixAixLparSetResources(int32_t id, void* resource);
int64_t libcUnixAixLrand48(void);
void* libcUnixAixLsearch(void* key, void* base, void* nelp, uint64_t width, void* compar);
int64_t libcUnixAixLseek64(int32_t fd, int64_t offset, int32_t whence);
int32_t libcUnixAixLstat64(const char* path, void* buf);
int32_t libcUnixAixMadvise(char* addr, uint64_t len, int32_t advice);
void libcUnixAixMakecontext(void* ucp, void* func, int32_t argc, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void libcUnixAixMallinfo(void* km_ret);
int32_t libcUnixAixMallopt(int32_t param, int32_t value);
void* libcUnixAixMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixAixMemsetS(void* s, uint64_t smax, int32_t c, uint64_t n);
int32_t libcUnixAixMincore(char* addr, uint64_t len, char* vec);
int32_t libcUnixAixMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixAixMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcUnixAixMount(const char* device, const char* path, int32_t flags);
int32_t libcUnixAixMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixAixMqClose(int32_t mqd);
int32_t libcUnixAixMqGetattr(int32_t mqd, void* attr);
int32_t libcUnixAixMqNotify(int32_t mqd, void* notification);
int32_t libcUnixAixMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcUnixAixMqReceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int32_t libcUnixAixMqSend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixAixMqSetattr(int32_t mqd, void* newattr, void* oldattr);
int64_t libcUnixAixMqTimedreceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixAixMqTimedsend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixAixMqUnlink(const char* name);
int64_t libcUnixAixMrand48(void);
int32_t libcUnixAixMsgctl(int32_t msqid, int32_t cmd, void* buf);
int32_t libcUnixAixMsgget(int32_t key, int32_t msgflg);
int64_t libcUnixAixMsgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
int32_t libcUnixAixMsgsnd(int32_t msqid, void* msgp, uint64_t msgsz, int32_t msgflg);
int32_t libcUnixAixMsync(void* addr, uint64_t len, int32_t flags);
void* libcUnixAixNewlocale(int32_t mask, const char* locale, void* base);
char* libcUnixAixNlLanginfo(int32_t item);
char* libcUnixAixNlLanginfoL(int32_t item, void* loc);
int64_t libcUnixAixNrand48(void* xseed);
int32_t libcUnixAixOpen64(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixAixPollsetCreate(int32_t maxfd);
int32_t libcUnixAixPollsetCtl(int32_t ps, void* pollctlArray, int32_t arrayLength);
int32_t libcUnixAixPollsetDestroy(int32_t ps);
int32_t libcUnixAixPollsetPoll(int32_t ps, void* polldataArray, int32_t arrayLength, int32_t timeout);
int32_t libcUnixAixPollsetQuery(int32_t ps, void* pollfdQuery);
void* libcUnixAixPopen(const char* command, const char* mode);
int32_t libcUnixAixPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixAixPosixFadvise64(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixAixPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixAixPosixFallocate64(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixAixPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixAixPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixAixPosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixAixPosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
int32_t libcUnixAixPosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixAixPosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixAixPosixSpawnFileActionsInit(void* actions);
int32_t libcUnixAixPosixSpawnattrDestroy(void* attr);
int32_t libcUnixAixPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixAixPosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixAixPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixAixPosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixAixPosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixAixPosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixAixPosixSpawnattrInit(void* attr);
int32_t libcUnixAixPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixAixPosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixAixPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixAixPosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixAixPosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixAixPosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixAixPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int64_t libcUnixAixPread64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixAixPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixAixPtrace64(int32_t request, int64_t id, int64_t addr, int32_t data, void* buff);
void* libcUnixAixPututline(void* u);
void* libcUnixAixPututxline(void* ut);
int64_t libcUnixAixPwrite64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixAixPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixAixQuotactl(char* cmd, int32_t special, int32_t id, char* data);
int32_t libcUnixAixRand(void);
int64_t libcUnixAixReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixAixRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcUnixAixRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags, void* timeout);
int64_t libcUnixAixRecvmsg(int32_t sockfd, void* msg, int32_t flags);
int32_t libcUnixAixRegcomp(void* preg, const char* pattern, int32_t cflags);
uint64_t libcUnixAixRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
int32_t libcUnixAixRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
void libcUnixAixRegfree(void* preg);
void* libcUnixAixSbrk(int64_t increment);
int32_t libcUnixAixSchedGetparam(int32_t pid, void* param);
int32_t libcUnixAixSchedGetscheduler(int32_t pid);
int32_t libcUnixAixSchedGetPriorityMax(int32_t policy);
int32_t libcUnixAixSchedGetPriorityMin(int32_t policy);
int32_t libcUnixAixSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcUnixAixSchedSetparam(int32_t pid, void* param);
int32_t libcUnixAixSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixAixSctpOptInfo(int32_t sd, uint32_t id, int32_t opt, void* argSize, void* size);
int32_t libcUnixAixSctpPeeloff(int32_t s, void* id);
void* libcUnixAixSeed48(void* xseed);
void libcUnixAixSeekdir(void* dirp, int64_t loc);
int32_t libcUnixAixSemClose(void* sem);
int32_t libcUnixAixSemDestroy(void* sem);
int32_t libcUnixAixSemGetvalue(void* sem, void* sval);
int32_t libcUnixAixSemInit(void* sem, int32_t pshared, uint32_t value);
void* libcUnixAixSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixAixSemTimedwait(void* sem, void* abstime);
int32_t libcUnixAixSemUnlink(const char* name);
int32_t libcUnixAixSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixAixSemget(int32_t key, int32_t nsems, int32_t semflag);
int32_t libcUnixAixSemop(int32_t semid, void* sops, uint64_t nsops);
int64_t libcUnixAixSendFile(void* arg0Socket, void* iobuf, uint32_t flags);
int32_t libcUnixAixSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags);
int64_t libcUnixAixSendmsg(int32_t sockfd, void* msg, int32_t flags);
int32_t libcUnixAixSetcontext(void* ucp);
int32_t libcUnixAixSetdomainname(const char* name, int32_t len);
int32_t libcUnixAixSetgroups(int32_t ngroups, void* ptr);
void libcUnixAixSetgrent(void);
int32_t libcUnixAixSethostid(int32_t hostid);
int32_t libcUnixAixSethostname(const char* name, int32_t len);
void* libcUnixAixSetmntent(const char* filename, const char* ty);
int32_t libcUnixAixSetpriority(int32_t which, uint32_t who, int32_t priority);
void libcUnixAixSetpwent(void);
int32_t libcUnixAixSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixAixSetrlimit64(int32_t resource, void* rlim);
int32_t libcUnixAixSettimeofday(void* tv, void* tz);
int32_t libcUnixAixSetitimer(int32_t which, void* newValue, void* oldValue);
void libcUnixAixSetutent(void);
void libcUnixAixSetutxent(void);
int32_t libcUnixAixSigaltstack(void* ss, void* oss);
int32_t libcUnixAixSigsuspend(void* mask);
int32_t libcUnixAixSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixAixSigwait(void* set, void* sig);
int32_t libcUnixAixSigwaitinfo(void* set, void* info);
void* libcUnixAixShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixAixShmdt(void* shmaddr);
int32_t libcUnixAixShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixAixShmget(int32_t key, uint64_t size, int32_t shmflg);
int32_t libcUnixAixShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixAixShmUnlink(const char* name);
int32_t libcUnixAixSplice(int32_t socket1, int32_t socket2, int32_t flags);
void libcUnixAixSrand(uint32_t seed);
void libcUnixAixSrand48(int64_t seed);
int32_t libcUnixAixStat64(const char* path, void* buf);
int32_t libcUnixAixStat64at(int32_t dirfd, const char* path, void* buf, int32_t flags);
int32_t libcUnixAixStatfs(const char* path, void* buf);
int32_t libcUnixAixStatfs64(const char* path, void* buf);
int32_t libcUnixAixStatvfs64(const char* path, void* buf);
int32_t libcUnixAixStatx(const char* path, void* buf, int32_t length, int32_t command);
int32_t libcUnixAixStrcasecmpL(const char* string1, const char* string2, void* locale);
int32_t libcUnixAixStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
uint64_t libcUnixAixStrftime(char* arg1, uint64_t arg2, const char* arg3, void* arg4);
int32_t libcUnixAixStrncasecmpL(const char* string1, const char* string2, uint64_t length, void* locale);
char* libcUnixAixStrptime(const char* s, const char* format, void* tm);
char* libcUnixAixStrsep(void* string, const char* delim);
int32_t libcUnixAixSwapcontext(void* uocp, void* ucp);
int32_t libcUnixAixSwapoff(const char* path);
int32_t libcUnixAixSwapon(const char* path);
void libcUnixAixSync(void);
int64_t libcUnixAixTelldir(void* dirp);
int32_t libcUnixAixTimerCreate(int64_t clockid, void* sevp, void* timerid);
int32_t libcUnixAixTimerDelete(int64_t timerid);
int32_t libcUnixAixTimerGetoverrun(int64_t timerid);
int32_t libcUnixAixTimerGettime(int64_t timerid, void* value);
int32_t libcUnixAixTimerSettime(int64_t timerid, int32_t flags, void* newValue, void* oldValue);
int32_t libcUnixAixTruncate64(const char* path, int64_t length);
int32_t libcUnixAixUname(void* buf);
void libcUnixAixUpdwtmp(const char* file, void* u);
void* libcUnixAixUselocale(void* loc);
int32_t libcUnixAixUtmpname(const char* file);
int32_t libcUnixAixUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixAixWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixAixWaitid(uint32_t idtype, uint32_t id, void* infop, int32_t options);
int64_t libcUnixAixWritev(int32_t fd, void* iov, int32_t iovcnt);
void* libcUnixAixErrno(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_AIX_UNIX_AIX_WRAPPER_H */
