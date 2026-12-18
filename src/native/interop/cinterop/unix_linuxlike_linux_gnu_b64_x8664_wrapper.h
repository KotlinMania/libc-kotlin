#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_X8664_UNIX_LINUXLIKE_LINUX_GNU_B64_X8664_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_X8664_UNIX_LINUXLIKE_LINUX_GNU_B64_X8664_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Flock {
    short lType;
    short lWhence;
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
    short lType;
    short lWhence;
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
    unsigned long long r15;
    unsigned long long r14;
    unsigned long long r13;
    unsigned long long r12;
    unsigned long long rbp;
    unsigned long long rbx;
    unsigned long long r11;
    unsigned long long r10;
    unsigned long long r9;
    unsigned long long r8;
    unsigned long long rax;
    unsigned long long rcx;
    unsigned long long rdx;
    unsigned long long rsi;
    unsigned long long rdi;
    unsigned long long origRax;
    unsigned long long rip;
    unsigned long long cs;
    unsigned long long eflags;
    unsigned long long rsp;
    unsigned long long ss;
    unsigned long long fsBase;
    unsigned long long gsBase;
    unsigned long long ds;
    unsigned long long es;
    unsigned long long fs;
    unsigned long long gs;
} km_c_UserRegsStruct_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_UserRegsStruct_t) == 216, "km_c_UserRegsStruct_t size mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r15) == 0, "km_c_UserRegsStruct_t.r15 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r14) == 8, "km_c_UserRegsStruct_t.r14 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r13) == 16, "km_c_UserRegsStruct_t.r13 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r12) == 24, "km_c_UserRegsStruct_t.r12 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rbp) == 32, "km_c_UserRegsStruct_t.rbp offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rbx) == 40, "km_c_UserRegsStruct_t.rbx offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r11) == 48, "km_c_UserRegsStruct_t.r11 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r10) == 56, "km_c_UserRegsStruct_t.r10 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r9) == 64, "km_c_UserRegsStruct_t.r9 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, r8) == 72, "km_c_UserRegsStruct_t.r8 offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rax) == 80, "km_c_UserRegsStruct_t.rax offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rcx) == 88, "km_c_UserRegsStruct_t.rcx offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rdx) == 96, "km_c_UserRegsStruct_t.rdx offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rsi) == 104, "km_c_UserRegsStruct_t.rsi offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rdi) == 112, "km_c_UserRegsStruct_t.rdi offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, origRax) == 120, "km_c_UserRegsStruct_t.origRax offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rip) == 128, "km_c_UserRegsStruct_t.rip offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, cs) == 136, "km_c_UserRegsStruct_t.cs offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, eflags) == 144, "km_c_UserRegsStruct_t.eflags offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, rsp) == 152, "km_c_UserRegsStruct_t.rsp offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, ss) == 160, "km_c_UserRegsStruct_t.ss offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, fsBase) == 168, "km_c_UserRegsStruct_t.fsBase offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, gsBase) == 176, "km_c_UserRegsStruct_t.gsBase offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, ds) == 184, "km_c_UserRegsStruct_t.ds offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, es) == 192, "km_c_UserRegsStruct_t.es offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, fs) == 200, "km_c_UserRegsStruct_t.fs offset mismatch");
_Static_assert(offsetof(km_c_UserRegsStruct_t, gs) == 208, "km_c_UserRegsStruct_t.gs offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    int key;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    unsigned short mode;
    unsigned short pad1;
    unsigned short seq;
    unsigned short pad2;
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

typedef struct km_c_PtraceRseqConfiguration {
    unsigned long long rseqAbiPointer;
    unsigned int rseqAbiSize;
    unsigned int signature;
    unsigned int flags;
    unsigned int pad;
} km_c_PtraceRseqConfiguration_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceRseqConfiguration_t) == 24, "km_c_PtraceRseqConfiguration_t size mismatch");
_Static_assert(offsetof(km_c_PtraceRseqConfiguration_t, rseqAbiPointer) == 0, "km_c_PtraceRseqConfiguration_t.rseqAbiPointer offset mismatch");
_Static_assert(offsetof(km_c_PtraceRseqConfiguration_t, rseqAbiSize) == 8, "km_c_PtraceRseqConfiguration_t.rseqAbiSize offset mismatch");
_Static_assert(offsetof(km_c_PtraceRseqConfiguration_t, signature) == 12, "km_c_PtraceRseqConfiguration_t.signature offset mismatch");
_Static_assert(offsetof(km_c_PtraceRseqConfiguration_t, flags) == 16, "km_c_PtraceRseqConfiguration_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PtraceRseqConfiguration_t, pad) == 20, "km_c_PtraceRseqConfiguration_t.pad offset mismatch");
#endif

typedef struct __attribute__((aligned(8))) km_c_CloneArgs {
    unsigned long long flags;
    unsigned long long pidfd;
    unsigned long long childTid;
    unsigned long long parentTid;
    unsigned long long exitSignal;
    unsigned long long stack;
    unsigned long long stackSize;
    unsigned long long tls;
    unsigned long long setTid;
    unsigned long long setTidSize;
    unsigned long long cgroup;
} km_c_CloneArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CloneArgs_t) == 88, "km_c_CloneArgs_t size mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, flags) == 0, "km_c_CloneArgs_t.flags offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, pidfd) == 8, "km_c_CloneArgs_t.pidfd offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, childTid) == 16, "km_c_CloneArgs_t.childTid offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, parentTid) == 24, "km_c_CloneArgs_t.parentTid offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, exitSignal) == 32, "km_c_CloneArgs_t.exitSignal offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, stack) == 40, "km_c_CloneArgs_t.stack offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, stackSize) == 48, "km_c_CloneArgs_t.stackSize offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, tls) == 56, "km_c_CloneArgs_t.tls offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, setTid) == 64, "km_c_CloneArgs_t.setTid offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, setTidSize) == 72, "km_c_CloneArgs_t.setTidSize offset mismatch");
_Static_assert(offsetof(km_c_CloneArgs_t, cgroup) == 80, "km_c_CloneArgs_t.cgroup offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxGnuB64X8664Getcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB64X8664Setcontext(void* ucp);
void libcUnixLinuxlikeLinuxGnuB64X8664Makecontext(void* ucp, void* func, int32_t argc, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxGnuB64X8664Swapcontext(void* uocp, void* ucp);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_X8664_UNIX_LINUXLIKE_LINUX_GNU_B64_X8664_WRAPPER_H */
