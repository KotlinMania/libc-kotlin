#ifndef LIBC_UNIX_BSD_NETBSDLIKE_NETBSD_UNIX_BSD_NETBSDLIKE_NETBSD_WRAPPER_H
#define LIBC_UNIX_BSD_NETBSDLIKE_NETBSD_UNIX_BSD_NETBSDLIKE_NETBSD_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Addrinfo {
    int aiFlags;
    int aiFamily;
    int aiSocktype;
    int aiProtocol;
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

typedef struct km_c_PthreadAttrT {
    unsigned int ptaMagic;
    int ptaFlags;
    void* ptaPrivate;
} km_c_PthreadAttrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadAttrT_t) == 16, "km_c_PthreadAttrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, ptaMagic) == 0, "km_c_PthreadAttrT_t.ptaMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, ptaFlags) == 4, "km_c_PthreadAttrT_t.ptaFlags offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, ptaPrivate) == 8, "km_c_PthreadAttrT_t.ptaPrivate offset mismatch");
#endif

typedef struct km_c_PthreadMutexattrT {
    unsigned int ptmaMagic;
    void* ptmaPrivate;
} km_c_PthreadMutexattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexattrT_t) == 16, "km_c_PthreadMutexattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, ptmaMagic) == 0, "km_c_PthreadMutexattrT_t.ptmaMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadMutexattrT_t, ptmaPrivate) == 8, "km_c_PthreadMutexattrT_t.ptmaPrivate offset mismatch");
#endif

typedef struct km_c_PthreadRwlockattrT {
    unsigned int ptraMagic;
    void* ptraPrivate;
} km_c_PthreadRwlockattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadRwlockattrT_t) == 16, "km_c_PthreadRwlockattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, ptraMagic) == 0, "km_c_PthreadRwlockattrT_t.ptraMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadRwlockattrT_t, ptraPrivate) == 8, "km_c_PthreadRwlockattrT_t.ptraPrivate offset mismatch");
#endif

typedef struct km_c_PthreadCondT {
    unsigned int ptcMagic;
    unsigned char ptcLock;
    void* ptcWaitersFirst;
    void* ptcWaitersLast;
    void* ptcMutex;
    void* ptcPrivate;
} km_c_PthreadCondT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondT_t) == 40, "km_c_PthreadCondT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, ptcMagic) == 0, "km_c_PthreadCondT_t.ptcMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, ptcLock) == 4, "km_c_PthreadCondT_t.ptcLock offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, ptcWaitersFirst) == 8, "km_c_PthreadCondT_t.ptcWaitersFirst offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, ptcWaitersLast) == 16, "km_c_PthreadCondT_t.ptcWaitersLast offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, ptcMutex) == 24, "km_c_PthreadCondT_t.ptcMutex offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, ptcPrivate) == 32, "km_c_PthreadCondT_t.ptcPrivate offset mismatch");
#endif

typedef struct km_c_PthreadCondattrT {
    unsigned int ptcaMagic;
    void* ptcaPrivate;
} km_c_PthreadCondattrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondattrT_t) == 16, "km_c_PthreadCondattrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondattrT_t, ptcaMagic) == 0, "km_c_PthreadCondattrT_t.ptcaMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadCondattrT_t, ptcaPrivate) == 8, "km_c_PthreadCondattrT_t.ptcaPrivate offset mismatch");
#endif

typedef struct km_c_PthreadSpinlockT {
    unsigned int ptsMagic;
    unsigned char ptsSpin;
    int ptsFlags;
} km_c_PthreadSpinlockT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadSpinlockT_t) == 12, "km_c_PthreadSpinlockT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadSpinlockT_t, ptsMagic) == 0, "km_c_PthreadSpinlockT_t.ptsMagic offset mismatch");
_Static_assert(offsetof(km_c_PthreadSpinlockT_t, ptsSpin) == 4, "km_c_PthreadSpinlockT_t.ptsSpin offset mismatch");
_Static_assert(offsetof(km_c_PthreadSpinlockT_t, ptsFlags) == 8, "km_c_PthreadSpinlockT_t.ptsFlags offset mismatch");
#endif

typedef struct km_c_Dqblk {
    uint32_t dqbBhardlimit;
    uint32_t dqbBsoftlimit;
    uint32_t dqbCurblocks;
    uint32_t dqbIhardlimit;
    uint32_t dqbIsoftlimit;
    uint32_t dqbCurinodes;
    int32_t dqbBtime;
    int32_t dqbItime;
} km_c_Dqblk_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Dqblk_t) == 32, "km_c_Dqblk_t size mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBhardlimit) == 0, "km_c_Dqblk_t.dqbBhardlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBsoftlimit) == 4, "km_c_Dqblk_t.dqbBsoftlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbCurblocks) == 8, "km_c_Dqblk_t.dqbCurblocks offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbIhardlimit) == 12, "km_c_Dqblk_t.dqbIhardlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbIsoftlimit) == 16, "km_c_Dqblk_t.dqbIsoftlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbCurinodes) == 20, "km_c_Dqblk_t.dqbCurinodes offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBtime) == 24, "km_c_Dqblk_t.dqbBtime offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbItime) == 28, "km_c_Dqblk_t.dqbItime offset mismatch");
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
    char intFracDigits;
    char fracDigits;
    char pCsPrecedes;
    char pSepBySpace;
    char nCsPrecedes;
    char nSepBySpace;
    char pSignPosn;
    char nSignPosn;
    char intPCsPrecedes;
    char intNCsPrecedes;
    char intPSepBySpace;
    char intNSepBySpace;
    char intPSignPosn;
    char intNSignPosn;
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

typedef struct km_c_Aux32Info {
    uint32_t aType;
    uint32_t aV;
} km_c_Aux32Info_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Aux32Info_t) == 8, "km_c_Aux32Info_t size mismatch");
_Static_assert(offsetof(km_c_Aux32Info_t, aType) == 0, "km_c_Aux32Info_t.aType offset mismatch");
_Static_assert(offsetof(km_c_Aux32Info_t, aV) == 4, "km_c_Aux32Info_t.aV offset mismatch");
#endif

typedef struct km_c_Aux64Info {
    uint32_t aType;
    uint64_t aV;
} km_c_Aux64Info_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Aux64Info_t) == 16, "km_c_Aux64Info_t size mismatch");
_Static_assert(offsetof(km_c_Aux64Info_t, aType) == 0, "km_c_Aux64Info_t.aType offset mismatch");
_Static_assert(offsetof(km_c_Aux64Info_t, aV) == 8, "km_c_Aux64Info_t.aV offset mismatch");
#endif

typedef struct km_c_CAnonymousPosixSpawnFaeOpen {
    void* path;
    int oflag;
    uint32_t mode;
} km_c_CAnonymousPosixSpawnFaeOpen_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousPosixSpawnFaeOpen_t) == 16, "km_c_CAnonymousPosixSpawnFaeOpen_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousPosixSpawnFaeOpen_t, path) == 0, "km_c_CAnonymousPosixSpawnFaeOpen_t.path offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousPosixSpawnFaeOpen_t, oflag) == 8, "km_c_CAnonymousPosixSpawnFaeOpen_t.oflag offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousPosixSpawnFaeOpen_t, mode) == 12, "km_c_CAnonymousPosixSpawnFaeOpen_t.mode offset mismatch");
#endif

typedef struct km_c_CAnonymousPosixSpawnFaeDup2 {
    int newfildes;
} km_c_CAnonymousPosixSpawnFaeDup2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousPosixSpawnFaeDup2_t) == 4, "km_c_CAnonymousPosixSpawnFaeDup2_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousPosixSpawnFaeDup2_t, newfildes) == 0, "km_c_CAnonymousPosixSpawnFaeDup2_t.newfildes offset mismatch");
#endif

typedef struct km_c_PosixSpawnFileActionsT {
    unsigned int size;
    unsigned int len;
    void* fae;
} km_c_PosixSpawnFileActionsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PosixSpawnFileActionsT_t) == 16, "km_c_PosixSpawnFileActionsT_t size mismatch");
_Static_assert(offsetof(km_c_PosixSpawnFileActionsT_t, size) == 0, "km_c_PosixSpawnFileActionsT_t.size offset mismatch");
_Static_assert(offsetof(km_c_PosixSpawnFileActionsT_t, len) == 4, "km_c_PosixSpawnFileActionsT_t.len offset mismatch");
_Static_assert(offsetof(km_c_PosixSpawnFileActionsT_t, fae) == 8, "km_c_PosixSpawnFileActionsT_t.fae offset mismatch");
#endif

typedef struct km_c_PtraceLwpinfo {
    int32_t plLwpid;
    int plEvent;
} km_c_PtraceLwpinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceLwpinfo_t) == 8, "km_c_PtraceLwpinfo_t size mismatch");
_Static_assert(offsetof(km_c_PtraceLwpinfo_t, plLwpid) == 0, "km_c_PtraceLwpinfo_t.plLwpid offset mismatch");
_Static_assert(offsetof(km_c_PtraceLwpinfo_t, plEvent) == 4, "km_c_PtraceLwpinfo_t.plEvent offset mismatch");
#endif

typedef struct km_c_PtraceEvent {
    int peSetEvent;
} km_c_PtraceEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceEvent_t) == 4, "km_c_PtraceEvent_t size mismatch");
_Static_assert(offsetof(km_c_PtraceEvent_t, peSetEvent) == 0, "km_c_PtraceEvent_t.peSetEvent offset mismatch");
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

int32_t libcUnixBsdNetbsdlikeNetbsdClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixBsdNetbsdlikeNetbsdReallocarr(void* ptr, uint64_t number, uint64_t size);
int32_t libcUnixBsdNetbsdlikeNetbsdChflags(const char* path, uint64_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdFchflags(int32_t fd, uint64_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdLchflags(const char* path, uint64_t flags);
int64_t libcUnixBsdNetbsdlikeNetbsdExtattrListFd(int32_t fd, int32_t attrnamespace, void* data, uint64_t nbytes);
int64_t libcUnixBsdNetbsdlikeNetbsdExtattrListFile(const char* path, int32_t attrnamespace, void* data, uint64_t nbytes);
int64_t libcUnixBsdNetbsdlikeNetbsdExtattrListLink(const char* path, int32_t attrnamespace, void* data, uint64_t nbytes);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFd(int32_t fd, int32_t attrnamespace, const char* attrname);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrDeleteFile(const char* path, int32_t attrnamespace, const char* attrname);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrDeleteLink(const char* path, int32_t attrnamespace, const char* attrname);
int64_t libcUnixBsdNetbsdlikeNetbsdExtattrGetFd(int32_t fd, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdNetbsdlikeNetbsdExtattrGetFile(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdNetbsdlikeNetbsdExtattrGetLink(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrNamespaceToString(int32_t attrnamespace, void* string);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrSetFd(int32_t fd, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrSetFile(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrSetLink(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int32_t libcUnixBsdNetbsdlikeNetbsdExtattrStringToNamespace(const char* string, void* attrnamespace);
int32_t libcUnixBsdNetbsdlikeNetbsdOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixBsdNetbsdlikeNetbsdForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixBsdNetbsdlikeNetbsdPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixBsdNetbsdlikeNetbsdLutimes(const char* file, void* times);
int32_t libcUnixBsdNetbsdlikeNetbsdGettimeofday(void* tp, void* tz);
int32_t libcUnixBsdNetbsdlikeNetbsdGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixBsdNetbsdlikeNetbsdSysctl(void* name, uint32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdNetbsdlikeNetbsdSysctlbyname(const char* name, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdNetbsdlikeNetbsdSysctlnametomib(const char* sname, void* name, void* namelenp);
int32_t libcUnixBsdNetbsdlikeNetbsdKevent(int32_t kq, void* changelist, uint64_t nchanges, void* eventlist, uint64_t nevents, void* timeout);
int32_t libcUnixBsdNetbsdlikeNetbsdMount(const char* src, const char* target, int32_t flags, void* data, uint64_t size);
void* libcUnixBsdNetbsdlikeNetbsdMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdNetbsdlikeNetbsdMqClose(void* mqd);
int32_t libcUnixBsdNetbsdlikeNetbsdMqGetattr(void* mqd, void* attr);
int32_t libcUnixBsdNetbsdlikeNetbsdMqNotify(void* mqd, void* notification);
int64_t libcUnixBsdNetbsdlikeNetbsdMqReceive(void* mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int32_t libcUnixBsdNetbsdlikeNetbsdMqSend(void* mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixBsdNetbsdlikeNetbsdMqSetattr(void* mqd, void* newattr, void* oldattr);
int64_t libcUnixBsdNetbsdlikeNetbsdMqTimedreceive(void* mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixBsdNetbsdlikeNetbsdMqTimedsend(void* mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixBsdNetbsdlikeNetbsdMqUnlink(const char* name);
int32_t libcUnixBsdNetbsdlikeNetbsdPtrace(int32_t request, int32_t pid, void* addr, int32_t data);
int32_t libcUnixBsdNetbsdlikeNetbsdUtrace(const char* label, void* addr, uint64_t len);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadGetnameNp(uint64_t t, char* name, uint64_t len);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadSetnameNp(uint64_t t, const char* name, void* arg);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetNp(uint64_t thread, void* attr);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadGetattrNp(uint64_t native, void* attr);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadGetaffinityNp(uint64_t thread, uint64_t size, void* set);
int32_t libcUnixBsdNetbsdlikeNetbsdPthreadSetaffinityNp(uint64_t thread, uint64_t size, void* set);
void* libcUnixBsdNetbsdlikeNetbsdCpusetCreate(void);
void libcUnixBsdNetbsdlikeNetbsdCpusetDestroy(void* set);
int32_t libcUnixBsdNetbsdlikeNetbsdCpusetClr(uint64_t cpu, void* set);
int32_t libcUnixBsdNetbsdlikeNetbsdCpusetSet(uint64_t cpu, void* set);
int32_t libcUnixBsdNetbsdlikeNetbsdCpusetIsset(uint64_t cpu, void* set);
uint64_t libcUnixBsdNetbsdlikeNetbsdCpusetSize(void* set);
void libcUnixBsdNetbsdlikeNetbsdCpusetZero(void* set);
int32_t libcUnixBsdNetbsdlikeNetbsdSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixBsdNetbsdlikeNetbsdSigwaitinfo(void* set, void* info);
void* libcUnixBsdNetbsdlikeNetbsdDuplocale(void* base);
void libcUnixBsdNetbsdlikeNetbsdFreelocale(void* loc);
void* libcUnixBsdNetbsdlikeNetbsdLocaleconvL(void* loc);
void* libcUnixBsdNetbsdlikeNetbsdNewlocale(int32_t mask, const char* locale, void* base);
int32_t libcUnixBsdNetbsdlikeNetbsdSettimeofday(void* tv, void* tz);
int32_t libcUnixBsdNetbsdlikeNetbsdDup3(int32_t src, int32_t dst, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdKqueue1(int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdLwpSelf(void);
void* libcUnixBsdNetbsdlikeNetbsdMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixBsdNetbsdlikeNetbsdDlIteratePhdr(void* callback, void* data);
void* libcUnixBsdNetbsdlikeNetbsdDlauxinfo(void);
void* libcUnixBsdNetbsdlikeNetbsdIconvOpen(const char* tocode, const char* fromcode);
uint64_t libcUnixBsdNetbsdlikeNetbsdIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixBsdNetbsdlikeNetbsdIconvClose(void* cd);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerCreate(int32_t clockid, void* sevp, void* timerid);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerDelete(void* timerid);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerGetoverrun(void* timerid);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerGettime(void* timerid, void* currValue);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerSettime(void* timerid, int32_t flags, void* newValue, void* oldValue);
void* libcUnixBsdNetbsdlikeNetbsdDlvsym(void* handle, const char* symbol, const char* version);
void libcUnixBsdNetbsdlikeNetbsdExplicitMemset(void* b, int32_t c, uint64_t len);
int32_t libcUnixBsdNetbsdlikeNetbsdConsttimeMemequal(void* a, void* b, uint64_t len);
void libcUnixBsdNetbsdlikeNetbsdSetproctitle(const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdNetbsdlikeNetbsdMremap(void* oldp, uint64_t oldsize, void* newp, uint64_t newsize, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdSchedRrGetInterval(int32_t pid, void* t);
int32_t libcUnixBsdNetbsdlikeNetbsdSchedSetparam(int32_t pid, void* param);
int32_t libcUnixBsdNetbsdlikeNetbsdSchedGetparam(int32_t pid, void* param);
int32_t libcUnixBsdNetbsdlikeNetbsdSchedGetscheduler(int32_t pid);
int32_t libcUnixBsdNetbsdlikeNetbsdSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixBsdNetbsdlikeNetbsdPollts(void* fds, uint32_t nfds, void* ts, void* sigmask);
int64_t libcUnixBsdNetbsdlikeNetbsdGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdReboot(int32_t mode, char* bootstr);
int32_t libcUnixBsdNetbsdlikeNetbsdLwpPark(int32_t clock, int32_t flags, void* ts, int32_t unpark, void* hint, void* unparkhint);
int32_t libcUnixBsdNetbsdlikeNetbsdLwpUnpark(int32_t lwp, void* hint);
int32_t libcUnixBsdNetbsdlikeNetbsdLwpUnparkAll(void* targets, uint64_t ntargets, void* hint);
int32_t libcUnixBsdNetbsdlikeNetbsdGetmntinfo(void* mntbufp, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdGetvfsstat(void* buf, uint64_t bufsize, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdEventfd(uint32_t val, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdEventfdRead(int32_t efd, void* valp);
int32_t libcUnixBsdNetbsdlikeNetbsdEventfdWrite(int32_t efd, uint64_t val);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerfdCreate(int32_t clockid, int32_t flags);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerfdGettime(int32_t fd, void* currValue);
int32_t libcUnixBsdNetbsdlikeNetbsdTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
void libcUnixBsdNetbsdlikeNetbsdQsortR(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
int32_t libcUnixBsdNetbsdlikeNetbsdAioRead(void* aiocbp);
int32_t libcUnixBsdNetbsdlikeNetbsdAioWrite(void* aiocbp);
int32_t libcUnixBsdNetbsdlikeNetbsdAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixBsdNetbsdlikeNetbsdAioError(void* aiocbp);
int64_t libcUnixBsdNetbsdlikeNetbsdAioReturn(void* aiocbp);
int32_t libcUnixBsdNetbsdlikeNetbsdAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixBsdNetbsdlikeNetbsdAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixBsdNetbsdlikeNetbsdLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
int32_t libcUnixBsdNetbsdlikeNetbsdGetpwentR(void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdNetbsdlikeNetbsdGetgrentR(void* grp, char* buf, uint64_t buflen, void* result);
void* libcUnixBsdNetbsdlikeNetbsdEfopen(const char* p, const char* m);
void* libcUnixBsdNetbsdlikeNetbsdEmalloc(uint64_t n);
void* libcUnixBsdNetbsdlikeNetbsdEcalloc(uint64_t n, uint64_t c);
void* libcUnixBsdNetbsdlikeNetbsdErealloc(void* p, uint64_t n);
void libcUnixBsdNetbsdlikeNetbsdEreallocarr(void* p, uint64_t n, uint64_t s);
char* libcUnixBsdNetbsdlikeNetbsdEstrdup(const char* s);
char* libcUnixBsdNetbsdlikeNetbsdEstrndup(const char* s, uint64_t len);
uint64_t libcUnixBsdNetbsdlikeNetbsdEstrlcpy(char* dst, const char* src, uint64_t len);
uint64_t libcUnixBsdNetbsdlikeNetbsdEstrlcat(char* dst, const char* src, uint64_t len);
int64_t libcUnixBsdNetbsdlikeNetbsdEstrtoi(const char* nptr, int32_t base, int64_t lo, int64_t hi);
uint64_t libcUnixBsdNetbsdlikeNetbsdEstrtou(const char* nptr, int32_t base, uint64_t lo, uint64_t hi);
int32_t libcUnixBsdNetbsdlikeNetbsdEasprintf(void* string, const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdNetbsdlikeNetbsdEvasprintf(void* string, const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdNetbsdlikeNetbsdEsetfunc(void* cb);
int32_t libcUnixBsdNetbsdlikeNetbsdSecurePath(const char* path);
int32_t libcUnixBsdNetbsdlikeNetbsdSnprintb(char* buf, uint64_t buflen, const char* fmt, uint64_t val);
int32_t libcUnixBsdNetbsdlikeNetbsdSnprintbM(char* buf, uint64_t buflen, const char* fmt, uint64_t val, uint64_t max);
const char* libcUnixBsdNetbsdlikeNetbsdGetbootfile(void);
int32_t libcUnixBsdNetbsdlikeNetbsdGetbyteorder(void);
const char* libcUnixBsdNetbsdlikeNetbsdGetdiskrawname(char* buf, uint64_t buflen, const char* name);
const char* libcUnixBsdNetbsdlikeNetbsdGetdiskcookedname(char* buf, uint64_t buflen, const char* name);
const char* libcUnixBsdNetbsdlikeNetbsdGetfsspecname(char* buf, uint64_t buflen, const char* spec);
char* libcUnixBsdNetbsdlikeNetbsdStrpct(char* buf, uint64_t bufsiz, uint64_t numerator, uint64_t denominator, uint64_t precision);
char* libcUnixBsdNetbsdlikeNetbsdStrspct(char* buf, uint64_t bufsiz, int64_t numerator, int64_t denominator, uint64_t precision);
void libcUnixBsdNetbsdlikeNetbsdLogin(void* ut);
void libcUnixBsdNetbsdlikeNetbsdLoginx(void* ut);
void libcUnixBsdNetbsdlikeNetbsdLogout(const char* line);
void libcUnixBsdNetbsdlikeNetbsdLogoutx(const char* line, int32_t status, int32_t tpe);
void libcUnixBsdNetbsdlikeNetbsdLogwtmp(const char* line, const char* name, const char* host);
void libcUnixBsdNetbsdlikeNetbsdLogwtmpx(const char* line, const char* name, const char* host, int32_t status, int32_t tpe);
int64_t libcUnixBsdNetbsdlikeNetbsdGetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixBsdNetbsdlikeNetbsdLgetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixBsdNetbsdlikeNetbsdFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size);
int32_t libcUnixBsdNetbsdlikeNetbsdSetxattr(const char* path, const char* name, void* value, uint64_t size);
int32_t libcUnixBsdNetbsdlikeNetbsdLsetxattr(const char* path, const char* name, void* value, uint64_t size);
int32_t libcUnixBsdNetbsdlikeNetbsdFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, int32_t flags);
int64_t libcUnixBsdNetbsdlikeNetbsdListxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixBsdNetbsdlikeNetbsdLlistxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixBsdNetbsdlikeNetbsdFlistxattr(int32_t filedes, char* list, uint64_t size);
int32_t libcUnixBsdNetbsdlikeNetbsdRemovexattr(const char* path, const char* name);
int32_t libcUnixBsdNetbsdlikeNetbsdLremovexattr(const char* path, const char* name);
int32_t libcUnixBsdNetbsdlikeNetbsdFremovexattr(int32_t fd, const char* path, const char* name);
int32_t libcUnixBsdNetbsdlikeNetbsdStringToFlags(void* stringP, void* setp, void* clrp);
int32_t libcUnixBsdNetbsdlikeNetbsdFlagsToString(uint64_t flags, const char* def);
void* libcUnixBsdNetbsdlikeNetbsdKinfoGetvmmap(int32_t pid, void* cntp);
uint64_t libcUnixBsdNetbsdlikeNetbsdBacktrace(void* addrlist, uint64_t len);
void* libcUnixBsdNetbsdlikeNetbsdBacktraceSymbols(void* addrlist, uint64_t len);
int32_t libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFd(void* addrlist, uint64_t len, int32_t fd);
void* libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFmt(void* addrlist, uint64_t len, const char* fmt);
int32_t libcUnixBsdNetbsdlikeNetbsdBacktraceSymbolsFdFmt(void* addrlist, uint64_t len, int32_t fd, const char* fmt);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_NETBSDLIKE_NETBSD_UNIX_BSD_NETBSDLIKE_NETBSD_WRAPPER_H */
