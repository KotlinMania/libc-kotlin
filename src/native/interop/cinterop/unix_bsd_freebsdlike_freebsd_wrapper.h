#ifndef LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_UNIX_BSD_FREEBSDLIKE_FREEBSD_WRAPPER_H
#define LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_UNIX_BSD_FREEBSDLIKE_FREEBSD_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Jail {
    uint32_t version;
    void* path;
    void* hostname;
    void* jailname;
    uint32_t ip4s;
    uint32_t ip6s;
    void* ip4;
    void* ip6;
} km_c_Jail_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Jail_t) == 56, "km_c_Jail_t size mismatch");
_Static_assert(offsetof(km_c_Jail_t, version) == 0, "km_c_Jail_t.version offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, path) == 8, "km_c_Jail_t.path offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, hostname) == 16, "km_c_Jail_t.hostname offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, jailname) == 24, "km_c_Jail_t.jailname offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, ip4s) == 32, "km_c_Jail_t.ip4s offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, ip6s) == 36, "km_c_Jail_t.ip6s offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, ip4) == 40, "km_c_Jail_t.ip4 offset mismatch");
_Static_assert(offsetof(km_c_Jail_t, ip6) == 48, "km_c_Jail_t.ip6 offset mismatch");
#endif

typedef struct km_c_Statvfs {
    uint64_t fBavail;
    uint64_t fBfree;
    uint64_t fBlocks;
    uint64_t fFavail;
    uint64_t fFfree;
    uint64_t fFiles;
    uint64_t fBsize;
    uint64_t fFlag;
    uint64_t fFrsize;
    uint64_t fFsid;
    uint64_t fNamemax;
} km_c_Statvfs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Statvfs_t) == 88, "km_c_Statvfs_t size mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBavail) == 0, "km_c_Statvfs_t.fBavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBfree) == 8, "km_c_Statvfs_t.fBfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBlocks) == 16, "km_c_Statvfs_t.fBlocks offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFavail) == 24, "km_c_Statvfs_t.fFavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFfree) == 32, "km_c_Statvfs_t.fFfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFiles) == 40, "km_c_Statvfs_t.fFiles offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBsize) == 48, "km_c_Statvfs_t.fBsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFlag) == 56, "km_c_Statvfs_t.fFlag offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFrsize) == 64, "km_c_Statvfs_t.fFrsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFsid) == 72, "km_c_Statvfs_t.fFsid offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fNamemax) == 80, "km_c_Statvfs_t.fNamemax offset mismatch");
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

typedef struct km_c_PtraceVmEntry {
    int32_t pveEntry;
    int32_t pveTimestamp;
    uint64_t pveStart;
    uint64_t pveEnd;
    uint64_t pveOffset;
    uint32_t pveProt;
    uint32_t pvePathlen;
    int64_t pveFileid;
    uint32_t pveFsid;
    void* pvePath;
} km_c_PtraceVmEntry_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceVmEntry_t) == 64, "km_c_PtraceVmEntry_t size mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveEntry) == 0, "km_c_PtraceVmEntry_t.pveEntry offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveTimestamp) == 4, "km_c_PtraceVmEntry_t.pveTimestamp offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveStart) == 8, "km_c_PtraceVmEntry_t.pveStart offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveEnd) == 16, "km_c_PtraceVmEntry_t.pveEnd offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveOffset) == 24, "km_c_PtraceVmEntry_t.pveOffset offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveProt) == 32, "km_c_PtraceVmEntry_t.pveProt offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pvePathlen) == 36, "km_c_PtraceVmEntry_t.pvePathlen offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveFileid) == 40, "km_c_PtraceVmEntry_t.pveFileid offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pveFsid) == 48, "km_c_PtraceVmEntry_t.pveFsid offset mismatch");
_Static_assert(offsetof(km_c_PtraceVmEntry_t, pvePath) == 56, "km_c_PtraceVmEntry_t.pvePath offset mismatch");
#endif

typedef struct km_c_PtraceCoredump {
    int32_t pcFd;
    uint32_t pcFlags;
    int64_t pcLimit;
} km_c_PtraceCoredump_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceCoredump_t) == 16, "km_c_PtraceCoredump_t size mismatch");
_Static_assert(offsetof(km_c_PtraceCoredump_t, pcFd) == 0, "km_c_PtraceCoredump_t.pcFd offset mismatch");
_Static_assert(offsetof(km_c_PtraceCoredump_t, pcFlags) == 4, "km_c_PtraceCoredump_t.pcFlags offset mismatch");
_Static_assert(offsetof(km_c_PtraceCoredump_t, pcLimit) == 8, "km_c_PtraceCoredump_t.pcLimit offset mismatch");
#endif

typedef struct km_c_CAnonymousPthreadBarrierattr {
    int32_t pshared;
} km_c_CAnonymousPthreadBarrierattr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousPthreadBarrierattr_t) == 4, "km_c_CAnonymousPthreadBarrierattr_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousPthreadBarrierattr_t, pshared) == 0, "km_c_CAnonymousPthreadBarrierattr_t.pshared offset mismatch");
#endif

typedef struct km_c_CAnonymousFilestat {
    void* stqeNext;
} km_c_CAnonymousFilestat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousFilestat_t) == 8, "km_c_CAnonymousFilestat_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousFilestat_t, stqeNext) == 0, "km_c_CAnonymousFilestat_t.stqeNext offset mismatch");
#endif

typedef struct km_c_FilestatList {
    void* stqhFirst;
    void* stqhLast;
} km_c_FilestatList_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FilestatList_t) == 16, "km_c_FilestatList_t size mismatch");
_Static_assert(offsetof(km_c_FilestatList_t, stqhFirst) == 0, "km_c_FilestatList_t.stqhFirst offset mismatch");
_Static_assert(offsetof(km_c_FilestatList_t, stqhLast) == 8, "km_c_FilestatList_t.stqhLast offset mismatch");
#endif

typedef struct km_c_Procstat {
    int32_t tpe;
    uint64_t kd;
    void* vmentries;
    void* files;
    void* argv;
    void* envv;
    uint64_t core;
} km_c_Procstat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Procstat_t) == 56, "km_c_Procstat_t size mismatch");
_Static_assert(offsetof(km_c_Procstat_t, tpe) == 0, "km_c_Procstat_t.tpe offset mismatch");
_Static_assert(offsetof(km_c_Procstat_t, kd) == 8, "km_c_Procstat_t.kd offset mismatch");
_Static_assert(offsetof(km_c_Procstat_t, vmentries) == 16, "km_c_Procstat_t.vmentries offset mismatch");
_Static_assert(offsetof(km_c_Procstat_t, files) == 24, "km_c_Procstat_t.files offset mismatch");
_Static_assert(offsetof(km_c_Procstat_t, argv) == 32, "km_c_Procstat_t.argv offset mismatch");
_Static_assert(offsetof(km_c_Procstat_t, envv) == 40, "km_c_Procstat_t.envv offset mismatch");
_Static_assert(offsetof(km_c_Procstat_t, core) == 48, "km_c_Procstat_t.core offset mismatch");
#endif

typedef struct km_c_Priority {
    uint8_t priClass;
    uint8_t priLevel;
    uint8_t priNative;
    uint8_t priUser;
} km_c_Priority_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Priority_t) == 4, "km_c_Priority_t size mismatch");
_Static_assert(offsetof(km_c_Priority_t, priClass) == 0, "km_c_Priority_t.priClass offset mismatch");
_Static_assert(offsetof(km_c_Priority_t, priLevel) == 1, "km_c_Priority_t.priLevel offset mismatch");
_Static_assert(offsetof(km_c_Priority_t, priNative) == 2, "km_c_Priority_t.priNative offset mismatch");
_Static_assert(offsetof(km_c_Priority_t, priUser) == 3, "km_c_Priority_t.priUser offset mismatch");
#endif

typedef struct km_c_Nlist {
    void* nName;
    uint8_t nType;
    uint8_t nOther;
    int16_t nDesc;
    uint64_t nValue;
} km_c_Nlist_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Nlist_t) == 24, "km_c_Nlist_t size mismatch");
_Static_assert(offsetof(km_c_Nlist_t, nName) == 0, "km_c_Nlist_t.nName offset mismatch");
_Static_assert(offsetof(km_c_Nlist_t, nType) == 8, "km_c_Nlist_t.nType offset mismatch");
_Static_assert(offsetof(km_c_Nlist_t, nOther) == 9, "km_c_Nlist_t.nOther offset mismatch");
_Static_assert(offsetof(km_c_Nlist_t, nDesc) == 10, "km_c_Nlist_t.nDesc offset mismatch");
_Static_assert(offsetof(km_c_Nlist_t, nValue) == 16, "km_c_Nlist_t.nValue offset mismatch");
#endif

typedef struct km_c_KvmNlist {
    void* nName;
    uint8_t nType;
    uint64_t nValue;
} km_c_KvmNlist_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_KvmNlist_t) == 24, "km_c_KvmNlist_t size mismatch");
_Static_assert(offsetof(km_c_KvmNlist_t, nName) == 0, "km_c_KvmNlist_t.nName offset mismatch");
_Static_assert(offsetof(km_c_KvmNlist_t, nType) == 8, "km_c_KvmNlist_t.nType offset mismatch");
_Static_assert(offsetof(km_c_KvmNlist_t, nValue) == 16, "km_c_KvmNlist_t.nValue offset mismatch");
#endif

typedef struct km_c_CAnonymousSem {
    uint64_t priv;
} km_c_CAnonymousSem_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousSem_t) == 8, "km_c_CAnonymousSem_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousSem_t, priv) == 0, "km_c_CAnonymousSem_t.priv offset mismatch");
#endif

typedef struct km_c_Shmstat {
    uint64_t size;
    uint16_t mode;
} km_c_Shmstat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Shmstat_t) == 16, "km_c_Shmstat_t size mismatch");
_Static_assert(offsetof(km_c_Shmstat_t, size) == 0, "km_c_Shmstat_t.size offset mismatch");
_Static_assert(offsetof(km_c_Shmstat_t, mode) == 8, "km_c_Shmstat_t.mode offset mismatch");
#endif

typedef struct km_c_SpacectlRange {
    int64_t rOffset;
    int64_t rLen;
} km_c_SpacectlRange_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SpacectlRange_t) == 16, "km_c_SpacectlRange_t size mismatch");
_Static_assert(offsetof(km_c_SpacectlRange_t, rOffset) == 0, "km_c_SpacectlRange_t.rOffset offset mismatch");
_Static_assert(offsetof(km_c_SpacectlRange_t, rLen) == 8, "km_c_SpacectlRange_t.rLen offset mismatch");
#endif

typedef struct km_c_RusageExt {
    uint64_t ruxRuntime;
    uint64_t ruxUticks;
    uint64_t ruxSticks;
    uint64_t ruxIticks;
    uint64_t ruxUu;
    uint64_t ruxSu;
    uint64_t ruxTu;
} km_c_RusageExt_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RusageExt_t) == 56, "km_c_RusageExt_t size mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxRuntime) == 0, "km_c_RusageExt_t.ruxRuntime offset mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxUticks) == 8, "km_c_RusageExt_t.ruxUticks offset mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxSticks) == 16, "km_c_RusageExt_t.ruxSticks offset mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxIticks) == 24, "km_c_RusageExt_t.ruxIticks offset mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxUu) == 32, "km_c_RusageExt_t.ruxUu offset mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxSu) == 40, "km_c_RusageExt_t.ruxSu offset mismatch");
_Static_assert(offsetof(km_c_RusageExt_t, ruxTu) == 48, "km_c_RusageExt_t.ruxTu offset mismatch");
#endif

typedef struct km_c_IfClonereq {
    int32_t ifcrTotal;
    int32_t ifcrCount;
    void* ifcrBuffer;
} km_c_IfClonereq_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfClonereq_t) == 16, "km_c_IfClonereq_t size mismatch");
_Static_assert(offsetof(km_c_IfClonereq_t, ifcrTotal) == 0, "km_c_IfClonereq_t.ifcrTotal offset mismatch");
_Static_assert(offsetof(km_c_IfClonereq_t, ifcrCount) == 4, "km_c_IfClonereq_t.ifcrCount offset mismatch");
_Static_assert(offsetof(km_c_IfClonereq_t, ifcrBuffer) == 8, "km_c_IfClonereq_t.ifcrBuffer offset mismatch");
#endif

typedef struct km_c_IfaMsghdr {
    uint16_t ifamMsglen;
    uint8_t ifamVersion;
    uint8_t ifamType;
    int32_t ifamAddrs;
    int32_t ifamFlags;
    uint16_t ifamIndex;
    uint16_t ifamSpare1;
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
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamSpare1) == 14, "km_c_IfaMsghdr_t.ifamSpare1 offset mismatch");
_Static_assert(offsetof(km_c_IfaMsghdr_t, ifamMetric) == 16, "km_c_IfaMsghdr_t.ifamMetric offset mismatch");
#endif

typedef struct km_c_IfmaMsghdr {
    uint16_t ifmamMsglen;
    uint8_t ifmamVersion;
    uint8_t ifmamType;
    int32_t ifmamAddrs;
    int32_t ifmamFlags;
    uint16_t ifmamIndex;
    uint16_t ifmamSpare1;
} km_c_IfmaMsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfmaMsghdr_t) == 16, "km_c_IfmaMsghdr_t size mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamMsglen) == 0, "km_c_IfmaMsghdr_t.ifmamMsglen offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamVersion) == 2, "km_c_IfmaMsghdr_t.ifmamVersion offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamType) == 3, "km_c_IfmaMsghdr_t.ifmamType offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamAddrs) == 4, "km_c_IfmaMsghdr_t.ifmamAddrs offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamFlags) == 8, "km_c_IfmaMsghdr_t.ifmamFlags offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamIndex) == 12, "km_c_IfmaMsghdr_t.ifmamIndex offset mismatch");
_Static_assert(offsetof(km_c_IfmaMsghdr_t, ifmamSpare1) == 14, "km_c_IfmaMsghdr_t.ifmamSpare1 offset mismatch");
#endif

typedef struct km_c_IfreqBuffer {
    uint64_t length;
    void* buffer;
} km_c_IfreqBuffer_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfreqBuffer_t) == 16, "km_c_IfreqBuffer_t size mismatch");
_Static_assert(offsetof(km_c_IfreqBuffer_t, length) == 0, "km_c_IfreqBuffer_t.length offset mismatch");
_Static_assert(offsetof(km_c_IfreqBuffer_t, buffer) == 8, "km_c_IfreqBuffer_t.buffer offset mismatch");
#endif

typedef struct km_c_CAnonymousPh {
    uint64_t ph1;
    uint64_t ph2;
} km_c_CAnonymousPh_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousPh_t) == 16, "km_c_CAnonymousPh_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousPh_t, ph1) == 0, "km_c_CAnonymousPh_t.ph1 offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousPh_t, ph2) == 8, "km_c_CAnonymousPh_t.ph2 offset mismatch");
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

typedef struct km_c_Clockinfo {
    int32_t hz;
    int32_t tick;
    int32_t spare;
    int32_t stathz;
    int32_t profhz;
} km_c_Clockinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Clockinfo_t) == 20, "km_c_Clockinfo_t size mismatch");
_Static_assert(offsetof(km_c_Clockinfo_t, hz) == 0, "km_c_Clockinfo_t.hz offset mismatch");
_Static_assert(offsetof(km_c_Clockinfo_t, tick) == 4, "km_c_Clockinfo_t.tick offset mismatch");
_Static_assert(offsetof(km_c_Clockinfo_t, spare) == 8, "km_c_Clockinfo_t.spare offset mismatch");
_Static_assert(offsetof(km_c_Clockinfo_t, stathz) == 12, "km_c_Clockinfo_t.stathz offset mismatch");
_Static_assert(offsetof(km_c_Clockinfo_t, profhz) == 16, "km_c_Clockinfo_t.profhz offset mismatch");
#endif

typedef struct km_c_CAnonymousStailqEntryDevstat {
    void* stqeNext;
} km_c_CAnonymousStailqEntryDevstat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousStailqEntryDevstat_t) == 8, "km_c_CAnonymousStailqEntryDevstat_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousStailqEntryDevstat_t, stqeNext) == 0, "km_c_CAnonymousStailqEntryDevstat_t.stqeNext offset mismatch");
#endif

typedef struct km_c_Devinfo {
    void* devices;
    void* memPtr;
    int64_t generation;
    int32_t numdevs;
} km_c_Devinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Devinfo_t) == 32, "km_c_Devinfo_t size mismatch");
_Static_assert(offsetof(km_c_Devinfo_t, devices) == 0, "km_c_Devinfo_t.devices offset mismatch");
_Static_assert(offsetof(km_c_Devinfo_t, memPtr) == 8, "km_c_Devinfo_t.memPtr offset mismatch");
_Static_assert(offsetof(km_c_Devinfo_t, generation) == 16, "km_c_Devinfo_t.generation offset mismatch");
_Static_assert(offsetof(km_c_Devinfo_t, numdevs) == 24, "km_c_Devinfo_t.numdevs offset mismatch");
#endif

typedef struct km_c_AuMaskT {
    uint32_t amSuccess;
    uint32_t amFailure;
} km_c_AuMaskT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AuMaskT_t) == 8, "km_c_AuMaskT_t size mismatch");
_Static_assert(offsetof(km_c_AuMaskT_t, amSuccess) == 0, "km_c_AuMaskT_t.amSuccess offset mismatch");
_Static_assert(offsetof(km_c_AuMaskT_t, amFailure) == 4, "km_c_AuMaskT_t.amFailure offset mismatch");
#endif

typedef struct km_c_AuTidT {
    uint32_t port;
    uint32_t machine;
} km_c_AuTidT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AuTidT_t) == 8, "km_c_AuTidT_t size mismatch");
_Static_assert(offsetof(km_c_AuTidT_t, port) == 0, "km_c_AuTidT_t.port offset mismatch");
_Static_assert(offsetof(km_c_AuTidT_t, machine) == 4, "km_c_AuTidT_t.machine offset mismatch");
#endif

typedef struct km_c_SctpEvent {
    uint32_t seAssocId;
    uint16_t seType;
    uint8_t seOn;
} km_c_SctpEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpEvent_t) == 8, "km_c_SctpEvent_t size mismatch");
_Static_assert(offsetof(km_c_SctpEvent_t, seAssocId) == 0, "km_c_SctpEvent_t.seAssocId offset mismatch");
_Static_assert(offsetof(km_c_SctpEvent_t, seType) == 4, "km_c_SctpEvent_t.seType offset mismatch");
_Static_assert(offsetof(km_c_SctpEvent_t, seOn) == 6, "km_c_SctpEvent_t.seOn offset mismatch");
#endif

typedef struct km_c_SctpEventSubscribe {
    uint8_t sctpDataIoEvent;
    uint8_t sctpAssociationEvent;
    uint8_t sctpAddressEvent;
    uint8_t sctpSendFailureEvent;
    uint8_t sctpPeerErrorEvent;
    uint8_t sctpShutdownEvent;
    uint8_t sctpPartialDeliveryEvent;
    uint8_t sctpAdaptationLayerEvent;
    uint8_t sctpAuthenticationEvent;
    uint8_t sctpSenderDryEvent;
    uint8_t sctpStreamResetEvent;
} km_c_SctpEventSubscribe_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpEventSubscribe_t) == 11, "km_c_SctpEventSubscribe_t size mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpDataIoEvent) == 0, "km_c_SctpEventSubscribe_t.sctpDataIoEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpAssociationEvent) == 1, "km_c_SctpEventSubscribe_t.sctpAssociationEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpAddressEvent) == 2, "km_c_SctpEventSubscribe_t.sctpAddressEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpSendFailureEvent) == 3, "km_c_SctpEventSubscribe_t.sctpSendFailureEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpPeerErrorEvent) == 4, "km_c_SctpEventSubscribe_t.sctpPeerErrorEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpShutdownEvent) == 5, "km_c_SctpEventSubscribe_t.sctpShutdownEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpPartialDeliveryEvent) == 6, "km_c_SctpEventSubscribe_t.sctpPartialDeliveryEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpAdaptationLayerEvent) == 7, "km_c_SctpEventSubscribe_t.sctpAdaptationLayerEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpAuthenticationEvent) == 8, "km_c_SctpEventSubscribe_t.sctpAuthenticationEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpSenderDryEvent) == 9, "km_c_SctpEventSubscribe_t.sctpSenderDryEvent offset mismatch");
_Static_assert(offsetof(km_c_SctpEventSubscribe_t, sctpStreamResetEvent) == 10, "km_c_SctpEventSubscribe_t.sctpStreamResetEvent offset mismatch");
#endif

typedef struct km_c_SctpInitmsg {
    uint16_t sinitNumOstreams;
    uint16_t sinitMaxInstreams;
    uint16_t sinitMaxAttempts;
    uint16_t sinitMaxInitTimeo;
} km_c_SctpInitmsg_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpInitmsg_t) == 8, "km_c_SctpInitmsg_t size mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitNumOstreams) == 0, "km_c_SctpInitmsg_t.sinitNumOstreams offset mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitMaxInstreams) == 2, "km_c_SctpInitmsg_t.sinitMaxInstreams offset mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitMaxAttempts) == 4, "km_c_SctpInitmsg_t.sinitMaxAttempts offset mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitMaxInitTimeo) == 6, "km_c_SctpInitmsg_t.sinitMaxInitTimeo offset mismatch");
#endif

typedef struct km_c_SctpSndinfo {
    uint16_t sndSid;
    uint16_t sndFlags;
    uint32_t sndPpid;
    uint32_t sndContext;
    uint32_t sndAssocId;
} km_c_SctpSndinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSndinfo_t) == 16, "km_c_SctpSndinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndSid) == 0, "km_c_SctpSndinfo_t.sndSid offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndFlags) == 2, "km_c_SctpSndinfo_t.sndFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndPpid) == 4, "km_c_SctpSndinfo_t.sndPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndContext) == 8, "km_c_SctpSndinfo_t.sndContext offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndAssocId) == 12, "km_c_SctpSndinfo_t.sndAssocId offset mismatch");
#endif

typedef struct km_c_SctpPrinfo {
    uint16_t prPolicy;
    uint32_t prValue;
} km_c_SctpPrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpPrinfo_t) == 8, "km_c_SctpPrinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpPrinfo_t, prPolicy) == 0, "km_c_SctpPrinfo_t.prPolicy offset mismatch");
_Static_assert(offsetof(km_c_SctpPrinfo_t, prValue) == 4, "km_c_SctpPrinfo_t.prValue offset mismatch");
#endif

typedef struct km_c_SctpDefaultPrinfo {
    uint16_t prPolicy;
    uint32_t prValue;
    uint32_t prAssocId;
} km_c_SctpDefaultPrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpDefaultPrinfo_t) == 12, "km_c_SctpDefaultPrinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpDefaultPrinfo_t, prPolicy) == 0, "km_c_SctpDefaultPrinfo_t.prPolicy offset mismatch");
_Static_assert(offsetof(km_c_SctpDefaultPrinfo_t, prValue) == 4, "km_c_SctpDefaultPrinfo_t.prValue offset mismatch");
_Static_assert(offsetof(km_c_SctpDefaultPrinfo_t, prAssocId) == 8, "km_c_SctpDefaultPrinfo_t.prAssocId offset mismatch");
#endif

typedef struct km_c_SctpAuthinfo {
    uint16_t authKeynumber;
} km_c_SctpAuthinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpAuthinfo_t) == 2, "km_c_SctpAuthinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpAuthinfo_t, authKeynumber) == 0, "km_c_SctpAuthinfo_t.authKeynumber offset mismatch");
#endif

typedef struct km_c_SctpRcvinfo {
    uint16_t rcvSid;
    uint16_t rcvSsn;
    uint16_t rcvFlags;
    uint32_t rcvPpid;
    uint32_t rcvTsn;
    uint32_t rcvCumtsn;
    uint32_t rcvContext;
    uint32_t rcvAssocId;
} km_c_SctpRcvinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpRcvinfo_t) == 28, "km_c_SctpRcvinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvSid) == 0, "km_c_SctpRcvinfo_t.rcvSid offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvSsn) == 2, "km_c_SctpRcvinfo_t.rcvSsn offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvFlags) == 4, "km_c_SctpRcvinfo_t.rcvFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvPpid) == 8, "km_c_SctpRcvinfo_t.rcvPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvTsn) == 12, "km_c_SctpRcvinfo_t.rcvTsn offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvCumtsn) == 16, "km_c_SctpRcvinfo_t.rcvCumtsn offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvContext) == 20, "km_c_SctpRcvinfo_t.rcvContext offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvAssocId) == 24, "km_c_SctpRcvinfo_t.rcvAssocId offset mismatch");
#endif

typedef struct km_c_SctpNxtinfo {
    uint16_t nxtSid;
    uint16_t nxtFlags;
    uint32_t nxtPpid;
    uint32_t nxtLength;
    uint32_t nxtAssocId;
} km_c_SctpNxtinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpNxtinfo_t) == 16, "km_c_SctpNxtinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtSid) == 0, "km_c_SctpNxtinfo_t.nxtSid offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtFlags) == 2, "km_c_SctpNxtinfo_t.nxtFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtPpid) == 4, "km_c_SctpNxtinfo_t.nxtPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtLength) == 8, "km_c_SctpNxtinfo_t.nxtLength offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtAssocId) == 12, "km_c_SctpNxtinfo_t.nxtAssocId offset mismatch");
#endif

typedef struct km_c_SctpSndAllCompletes {
    uint16_t sallStream;
    uint16_t sallFlags;
    uint32_t sallPpid;
    uint32_t sallContext;
    uint32_t sallNumSent;
    uint32_t sallNumFailed;
} km_c_SctpSndAllCompletes_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSndAllCompletes_t) == 20, "km_c_SctpSndAllCompletes_t size mismatch");
_Static_assert(offsetof(km_c_SctpSndAllCompletes_t, sallStream) == 0, "km_c_SctpSndAllCompletes_t.sallStream offset mismatch");
_Static_assert(offsetof(km_c_SctpSndAllCompletes_t, sallFlags) == 2, "km_c_SctpSndAllCompletes_t.sallFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpSndAllCompletes_t, sallPpid) == 4, "km_c_SctpSndAllCompletes_t.sallPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpSndAllCompletes_t, sallContext) == 8, "km_c_SctpSndAllCompletes_t.sallContext offset mismatch");
_Static_assert(offsetof(km_c_SctpSndAllCompletes_t, sallNumSent) == 12, "km_c_SctpSndAllCompletes_t.sallNumSent offset mismatch");
_Static_assert(offsetof(km_c_SctpSndAllCompletes_t, sallNumFailed) == 16, "km_c_SctpSndAllCompletes_t.sallNumFailed offset mismatch");
#endif

typedef struct km_c_SctpPcbinfo {
    uint32_t epCount;
    uint32_t asocCount;
    uint32_t laddrCount;
    uint32_t raddrCount;
    uint32_t chkCount;
    uint32_t readqCount;
    uint32_t freeChunks;
    uint32_t streamOque;
} km_c_SctpPcbinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpPcbinfo_t) == 32, "km_c_SctpPcbinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, epCount) == 0, "km_c_SctpPcbinfo_t.epCount offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, asocCount) == 4, "km_c_SctpPcbinfo_t.asocCount offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, laddrCount) == 8, "km_c_SctpPcbinfo_t.laddrCount offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, raddrCount) == 12, "km_c_SctpPcbinfo_t.raddrCount offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, chkCount) == 16, "km_c_SctpPcbinfo_t.chkCount offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, readqCount) == 20, "km_c_SctpPcbinfo_t.readqCount offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, freeChunks) == 24, "km_c_SctpPcbinfo_t.freeChunks offset mismatch");
_Static_assert(offsetof(km_c_SctpPcbinfo_t, streamOque) == 28, "km_c_SctpPcbinfo_t.streamOque offset mismatch");
#endif

typedef struct km_c_SctpSockstat {
    uint32_t ssAssocId;
    uint32_t ssTotalSndbuf;
    uint32_t ssTotalRecvBuf;
} km_c_SctpSockstat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSockstat_t) == 12, "km_c_SctpSockstat_t size mismatch");
_Static_assert(offsetof(km_c_SctpSockstat_t, ssAssocId) == 0, "km_c_SctpSockstat_t.ssAssocId offset mismatch");
_Static_assert(offsetof(km_c_SctpSockstat_t, ssTotalSndbuf) == 4, "km_c_SctpSockstat_t.ssTotalSndbuf offset mismatch");
_Static_assert(offsetof(km_c_SctpSockstat_t, ssTotalRecvBuf) == 8, "km_c_SctpSockstat_t.ssTotalRecvBuf offset mismatch");
#endif

typedef struct km_c_SctpShutdownEvent {
    uint16_t sseType;
    uint16_t sseFlags;
    uint32_t sseLength;
    uint32_t sseAssocId;
} km_c_SctpShutdownEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpShutdownEvent_t) == 12, "km_c_SctpShutdownEvent_t size mismatch");
_Static_assert(offsetof(km_c_SctpShutdownEvent_t, sseType) == 0, "km_c_SctpShutdownEvent_t.sseType offset mismatch");
_Static_assert(offsetof(km_c_SctpShutdownEvent_t, sseFlags) == 2, "km_c_SctpShutdownEvent_t.sseFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpShutdownEvent_t, sseLength) == 4, "km_c_SctpShutdownEvent_t.sseLength offset mismatch");
_Static_assert(offsetof(km_c_SctpShutdownEvent_t, sseAssocId) == 8, "km_c_SctpShutdownEvent_t.sseAssocId offset mismatch");
#endif

typedef struct km_c_SctpAdaptationEvent {
    uint16_t saiType;
    uint16_t saiFlags;
    uint32_t saiLength;
    uint32_t saiAdaptationInd;
    uint32_t saiAssocId;
} km_c_SctpAdaptationEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpAdaptationEvent_t) == 16, "km_c_SctpAdaptationEvent_t size mismatch");
_Static_assert(offsetof(km_c_SctpAdaptationEvent_t, saiType) == 0, "km_c_SctpAdaptationEvent_t.saiType offset mismatch");
_Static_assert(offsetof(km_c_SctpAdaptationEvent_t, saiFlags) == 2, "km_c_SctpAdaptationEvent_t.saiFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpAdaptationEvent_t, saiLength) == 4, "km_c_SctpAdaptationEvent_t.saiLength offset mismatch");
_Static_assert(offsetof(km_c_SctpAdaptationEvent_t, saiAdaptationInd) == 8, "km_c_SctpAdaptationEvent_t.saiAdaptationInd offset mismatch");
_Static_assert(offsetof(km_c_SctpAdaptationEvent_t, saiAssocId) == 12, "km_c_SctpAdaptationEvent_t.saiAssocId offset mismatch");
#endif

typedef struct km_c_SctpSetadaptation {
    uint32_t ssbAdaptationInd;
} km_c_SctpSetadaptation_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSetadaptation_t) == 4, "km_c_SctpSetadaptation_t size mismatch");
_Static_assert(offsetof(km_c_SctpSetadaptation_t, ssbAdaptationInd) == 0, "km_c_SctpSetadaptation_t.ssbAdaptationInd offset mismatch");
#endif

typedef struct km_c_SctpPdapiEvent {
    uint16_t pdapiType;
    uint16_t pdapiFlags;
    uint32_t pdapiLength;
    uint32_t pdapiIndication;
    uint16_t pdapiStream;
    uint16_t pdapiSeq;
    uint32_t pdapiAssocId;
} km_c_SctpPdapiEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpPdapiEvent_t) == 20, "km_c_SctpPdapiEvent_t size mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiType) == 0, "km_c_SctpPdapiEvent_t.pdapiType offset mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiFlags) == 2, "km_c_SctpPdapiEvent_t.pdapiFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiLength) == 4, "km_c_SctpPdapiEvent_t.pdapiLength offset mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiIndication) == 8, "km_c_SctpPdapiEvent_t.pdapiIndication offset mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiStream) == 12, "km_c_SctpPdapiEvent_t.pdapiStream offset mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiSeq) == 14, "km_c_SctpPdapiEvent_t.pdapiSeq offset mismatch");
_Static_assert(offsetof(km_c_SctpPdapiEvent_t, pdapiAssocId) == 16, "km_c_SctpPdapiEvent_t.pdapiAssocId offset mismatch");
#endif

typedef struct km_c_SctpSenderDryEvent {
    uint16_t senderDryType;
    uint16_t senderDryFlags;
    uint32_t senderDryLength;
    uint32_t senderDryAssocId;
} km_c_SctpSenderDryEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSenderDryEvent_t) == 12, "km_c_SctpSenderDryEvent_t size mismatch");
_Static_assert(offsetof(km_c_SctpSenderDryEvent_t, senderDryType) == 0, "km_c_SctpSenderDryEvent_t.senderDryType offset mismatch");
_Static_assert(offsetof(km_c_SctpSenderDryEvent_t, senderDryFlags) == 2, "km_c_SctpSenderDryEvent_t.senderDryFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpSenderDryEvent_t, senderDryLength) == 4, "km_c_SctpSenderDryEvent_t.senderDryLength offset mismatch");
_Static_assert(offsetof(km_c_SctpSenderDryEvent_t, senderDryAssocId) == 8, "km_c_SctpSenderDryEvent_t.senderDryAssocId offset mismatch");
#endif

typedef struct km_c_SctpStreamChangeEvent {
    uint16_t strchangeType;
    uint16_t strchangeFlags;
    uint32_t strchangeLength;
    uint32_t strchangeAssocId;
    uint16_t strchangeInstrms;
    uint16_t strchangeOutstrms;
} km_c_SctpStreamChangeEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpStreamChangeEvent_t) == 16, "km_c_SctpStreamChangeEvent_t size mismatch");
_Static_assert(offsetof(km_c_SctpStreamChangeEvent_t, strchangeType) == 0, "km_c_SctpStreamChangeEvent_t.strchangeType offset mismatch");
_Static_assert(offsetof(km_c_SctpStreamChangeEvent_t, strchangeFlags) == 2, "km_c_SctpStreamChangeEvent_t.strchangeFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpStreamChangeEvent_t, strchangeLength) == 4, "km_c_SctpStreamChangeEvent_t.strchangeLength offset mismatch");
_Static_assert(offsetof(km_c_SctpStreamChangeEvent_t, strchangeAssocId) == 8, "km_c_SctpStreamChangeEvent_t.strchangeAssocId offset mismatch");
_Static_assert(offsetof(km_c_SctpStreamChangeEvent_t, strchangeInstrms) == 12, "km_c_SctpStreamChangeEvent_t.strchangeInstrms offset mismatch");
_Static_assert(offsetof(km_c_SctpStreamChangeEvent_t, strchangeOutstrms) == 14, "km_c_SctpStreamChangeEvent_t.strchangeOutstrms offset mismatch");
#endif

typedef struct km_c_LockObject {
    void* loName;
    uint32_t loFlags;
    uint32_t loData;
    void* loWitness;
} km_c_LockObject_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LockObject_t) == 24, "km_c_LockObject_t size mismatch");
_Static_assert(offsetof(km_c_LockObject_t, loName) == 0, "km_c_LockObject_t.loName offset mismatch");
_Static_assert(offsetof(km_c_LockObject_t, loFlags) == 8, "km_c_LockObject_t.loFlags offset mismatch");
_Static_assert(offsetof(km_c_LockObject_t, loData) == 12, "km_c_LockObject_t.loData offset mismatch");
_Static_assert(offsetof(km_c_LockObject_t, loWitness) == 16, "km_c_LockObject_t.loWitness offset mismatch");
#endif

typedef struct km_c_Kqlist {
    void* tqhFirst;
    void* tqhLast;
} km_c_Kqlist_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Kqlist_t) == 16, "km_c_Kqlist_t size mismatch");
_Static_assert(offsetof(km_c_Kqlist_t, tqhFirst) == 0, "km_c_Kqlist_t.tqhFirst offset mismatch");
_Static_assert(offsetof(km_c_Kqlist_t, tqhLast) == 8, "km_c_Kqlist_t.tqhLast offset mismatch");
#endif

typedef struct __attribute__((packed)) km_c_Sctphdr {
    uint16_t srcPort;
    uint16_t destPort;
    uint32_t vTag;
    uint32_t checksum;
} km_c_Sctphdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sctphdr_t) == 12, "km_c_Sctphdr_t size mismatch");
_Static_assert(offsetof(km_c_Sctphdr_t, srcPort) == 0, "km_c_Sctphdr_t.srcPort offset mismatch");
_Static_assert(offsetof(km_c_Sctphdr_t, destPort) == 2, "km_c_Sctphdr_t.destPort offset mismatch");
_Static_assert(offsetof(km_c_Sctphdr_t, vTag) == 4, "km_c_Sctphdr_t.vTag offset mismatch");
_Static_assert(offsetof(km_c_Sctphdr_t, checksum) == 8, "km_c_Sctphdr_t.checksum offset mismatch");
#endif

typedef struct __attribute__((packed)) km_c_SctpChunkhdr {
    uint8_t chunkType;
    uint8_t chunkFlags;
    uint16_t chunkLength;
} km_c_SctpChunkhdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpChunkhdr_t) == 4, "km_c_SctpChunkhdr_t size mismatch");
_Static_assert(offsetof(km_c_SctpChunkhdr_t, chunkType) == 0, "km_c_SctpChunkhdr_t.chunkType offset mismatch");
_Static_assert(offsetof(km_c_SctpChunkhdr_t, chunkFlags) == 1, "km_c_SctpChunkhdr_t.chunkFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpChunkhdr_t, chunkLength) == 2, "km_c_SctpChunkhdr_t.chunkLength offset mismatch");
#endif

typedef struct __attribute__((packed)) km_c_SctpParamhdr {
    uint16_t paramType;
    uint16_t paramLength;
} km_c_SctpParamhdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpParamhdr_t) == 4, "km_c_SctpParamhdr_t size mismatch");
_Static_assert(offsetof(km_c_SctpParamhdr_t, paramType) == 0, "km_c_SctpParamhdr_t.paramType offset mismatch");
_Static_assert(offsetof(km_c_SctpParamhdr_t, paramLength) == 2, "km_c_SctpParamhdr_t.paramLength offset mismatch");
#endif

typedef struct __attribute__((packed)) km_c_SctpErrorCause {
    uint16_t code;
    uint16_t length;
} km_c_SctpErrorCause_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpErrorCause_t) == 4, "km_c_SctpErrorCause_t size mismatch");
_Static_assert(offsetof(km_c_SctpErrorCause_t, code) == 0, "km_c_SctpErrorCause_t.code offset mismatch");
_Static_assert(offsetof(km_c_SctpErrorCause_t, length) == 2, "km_c_SctpErrorCause_t.length offset mismatch");
#endif

int32_t libcUnixBsdFreebsdlikeFreebsdFhlink(void* fhp, const char* to);
int32_t libcUnixBsdFreebsdlikeFreebsdFhlinkat(void* fhp, int32_t tofd, const char* to);
int32_t libcUnixBsdFreebsdlikeFreebsdFhreadlink(void* fhp, char* buf, uint64_t bufsize);
int32_t libcUnixBsdFreebsdlikeFreebsdGetfhat(int32_t fd, char* path, void* fhp, int32_t flag);
void* libcUnixBsdFreebsdlikeFreebsdError(void);
int32_t libcUnixBsdFreebsdlikeFreebsdAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixBsdFreebsdlikeFreebsdAioError(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeFreebsdAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixBsdFreebsdlikeFreebsdAioRead(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeFreebsdAioReadv(void* aiocbp);
int64_t libcUnixBsdFreebsdlikeFreebsdAioReturn(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeFreebsdAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixBsdFreebsdlikeFreebsdAioWrite(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeFreebsdAioWritev(void* aiocbp);
int64_t libcUnixBsdFreebsdlikeFreebsdCopyFileRange(int32_t infd, void* inoffp, int32_t outfd, void* outoffp, uint64_t len, uint32_t flags);
char* libcUnixBsdFreebsdlikeFreebsdDevnameR(uint32_t dev, uint16_t mode, char* buf, int32_t len);
int32_t libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFd(int32_t fd, int32_t attrnamespace, const char* attrname);
int32_t libcUnixBsdFreebsdlikeFreebsdExtattrDeleteFile(const char* path, int32_t attrnamespace, const char* attrname);
int32_t libcUnixBsdFreebsdlikeFreebsdExtattrDeleteLink(const char* path, int32_t attrnamespace, const char* attrname);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrGetFd(int32_t fd, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrGetFile(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrGetLink(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrListFd(int32_t fd, int32_t attrnamespace, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrListFile(const char* path, int32_t attrnamespace, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrListLink(const char* path, int32_t attrnamespace, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrSetFd(int32_t fd, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrSetFile(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeFreebsdExtattrSetLink(const char* path, int32_t attrnamespace, const char* attrname, void* data, uint64_t nbytes);
int32_t libcUnixBsdFreebsdlikeFreebsdFspacectl(int32_t fd, int32_t cmd, void* rqsr, int32_t flags, void* rmsr);
int32_t libcUnixBsdFreebsdlikeFreebsdJail(void* jail);
int32_t libcUnixBsdFreebsdlikeFreebsdJailAttach(int32_t jid);
int32_t libcUnixBsdFreebsdlikeFreebsdJailRemove(int32_t jid);
int32_t libcUnixBsdFreebsdlikeFreebsdJailGet(void* iov, uint32_t niov, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdJailSet(void* iov, uint32_t niov, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
void* libcUnixBsdFreebsdlikeFreebsdGetutxuser(const char* user);
int32_t libcUnixBsdFreebsdlikeFreebsdSetutxdb(int32_t type, const char* file);
int64_t libcUnixBsdFreebsdlikeFreebsdAioWaitcomplete(void* iocbp, void* timeout);
int32_t libcUnixBsdFreebsdlikeFreebsdMqGetfdNp(void* mqd);
int32_t libcUnixBsdFreebsdlikeFreebsdWaitid(uint32_t idtype, int64_t id, void* infop, int32_t options);
int32_t libcUnixBsdFreebsdlikeFreebsdPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int64_t libcUnixBsdFreebsdlikeFreebsdFtok(const char* pathname, int32_t projId);
int32_t libcUnixBsdFreebsdlikeFreebsdShmget(int64_t key, uint64_t size, int32_t shmflg);
void* libcUnixBsdFreebsdlikeFreebsdShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixBsdFreebsdlikeFreebsdShmdt(void* shmaddr);
int32_t libcUnixBsdFreebsdlikeFreebsdShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixBsdFreebsdlikeFreebsdSemget(int64_t key, int32_t nsems, int32_t semflg);
int32_t libcUnixBsdFreebsdlikeFreebsdSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdFreebsdlikeFreebsdSemop(int32_t semid, void* sops, uint64_t nsops);
int32_t libcUnixBsdFreebsdlikeFreebsdMsgctl(int32_t msqid, int32_t cmd, void* buf);
int32_t libcUnixBsdFreebsdlikeFreebsdMsgget(int64_t key, int32_t msgflg);
int32_t libcUnixBsdFreebsdlikeFreebsdMsgsnd(int32_t msqid, void* msgp, uint64_t msgsz, int32_t msgflg);
void libcUnixBsdFreebsdlikeFreebsdCfmakesane(void* termios);
int32_t libcUnixBsdFreebsdlikeFreebsdPdfork(void* fdp, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdPdgetpid(int32_t fd, void* pidp);
int32_t libcUnixBsdFreebsdlikeFreebsdPdkill(int32_t fd, int32_t signum);
int32_t libcUnixBsdFreebsdlikeFreebsdRtprioThread(int32_t function, int32_t lwpid, void* rtp);
int32_t libcUnixBsdFreebsdlikeFreebsdUuidgen(void* store, int32_t count);
int32_t libcUnixBsdFreebsdlikeFreebsdThrKill(int64_t id, int32_t sig);
int32_t libcUnixBsdFreebsdlikeFreebsdThrKill2(int32_t pid, int64_t id, int32_t sig);
int32_t libcUnixBsdFreebsdlikeFreebsdThrSelf(void* tid);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadGetthreadidNp(void);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadGetaffinityNp(uint64_t td, uint64_t cpusetsize, void* cpusetp);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadSetaffinityNp(uint64_t td, uint64_t cpusetsize, void* cpusetp);
int32_t libcUnixBsdFreebsdlikeFreebsdSchedGetaffinity(int32_t pid, uint64_t cpusetsz, void* cpuset);
int32_t libcUnixBsdFreebsdlikeFreebsdSchedSetaffinity(int32_t pid, uint64_t cpusetsz, void* cpuset);
int32_t libcUnixBsdFreebsdlikeFreebsdSchedGetcpu(void);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadMutexConsistent(void* mutex);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrGetrobust(void* attr, void* robust);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadMutexattrSetrobust(void* attr, int32_t robust);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadSpinDestroy(void* lock);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadSpinLock(void* lock);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadSpinTrylock(void* lock);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadSpinUnlock(void* lock);
int32_t libcUnixBsdFreebsdlikeFreebsdPthreadTimedjoinNp(uint64_t thread, void* retval, void* abstime);
int32_t libcUnixBsdFreebsdlikeFreebsdStatfs(const char* path, void* buf);
int32_t libcUnixBsdFreebsdlikeFreebsdFstatfs(int32_t fd, void* buf);
int32_t libcUnixBsdFreebsdlikeFreebsdDup3(int32_t src, int32_t dst, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdXuname(int32_t nmln, void* buf);
int64_t libcUnixBsdFreebsdlikeFreebsdSendmmsg(int32_t sockfd, void* msgvec, uint64_t vlen, int32_t flags);
int64_t libcUnixBsdFreebsdlikeFreebsdRecvmmsg(int32_t sockfd, void* msgvec, uint64_t vlen, int32_t flags, void* timeout);
void* libcUnixBsdFreebsdlikeFreebsdMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixBsdFreebsdlikeFreebsdFhopen(void* fhp, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdFhstat(void* fhp, void* buf);
int32_t libcUnixBsdFreebsdlikeFreebsdFhstatfs(void* fhp, void* buf);
int32_t libcUnixBsdFreebsdlikeFreebsdGetfh(const char* path, void* fhp);
int32_t libcUnixBsdFreebsdlikeFreebsdLgetfh(const char* path, void* fhp);
int32_t libcUnixBsdFreebsdlikeFreebsdGetfsstat(void* buf, int64_t bufsize, int32_t mode);
int32_t libcUnixBsdFreebsdlikeFreebsdGetmntinfo(void* mntbufp, int32_t mode);
int32_t libcUnixBsdFreebsdlikeFreebsdMount(const char* type, const char* dir, int32_t flags, void* data);
int32_t libcUnixBsdFreebsdlikeFreebsdNmount(void* iov, uint32_t niov, int32_t flags);
void libcUnixBsdFreebsdlikeFreebsdSetproctitle(const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdFreebsdlikeFreebsdRfork(int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdCpusetGetaffinity(int32_t level, int32_t which, int64_t id, uint64_t setsize, void* mask);
int32_t libcUnixBsdFreebsdlikeFreebsdCpusetSetaffinity(int32_t level, int32_t which, int64_t id, uint64_t setsize, void* mask);
int32_t libcUnixBsdFreebsdlikeFreebsdCpuset(void* setid);
int32_t libcUnixBsdFreebsdlikeFreebsdCpusetGetid(int32_t level, int32_t which, int64_t id, void* setid);
int32_t libcUnixBsdFreebsdlikeFreebsdCpusetSetid(int32_t which, int64_t id, int32_t setid);
int32_t libcUnixBsdFreebsdlikeFreebsdCapEnter(void);
int32_t libcUnixBsdFreebsdlikeFreebsdCapGetmode(void* modep);
int32_t libcUnixBsdFreebsdlikeFreebsdCapFcntlsGet(int32_t fd, void* fcntlrightsp);
int32_t libcUnixBsdFreebsdlikeFreebsdCapFcntlsLimit(int32_t fd, uint32_t fcntlrights);
int64_t libcUnixBsdFreebsdlikeFreebsdCapIoctlsGet(int32_t fd, void* cmds, uint64_t maxcmds);
int32_t libcUnixBsdFreebsdlikeFreebsdCapIoctlsLimit(int32_t fd, void* cmds, uint64_t ncmds);
void* libcUnixBsdFreebsdlikeFreebsdCapRightsInit(int32_t version, void* rights, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdFreebsdlikeFreebsdCapRightsGet(int32_t version, int32_t fd, void* rightsp);
void* libcUnixBsdFreebsdlikeFreebsdCapRightsSet(void* rights, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdFreebsdlikeFreebsdCapRightsClear(void* rights, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
bool libcUnixBsdFreebsdlikeFreebsdCapRightsIsSet(void* rights, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
bool libcUnixBsdFreebsdlikeFreebsdCapRightsIsValid(void* rights);
int32_t libcUnixBsdFreebsdlikeFreebsdCapRightsLimit(int32_t fd, void* rights);
void* libcUnixBsdFreebsdlikeFreebsdCapRightsMerge(void* dst, void* src);
void* libcUnixBsdFreebsdlikeFreebsdCapRightsRemove(void* dst, void* src);
bool libcUnixBsdFreebsdlikeFreebsdCapRightsContains(void* big, void* little);
bool libcUnixBsdFreebsdlikeFreebsdCapSandboxed(void);
void* libcUnixBsdFreebsdlikeFreebsdReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
int32_t libcUnixBsdFreebsdlikeFreebsdFfs(int32_t value);
int32_t libcUnixBsdFreebsdlikeFreebsdFfsl(int64_t value);
int32_t libcUnixBsdFreebsdlikeFreebsdFfsll(int64_t value);
int32_t libcUnixBsdFreebsdlikeFreebsdFls(int32_t value);
int32_t libcUnixBsdFreebsdlikeFreebsdFlsl(int64_t value);
int32_t libcUnixBsdFreebsdlikeFreebsdFlsll(int64_t value);
void libcUnixBsdFreebsdlikeFreebsdMallocStatsPrint(void* writeCb, void* cbopaque, const char* opt);
int32_t libcUnixBsdFreebsdlikeFreebsdMallctl(const char* name, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdFreebsdlikeFreebsdMallctlnametomib(const char* name, void* mibp, void* miplen);
int32_t libcUnixBsdFreebsdlikeFreebsdMallctlbymib(void* mib, uint64_t mible, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
void* libcUnixBsdFreebsdlikeFreebsdMallocx(uint64_t size, int32_t flags);
void* libcUnixBsdFreebsdlikeFreebsdRallocx(void* ptr, uint64_t size, int32_t flags);
uint64_t libcUnixBsdFreebsdlikeFreebsdXallocx(void* ptr, uint64_t size, uint64_t extra, int32_t flags);
uint64_t libcUnixBsdFreebsdlikeFreebsdSallocx(void* ptr, int32_t flags);
void libcUnixBsdFreebsdlikeFreebsdDallocx(void* ptr, int32_t flags);
void libcUnixBsdFreebsdlikeFreebsdSdallocx(void* ptr, uint64_t size, int32_t flags);
uint64_t libcUnixBsdFreebsdlikeFreebsdNallocx(uint64_t size, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdProcctl(uint32_t idtype, int64_t id, int32_t cmd, void* data);
int32_t libcUnixBsdFreebsdlikeFreebsdGetpagesize(void);
int32_t libcUnixBsdFreebsdlikeFreebsdGetpagesizes(void* pagesize, int32_t nelem);
int32_t libcUnixBsdFreebsdlikeFreebsdClockGetcpuclockid2(int64_t arg1, int32_t arg2, void* arg3);
char* libcUnixBsdFreebsdlikeFreebsdStrchrnul(const char* s, int32_t c);
int32_t libcUnixBsdFreebsdlikeFreebsdShmCreateLargepage(const char* path, int32_t flags, int32_t psind, int32_t allocPolicy, uint16_t mode);
int32_t libcUnixBsdFreebsdlikeFreebsdShmRename(const char* pathFrom, const char* pathTo, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdMemfdCreate(const char* name, uint32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdSetaudit(void* auditinfo);
int32_t libcUnixBsdFreebsdlikeFreebsdEventfd(uint32_t initval, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdEventfdRead(int32_t fd, void* value);
int32_t libcUnixBsdFreebsdlikeFreebsdEventfdWrite(int32_t fd, uint64_t value);
int32_t libcUnixBsdFreebsdlikeFreebsdFdatasync(int32_t fd);
int32_t libcUnixBsdFreebsdlikeFreebsdElfAuxInfo(int32_t aux, void* buf, int32_t buflen);
void libcUnixBsdFreebsdlikeFreebsdSetproctitleFast(const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdFreebsdlikeFreebsdTimingsafeBcmp(void* a, void* b, uint64_t len);
int32_t libcUnixBsdFreebsdlikeFreebsdTimingsafeMemcmp(void* a, void* b, uint64_t len);
int32_t libcUnixBsdFreebsdlikeFreebsdUmtxOp(void* obj, int32_t op, uint64_t val, void* uaddr, void* uaddr2);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpPeeloff(int32_t s, uint32_t id);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpBindx(int32_t s, void* addrs, int32_t num, int32_t tpe);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpConnectx(int32_t s, void* addrs, int32_t addrcnt, void* id);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpGetaddrlen(uint8_t family);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpGetpaddrs(int32_t s, uint32_t asocid, void* addrs);
void libcUnixBsdFreebsdlikeFreebsdSctpFreepaddrs(void* addrs);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpGetladdrs(int32_t s, uint32_t asocid, void* addrs);
void libcUnixBsdFreebsdlikeFreebsdSctpFreeladdrs(void* addrs);
int32_t libcUnixBsdFreebsdlikeFreebsdSctpOptInfo(int32_t s, uint32_t id, int32_t opt, void* arg, void* size);
int64_t libcUnixBsdFreebsdlikeFreebsdSctpSendv(int32_t sd, void* iov, int32_t iovcnt, void* addrs, int32_t addrcnt, void* info, uint32_t infolen, uint32_t infotype, int32_t flags);
int64_t libcUnixBsdFreebsdlikeFreebsdSctpRecvv(int32_t sd, void* iov, int32_t iovcnt, void* from, void* fromlen, void* info, void* infolen, void* infotype, void* flags);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerfdCreate(int32_t clockid, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerfdGettime(int32_t fd, void* currValue);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
void libcUnixBsdFreebsdlikeFreebsdClosefrom(int32_t lowfd);
int32_t libcUnixBsdFreebsdlikeFreebsdCloseRange(uint32_t lowfd, uint32_t highfd, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixBsdFreebsdlikeFreebsdKcmp(int32_t pid1, int32_t pid2, int32_t type, uint64_t idx1, uint64_t idx2);
void* libcUnixBsdFreebsdlikeFreebsdDlvsym(void* handle, const char* symbol, const char* version);
const char* libcUnixBsdFreebsdlikeFreebsdMemstatStrerror(int32_t error);
void* libcUnixBsdFreebsdlikeFreebsdMemstatMtlAlloc(void);
void* libcUnixBsdFreebsdlikeFreebsdMemstatMtlFirst(void* list);
void* libcUnixBsdFreebsdlikeFreebsdMemstatMtlNext(void* mtp);
void* libcUnixBsdFreebsdlikeFreebsdMemstatMtlFind(void* list, int32_t allocator, const char* name);
void libcUnixBsdFreebsdlikeFreebsdMemstatMtlFree(void* list);
int32_t libcUnixBsdFreebsdlikeFreebsdMemstatMtlGeterror(void* list);
const char* libcUnixBsdFreebsdlikeFreebsdMemstatGetName(void* mtp);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmDpcpuSetcpu(void* kd, uint32_t cpu);
void* libcUnixBsdFreebsdlikeFreebsdKvmGetargv(void* kd, void* p, int32_t nchr);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmGetcptime(void* kd, void* cpTime);
void* libcUnixBsdFreebsdlikeFreebsdKvmGetenvv(void* kd, void* p, int32_t nchr);
char* libcUnixBsdFreebsdlikeFreebsdKvmGeterr(void* kd);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmGetmaxcpu(void* kd);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmGetncpus(void* kd);
void* libcUnixBsdFreebsdlikeFreebsdKvmGetpcpu(void* kd, int32_t cpu);
uint64_t libcUnixBsdFreebsdlikeFreebsdKvmCounterU64Fetch(void* kd, uint64_t base);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmGetswapinfo(void* kd, void* info, int32_t maxswap, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmNative(void* kd);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmNlist(void* kd, void* nl);
int32_t libcUnixBsdFreebsdlikeFreebsdKvmNlist2(void* kd, void* nl);
int64_t libcUnixBsdFreebsdlikeFreebsdKvmReadZpcpu(void* kd, uint64_t base, void* buf, uint64_t size, int32_t cpu);
int64_t libcUnixBsdFreebsdlikeFreebsdKvmRead2(void* kd, uint64_t addr, void* buf, uint64_t nbytes);
int32_t libcUnixBsdFreebsdlikeFreebsdExtattrNamespaceToString(int32_t attrnamespace, void* string);
int32_t libcUnixBsdFreebsdlikeFreebsdExtattrStringToNamespace(const char* string, void* attrnamespace);
int32_t libcUnixBsdFreebsdlikeFreebsdRealhostname(char* host, uint64_t hsize, void* ip);
int32_t libcUnixBsdFreebsdlikeFreebsdRealhostnameSa(char* host, uint64_t hsize, void* addr, int32_t addrlen);
int32_t libcUnixBsdFreebsdlikeFreebsdKldIsloaded(const char* name);
int32_t libcUnixBsdFreebsdlikeFreebsdKldLoad(const char* name);
void* libcUnixBsdFreebsdlikeFreebsdKinfoGetvmmap(int32_t pid, void* cntp);
void libcUnixBsdFreebsdlikeFreebsdHexdump(void* ptr, int32_t length, const char* hdr, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdHumanizeNumber(char* buf, uint64_t len, int64_t number, const char* suffix, int32_t scale, int32_t flags);
int32_t libcUnixBsdFreebsdlikeFreebsdFlopen(const char* path, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdFreebsdlikeFreebsdFlopenat(int32_t fd, const char* path, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
const char* libcUnixBsdFreebsdlikeFreebsdGetlocalbase(void);
void* libcUnixBsdFreebsdlikeFreebsdPidfileOpen(const char* path, uint16_t mode, void* pidptr);
int32_t libcUnixBsdFreebsdlikeFreebsdPidfileWrite(void* path);
int32_t libcUnixBsdFreebsdlikeFreebsdPidfileClose(void* path);
int32_t libcUnixBsdFreebsdlikeFreebsdPidfileRemove(void* path);
int32_t libcUnixBsdFreebsdlikeFreebsdPidfileFileno(void* path);
void* libcUnixBsdFreebsdlikeFreebsdProcstatOpenSysctl(void);
void* libcUnixBsdFreebsdlikeFreebsdProcstatGetfiles(void* procstat, void* kp, int32_t mmapped);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreefiles(void* procstat, void* head);
void* libcUnixBsdFreebsdlikeFreebsdProcstatGetprocs(void* procstat, int32_t what, int32_t arg, void* count);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreeprocs(void* procstat, void* p);
void* libcUnixBsdFreebsdlikeFreebsdProcstatGetvmmap(void* procstat, void* kp, void* count);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreevmmap(void* procstat, void* vmmap);
void libcUnixBsdFreebsdlikeFreebsdProcstatClose(void* procstat);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreeargv(void* procstat);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreeenvv(void* procstat);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreegroups(void* procstat, void* groups);
void libcUnixBsdFreebsdlikeFreebsdProcstatFreeptlwpinfo(void* procstat, void* pl);
void* libcUnixBsdFreebsdlikeFreebsdProcstatGetargv(void* procstat, void* kp, uint64_t nchr);
void* libcUnixBsdFreebsdlikeFreebsdProcstatGetenvv(void* procstat, void* kp, uint64_t nchr);
void* libcUnixBsdFreebsdlikeFreebsdProcstatGetgroups(void* procstat, void* kp, void* count);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetosrel(void* procstat, void* kp, void* osrelp);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetpathname(void* procstat, void* kp, char* pathname, uint64_t maxlen);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetrlimit(void* procstat, void* kp, int32_t which, void* rlimit);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetumask(void* procstat, void* kp, void* maskp);
void* libcUnixBsdFreebsdlikeFreebsdProcstatOpenCore(const char* filename);
void* libcUnixBsdFreebsdlikeFreebsdProcstatOpenKvm(const char* nlistf, const char* memf);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetSocketInfo(void* proc, void* fst, void* sock, char* errbuf);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetVnodeInfo(void* proc, void* fst, void* vn, char* errbuf);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetPtsInfo(void* proc, void* fst, void* pts, char* errbuf);
int32_t libcUnixBsdFreebsdlikeFreebsdProcstatGetShmInfo(void* proc, void* fst, void* shm, char* errbuf);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerCreate(int32_t clockId, void* evp, void* timerid);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerDelete(void* timerid);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerGetoverrun(void* timerid);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerGettime(void* timerid, void* value);
int32_t libcUnixBsdFreebsdlikeFreebsdTimerSettime(void* timerid, int32_t flags, void* value, void* ovalue);
int32_t libcUnixBsdFreebsdlikeFreebsdDevstatGetnumdevs(void* kd);
int64_t libcUnixBsdFreebsdlikeFreebsdDevstatGetgeneration(void* kd);
int32_t libcUnixBsdFreebsdlikeFreebsdDevstatGetversion(void* kd);
int32_t libcUnixBsdFreebsdlikeFreebsdDevstatCheckversion(void* kd);
int32_t libcUnixBsdFreebsdlikeFreebsdDevstatSelectdevs(void* devSelect, void* numSelected, void* numSelections, void* selectGeneration, int64_t currentGeneration, void* devices, int32_t numdevs, void* matches, int32_t numMatches, void* devSelections, int32_t numDevSelections, uint32_t selectMode, int32_t maxshowdevs, int32_t perfSelect);
int32_t libcUnixBsdFreebsdlikeFreebsdDevstatBuildmatch(char* matchStr, void* matches, void* numMatches);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_UNIX_BSD_FREEBSDLIKE_FREEBSD_WRAPPER_H */
