#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_WRAPPER_H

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

typedef struct km_c_IpcPerm {
    int32_t key;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
    uint32_t seq;
    uint32_t pad1;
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
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 24, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, pad1) == 28, "km_c_IpcPerm_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused1) == 32, "km_c_IpcPerm_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused2) == 40, "km_c_IpcPerm_t.unused2 offset mismatch");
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

typedef struct __attribute__((aligned(8))) km_c_CloneArgs {
    uint64_t flags;
    uint64_t pidfd;
    uint64_t childTid;
    uint64_t parentTid;
    uint64_t exitSignal;
    uint64_t stack;
    uint64_t stackSize;
    uint64_t tls;
    uint64_t setTid;
    uint64_t setTidSize;
    uint64_t cgroup;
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

int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl(void* name, int32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext(void* oucp, void* ucp);
void libcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext(void* ucp, void* func, int32_t argc, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_WRAPPER_H */
