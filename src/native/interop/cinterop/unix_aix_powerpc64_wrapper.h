#ifndef LIBC_UNIX_AIX_POWERPC64_UNIX_AIX_POWERPC64_WRAPPER_H
#define LIBC_UNIX_AIX_POWERPC64_UNIX_AIX_POWERPC64_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Flock {
    int16_t lType;
    int16_t lWhence;
    uint32_t lSysid;
    int32_t lPid;
    int32_t lVfs;
    int64_t lStart;
    int64_t lLen;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 32, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 0, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 2, "km_c_Flock_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lSysid) == 4, "km_c_Flock_t.lSysid offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 8, "km_c_Flock_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lVfs) == 12, "km_c_Flock_t.lVfs offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 16, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 24, "km_c_Flock_t.lLen offset mismatch");
#endif

typedef struct km_c_FpregT {
    double d;
} km_c_FpregT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FpregT_t) == 8, "km_c_FpregT_t size mismatch");
_Static_assert(offsetof(km_c_FpregT_t, d) == 0, "km_c_FpregT_t.d offset mismatch");
#endif

uint64_t libcUnixAixPowerpc64Getsystemcfg(int32_t label);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_AIX_POWERPC64_UNIX_AIX_POWERPC64_WRAPPER_H */
