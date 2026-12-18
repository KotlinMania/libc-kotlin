#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_WRAPPER_H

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

int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Sysctl(void* name, int32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Getcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Setcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB64Powerpc64Swapcontext(void* oucp, void* ucp);
void libcUnixLinuxlikeLinuxGnuB64Powerpc64Makecontext(void* ucp, void* func, int32_t argc, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_UNIX_LINUXLIKE_LINUX_GNU_B64_POWERPC64_WRAPPER_H */
