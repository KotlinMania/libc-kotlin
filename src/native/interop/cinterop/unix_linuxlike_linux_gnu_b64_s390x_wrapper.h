#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_S390X_UNIX_LINUXLIKE_LINUX_GNU_B64_S390X_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_S390X_UNIX_LINUXLIKE_LINUX_GNU_B64_S390X_WRAPPER_H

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

typedef struct km_c_PswT {
    uint64_t mask;
    uint64_t addr;
} km_c_PswT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PswT_t) == 16, "km_c_PswT_t size mismatch");
_Static_assert(offsetof(km_c_PswT_t, mask) == 0, "km_c_PswT_t.mask offset mismatch");
_Static_assert(offsetof(km_c_PswT_t, addr) == 8, "km_c_PswT_t.addr offset mismatch");
#endif

typedef struct km_c_FpregT {
    double d;
} km_c_FpregT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FpregT_t) == 8, "km_c_FpregT_t size mismatch");
_Static_assert(offsetof(km_c_FpregT_t, d) == 0, "km_c_FpregT_t.d offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxGnuB64S390xSysctl(void* name, int32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixLinuxlikeLinuxGnuB64S390xGetcontext(void* ucp);
int32_t libcUnixLinuxlikeLinuxGnuB64S390xSetcontext(void* ucp);
void libcUnixLinuxlikeLinuxGnuB64S390xMakecontext(void* ucp, void* func, int32_t argc, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxGnuB64S390xSwapcontext(void* uocp, void* ucp);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_S390X_UNIX_LINUXLIKE_LINUX_GNU_B64_S390X_WRAPPER_H */
