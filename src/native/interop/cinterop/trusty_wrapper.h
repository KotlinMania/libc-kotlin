#ifndef LIBC_TRUSTY_TRUSTY_WRAPPER_H
#define LIBC_TRUSTY_TRUSTY_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Iovec {
    void* iovBase;
    uint64_t iovLen;
} km_c_Iovec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Iovec_t) == 16, "km_c_Iovec_t size mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovBase) == 0, "km_c_Iovec_t.iovBase offset mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovLen) == 8, "km_c_Iovec_t.iovLen offset mismatch");
#endif

typedef struct km_c_Timespec {
    int64_t tvSec;
    int64_t tvNsec;
} km_c_Timespec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timespec_t) == 16, "km_c_Timespec_t size mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvSec) == 0, "km_c_Timespec_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvNsec) == 8, "km_c_Timespec_t.tvNsec offset mismatch");
#endif

void* libcTrustyCalloc(uint64_t nobj, uint64_t size);
void* libcTrustyMalloc(uint64_t size);
void* libcTrustyRealloc(void* p, uint64_t size);
void libcTrustyFree(void* p);
void* libcTrustyMemalign(uint64_t align, uint64_t size);
int32_t libcTrustyPosixMemalign(void* memptr, uint64_t align, uint64_t size);
int64_t libcTrustyWrite(int32_t fd, void* buf, uint64_t count);
int64_t libcTrustyWritev(int32_t fd, void* iov, int32_t iovcnt);
int32_t libcTrustyClose(int32_t fd);
uint64_t libcTrustyStrlen(const char* cs);
uint64_t libcTrustyGetauxval(uint64_t type);
void* libcTrustyMmap(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
int32_t libcTrustyMunmap(void* addr, uint64_t len);
int32_t libcTrustyClockGettime(int32_t clkId, void* tp);
int32_t libcTrustyNanosleep(void* rqtp, void* rmtp);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_TRUSTY_TRUSTY_WRAPPER_H */
