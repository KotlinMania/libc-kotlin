#ifndef LIBC_UNIX_AIX_POWERPC64_UNIX_AIX_POWERPC64_WRAPPER_H
#define LIBC_UNIX_AIX_POWERPC64_UNIX_AIX_POWERPC64_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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
