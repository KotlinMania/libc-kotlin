#ifndef LIBC_UNIX_NTO_UNIX_NTO_WRAPPER_H
#define LIBC_UNIX_NTO_UNIX_NTO_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_DirentExtra {
    uint16_t dDatalen;
    uint16_t dType;
    uint32_t dReserved;
} km_c_DirentExtra_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DirentExtra_t) == 8, "km_c_DirentExtra_t size mismatch");
_Static_assert(offsetof(km_c_DirentExtra_t, dDatalen) == 0, "km_c_DirentExtra_t.dDatalen offset mismatch");
_Static_assert(offsetof(km_c_DirentExtra_t, dType) == 2, "km_c_DirentExtra_t.dType offset mismatch");
_Static_assert(offsetof(km_c_DirentExtra_t, dReserved) == 4, "km_c_DirentExtra_t.dReserved offset mismatch");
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

typedef struct km_c_Sync {
    uint32_t field0Union;
    uint32_t owner;
} km_c_Sync_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sync_t) == 8, "km_c_Sync_t size mismatch");
_Static_assert(offsetof(km_c_Sync_t, field0Union) == 0, "km_c_Sync_t.field0Union offset mismatch");
_Static_assert(offsetof(km_c_Sync_t, owner) == 4, "km_c_Sync_t.owner offset mismatch");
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

typedef struct km_c_IfNameindex {
    uint32_t ifIndex;
    void* ifName;
} km_c_IfNameindex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfNameindex_t) == 16, "km_c_IfNameindex_t size mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifIndex) == 0, "km_c_IfNameindex_t.ifIndex offset mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifName) == 8, "km_c_IfNameindex_t.ifName offset mismatch");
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

typedef struct km_c_Elf32Sym {
    uint32_t stName;
    uint32_t stValue;
    uint32_t stSize;
    uint8_t stInfo;
    uint8_t stOther;
    uint16_t stShndx;
} km_c_Elf32Sym_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf32Sym_t) == 16, "km_c_Elf32Sym_t size mismatch");
_Static_assert(offsetof(km_c_Elf32Sym_t, stName) == 0, "km_c_Elf32Sym_t.stName offset mismatch");
_Static_assert(offsetof(km_c_Elf32Sym_t, stValue) == 4, "km_c_Elf32Sym_t.stValue offset mismatch");
_Static_assert(offsetof(km_c_Elf32Sym_t, stSize) == 8, "km_c_Elf32Sym_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Elf32Sym_t, stInfo) == 12, "km_c_Elf32Sym_t.stInfo offset mismatch");
_Static_assert(offsetof(km_c_Elf32Sym_t, stOther) == 13, "km_c_Elf32Sym_t.stOther offset mismatch");
_Static_assert(offsetof(km_c_Elf32Sym_t, stShndx) == 14, "km_c_Elf32Sym_t.stShndx offset mismatch");
#endif

typedef struct km_c_Elf64Sym {
    uint32_t stName;
    uint8_t stInfo;
    uint8_t stOther;
    uint16_t stShndx;
    uint64_t stValue;
    uint64_t stSize;
} km_c_Elf64Sym_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf64Sym_t) == 24, "km_c_Elf64Sym_t size mismatch");
_Static_assert(offsetof(km_c_Elf64Sym_t, stName) == 0, "km_c_Elf64Sym_t.stName offset mismatch");
_Static_assert(offsetof(km_c_Elf64Sym_t, stInfo) == 4, "km_c_Elf64Sym_t.stInfo offset mismatch");
_Static_assert(offsetof(km_c_Elf64Sym_t, stOther) == 5, "km_c_Elf64Sym_t.stOther offset mismatch");
_Static_assert(offsetof(km_c_Elf64Sym_t, stShndx) == 6, "km_c_Elf64Sym_t.stShndx offset mismatch");
_Static_assert(offsetof(km_c_Elf64Sym_t, stValue) == 8, "km_c_Elf64Sym_t.stValue offset mismatch");
_Static_assert(offsetof(km_c_Elf64Sym_t, stSize) == 16, "km_c_Elf64Sym_t.stSize offset mismatch");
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

typedef struct km_c_Elf32Shdr {
    uint32_t shName;
    uint32_t shType;
    uint32_t shFlags;
    uint32_t shAddr;
    uint32_t shOffset;
    uint32_t shSize;
    uint32_t shLink;
    uint32_t shInfo;
    uint32_t shAddralign;
    uint32_t shEntsize;
} km_c_Elf32Shdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf32Shdr_t) == 40, "km_c_Elf32Shdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shName) == 0, "km_c_Elf32Shdr_t.shName offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shType) == 4, "km_c_Elf32Shdr_t.shType offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shFlags) == 8, "km_c_Elf32Shdr_t.shFlags offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shAddr) == 12, "km_c_Elf32Shdr_t.shAddr offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shOffset) == 16, "km_c_Elf32Shdr_t.shOffset offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shSize) == 20, "km_c_Elf32Shdr_t.shSize offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shLink) == 24, "km_c_Elf32Shdr_t.shLink offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shInfo) == 28, "km_c_Elf32Shdr_t.shInfo offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shAddralign) == 32, "km_c_Elf32Shdr_t.shAddralign offset mismatch");
_Static_assert(offsetof(km_c_Elf32Shdr_t, shEntsize) == 36, "km_c_Elf32Shdr_t.shEntsize offset mismatch");
#endif

typedef struct km_c_Elf64Shdr {
    uint32_t shName;
    uint32_t shType;
    uint64_t shFlags;
    uint64_t shAddr;
    uint64_t shOffset;
    uint64_t shSize;
    uint32_t shLink;
    uint32_t shInfo;
    uint64_t shAddralign;
    uint64_t shEntsize;
} km_c_Elf64Shdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf64Shdr_t) == 64, "km_c_Elf64Shdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shName) == 0, "km_c_Elf64Shdr_t.shName offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shType) == 4, "km_c_Elf64Shdr_t.shType offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shFlags) == 8, "km_c_Elf64Shdr_t.shFlags offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shAddr) == 16, "km_c_Elf64Shdr_t.shAddr offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shOffset) == 24, "km_c_Elf64Shdr_t.shOffset offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shSize) == 32, "km_c_Elf64Shdr_t.shSize offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shLink) == 40, "km_c_Elf64Shdr_t.shLink offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shInfo) == 44, "km_c_Elf64Shdr_t.shInfo offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shAddralign) == 48, "km_c_Elf64Shdr_t.shAddralign offset mismatch");
_Static_assert(offsetof(km_c_Elf64Shdr_t, shEntsize) == 56, "km_c_Elf64Shdr_t.shEntsize offset mismatch");
#endif

typedef struct km_c_InotifyEvent {
    int32_t wd;
    uint32_t mask;
    uint32_t cookie;
    uint32_t len;
} km_c_InotifyEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InotifyEvent_t) == 16, "km_c_InotifyEvent_t size mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, wd) == 0, "km_c_InotifyEvent_t.wd offset mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, mask) == 4, "km_c_InotifyEvent_t.mask offset mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, cookie) == 8, "km_c_InotifyEvent_t.cookie offset mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, len) == 12, "km_c_InotifyEvent_t.len offset mismatch");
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

typedef struct km_c_Flock {
    int16_t lType;
    int16_t lWhence;
    int32_t lZero1;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
    uint32_t lSysid;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 32, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 0, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 2, "km_c_Flock_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lZero1) == 4, "km_c_Flock_t.lZero1 offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 8, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 16, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 24, "km_c_Flock_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lSysid) == 28, "km_c_Flock_t.lSysid offset mismatch");
#endif

typedef struct km_c_RegexT {
    int32_t reMagic;
    uint64_t reNsub;
    void* reEndp;
    void* reG;
} km_c_RegexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegexT_t) == 32, "km_c_RegexT_t size mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reMagic) == 0, "km_c_RegexT_t.reMagic offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reNsub) == 8, "km_c_RegexT_t.reNsub offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reEndp) == 16, "km_c_RegexT_t.reEndp offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reG) == 24, "km_c_RegexT_t.reG offset mismatch");
#endif

typedef struct km_c_BpfProgram {
    uint32_t bfLen;
    void* bfInsns;
} km_c_BpfProgram_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfProgram_t) == 16, "km_c_BpfProgram_t size mismatch");
_Static_assert(offsetof(km_c_BpfProgram_t, bfLen) == 0, "km_c_BpfProgram_t.bfLen offset mismatch");
_Static_assert(offsetof(km_c_BpfProgram_t, bfInsns) == 8, "km_c_BpfProgram_t.bfInsns offset mismatch");
#endif

typedef struct km_c_BpfVersion {
    uint16_t bvMajor;
    uint16_t bvMinor;
} km_c_BpfVersion_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfVersion_t) == 4, "km_c_BpfVersion_t size mismatch");
_Static_assert(offsetof(km_c_BpfVersion_t, bvMajor) == 0, "km_c_BpfVersion_t.bvMajor offset mismatch");
_Static_assert(offsetof(km_c_BpfVersion_t, bvMinor) == 2, "km_c_BpfVersion_t.bvMinor offset mismatch");
#endif

typedef struct km_c_BpfInsn {
    uint16_t code;
    uint8_t jt;
    uint8_t jf;
    uint32_t k;
} km_c_BpfInsn_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfInsn_t) == 8, "km_c_BpfInsn_t size mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, code) == 0, "km_c_BpfInsn_t.code offset mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, jt) == 2, "km_c_BpfInsn_t.jt offset mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, jf) == 3, "km_c_BpfInsn_t.jf offset mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, k) == 4, "km_c_BpfInsn_t.k offset mismatch");
#endif

typedef struct km_c_BpfDltlist {
    uint32_t bflLen;
    void* bflList;
} km_c_BpfDltlist_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfDltlist_t) == 16, "km_c_BpfDltlist_t size mismatch");
_Static_assert(offsetof(km_c_BpfDltlist_t, bflLen) == 0, "km_c_BpfDltlist_t.bflLen offset mismatch");
_Static_assert(offsetof(km_c_BpfDltlist_t, bflList) == 8, "km_c_BpfDltlist_t.bflList offset mismatch");
#endif

typedef struct km_c_Unpcbid {
    int32_t unpPid;
    uint32_t unpEuid;
    uint32_t unpEgid;
} km_c_Unpcbid_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Unpcbid_t) == 12, "km_c_Unpcbid_t size mismatch");
_Static_assert(offsetof(km_c_Unpcbid_t, unpPid) == 0, "km_c_Unpcbid_t.unpPid offset mismatch");
_Static_assert(offsetof(km_c_Unpcbid_t, unpEuid) == 4, "km_c_Unpcbid_t.unpEuid offset mismatch");
_Static_assert(offsetof(km_c_Unpcbid_t, unpEgid) == 8, "km_c_Unpcbid_t.unpEgid offset mismatch");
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

typedef struct km_c_MqAttr {
    int64_t mqMaxmsg;
    int64_t mqMsgsize;
    int64_t mqFlags;
    int64_t mqCurmsgs;
    int64_t mqSendwait;
    int64_t mqRecvwait;
} km_c_MqAttr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MqAttr_t) == 48, "km_c_MqAttr_t size mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMaxmsg) == 0, "km_c_MqAttr_t.mqMaxmsg offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMsgsize) == 8, "km_c_MqAttr_t.mqMsgsize offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqFlags) == 16, "km_c_MqAttr_t.mqFlags offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqCurmsgs) == 24, "km_c_MqAttr_t.mqCurmsgs offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqSendwait) == 32, "km_c_MqAttr_t.mqSendwait offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqRecvwait) == 40, "km_c_MqAttr_t.mqRecvwait offset mismatch");
#endif

typedef struct km_c_SyncT {
    uint32_t u;
    uint32_t owner;
} km_c_SyncT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SyncT_t) == 8, "km_c_SyncT_t size mismatch");
_Static_assert(offsetof(km_c_SyncT_t, u) == 0, "km_c_SyncT_t.u offset mismatch");
_Static_assert(offsetof(km_c_SyncT_t, owner) == 4, "km_c_SyncT_t.owner offset mismatch");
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

void* libcUnixNtoGetSYSPAGEPTR(void);
void libcUnixNtoSetSYSPAGEPTR(void* km_val);
void* libcUnixNtoGetAtexitExternDSOHANDLE(void);
int32_t libcUnixNtoSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, uint32_t flags);
int32_t libcUnixNtoRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, uint32_t flags, void* timeout);
int32_t libcUnixNtoSemDestroy(void* sem);
int32_t libcUnixNtoSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixNtoFdatasync(int32_t fd);
int32_t libcUnixNtoGetpriority(int32_t which, int32_t who);
int32_t libcUnixNtoSetpriority(int32_t which, int32_t who, int32_t prio);
int32_t libcUnixNtoMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixNtoMknodat(int32_t fd, const char* pathname, uint32_t mode, uint32_t dev);
int32_t libcUnixNtoClockGetres(int32_t clkId, void* tp);
int32_t libcUnixNtoClockGettime(int32_t clkId, void* tp);
int32_t libcUnixNtoClockSettime(int32_t clkId, void* tp);
int32_t libcUnixNtoClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixNtoPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
void* libcUnixNtoMemalign(uint64_t align, uint64_t size);
int32_t libcUnixNtoSetgroups(int32_t ngroups, void* ptr);
int32_t libcUnixNtoPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixNtoFutimens(int32_t fd, void* times);
char* libcUnixNtoNlLanginfo(int32_t item);
int32_t libcUnixNtoUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixNtoPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixNtoPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixNtoPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixNtoPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixNtoPthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcUnixNtoPthreadRwlockattrSetpshared(void* attr, int32_t val);
char* libcUnixNtoPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixNtoClearenv(void);
int32_t libcUnixNtoWaitid(uint32_t idtype, int32_t id, void* infop, int32_t options);
int32_t libcUnixNtoWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixNtoExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixNtoGetifaddrs(void* ifap);
void libcUnixNtoFreeifaddrs(void* ifa);
int32_t libcUnixNtoBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixNtoWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixNtoReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixNtoSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixNtoRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixNtoOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixNtoForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixNtoLoginTty(int32_t fd);
int32_t libcUnixNtoUname(void* buf);
int32_t libcUnixNtoGetpeereid(int32_t arg0Socket, void* euid, void* egid);
int32_t libcUnixNtoStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixNtoAbs(int32_t i);
int64_t libcUnixNtoLabs(int64_t i);
int32_t libcUnixNtoRand(void);
void libcUnixNtoSrand(uint32_t seed);
void libcUnixNtoSetpwent(void);
void libcUnixNtoEndpwent(void);
void* libcUnixNtoGetpwent(void);
void libcUnixNtoSetgrent(void);
void libcUnixNtoEndgrent(void);
void* libcUnixNtoGetgrent(void);
void libcUnixNtoSetspent(void);
void libcUnixNtoEndspent(void);
int32_t libcUnixNtoShmOpen(const char* name, int32_t oflag, uint32_t mode);
uint32_t libcUnixNtoFtok(const char* pathname, int32_t projId);
int32_t libcUnixNtoMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixNtoPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixNtoMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixNtoMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixNtoSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixNtoSigwaitinfo(void* set, void* info);
int32_t libcUnixNtoPthreadSetschedprio(int32_t native, int32_t priority);
void* libcUnixNtoIfNameindex(void);
void libcUnixNtoIfFreenameindex(void* ptr);
int32_t libcUnixNtoGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixNtoGlobfree(void* pglob);
int32_t libcUnixNtoPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixNtoShmUnlink(const char* name);
void libcUnixNtoSeekdir(void* dirp, int64_t loc);
int64_t libcUnixNtoTelldir(void* dirp);
int32_t libcUnixNtoMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixNtoRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcUnixNtoMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixNtoGetdomainname(char* name, uint64_t len);
int32_t libcUnixNtoSetdomainname(const char* name, uint64_t len);
void libcUnixNtoSync(void);
int32_t libcUnixNtoPthreadGetschedparam(int32_t native, void* policy, void* param);
int32_t libcUnixNtoUmount(const char* target, int32_t flags);
int32_t libcUnixNtoSchedGetPriorityMax(int32_t policy);
int32_t libcUnixNtoSettimeofday(void* tv, void* tz);
int32_t libcUnixNtoSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcUnixNtoSemTimedwait(void* sem, void* abstime);
int32_t libcUnixNtoSemGetvalue(void* sem, void* sval);
int32_t libcUnixNtoSchedSetparam(int32_t pid, void* param);
int32_t libcUnixNtoMount(const char* specialDevice, const char* mountDirectory, int32_t flags, const char* mountType, void* mountData, int32_t mountDatalen);
int32_t libcUnixNtoSchedGetparam(int32_t pid, void* param);
int32_t libcUnixNtoPthreadMutexConsistent(void* mutex);
int32_t libcUnixNtoPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixNtoPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixNtoPthreadSpinDestroy(void* lock);
int32_t libcUnixNtoPthreadSpinLock(void* lock);
int32_t libcUnixNtoPthreadSpinTrylock(void* lock);
int32_t libcUnixNtoPthreadSpinUnlock(void* lock);
int32_t libcUnixNtoPthreadBarrierattrInit(void* attr);
int32_t libcUnixNtoPthreadBarrierattrDestroy(void* attr);
int32_t libcUnixNtoPthreadBarrierattrGetpshared(void* attr, void* pshared);
int32_t libcUnixNtoPthreadBarrierattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixNtoPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcUnixNtoPthreadBarrierDestroy(void* barrier);
int32_t libcUnixNtoPthreadBarrierWait(void* barrier);
int32_t libcUnixNtoSchedGetscheduler(int32_t pid);
int32_t libcUnixNtoClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixNtoPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixNtoPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixNtoSethostname(const char* name, uint64_t len);
int32_t libcUnixNtoSchedGetPriorityMin(int32_t policy);
int32_t libcUnixNtoPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcUnixNtoPthreadSetschedparam(int32_t native, int32_t policy, void* param);
int32_t libcUnixNtoSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixNtoSigsuspend(void* mask);
int32_t libcUnixNtoGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNtoSemClose(void* sem);
int32_t libcUnixNtoGetdtablesize(void);
int32_t libcUnixNtoGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNtoInitgroups(const char* user, uint32_t group);
int32_t libcUnixNtoPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcUnixNtoSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixNtoGetgrnam(const char* name);
int32_t libcUnixNtoPthreadCancel(int32_t thread);
int32_t libcUnixNtoPthreadKill(int32_t thread, int32_t sig);
int32_t libcUnixNtoSemUnlink(const char* name);
int32_t libcUnixNtoDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixNtoGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNtoGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNtoSigwait(void* set, void* sig);
int32_t libcUnixNtoPthreadAtfork(void* prepare, void* parent, void* child);
void* libcUnixNtoGetgrgid(uint32_t gid);
int32_t libcUnixNtoGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
int32_t libcUnixNtoPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcUnixNtoPthreadMutexattrGetrobust(void* attr, void* robustness);
int32_t libcUnixNtoPthreadMutexattrSetrobust(void* attr, int32_t robustness);
int32_t libcUnixNtoPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixNtoGetitimer(int32_t which, void* currValue);
int32_t libcUnixNtoSetitimer(int32_t which, void* value, void* ovalue);
int32_t libcUnixNtoPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixNtoPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixNtoPosixSpawnattrInit(void* attr);
int32_t libcUnixNtoPosixSpawnattrDestroy(void* attr);
int32_t libcUnixNtoPosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixNtoPosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixNtoPosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixNtoPosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixNtoPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixNtoPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixNtoPosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixNtoPosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixNtoPosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixNtoPosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixNtoPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixNtoPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixNtoPosixSpawnFileActionsInit(void* actions);
int32_t libcUnixNtoPosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixNtoPosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixNtoPosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixNtoPosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
void* libcUnixNtoPopen(const char* command, const char* mode);
int32_t libcUnixNtoFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixNtoInotifyRmWatch(int32_t fd, int32_t wd);
int32_t libcUnixNtoInotifyInit(void);
int32_t libcUnixNtoInotifyAddWatch(int32_t fd, const char* path, uint32_t mask);
int32_t libcUnixNtoGettid(void);
int32_t libcUnixNtoPthreadGetcpuclockid(int32_t thread, void* clkId);
int32_t libcUnixNtoGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixNtoMallopt(int32_t param, int64_t value);
int32_t libcUnixNtoGettimeofday(void* tp, void* tz);
char* libcUnixNtoCtermid(char* s);
int32_t libcUnixNtoIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void libcUnixNtoMallinfo(void* km_ret);
int32_t libcUnixNtoGetpwentR(void* pwd, char* buf, int32_t bufsize, void* result);
int32_t libcUnixNtoPthreadGetnameNp(int32_t thread, char* name, int32_t len);
int32_t libcUnixNtoPthreadSetnameNp(int32_t thread, const char* name);
int32_t libcUnixNtoSysctl(void* arg0, uint32_t arg1, void* arg2, void* arg3, void* arg4, uint64_t arg5);
int32_t libcUnixNtoGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixNtoSetrlimit(int32_t resource, void* rlp);
int32_t libcUnixNtoLioListio(int32_t mode, void* list, int32_t nent, void* sig);
int32_t libcUnixNtoDlIteratePhdr(void* callback, void* data);
int32_t libcUnixNtoMemsetS(void* s, uint64_t smax, int32_t c, uint64_t n);
int32_t libcUnixNtoRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixNtoRegexec(void* preg, const char* str, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixNtoRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixNtoRegfree(void* preg);
int32_t libcUnixNtoDirfd(void* dirp);
int32_t libcUnixNtoDircntl(void* dir, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixNtoAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixNtoAioError(void* aiocbp);
int32_t libcUnixNtoAioFsync(int32_t operation, void* aiocbp);
int32_t libcUnixNtoAioRead(void* aiocbp);
int64_t libcUnixNtoAioReturn(void* aiocpb);
int32_t libcUnixNtoAioSuspend(void* list, int32_t nent, void* timeout);
int32_t libcUnixNtoAioWrite(void* aiocpb);
int32_t libcUnixNtoMqClose(int32_t mqdes);
int32_t libcUnixNtoMqGetattr(int32_t mqdes, void* mqstat);
int32_t libcUnixNtoMqNotify(int32_t mqdes, void* notification);
int32_t libcUnixNtoMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcUnixNtoMqReceive(int32_t mqdes, char* msgPtr, uint64_t msgLen, void* msgPrio);
int32_t libcUnixNtoMqSend(int32_t mqdes, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixNtoMqSetattr(int32_t mqdes, void* mqstat, void* omqstat);
int64_t libcUnixNtoMqTimedreceive(int32_t mqdes, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixNtoMqTimedsend(int32_t mqdes, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixNtoMqUnlink(const char* name);
void* libcUnixNtoGetErrnoPtr(void);
void libcUnixNtoMyThreadExit(void* valuePtr);
int32_t libcUnixNtoAtexitExternCxaAtexit(void* cb, void* arg, void* dso);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_NTO_UNIX_NTO_WRAPPER_H */
