#ifndef LIBC_UNIX_SOLARISH_UNIX_SOLARISH_WRAPPER_H
#define LIBC_UNIX_SOLARISH_UNIX_SOLARISH_WRAPPER_H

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

typedef struct km_c_IpcPerm {
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
    uint32_t seq;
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
_Static_assert(offsetof(km_c_IpcPerm_t, key) == 24, "km_c_IpcPerm_t.key offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    uint32_t pwUid;
    uint32_t pwGid;
    void* pwAge;
    void* pwComment;
    void* pwGecos;
    void* pwDir;
    void* pwShell;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 64, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwAge) == 24, "km_c_Passwd_t.pwAge offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwComment) == 32, "km_c_Passwd_t.pwComment offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGecos) == 40, "km_c_Passwd_t.pwGecos offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 48, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 56, "km_c_Passwd_t.pwShell offset mismatch");
#endif

typedef struct km_c_Ifaddrs {
    void* ifaNext;
    void* ifaName;
    uint64_t ifaFlags;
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

typedef struct km_c_PthreadAttrT {
    void* pthreadAttrp;
} km_c_PthreadAttrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadAttrT_t) == 8, "km_c_PthreadAttrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, pthreadAttrp) == 0, "km_c_PthreadAttrT_t.pthreadAttrp offset mismatch");
#endif

typedef struct km_c_PthreadMutexT {
    uint16_t pthreadMutexFlag1;
    uint8_t pthreadMutexFlag2;
    uint8_t pthreadMutexCeiling;
    uint16_t pthreadMutexType;
    uint16_t pthreadMutexMagic;
    uint64_t pthreadMutexLock;
    uint64_t pthreadMutexData;
} km_c_PthreadMutexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexT_t) == 24, "km_c_PthreadMutexT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexFlag1) == 0, "km_c_PthreadMutexT_t.pthreadMutexFlag1 offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexFlag2) == 2, "km_c_PthreadMutexT_t.pthreadMutexFlag2 offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexCeiling) == 3, "km_c_PthreadMutexT_t.pthreadMutexCeiling offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexType) == 4, "km_c_PthreadMutexT_t.pthreadMutexType offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexMagic) == 6, "km_c_PthreadMutexT_t.pthreadMutexMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexLock) == 8, "km_c_PthreadMutexT_t.pthreadMutexLock offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, pthreadMutexData) == 16, "km_c_PthreadMutexT_t.pthreadMutexData offset mismatch");
#endif

typedef struct km_c_PthreadMutexattrT {
    void* pthreadMutexattrp;
} km_c_PthreadMutexattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexattrT_t) == 8, "km_c_PthreadMutexattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, pthreadMutexattrp) == 0, "km_c_PthreadMutexattrT_t.pthreadMutexattrp offset mismatch");
#endif

typedef struct km_c_PthreadCondattrT {
    void* pthreadCondattrp;
} km_c_PthreadCondattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondattrT_t) == 8, "km_c_PthreadCondattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondattrT_t, pthreadCondattrp) == 0, "km_c_PthreadCondattrT_t.pthreadCondattrp offset mismatch");
#endif

typedef struct km_c_PthreadRwlockattrT {
    void* pthreadRwlockattrp;
} km_c_PthreadRwlockattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadRwlockattrT_t) == 8, "km_c_PthreadRwlockattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, pthreadRwlockattrp) == 0, "km_c_PthreadRwlockattrT_t.pthreadRwlockattrp offset mismatch");
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    void* glPathv;
    uint64_t glOffs;
    void* unused1;
    int32_t unused2;
} km_c_GlobT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GlobT_t) == 40, "km_c_GlobT_t size mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathc) == 0, "km_c_GlobT_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathv) == 8, "km_c_GlobT_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glOffs) == 16, "km_c_GlobT_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused1) == 24, "km_c_GlobT_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused2) == 32, "km_c_GlobT_t.unused2 offset mismatch");
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    int32_t sparcv9Pad;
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
_Static_assert(offsetof(km_c_Addrinfo_t, sparcv9Pad) == 16, "km_c_Addrinfo_t.sparcv9Pad offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 20, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 24, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 32, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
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

typedef struct km_c_SendfilevecT {
    int32_t sfvFd;
    uint32_t sfvFlag;
    int64_t sfvOff;
    uint64_t sfvLen;
} km_c_SendfilevecT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SendfilevecT_t) == 24, "km_c_SendfilevecT_t size mismatch");
_Static_assert(offsetof(km_c_SendfilevecT_t, sfvFd) == 0, "km_c_SendfilevecT_t.sfvFd offset mismatch");
_Static_assert(offsetof(km_c_SendfilevecT_t, sfvFlag) == 4, "km_c_SendfilevecT_t.sfvFlag offset mismatch");
_Static_assert(offsetof(km_c_SendfilevecT_t, sfvOff) == 8, "km_c_SendfilevecT_t.sfvOff offset mismatch");
_Static_assert(offsetof(km_c_SendfilevecT_t, sfvLen) == 16, "km_c_SendfilevecT_t.sfvLen offset mismatch");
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

typedef struct km_c_IfNameindex {
    uint32_t ifIndex;
    void* ifName;
} km_c_IfNameindex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfNameindex_t) == 16, "km_c_IfNameindex_t size mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifIndex) == 0, "km_c_IfNameindex_t.ifIndex offset mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifName) == 8, "km_c_IfNameindex_t.ifName offset mismatch");
#endif

typedef struct km_c_PortEvent {
    int32_t portevEvents;
    uint16_t portevSource;
    uint16_t portevPad;
    uint64_t portevObject;
    void* portevUser;
} km_c_PortEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PortEvent_t) == 24, "km_c_PortEvent_t size mismatch");
_Static_assert(offsetof(km_c_PortEvent_t, portevEvents) == 0, "km_c_PortEvent_t.portevEvents offset mismatch");
_Static_assert(offsetof(km_c_PortEvent_t, portevSource) == 4, "km_c_PortEvent_t.portevSource offset mismatch");
_Static_assert(offsetof(km_c_PortEvent_t, portevPad) == 6, "km_c_PortEvent_t.portevPad offset mismatch");
_Static_assert(offsetof(km_c_PortEvent_t, portevObject) == 8, "km_c_PortEvent_t.portevObject offset mismatch");
_Static_assert(offsetof(km_c_PortEvent_t, portevUser) == 16, "km_c_PortEvent_t.portevUser offset mismatch");
#endif

typedef struct km_c_PortNotify {
    int32_t portnfyPort;
    void* portnfyUser;
} km_c_PortNotify_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PortNotify_t) == 16, "km_c_PortNotify_t size mismatch");
_Static_assert(offsetof(km_c_PortNotify_t, portnfyPort) == 0, "km_c_PortNotify_t.portnfyPort offset mismatch");
_Static_assert(offsetof(km_c_PortNotify_t, portnfyUser) == 8, "km_c_PortNotify_t.portnfyUser offset mismatch");
#endif

typedef struct km_c_AioResultT {
    int64_t aioReturn;
    int32_t aioErrno;
} km_c_AioResultT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AioResultT_t) == 16, "km_c_AioResultT_t size mismatch");
_Static_assert(offsetof(km_c_AioResultT_t, aioReturn) == 0, "km_c_AioResultT_t.aioReturn offset mismatch");
_Static_assert(offsetof(km_c_AioResultT_t, aioErrno) == 8, "km_c_AioResultT_t.aioErrno offset mismatch");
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

typedef struct km_c_Timex {
    uint32_t modes;
    int32_t offset;
    int32_t freq;
    int32_t maxerror;
    int32_t esterror;
    int32_t status;
    int32_t constant;
    int32_t precision;
    int32_t tolerance;
    int32_t ppsfreq;
    int32_t jitter;
    int32_t shift;
    int32_t stabil;
    int32_t jitcnt;
    int32_t calcnt;
    int32_t errcnt;
    int32_t stbcnt;
} km_c_Timex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timex_t) == 68, "km_c_Timex_t size mismatch");
_Static_assert(offsetof(km_c_Timex_t, modes) == 0, "km_c_Timex_t.modes offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, offset) == 4, "km_c_Timex_t.offset offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, freq) == 8, "km_c_Timex_t.freq offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, maxerror) == 12, "km_c_Timex_t.maxerror offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, esterror) == 16, "km_c_Timex_t.esterror offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, status) == 20, "km_c_Timex_t.status offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, constant) == 24, "km_c_Timex_t.constant offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, precision) == 28, "km_c_Timex_t.precision offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, tolerance) == 32, "km_c_Timex_t.tolerance offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, ppsfreq) == 36, "km_c_Timex_t.ppsfreq offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, jitter) == 40, "km_c_Timex_t.jitter offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, shift) == 44, "km_c_Timex_t.shift offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, stabil) == 48, "km_c_Timex_t.stabil offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, jitcnt) == 52, "km_c_Timex_t.jitcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, calcnt) == 56, "km_c_Timex_t.calcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, errcnt) == 60, "km_c_Timex_t.errcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, stbcnt) == 64, "km_c_Timex_t.stbcnt offset mismatch");
#endif

typedef struct km_c_LgrpAffinityArgsT {
    uint32_t idtype;
    int32_t id;
    int32_t lgrp;
    int32_t aff;
} km_c_LgrpAffinityArgsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LgrpAffinityArgsT_t) == 16, "km_c_LgrpAffinityArgsT_t size mismatch");
_Static_assert(offsetof(km_c_LgrpAffinityArgsT_t, idtype) == 0, "km_c_LgrpAffinityArgsT_t.idtype offset mismatch");
_Static_assert(offsetof(km_c_LgrpAffinityArgsT_t, id) == 4, "km_c_LgrpAffinityArgsT_t.id offset mismatch");
_Static_assert(offsetof(km_c_LgrpAffinityArgsT_t, lgrp) == 8, "km_c_LgrpAffinityArgsT_t.lgrp offset mismatch");
_Static_assert(offsetof(km_c_LgrpAffinityArgsT_t, aff) == 12, "km_c_LgrpAffinityArgsT_t.aff offset mismatch");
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

typedef struct km_c_SiginfoFault {
    void* addr;
    int32_t trapno;
    void* pc;
} km_c_SiginfoFault_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SiginfoFault_t) == 24, "km_c_SiginfoFault_t size mismatch");
_Static_assert(offsetof(km_c_SiginfoFault_t, addr) == 0, "km_c_SiginfoFault_t.addr offset mismatch");
_Static_assert(offsetof(km_c_SiginfoFault_t, trapno) == 8, "km_c_SiginfoFault_t.trapno offset mismatch");
_Static_assert(offsetof(km_c_SiginfoFault_t, pc) == 16, "km_c_SiginfoFault_t.pc offset mismatch");
#endif

typedef struct km_c_SiginfoCldval {
    int64_t utime;
    int32_t status;
    int64_t stime;
} km_c_SiginfoCldval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SiginfoCldval_t) == 24, "km_c_SiginfoCldval_t size mismatch");
_Static_assert(offsetof(km_c_SiginfoCldval_t, utime) == 0, "km_c_SiginfoCldval_t.utime offset mismatch");
_Static_assert(offsetof(km_c_SiginfoCldval_t, status) == 8, "km_c_SiginfoCldval_t.status offset mismatch");
_Static_assert(offsetof(km_c_SiginfoCldval_t, stime) == 16, "km_c_SiginfoCldval_t.stime offset mismatch");
#endif

int32_t libcUnixSolarishGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixSolarishSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixSolarishStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixSolarishSemDestroy(void* sem);
int32_t libcUnixSolarishSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixSolarishAbs(int32_t i);
int32_t libcUnixSolarishAcct(const char* filename);
int32_t libcUnixSolarishDirfd(void* dirp);
int64_t libcUnixSolarishLabs(int64_t i);
int32_t libcUnixSolarishRand(void);
void libcUnixSolarishSrand(uint32_t seed);
int32_t libcUnixSolarishGetentropy(void* buf, uint64_t buflen);
int64_t libcUnixSolarishGetrandom(void* bbuf, uint64_t buflen, uint32_t flags);
int32_t libcUnixSolarishGettimeofday(void* tp, void* tz);
int32_t libcUnixSolarishSettimeofday(void* tp, void* tz);
int32_t libcUnixSolarishGetifaddrs(void* ifap);
void libcUnixSolarishFreeifaddrs(void* ifa);
int32_t libcUnixSolarishStackGetbounds(void* sp);
int32_t libcUnixSolarishGetgrouplist(const char* name, uint32_t basegid, void* groups, void* ngroups);
int32_t libcUnixSolarishInitgroups(const char* name, uint32_t basegid);
int32_t libcUnixSolarishSetgroups(int32_t ngroups, void* ptr);
int32_t libcUnixSolarishIoctl(int32_t fildes, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixSolarishMprotect(void* addr, uint64_t len, int32_t prot);
void* libcUnixSolarishErrno(void);
int32_t libcUnixSolarishClockGetres(int32_t clkId, void* tp);
int32_t libcUnixSolarishClockGettime(int32_t clkId, void* tp);
int32_t libcUnixSolarishClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixSolarishClockSettime(int32_t clkId, void* tp);
int32_t libcUnixSolarishGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
void libcUnixSolarishSetpwent(void);
void libcUnixSolarishEndpwent(void);
void* libcUnixSolarishGetpwent(void);
int32_t libcUnixSolarishFdatasync(int32_t fd);
char* libcUnixSolarishNlLanginfoL(int32_t item, void* locale);
void* libcUnixSolarishDuplocale(void* base);
void libcUnixSolarishFreelocale(void* loc);
void* libcUnixSolarishNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixSolarishUselocale(void* loc);
const char* libcUnixSolarishGetprogname(void);
void libcUnixSolarishSetprogname(const char* name);
int32_t libcUnixSolarishGetloadavg(void* loadavg, int32_t nelem);
int32_t libcUnixSolarishGetpriority(int32_t which, int32_t who);
int32_t libcUnixSolarishSetpriority(int32_t which, int32_t who, int32_t prio);
int32_t libcUnixSolarishMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcUnixSolarishMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixSolarishSethostname(const char* name, int32_t len);
void* libcUnixSolarishIfNameindex(void);
void libcUnixSolarishIfFreenameindex(void* ptr);
int32_t libcUnixSolarishPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixSolarishPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixSolarishPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixSolarishPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixSolarishSemTimedwait(void* sem, void* abstime);
int32_t libcUnixSolarishSemGetvalue(void* sem, void* sval);
int32_t libcUnixSolarishPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixSolarishPthreadGetnameNp(uint32_t tid, char* name, uint64_t len);
int32_t libcUnixSolarishPthreadSetnameNp(uint32_t tid, const char* name);
int32_t libcUnixSolarishWaitid(uint32_t idtype, int32_t id, void* infop, int32_t options);
int32_t libcUnixSolarishGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixSolarishGlobfree(void* pglob);
int32_t libcUnixSolarishPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixSolarishPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixSolarishPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixSolarishPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixSolarishPosixSpawnFileActionsInit(void* fileActions);
int32_t libcUnixSolarishPosixSpawnFileActionsDestroy(void* fileActions);
int32_t libcUnixSolarishPosixSpawnFileActionsAddopen(void* fileActions, int32_t fildes, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixSolarishPosixSpawnFileActionsAddclose(void* fileActions, int32_t fildes);
int32_t libcUnixSolarishPosixSpawnFileActionsAdddup2(void* fileActions, int32_t fildes, int32_t newfildes);
int32_t libcUnixSolarishPosixSpawnFileActionsAddclosefromNp(void* fileActions, int32_t lowfiledes);
int32_t libcUnixSolarishPosixSpawnFileActionsAddchdir(void* fileActions, const char* path);
int32_t libcUnixSolarishPosixSpawnFileActionsAddchdirNp(void* fileActions, const char* path);
int32_t libcUnixSolarishPosixSpawnFileActionsAddfchdir(void* fileActions, int32_t fd);
int32_t libcUnixSolarishPosixSpawnattrInit(void* attr);
int32_t libcUnixSolarishPosixSpawnattrDestroy(void* attr);
int32_t libcUnixSolarishPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixSolarishPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixSolarishPosixSpawnattrSetpgroup(void* attr, int32_t pgroup);
int32_t libcUnixSolarishPosixSpawnattrGetpgroup(void* attr, void* pgroup);
int32_t libcUnixSolarishPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixSolarishPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixSolarishPosixSpawnattrSetschedpolicy(void* attr, int32_t policy);
int32_t libcUnixSolarishPosixSpawnattrGetschedpolicy(void* attr, void* policy);
int32_t libcUnixSolarishPosixSpawnattrSetsigdefault(void* attr, void* sigdefault);
int32_t libcUnixSolarishPosixSpawnattrGetsigdefault(void* attr, void* sigdefault);
int32_t libcUnixSolarishPosixSpawnattrSetsigignoreNp(void* attr, void* sigignore);
int32_t libcUnixSolarishPosixSpawnattrGetsigignoreNp(void* attr, void* sigignore);
int32_t libcUnixSolarishPosixSpawnattrSetsigmask(void* attr, void* sigmask);
int32_t libcUnixSolarishPosixSpawnattrGetsigmask(void* attr, void* sigmask);
void* libcUnixSolarishShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixSolarishShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixSolarishShmdt(void* shmaddr);
int32_t libcUnixSolarishShmget(int32_t key, uint64_t size, int32_t shmflg);
int32_t libcUnixSolarishShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixSolarishShmUnlink(const char* name);
void libcUnixSolarishSeekdir(void* dirp, int64_t loc);
int64_t libcUnixSolarishTelldir(void* dirp);
int32_t libcUnixSolarishMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixSolarishMsync(void* addr, uint64_t len, int32_t flags);
void* libcUnixSolarishMemalign(uint64_t align, uint64_t size);
int64_t libcUnixSolarishRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcUnixSolarishMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixSolarishFutimesat(int32_t fd, const char* path, void* times);
int32_t libcUnixSolarishFutimens(int32_t dirfd, void* times);
int32_t libcUnixSolarishUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
char* libcUnixSolarishNlLanginfo(int32_t item);
int32_t libcUnixSolarishBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixSolarishWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixSolarishReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixSolarishSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixSolarishRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixSolarishAccept4(int32_t fd, void* address, void* addressLen, int32_t flags);
void* libcUnixSolarishMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixSolarishMqClose(void* mqd);
int32_t libcUnixSolarishMqUnlink(const char* name);
int64_t libcUnixSolarishMqReceive(void* mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int64_t libcUnixSolarishMqTimedreceive(void* mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixSolarishMqSend(void* mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixSolarishMqTimedsend(void* mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixSolarishMqGetattr(void* mqd, void* attr);
int32_t libcUnixSolarishMqSetattr(void* mqd, void* newattr, void* oldattr);
int32_t libcUnixSolarishPortCreate(void);
int32_t libcUnixSolarishPortAssociate(int32_t port, int32_t source, uint64_t object, int32_t events, void* user);
int32_t libcUnixSolarishPortDissociate(int32_t port, int32_t source, uint64_t object);
int32_t libcUnixSolarishPortGet(int32_t port, void* pe, void* timeout);
int32_t libcUnixSolarishPortGetn(int32_t port, void* peList, uint32_t max, void* nget, void* timeout);
int32_t libcUnixSolarishPortSend(int32_t port, int32_t events, void* user);
int32_t libcUnixSolarishPortSendn(void* portList, void* errorList, uint32_t nent, int32_t events, void* user);
int32_t libcUnixSolarishGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixSolarishSigaltstack(void* ss, void* oss);
int32_t libcUnixSolarishSigsuspend(void* mask);
int32_t libcUnixSolarishSemClose(void* sem);
int32_t libcUnixSolarishGetdtablesize(void);
int32_t libcUnixSolarishGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
uint32_t libcUnixSolarishThrSelf(void);
int32_t libcUnixSolarishPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcUnixSolarishSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixSolarishGetgrnam(const char* name);
int32_t libcUnixSolarishPthreadKill(uint32_t thread, int32_t sig);
int32_t libcUnixSolarishSchedGetPriorityMin(int32_t policy);
int32_t libcUnixSolarishSchedGetPriorityMax(int32_t policy);
int32_t libcUnixSolarishSchedGetparam(int32_t pid, void* param);
int32_t libcUnixSolarishSchedSetparam(int32_t pid, void* param);
int32_t libcUnixSolarishSchedGetscheduler(int32_t pid);
int32_t libcUnixSolarishSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixSolarishSemUnlink(const char* name);
int32_t libcUnixSolarishDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixSolarishGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixSolarishGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
void* libcUnixSolarishNativeGetpwentR(void* pwd, char* buf, int32_t buflen);
void* libcUnixSolarishNativeGetgrentR(void* grp, char* buf, int32_t buflen);
int32_t libcUnixSolarishSigwait(void* set, void* sig);
int32_t libcUnixSolarishPthreadAtfork(void* prepare, void* parent, void* child);
void* libcUnixSolarishGetgrgid(uint32_t gid);
void libcUnixSolarishSetgrent(void);
void libcUnixSolarishEndgrent(void);
void* libcUnixSolarishGetgrent(void);
void* libcUnixSolarishPopen(const char* command, const char* mode);
int32_t libcUnixSolarishDup3(int32_t src, int32_t dst, int32_t flags);
int32_t libcUnixSolarishUname(void* buf);
int32_t libcUnixSolarishPipe2(void* fds, int32_t flags);
void* libcUnixSolarishMakeutx(void* ux);
void* libcUnixSolarishModutx(void* ux);
void libcUnixSolarishUpdwtmpx(const char* file, void* ut);
int32_t libcUnixSolarishUtmpxname(const char* file);
void* libcUnixSolarishGetutxent(void);
void* libcUnixSolarishGetutxid(void* ut);
void* libcUnixSolarishGetutxline(void* ut);
void* libcUnixSolarishPututxline(void* ut);
void libcUnixSolarishSetutxent(void);
void libcUnixSolarishEndutxent(void);
void libcUnixSolarishEndutent(void);
void* libcUnixSolarishGetutent(void);
void* libcUnixSolarishGetutid(void* u);
void* libcUnixSolarishGetutline(void* u);
void* libcUnixSolarishPututline(void* u);
void libcUnixSolarishSetutent(void);
int32_t libcUnixSolarishUtmpname(const char* file);
void libcUnixSolarishGetutmp(void* ux, void* u);
void libcUnixSolarishGetutmpx(void* u, void* ux);
void libcUnixSolarishUpdwtmp(const char* file, void* u);
int32_t libcUnixSolarishNtpAdjtime(void* buf);
int32_t libcUnixSolarishNtpGettime(void* buf);
int32_t libcUnixSolarishTimerCreate(int32_t clockId, void* evp, void* timerid);
int32_t libcUnixSolarishTimerDelete(int32_t timerid);
int32_t libcUnixSolarishTimerGetoverrun(int32_t timerid);
int32_t libcUnixSolarishTimerGettime(int32_t timerid, void* value);
int32_t libcUnixSolarishTimerSettime(int32_t timerid, int32_t flags, void* value, void* ovalue);
void* libcUnixSolarishUcredGet(int32_t pid);
int32_t libcUnixSolarishGetpeerucred(int32_t fd, void* ucred);
void libcUnixSolarishUcredFree(void* ucred);
uint32_t libcUnixSolarishUcredGeteuid(void* ucred);
uint32_t libcUnixSolarishUcredGetruid(void* ucred);
uint32_t libcUnixSolarishUcredGetsuid(void* ucred);
uint32_t libcUnixSolarishUcredGetegid(void* ucred);
uint32_t libcUnixSolarishUcredGetrgid(void* ucred);
uint32_t libcUnixSolarishUcredGetsgid(void* ucred);
int32_t libcUnixSolarishUcredGetgroups(void* ucred, void* groups);
int32_t libcUnixSolarishUcredGetpid(void* ucred);
int32_t libcUnixSolarishUcredGetprojid(void* ucred);
int32_t libcUnixSolarishUcredGetzoneid(void* ucred);
uint32_t libcUnixSolarishUcredGetpflags(void* ucred, uint32_t flags);
uint64_t libcUnixSolarishUcredSize(void);
int32_t libcUnixSolarishPsetCreate(void* newpset);
int32_t libcUnixSolarishPsetDestroy(int32_t pset);
int32_t libcUnixSolarishPsetAssign(int32_t pset, int32_t cpu, void* opset);
int32_t libcUnixSolarishPsetInfo(int32_t pset, void* tpe, void* numcpus, void* cpulist);
int32_t libcUnixSolarishPsetBind(int32_t pset, uint32_t idtype, int32_t id, void* opset);
int32_t libcUnixSolarishPsetList(void* pset, void* numpsets);
int32_t libcUnixSolarishPsetSetattr(int32_t pset, uint32_t attr);
int32_t libcUnixSolarishPsetGetattr(int32_t pset, void* attr);
int32_t libcUnixSolarishProcessorBind(uint32_t idtype, int32_t id, int32_t newBinding, void* oldBinding);
int32_t libcUnixSolarishPOnline(int32_t processorid, int32_t flag);
int32_t libcUnixSolarishProcessorInfo(int32_t processorid, void* infop);
const char* libcUnixSolarishGetexecname(void);
int64_t libcUnixSolarishGethostid(void);
uint32_t libcUnixSolarishGetpflags(uint32_t flags);
int32_t libcUnixSolarishSetpflags(uint32_t flags, uint32_t value);
int32_t libcUnixSolarishSysinfo(int32_t command, char* buf, int64_t count);
int32_t libcUnixSolarishFaccessat(int32_t fd, const char* path, int32_t amode, int32_t flag);
int32_t libcUnixSolarishDlIteratePhdr(void* callback, void* data);
int32_t libcUnixSolarishGetpagesize(void);
int32_t libcUnixSolarishGetpagesizes(void* pagesize, int32_t nelem);
int32_t libcUnixSolarishMmapobj(int32_t fd, uint32_t flags, void* storage, void* elements, void* arg);
int32_t libcUnixSolarishMeminfo(void* inaddr, int32_t addrCount, void* infoReq, int32_t infoCount, void* outdata, void* validity);
char* libcUnixSolarishStrsep(void* string, const char* delim);
uint32_t libcUnixSolarishGetisax(void* array, uint32_t n);
int32_t libcUnixSolarishBacktrace(void* buffer, int32_t size);
void* libcUnixSolarishBacktraceSymbols(void* buffer, int32_t size);
void libcUnixSolarishBacktraceSymbolsFd(void* buffer, int32_t size, int32_t fd);
int32_t libcUnixSolarishGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
void libcUnixSolarishSync(void);
int32_t libcUnixSolarishAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixSolarishAioError(void* aiocbp);
int32_t libcUnixSolarishAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixSolarishAioRead(void* aiocbp);
int64_t libcUnixSolarishAioReturn(void* aiocbp);
int32_t libcUnixSolarishAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixSolarishAioWaitn(void* aiocbList, uint32_t nent, void* nwait, void* timeout);
int32_t libcUnixSolarishAioWrite(void* aiocbp);
int32_t libcUnixSolarishLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
uint32_t libcUnixSolarishExternMajor(int32_t version, uint64_t devnum);
uint32_t libcUnixSolarishExternMinor(int32_t version, uint64_t devnum);
uint64_t libcUnixSolarishExternMakedev(int32_t version, uint32_t majdev, uint32_t mindev);
uint32_t libcUnixSolarishArc4random(void);
void libcUnixSolarishArc4randomBuf(void* buf, uint64_t nbytes);
uint32_t libcUnixSolarishArc4randomUniform(uint32_t upperBound);
char* libcUnixSolarishSecureGetenv(const char* name);
uint64_t libcUnixSolarishStrftime(char* s, uint64_t maxsize, const char* format, void* timeptr);
uint64_t libcUnixSolarishStrftimeL(char* s, uint64_t maxsize, const char* format, void* timeptr, void* loc);
int64_t libcUnixSolarishSendfile(int32_t outFd, int32_t inFd, void* off, uint64_t len);
int64_t libcUnixSolarishSendfilev(int32_t fildes, void* vec, int32_t sfvcnt, void* xferred);
uint64_t libcUnixSolarishLgrpInit(uint32_t view);
int32_t libcUnixSolarishLgrpFini(uint64_t cookie);
int32_t libcUnixSolarishLgrpAffinityGet(uint32_t idtype, int32_t id, int32_t lgrp);
int32_t libcUnixSolarishLgrpAffinitySet(uint32_t idtype, int32_t id, int32_t lgrp, int32_t aff);
int32_t libcUnixSolarishLgrpCpus(uint64_t cookie, int32_t lgrp, void* cpuids, uint32_t count, uint32_t content);
int64_t libcUnixSolarishLgrpMemSize(uint64_t cookie, int32_t lgrp, uint32_t tpe, uint32_t content);
int32_t libcUnixSolarishLgrpNlgrps(uint64_t cookie);
uint32_t libcUnixSolarishLgrpView(uint64_t cookie);
int32_t libcUnixSolarishLgrpHome(uint32_t idtype, int32_t id);
int32_t libcUnixSolarishLgrpVersion(int32_t version);
int32_t libcUnixSolarishLgrpResources(uint64_t cookie, int32_t lgrp, void* lgrps, uint32_t count, int32_t tpe);
int32_t libcUnixSolarishLgrpRoot(uint64_t cookie);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_SOLARISH_UNIX_SOLARISH_WRAPPER_H */
