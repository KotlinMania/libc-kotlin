#ifndef LIBC_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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

typedef struct km_c_CAnonymousElf32Rel {
    uint32_t rOffset;
    uint32_t rInfo;
} km_c_CAnonymousElf32Rel_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousElf32Rel_t) == 8, "km_c_CAnonymousElf32Rel_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf32Rel_t, rOffset) == 0, "km_c_CAnonymousElf32Rel_t.rOffset offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf32Rel_t, rInfo) == 4, "km_c_CAnonymousElf32Rel_t.rInfo offset mismatch");
#endif

typedef struct km_c_CAnonymousElf64Rel {
    uint64_t rOffset;
    uint64_t rInfo;
} km_c_CAnonymousElf64Rel_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousElf64Rel_t) == 16, "km_c_CAnonymousElf64Rel_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf64Rel_t, rOffset) == 0, "km_c_CAnonymousElf64Rel_t.rOffset offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf64Rel_t, rInfo) == 8, "km_c_CAnonymousElf64Rel_t.rInfo offset mismatch");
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
    int64_t rmSo;
    int64_t rmEo;
} km_c_RegmatchT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegmatchT_t) == 16, "km_c_RegmatchT_t size mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmSo) == 0, "km_c_RegmatchT_t.rmSo offset mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmEo) == 8, "km_c_RegmatchT_t.rmEo offset mismatch");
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

typedef struct km_c_Rlimit64 {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit64_t) == 16, "km_c_Rlimit64_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimCur) == 0, "km_c_Rlimit64_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimMax) == 8, "km_c_Rlimit64_t.rlimMax offset mismatch");
#endif

typedef struct km_c_CAnonymousIfruMap {
    uint64_t memStart;
    uint64_t memEnd;
    uint16_t baseAddr;
    uint8_t irq;
    uint8_t dma;
    uint8_t port;
} km_c_CAnonymousIfruMap_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousIfruMap_t) == 24, "km_c_CAnonymousIfruMap_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousIfruMap_t, memStart) == 0, "km_c_CAnonymousIfruMap_t.memStart offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousIfruMap_t, memEnd) == 8, "km_c_CAnonymousIfruMap_t.memEnd offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousIfruMap_t, baseAddr) == 16, "km_c_CAnonymousIfruMap_t.baseAddr offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousIfruMap_t, irq) == 18, "km_c_CAnonymousIfruMap_t.irq offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousIfruMap_t, dma) == 19, "km_c_CAnonymousIfruMap_t.dma offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousIfruMap_t, port) == 20, "km_c_CAnonymousIfruMap_t.port offset mismatch");
#endif

typedef struct km_c_CAnonymousElf32Rela {
    uint32_t rOffset;
    uint32_t rInfo;
    int32_t rAddend;
} km_c_CAnonymousElf32Rela_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousElf32Rela_t) == 12, "km_c_CAnonymousElf32Rela_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf32Rela_t, rOffset) == 0, "km_c_CAnonymousElf32Rela_t.rOffset offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf32Rela_t, rInfo) == 4, "km_c_CAnonymousElf32Rela_t.rInfo offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf32Rela_t, rAddend) == 8, "km_c_CAnonymousElf32Rela_t.rAddend offset mismatch");
#endif

typedef struct km_c_CAnonymousElf64Rela {
    uint64_t rOffset;
    uint64_t rInfo;
    int64_t rAddend;
} km_c_CAnonymousElf64Rela_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousElf64Rela_t) == 24, "km_c_CAnonymousElf64Rela_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf64Rela_t, rOffset) == 0, "km_c_CAnonymousElf64Rela_t.rOffset offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf64Rela_t, rInfo) == 8, "km_c_CAnonymousElf64Rela_t.rInfo offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousElf64Rela_t, rAddend) == 16, "km_c_CAnonymousElf64Rela_t.rAddend offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxL4reSharedIopl(int32_t level);
int32_t libcUnixLinuxlikeLinuxL4reSharedIoperm(uint64_t from, uint64_t num, int32_t turnOn);
int32_t libcUnixLinuxlikeLinuxL4reSharedAioRead(void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedAioWrite(void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedAioError(void* aiocbp);
int64_t libcUnixLinuxlikeLinuxL4reSharedAioReturn(void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixLinuxlikeLinuxL4reSharedAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
int64_t libcUnixLinuxlikeLinuxL4reSharedPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikeLinuxL4reSharedPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeLinuxL4reSharedGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixLinuxlikeLinuxL4reSharedGetloadavg(void* loadavg, int32_t nelem);
int64_t libcUnixLinuxlikeLinuxL4reSharedProcessVmReadv(int32_t pid, void* localIov, uint64_t liovcnt, void* remoteIov, uint64_t riovcnt, uint64_t flags);
int64_t libcUnixLinuxlikeLinuxL4reSharedProcessVmWritev(int32_t pid, void* localIov, uint64_t liovcnt, void* remoteIov, uint64_t riovcnt, uint64_t flags);
int32_t libcUnixLinuxlikeLinuxL4reSharedFutimes(int32_t fd, void* times);
int32_t libcUnixLinuxlikeLinuxL4reSharedStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeLinuxL4reSharedAbs(int32_t i);
int64_t libcUnixLinuxlikeLinuxL4reSharedLabs(int64_t i);
int32_t libcUnixLinuxlikeLinuxL4reSharedRand(void);
void libcUnixLinuxlikeLinuxL4reSharedSrand(uint32_t seed);
double libcUnixLinuxlikeLinuxL4reSharedDrand48(void);
double libcUnixLinuxlikeLinuxL4reSharedErand48(void* xseed);
int64_t libcUnixLinuxlikeLinuxL4reSharedLrand48(void);
int64_t libcUnixLinuxlikeLinuxL4reSharedNrand48(void* xseed);
int64_t libcUnixLinuxlikeLinuxL4reSharedJrand48(void* xseed);
void libcUnixLinuxlikeLinuxL4reSharedSrand48(int64_t seed);
void libcUnixLinuxlikeLinuxL4reSharedSetpwent(void);
void libcUnixLinuxlikeLinuxL4reSharedEndpwent(void);
void* libcUnixLinuxlikeLinuxL4reSharedGetpwent(void);
void libcUnixLinuxlikeLinuxL4reSharedSetgrent(void);
void libcUnixLinuxlikeLinuxL4reSharedEndgrent(void);
void* libcUnixLinuxlikeLinuxL4reSharedGetgrent(void);
void libcUnixLinuxlikeLinuxL4reSharedSetspent(void);
void libcUnixLinuxlikeLinuxL4reSharedEndspent(void);
void* libcUnixLinuxlikeLinuxL4reSharedGetspent(void);
void* libcUnixLinuxlikeLinuxL4reSharedGetspnam(const char* name);
int32_t libcUnixLinuxlikeLinuxL4reSharedShmget(int32_t key, uint64_t size, int32_t shmflg);
void* libcUnixLinuxlikeLinuxL4reSharedShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixLinuxlikeLinuxL4reSharedShmdt(void* shmaddr);
int32_t libcUnixLinuxlikeLinuxL4reSharedShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixLinuxlikeLinuxL4reSharedMprotect(void* addr, uint64_t len, int32_t prot);
void* libcUnixLinuxlikeLinuxL4reSharedErrnoLocation(void);
void* libcUnixLinuxlikeLinuxL4reSharedMremap(void* addr, uint64_t len, uint64_t newLen, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxL4reSharedGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixLinuxlikeLinuxL4reSharedGlobfree(void* pglob);
void libcUnixLinuxlikeLinuxL4reSharedSeekdir(void* dirp, int64_t loc);
int64_t libcUnixLinuxlikeLinuxL4reSharedTelldir(void* dirp);
int32_t libcUnixLinuxlikeLinuxL4reSharedMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeLinuxL4reSharedMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixLinuxlikeLinuxL4reSharedRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
char* libcUnixLinuxlikeLinuxL4reSharedNlLanginfo(int32_t item);
char* libcUnixLinuxlikeLinuxL4reSharedNlLanginfoL(int32_t item, void* locale);
int32_t libcUnixLinuxlikeLinuxL4reSharedSchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMax(int32_t policy);
int32_t libcUnixLinuxlikeLinuxL4reSharedSettimeofday(void* tv, void* tz);
int32_t libcUnixLinuxlikeLinuxL4reSharedSemTimedwait(void* sem, void* abstime);
int32_t libcUnixLinuxlikeLinuxL4reSharedSemGetvalue(void* sem, void* sval);
int32_t libcUnixLinuxlikeLinuxL4reSharedMount(const char* src, const char* target, const char* fstype, uint64_t flags, void* data);
int32_t libcUnixLinuxlikeLinuxL4reSharedPrctl(int32_t option, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxL4reSharedPpoll(void* fds, uint64_t nfds, void* timeout, void* sigmask);
int32_t libcUnixLinuxlikeLinuxL4reSharedSethostname(const char* name, uint64_t len);
int32_t libcUnixLinuxlikeLinuxL4reSharedSchedGetPriorityMin(int32_t policy);
int32_t libcUnixLinuxlikeLinuxL4reSharedSysinfo(void* info);
int32_t libcUnixLinuxlikeLinuxL4reSharedSigsuspend(void* mask);
int32_t libcUnixLinuxlikeLinuxL4reSharedGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxL4reSharedSemClose(void* sem);
int32_t libcUnixLinuxlikeLinuxL4reSharedGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxL4reSharedInitgroups(const char* user, uint32_t group);
void* libcUnixLinuxlikeLinuxL4reSharedSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixLinuxlikeLinuxL4reSharedGetgrnam(const char* name);
int32_t libcUnixLinuxlikeLinuxL4reSharedSemUnlink(const char* name);
int32_t libcUnixLinuxlikeLinuxL4reSharedDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixLinuxlikeLinuxL4reSharedSigwait(void* set, void* sig);
void* libcUnixLinuxlikeLinuxL4reSharedGetgrgid(uint32_t gid);
void* libcUnixLinuxlikeLinuxL4reSharedPopen(const char* command, const char* mode);
int32_t libcUnixLinuxlikeLinuxL4reSharedFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixLinuxlikeLinuxL4reSharedDlIteratePhdr(void* callback, void* data);
void* libcUnixLinuxlikeLinuxL4reSharedSetmntent(const char* filename, const char* ty);
void* libcUnixLinuxlikeLinuxL4reSharedGetmntent(void* stream);
int32_t libcUnixLinuxlikeLinuxL4reSharedAddmntent(void* stream, void* mnt);
int32_t libcUnixLinuxlikeLinuxL4reSharedEndmntent(void* streamp);
char* libcUnixLinuxlikeLinuxL4reSharedHasmntopt(void* mnt, const char* opt);
int32_t libcUnixLinuxlikeLinuxL4reSharedRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixLinuxlikeLinuxL4reSharedRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixLinuxlikeLinuxL4reSharedRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixLinuxlikeLinuxL4reSharedRegfree(void* preg);
void* libcUnixLinuxlikeLinuxL4reSharedIconvOpen(const char* tocode, const char* fromcode);
uint64_t libcUnixLinuxlikeLinuxL4reSharedIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixLinuxlikeLinuxL4reSharedIconvClose(void* cd);
int32_t libcUnixLinuxlikeLinuxL4reSharedGettid(void);
int32_t libcUnixLinuxlikeLinuxL4reSharedTimerCreate(int32_t clockid, void* sevp, void* timerid);
int32_t libcUnixLinuxlikeLinuxL4reSharedTimerDelete(void* timerid);
int32_t libcUnixLinuxlikeLinuxL4reSharedTimerGetoverrun(void* timerid);
int32_t libcUnixLinuxlikeLinuxL4reSharedTimerGettime(void* timerid, void* currValue);
int32_t libcUnixLinuxlikeLinuxL4reSharedTimerSettime(void* timerid, int32_t flags, void* newValue, void* oldValue);
void* libcUnixLinuxlikeLinuxL4reSharedMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixLinuxlikeLinuxL4reSharedSchedGetcpu(void);
int32_t libcUnixLinuxlikeLinuxL4reSharedGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
int64_t libcUnixLinuxlikeLinuxL4reSharedCopyFileRange(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
void* libcUnixLinuxlikeLinuxL4reSharedFreopen64(const char* filename, const char* mode, void* file);
int32_t libcUnixLinuxlikeLinuxL4reSharedFseeko64(void* stream, int64_t offset, int32_t whence);
int32_t libcUnixLinuxlikeLinuxL4reSharedFsetpos64(void* stream, void* ptr);
int64_t libcUnixLinuxlikeLinuxL4reSharedFtello64(void* stream);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_WRAPPER_H */
