#ifndef LIBC_NEW_NETBSD_SYS_TIMEX_NEW_NETBSD_SYS_TIMEX_WRAPPER_H
#define LIBC_NEW_NETBSD_SYS_TIMEX_NEW_NETBSD_SYS_TIMEX_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Timex {
    uint32_t modes;
    int64_t offset;
    int64_t freq;
    int64_t maxerror;
    int64_t esterror;
    int32_t status;
    int64_t constant;
    int64_t precision;
    int64_t tolerance;
    int64_t ppsfreq;
    int64_t jitter;
    int32_t shift;
    int64_t stabil;
    int64_t jitcnt;
    int64_t calcnt;
    int64_t errcnt;
    int64_t stbcnt;
} km_c_Timex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timex_t) == 136, "km_c_Timex_t size mismatch");
_Static_assert(offsetof(km_c_Timex_t, modes) == 0, "km_c_Timex_t.modes offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, offset) == 8, "km_c_Timex_t.offset offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, freq) == 16, "km_c_Timex_t.freq offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, maxerror) == 24, "km_c_Timex_t.maxerror offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, esterror) == 32, "km_c_Timex_t.esterror offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, status) == 40, "km_c_Timex_t.status offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, constant) == 48, "km_c_Timex_t.constant offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, precision) == 56, "km_c_Timex_t.precision offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, tolerance) == 64, "km_c_Timex_t.tolerance offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, ppsfreq) == 72, "km_c_Timex_t.ppsfreq offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, jitter) == 80, "km_c_Timex_t.jitter offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, shift) == 88, "km_c_Timex_t.shift offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, stabil) == 96, "km_c_Timex_t.stabil offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, jitcnt) == 104, "km_c_Timex_t.jitcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, calcnt) == 112, "km_c_Timex_t.calcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, errcnt) == 120, "km_c_Timex_t.errcnt offset mismatch");
_Static_assert(offsetof(km_c_Timex_t, stbcnt) == 128, "km_c_Timex_t.stbcnt offset mismatch");
#endif

int32_t libcNewNetbsdSysTimexNtpGettime(void* buf);
int32_t libcNewNetbsdSysTimexNtpAdjtime(void* buf);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_NETBSD_SYS_TIMEX_NEW_NETBSD_SYS_TIMEX_WRAPPER_H */
