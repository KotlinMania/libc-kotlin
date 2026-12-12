#ifndef LIBC_UNIX_LINUXLIKE_ANDROID_UNIX_LINUXLIKE_ANDROID_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_ANDROID_UNIX_LINUXLIKE_ANDROID_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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

typedef struct km_c_Mallinfo {
    uint64_t arena;
    uint64_t ordblks;
    uint64_t smblks;
    uint64_t hblks;
    uint64_t hblkhd;
    uint64_t usmblks;
    uint64_t fsmblks;
    uint64_t uordblks;
    uint64_t fordblks;
    uint64_t keepcost;
} km_c_Mallinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mallinfo_t) == 80, "km_c_Mallinfo_t size mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, arena) == 0, "km_c_Mallinfo_t.arena offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, ordblks) == 8, "km_c_Mallinfo_t.ordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, smblks) == 16, "km_c_Mallinfo_t.smblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblks) == 24, "km_c_Mallinfo_t.hblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblkhd) == 32, "km_c_Mallinfo_t.hblkhd offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, usmblks) == 40, "km_c_Mallinfo_t.usmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fsmblks) == 48, "km_c_Mallinfo_t.fsmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, uordblks) == 56, "km_c_Mallinfo_t.uordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fordblks) == 64, "km_c_Mallinfo_t.fordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, keepcost) == 72, "km_c_Mallinfo_t.keepcost offset mismatch");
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

typedef struct km_c_Flock64 {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
} km_c_Flock64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock64_t) == 32, "km_c_Flock64_t size mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lType) == 0, "km_c_Flock64_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lWhence) == 2, "km_c_Flock64_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lStart) == 8, "km_c_Flock64_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lLen) == 16, "km_c_Flock64_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lPid) == 24, "km_c_Flock64_t.lPid offset mismatch");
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

typedef struct km_c_Genlmsghdr {
    uint8_t cmd;
    uint8_t version;
    uint16_t reserved;
} km_c_Genlmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Genlmsghdr_t) == 4, "km_c_Genlmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Genlmsghdr_t, cmd) == 0, "km_c_Genlmsghdr_t.cmd offset mismatch");
_Static_assert(offsetof(km_c_Genlmsghdr_t, version) == 1, "km_c_Genlmsghdr_t.version offset mismatch");
_Static_assert(offsetof(km_c_Genlmsghdr_t, reserved) == 2, "km_c_Genlmsghdr_t.reserved offset mismatch");
#endif

typedef struct km_c_Nlmsghdr {
    uint32_t nlmsgLen;
    uint16_t nlmsgType;
    uint16_t nlmsgFlags;
    uint32_t nlmsgSeq;
    uint32_t nlmsgPid;
} km_c_Nlmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Nlmsghdr_t) == 16, "km_c_Nlmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Nlmsghdr_t, nlmsgLen) == 0, "km_c_Nlmsghdr_t.nlmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Nlmsghdr_t, nlmsgType) == 4, "km_c_Nlmsghdr_t.nlmsgType offset mismatch");
_Static_assert(offsetof(km_c_Nlmsghdr_t, nlmsgFlags) == 6, "km_c_Nlmsghdr_t.nlmsgFlags offset mismatch");
_Static_assert(offsetof(km_c_Nlmsghdr_t, nlmsgSeq) == 8, "km_c_Nlmsghdr_t.nlmsgSeq offset mismatch");
_Static_assert(offsetof(km_c_Nlmsghdr_t, nlmsgPid) == 12, "km_c_Nlmsghdr_t.nlmsgPid offset mismatch");
#endif

typedef struct km_c_NlPktinfo {
    uint32_t group;
} km_c_NlPktinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_NlPktinfo_t) == 4, "km_c_NlPktinfo_t size mismatch");
_Static_assert(offsetof(km_c_NlPktinfo_t, group) == 0, "km_c_NlPktinfo_t.group offset mismatch");
#endif

typedef struct km_c_NlMmapReq {
    uint32_t nmBlockSize;
    uint32_t nmBlockNr;
    uint32_t nmFrameSize;
    uint32_t nmFrameNr;
} km_c_NlMmapReq_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_NlMmapReq_t) == 16, "km_c_NlMmapReq_t size mismatch");
_Static_assert(offsetof(km_c_NlMmapReq_t, nmBlockSize) == 0, "km_c_NlMmapReq_t.nmBlockSize offset mismatch");
_Static_assert(offsetof(km_c_NlMmapReq_t, nmBlockNr) == 4, "km_c_NlMmapReq_t.nmBlockNr offset mismatch");
_Static_assert(offsetof(km_c_NlMmapReq_t, nmFrameSize) == 8, "km_c_NlMmapReq_t.nmFrameSize offset mismatch");
_Static_assert(offsetof(km_c_NlMmapReq_t, nmFrameNr) == 12, "km_c_NlMmapReq_t.nmFrameNr offset mismatch");
#endif

typedef struct km_c_NlMmapHdr {
    uint32_t nmStatus;
    uint32_t nmLen;
    uint32_t nmGroup;
    uint32_t nmPid;
    uint32_t nmUid;
    uint32_t nmGid;
} km_c_NlMmapHdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_NlMmapHdr_t) == 24, "km_c_NlMmapHdr_t size mismatch");
_Static_assert(offsetof(km_c_NlMmapHdr_t, nmStatus) == 0, "km_c_NlMmapHdr_t.nmStatus offset mismatch");
_Static_assert(offsetof(km_c_NlMmapHdr_t, nmLen) == 4, "km_c_NlMmapHdr_t.nmLen offset mismatch");
_Static_assert(offsetof(km_c_NlMmapHdr_t, nmGroup) == 8, "km_c_NlMmapHdr_t.nmGroup offset mismatch");
_Static_assert(offsetof(km_c_NlMmapHdr_t, nmPid) == 12, "km_c_NlMmapHdr_t.nmPid offset mismatch");
_Static_assert(offsetof(km_c_NlMmapHdr_t, nmUid) == 16, "km_c_NlMmapHdr_t.nmUid offset mismatch");
_Static_assert(offsetof(km_c_NlMmapHdr_t, nmGid) == 20, "km_c_NlMmapHdr_t.nmGid offset mismatch");
#endif

typedef struct km_c_Nlattr {
    uint16_t nlaLen;
    uint16_t nlaType;
} km_c_Nlattr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Nlattr_t) == 4, "km_c_Nlattr_t size mismatch");
_Static_assert(offsetof(km_c_Nlattr_t, nlaLen) == 0, "km_c_Nlattr_t.nlaLen offset mismatch");
_Static_assert(offsetof(km_c_Nlattr_t, nlaType) == 2, "km_c_Nlattr_t.nlaType offset mismatch");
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

typedef struct km_c_SockExtendedErr {
    uint32_t eeErrno;
    uint8_t eeOrigin;
    uint8_t eeType;
    uint8_t eeCode;
    uint8_t eePad;
    uint32_t eeInfo;
    uint32_t eeData;
} km_c_SockExtendedErr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockExtendedErr_t) == 16, "km_c_SockExtendedErr_t size mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeErrno) == 0, "km_c_SockExtendedErr_t.eeErrno offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeOrigin) == 4, "km_c_SockExtendedErr_t.eeOrigin offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeType) == 5, "km_c_SockExtendedErr_t.eeType offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeCode) == 6, "km_c_SockExtendedErr_t.eeCode offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eePad) == 7, "km_c_SockExtendedErr_t.eePad offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeInfo) == 8, "km_c_SockExtendedErr_t.eeInfo offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeData) == 12, "km_c_SockExtendedErr_t.eeData offset mismatch");
#endif

typedef struct km_c_RegexT {
    int32_t reMagic;
    uint64_t reNsub;
    void* reEndp;
    void* reGuts;
} km_c_RegexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegexT_t) == 32, "km_c_RegexT_t size mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reMagic) == 0, "km_c_RegexT_t.reMagic offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reNsub) == 8, "km_c_RegexT_t.reNsub offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reEndp) == 16, "km_c_RegexT_t.reEndp offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reGuts) == 24, "km_c_RegexT_t.reGuts offset mismatch");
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

typedef struct km_c_SeccompMetadata {
    uint64_t filterOff;
    uint64_t flags;
} km_c_SeccompMetadata_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SeccompMetadata_t) == 16, "km_c_SeccompMetadata_t size mismatch");
_Static_assert(offsetof(km_c_SeccompMetadata_t, filterOff) == 0, "km_c_SeccompMetadata_t.filterOff offset mismatch");
_Static_assert(offsetof(km_c_SeccompMetadata_t, flags) == 8, "km_c_SeccompMetadata_t.flags offset mismatch");
#endif

typedef struct km_c_PtracePeeksiginfoArgs {
    uint64_t off;
    uint32_t flags;
    int32_t nr;
} km_c_PtracePeeksiginfoArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtracePeeksiginfoArgs_t) == 16, "km_c_PtracePeeksiginfoArgs_t size mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, off) == 0, "km_c_PtracePeeksiginfoArgs_t.off offset mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, flags) == 8, "km_c_PtracePeeksiginfoArgs_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, nr) == 12, "km_c_PtracePeeksiginfoArgs_t.nr offset mismatch");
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

typedef struct km_c_UinputFfErase {
    uint32_t requestId;
    int32_t retval;
    uint32_t effectId;
} km_c_UinputFfErase_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_UinputFfErase_t) == 12, "km_c_UinputFfErase_t size mismatch");
_Static_assert(offsetof(km_c_UinputFfErase_t, requestId) == 0, "km_c_UinputFfErase_t.requestId offset mismatch");
_Static_assert(offsetof(km_c_UinputFfErase_t, retval) == 4, "km_c_UinputFfErase_t.retval offset mismatch");
_Static_assert(offsetof(km_c_UinputFfErase_t, effectId) == 8, "km_c_UinputFfErase_t.effectId offset mismatch");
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

typedef struct km_c_SifieldsSigchld {
    int32_t siPid;
    uint32_t siUid;
    int32_t siStatus;
    int64_t siUtime;
    int64_t siStime;
} km_c_SifieldsSigchld_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SifieldsSigchld_t) == 32, "km_c_SifieldsSigchld_t size mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siPid) == 0, "km_c_SifieldsSigchld_t.siPid offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siUid) == 4, "km_c_SifieldsSigchld_t.siUid offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siStatus) == 8, "km_c_SifieldsSigchld_t.siStatus offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siUtime) == 16, "km_c_SifieldsSigchld_t.siUtime offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siStime) == 24, "km_c_SifieldsSigchld_t.siStime offset mismatch");
#endif

typedef struct km_v_Mallinfo {
    uint64_t m0;
    uint64_t m1;
    uint64_t m2;
    uint64_t m3;
    uint64_t m4;
    uint64_t m5;
    uint64_t m6;
    uint64_t m7;
    uint64_t m8;
    uint64_t m9;
} km_v_Mallinfo_t;

void libcUnixLinuxlikeAndroidSetgrent(void);
void libcUnixLinuxlikeAndroidEndgrent(void);
void* libcUnixLinuxlikeAndroidGetgrent(void);
int32_t libcUnixLinuxlikeAndroidGetrlimit64(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidSetrlimit64(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidPrlimit(int32_t pid, int32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeAndroidPrlimit64(int32_t pid, int32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeAndroidStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeAndroidGettimeofday(void* tp, void* tz);
int32_t libcUnixLinuxlikeAndroidMlock2(void* addr, uint64_t len, int32_t flags);
int32_t libcUnixLinuxlikeAndroidMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeAndroidMsync(void* addr, uint64_t len, int32_t flags);
int32_t libcUnixLinuxlikeAndroidMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixLinuxlikeAndroidGetnameinfo(void* sa, uint32_t salen, char* host, uint64_t hostlen, char* serv, uint64_t servlen, int32_t flags);
int64_t libcUnixLinuxlikeAndroidPreadv(int32_t fd, void* iov, int32_t count, int64_t offset);
int64_t libcUnixLinuxlikeAndroidPwritev(int32_t fd, void* iov, int32_t count, int64_t offset);
int64_t libcUnixLinuxlikeAndroidProcessVmReadv(int32_t pid, void* localIov, uint64_t localIovCount, void* remoteIov, uint64_t remoteIovCount, uint64_t flags);
int64_t libcUnixLinuxlikeAndroidProcessVmWritev(int32_t pid, void* localIov, uint64_t localIovCount, void* remoteIov, uint64_t remoteIovCount, uint64_t flags);
int64_t libcUnixLinuxlikeAndroidPtrace(int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidGetpriority(int32_t which, uint32_t who);
int32_t libcUnixLinuxlikeAndroidSetpriority(int32_t which, uint32_t who, int32_t prio);
void* libcUnixLinuxlikeAndroidSchedCpualloc(uint64_t count);
void libcUnixLinuxlikeAndroidSchedCpufree(void* set);
int32_t libcUnixLinuxlikeAndroidSchedCpucount(uint64_t setsize, void* set);
int32_t libcUnixLinuxlikeAndroidSchedGetcpu(void);
void libcUnixLinuxlikeAndroidMallinfo(void* km_ret);
int32_t libcUnixLinuxlikeAndroidMallocInfo(int32_t options, void* stream);
uint64_t libcUnixLinuxlikeAndroidMallocUsableSize(void* ptr);
int32_t libcUnixLinuxlikeAndroidUtmpname(const char* name);
void libcUnixLinuxlikeAndroidSetutent(void);
void* libcUnixLinuxlikeAndroidGetutent(void);
void libcUnixLinuxlikeAndroidSeekdir(void* dirp, int64_t loc);
int64_t libcUnixLinuxlikeAndroidTelldir(void* dirp);
int32_t libcUnixLinuxlikeAndroidFallocate(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeAndroidFallocate64(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeAndroidPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeAndroidPosixFallocate64(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeAndroidGetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeAndroidLgetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeAndroidFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size);
int32_t libcUnixLinuxlikeAndroidSetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeAndroidLsetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeAndroidFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, int32_t flags);
int64_t libcUnixLinuxlikeAndroidListxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeAndroidLlistxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeAndroidFlistxattr(int32_t filedes, char* list, uint64_t size);
int32_t libcUnixLinuxlikeAndroidRemovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeAndroidLremovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeAndroidFremovexattr(int32_t filedes, const char* name);
int32_t libcUnixLinuxlikeAndroidSignalfd(int32_t fd, void* mask, int32_t flags);
int32_t libcUnixLinuxlikeAndroidTimerfdCreate(int32_t clock, int32_t flags);
int32_t libcUnixLinuxlikeAndroidTimerfdGettime(int32_t fd, void* currentValue);
int32_t libcUnixLinuxlikeAndroidTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
int64_t libcUnixLinuxlikeAndroidSyscall(int64_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidSchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeAndroidSchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeAndroidEpollCreate(int32_t size);
int32_t libcUnixLinuxlikeAndroidEpollCreate1(int32_t flags);
int32_t libcUnixLinuxlikeAndroidEpollWait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout);
int32_t libcUnixLinuxlikeAndroidEpollCtl(int32_t epfd, int32_t op, int32_t fd, void* event);
int32_t libcUnixLinuxlikeAndroidUnshare(int32_t flags);
int32_t libcUnixLinuxlikeAndroidUmount(const char* target);
int32_t libcUnixLinuxlikeAndroidSchedGetPriorityMax(int32_t policy);
int64_t libcUnixLinuxlikeAndroidTee(int32_t fdIn, int32_t fdOut, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidSettimeofday(void* tv, void* tz);
int64_t libcUnixLinuxlikeAndroidSplice(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidEventfd(uint32_t initval, int32_t flags);
int32_t libcUnixLinuxlikeAndroidEventfdRead(int32_t fd, void* value);
int32_t libcUnixLinuxlikeAndroidEventfdWrite(int32_t fd, uint64_t value);
int32_t libcUnixLinuxlikeAndroidSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcUnixLinuxlikeAndroidSemTimedwait(void* sem, void* abstime);
int32_t libcUnixLinuxlikeAndroidSemGetvalue(void* sem, void* sval);
int32_t libcUnixLinuxlikeAndroidSchedSetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeAndroidSetns(int32_t fd, int32_t nstype);
int32_t libcUnixLinuxlikeAndroidSwapoff(const char* puath);
int64_t libcUnixLinuxlikeAndroidVmsplice(int32_t fd, void* iov, uint64_t nrSegs, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidMount(const char* src, const char* target, const char* fstype, uint64_t flags, void* data);
int32_t libcUnixLinuxlikeAndroidPersonality(uint32_t persona);
int32_t libcUnixLinuxlikeAndroidPrctl(int32_t option, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidSchedGetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeAndroidPpoll(void* fds, uint32_t nfds, void* timeout, void* sigmask);
int32_t libcUnixLinuxlikeAndroidClone(void* cb, void* childStack, int32_t flags, void* arg, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidSchedGetscheduler(int32_t pid);
int32_t libcUnixLinuxlikeAndroidClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixLinuxlikeAndroidSethostname(const char* name, uint64_t len);
int32_t libcUnixLinuxlikeAndroidSchedGetPriorityMin(int32_t policy);
int32_t libcUnixLinuxlikeAndroidSysinfo(void* info);
int32_t libcUnixLinuxlikeAndroidUmount2(const char* target, int32_t flags);
int32_t libcUnixLinuxlikeAndroidSwapon(const char* path, int32_t swapflags);
int32_t libcUnixLinuxlikeAndroidSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int64_t libcUnixLinuxlikeAndroidSendfile(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int64_t libcUnixLinuxlikeAndroidSendfile64(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int32_t libcUnixLinuxlikeAndroidSetfsgid(uint32_t gid);
int32_t libcUnixLinuxlikeAndroidSetfsuid(uint32_t uid);
int32_t libcUnixLinuxlikeAndroidSigsuspend(void* mask);
int32_t libcUnixLinuxlikeAndroidGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeAndroidSigaltstack(void* ss, void* oss);
int32_t libcUnixLinuxlikeAndroidSemClose(void* sem);
int32_t libcUnixLinuxlikeAndroidGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
void* libcUnixLinuxlikeAndroidSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixLinuxlikeAndroidGetgrnam(const char* name);
int32_t libcUnixLinuxlikeAndroidSemUnlink(const char* name);
int32_t libcUnixLinuxlikeAndroidDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixLinuxlikeAndroidSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixLinuxlikeAndroidSigwait(void* set, void* sig);
void* libcUnixLinuxlikeAndroidGetgrgid(uint32_t gid);
int32_t libcUnixLinuxlikeAndroidGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
int32_t libcUnixLinuxlikeAndroidInitgroups(const char* user, uint32_t group);
void* libcUnixLinuxlikeAndroidPopen(const char* command, const char* mode);
int32_t libcUnixLinuxlikeAndroidFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
void* libcUnixLinuxlikeAndroidErrno(void);
int32_t libcUnixLinuxlikeAndroidInotifyRmWatch(int32_t fd, uint32_t wd);
int32_t libcUnixLinuxlikeAndroidInotifyInit(void);
int32_t libcUnixLinuxlikeAndroidInotifyInit1(int32_t flags);
int32_t libcUnixLinuxlikeAndroidInotifyAddWatch(int32_t fd, const char* path, uint32_t mask);
int32_t libcUnixLinuxlikeAndroidRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixLinuxlikeAndroidRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixLinuxlikeAndroidRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixLinuxlikeAndroidRegfree(void* preg);
void libcUnixLinuxlikeAndroidAndroidSetAbortMessage(const char* msg);
int32_t libcUnixLinuxlikeAndroidGettid(void);
int32_t libcUnixLinuxlikeAndroidTgkill(int32_t tgid, int32_t tid, int32_t sig);
uint64_t libcUnixLinuxlikeAndroidGetauxval(uint64_t type);
int64_t libcUnixLinuxlikeAndroidGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidGetentropy(void* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeAndroidSystemPropertySet(const char* name, const char* value);
int32_t libcUnixLinuxlikeAndroidSystemPropertyGet(const char* name, char* value);
void* libcUnixLinuxlikeAndroidSystemPropertyFind(const char* name);
void* libcUnixLinuxlikeAndroidSystemPropertyFindNth(uint32_t n);
int32_t libcUnixLinuxlikeAndroidSystemPropertyForeach(void* callback, void* cookie);
int32_t libcUnixLinuxlikeAndroidDlIteratePhdr(void* callback, void* data);
uint32_t libcUnixLinuxlikeAndroidArc4random(void);
uint32_t libcUnixLinuxlikeAndroidArc4randomUniform(uint32_t upperBound);
void libcUnixLinuxlikeAndroidArc4randomBuf(void* buf, uint64_t n);
void* libcUnixLinuxlikeAndroidReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
char* libcUnixLinuxlikeAndroidDirname(const char* path);
char* libcUnixLinuxlikeAndroidBasename(const char* path);
int32_t libcUnixLinuxlikeAndroidGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
void libcUnixLinuxlikeAndroidSync(void);
int32_t libcUnixLinuxlikeAndroidSyncfs(int32_t fd);
void* libcUnixLinuxlikeAndroidMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
uint64_t libcUnixLinuxlikeAndroidFreadUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
uint64_t libcUnixLinuxlikeAndroidFwriteUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
int32_t libcUnixLinuxlikeAndroidFflushUnlocked(void* stream);
char* libcUnixLinuxlikeAndroidFgetsUnlocked(char* buf, int32_t size, void* stream);
int32_t libcUnixLinuxlikeAndroidKlogctl(int32_t syslogType, char* bufp, int32_t len);
int32_t libcUnixLinuxlikeAndroidMemfdCreate(const char* name, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidRenameat2(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, uint32_t flags);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_ANDROID_UNIX_LINUXLIKE_ANDROID_WRAPPER_H */
