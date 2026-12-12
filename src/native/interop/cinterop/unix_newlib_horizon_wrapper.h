#ifndef LIBC_UNIX_NEWLIB_HORIZON_UNIX_NEWLIB_HORIZON_WRAPPER_H
#define LIBC_UNIX_NEWLIB_HORIZON_UNIX_NEWLIB_HORIZON_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Hostent {
    void* hName;
    void* hAliases;
    uint16_t hAddrtype;
    uint16_t hLength;
    void* hAddrList;
} km_c_Hostent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Hostent_t) == 32, "km_c_Hostent_t size mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hName) == 0, "km_c_Hostent_t.hName offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAliases) == 8, "km_c_Hostent_t.hAliases offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAddrtype) == 16, "km_c_Hostent_t.hAddrtype offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hLength) == 18, "km_c_Hostent_t.hLength offset mismatch");
_Static_assert(offsetof(km_c_Hostent_t, hAddrList) == 24, "km_c_Hostent_t.hAddrList offset mismatch");
#endif

typedef struct km_c_Pollfd {
    int32_t fd;
    int32_t events;
    int32_t revents;
} km_c_Pollfd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Pollfd_t) == 12, "km_c_Pollfd_t size mismatch");
_Static_assert(offsetof(km_c_Pollfd_t, fd) == 0, "km_c_Pollfd_t.fd offset mismatch");
_Static_assert(offsetof(km_c_Pollfd_t, events) == 4, "km_c_Pollfd_t.events offset mismatch");
_Static_assert(offsetof(km_c_Pollfd_t, revents) == 8, "km_c_Pollfd_t.revents offset mismatch");
#endif

typedef struct km_c_SchedParam {
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 4, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 0, "km_c_SchedParam_t.schedPriority offset mismatch");
#endif

int32_t libcUnixNewlibHorizonPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixNewlibHorizonPthreadAttrGetschedparam(void* attr, void* param);
int32_t libcUnixNewlibHorizonPthreadAttrSetschedparam(void* attr, void* param);
int32_t libcUnixNewlibHorizonPthreadAttrGetprocessoridNp(void* attr, void* processorId);
int32_t libcUnixNewlibHorizonPthreadAttrSetprocessoridNp(void* attr, int32_t processorId);
int32_t libcUnixNewlibHorizonPthreadGetschedparam(uint64_t native, void* policy, void* param);
int32_t libcUnixNewlibHorizonPthreadSetschedparam(uint64_t native, int32_t policy, void* param);
int32_t libcUnixNewlibHorizonPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixNewlibHorizonPthreadCondattrSetclock(void* attr, uint64_t clockId);
int32_t libcUnixNewlibHorizonPthreadGetprocessoridNp(void);
int64_t libcUnixNewlibHorizonGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int64_t libcUnixNewlibHorizonGethostid(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_NEWLIB_HORIZON_UNIX_NEWLIB_HORIZON_WRAPPER_H */
