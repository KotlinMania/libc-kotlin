#ifndef LIBC_UNIX_BSD_APPLE_B64_UNIX_BSD_APPLE_B64_WRAPPER_H
#define LIBC_UNIX_BSD_APPLE_B64_UNIX_BSD_APPLE_B64_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Timeval32 {
    int32_t tvSec;
    int32_t tvUsec;
} km_c_Timeval32_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval32_t) == 8, "km_c_Timeval32_t size mismatch");
_Static_assert(offsetof(km_c_Timeval32_t, tvSec) == 0, "km_c_Timeval32_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval32_t, tvUsec) == 4, "km_c_Timeval32_t.tvUsec offset mismatch");
#endif

int32_t libcUnixBsdAppleB64Exchangedata(const char* path1, const char* path2, uint32_t options);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_APPLE_B64_UNIX_BSD_APPLE_B64_WRAPPER_H */
