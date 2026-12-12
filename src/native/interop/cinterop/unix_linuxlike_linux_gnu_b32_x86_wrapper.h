#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B32_X86_UNIX_LINUXLIKE_LINUX_GNU_B32_X86_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B32_X86_UNIX_LINUXLIKE_LINUX_GNU_B32_X86_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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

typedef struct km_c_UserRegsStruct {
    int64_t ebx;
    int64_t ecx;
    int64_t edx;
    int64_t esi;
    int64_t edi;
    int64_t ebp;
    int64_t eax;
    int64_t xds;
    int64_t xes;
    int64_t xfs;
    int64_t xgs;
    int64_t origEax;
    int64_t eip;
    int64_t xcs;
    int64_t eflags;
    int64_t esp;
    int64_t xss;
} km_c_UserRegsStruct_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_UserRegsStruct_t) == 136, "km_c_UserRegsStruct_t size mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, ebx) == 0, "km_c_UserRegsStruct_t.ebx offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, ecx) == 8, "km_c_UserRegsStruct_t.ecx offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, edx) == 16, "km_c_UserRegsStruct_t.edx offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, esi) == 24, "km_c_UserRegsStruct_t.esi offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, edi) == 32, "km_c_UserRegsStruct_t.edi offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, ebp) == 40, "km_c_UserRegsStruct_t.ebp offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, eax) == 48, "km_c_UserRegsStruct_t.eax offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, xds) == 56, "km_c_UserRegsStruct_t.xds offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, xes) == 64, "km_c_UserRegsStruct_t.xes offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, xfs) == 72, "km_c_UserRegsStruct_t.xfs offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, xgs) == 80, "km_c_UserRegsStruct_t.xgs offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, origEax) == 88, "km_c_UserRegsStruct_t.origEax offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, eip) == 96, "km_c_UserRegsStruct_t.eip offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, xcs) == 104, "km_c_UserRegsStruct_t.xcs offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, eflags) == 112, "km_c_UserRegsStruct_t.eflags offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, esp) == 120, "km_c_UserRegsStruct_t.esp offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, xss) == 128, "km_c_UserRegsStruct_t.xss offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    int32_t key;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint16_t mode;
    uint16_t pad1;
    uint16_t seq;
    uint16_t pad2;
    uint64_t unused1;
    uint64_t unused2;
} km_c_IpcPerm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IpcPerm_t) == 48, "km_c_IpcPerm_t size mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, key) == 0, "km_c_IpcPerm_t.key offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, uid) == 4, "km_c_IpcPerm_t.uid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, gid) == 8, "km_c_IpcPerm_t.gid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cuid) == 12, "km_c_IpcPerm_t.cuid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cgid) == 16, "km_c_IpcPerm_t.cgid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, mode) == 20, "km_c_IpcPerm_t.mode offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, pad1) == 22, "km_c_IpcPerm_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 24, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, pad2) == 26, "km_c_IpcPerm_t.pad2 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused1) == 32, "km_c_IpcPerm_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused2) == 40, "km_c_IpcPerm_t.unused2 offset mismatch");
#endif

typedef struct km_c_Stat64 {
    uint64_t stDev;
    uint32_t pad1;
    uint64_t stIno;
    uint32_t stMode;
    uint32_t stNlink;
    uint32_t stUid;
    uint32_t stGid;
    uint64_t stRdev;
    uint32_t pad2;
    int64_t stSize;
    int32_t stBlksize;
    int64_t stBlocks;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int32_t atimePad;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int32_t mtimePad;
    int64_t stCtime;
    int64_t stCtimeNsec;
    int32_t ctimePad;
} km_c_Stat64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat64_t) == 152, "km_c_Stat64_t size mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stDev) == 0, "km_c_Stat64_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, pad1) == 8, "km_c_Stat64_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stIno) == 16, "km_c_Stat64_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stMode) == 24, "km_c_Stat64_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stNlink) == 28, "km_c_Stat64_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stUid) == 32, "km_c_Stat64_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stGid) == 36, "km_c_Stat64_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stRdev) == 40, "km_c_Stat64_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, pad2) == 48, "km_c_Stat64_t.pad2 offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stSize) == 56, "km_c_Stat64_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stBlksize) == 64, "km_c_Stat64_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stBlocks) == 72, "km_c_Stat64_t.stBlocks offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stAtime) == 80, "km_c_Stat64_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stAtimeNsec) == 88, "km_c_Stat64_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, atimePad) == 96, "km_c_Stat64_t.atimePad offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stMtime) == 104, "km_c_Stat64_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stMtimeNsec) == 112, "km_c_Stat64_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, mtimePad) == 120, "km_c_Stat64_t.mtimePad offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stCtime) == 128, "km_c_Stat64_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, stCtimeNsec) == 136, "km_c_Stat64_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat64_t, ctimePad) == 144, "km_c_Stat64_t.ctimePad offset mismatch");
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

int32_t libcUnixLinuxlikeLinuxGnuB32X86Getcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB32X86Setcontext(void* ucp);
void libcUnixLinuxlikeLinuxGnuB32X86Makecontext(void* ucp, void* func, int32_t argc, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxGnuB32X86Swapcontext(void* uocp, void* ucp);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B32_X86_UNIX_LINUXLIKE_LINUX_GNU_B32_X86_WRAPPER_H */
