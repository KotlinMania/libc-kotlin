#ifndef LIBC_UNIX_NEWLIB_VITA_UNIX_NEWLIB_VITA_WRAPPER_H
#define LIBC_UNIX_NEWLIB_VITA_UNIX_NEWLIB_VITA_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Msghdr {
    void* msgName;
    uint32_t msgNamelen;
    void* msgIov;
    int32_t msgIovlen;
    void* msgControl;
    uint32_t msgControllen;
    int32_t msgFlags;
} km_c_Msghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msghdr_t) == 48, "km_c_Msghdr_t size mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgName) == 0, "km_c_Msghdr_t.msgName offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgNamelen) == 8, "km_c_Msghdr_t.msgNamelen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIov) == 16, "km_c_Msghdr_t.msgIov offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIovlen) == 24, "km_c_Msghdr_t.msgIovlen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControl) == 32, "km_c_Msghdr_t.msgControl offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControllen) == 40, "km_c_Msghdr_t.msgControllen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgFlags) == 44, "km_c_Msghdr_t.msgFlags offset mismatch");
#endif

typedef struct km_c_SchedParam {
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 4, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 0, "km_c_SchedParam_t.schedPriority offset mismatch");
#endif

int32_t libcUnixNewlibVitaFutimens(int32_t fd, void* times);
int64_t libcUnixNewlibVitaWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixNewlibVitaReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixNewlibVitaSendmsg(int32_t s, void* msg, int32_t flags);
int64_t libcUnixNewlibVitaRecvmsg(int32_t s, void* msg, int32_t flags);
int32_t libcUnixNewlibVitaPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixNewlibVitaPthreadAttrGetschedparam(void* attr, void* param);
int32_t libcUnixNewlibVitaPthreadAttrSetschedparam(void* attr, void* param);
int32_t libcUnixNewlibVitaPthreadAttrGetprocessoridNp(void* attr, void* processorId);
int32_t libcUnixNewlibVitaPthreadAttrSetprocessoridNp(void* attr, int32_t processorId);
int32_t libcUnixNewlibVitaPthreadGetschedparam(uint64_t native, void* policy, void* param);
int32_t libcUnixNewlibVitaPthreadSetschedparam(uint64_t native, int32_t policy, void* param);
int32_t libcUnixNewlibVitaPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixNewlibVitaPthreadCondattrSetclock(void* attr, uint64_t clockId);
int32_t libcUnixNewlibVitaPthreadGetprocessoridNp(void);
int32_t libcUnixNewlibVitaGetentropy(void* buf, uint64_t buflen);
int32_t libcUnixNewlibVitaPipe2(void* fds, int32_t flags);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_NEWLIB_VITA_UNIX_NEWLIB_VITA_WRAPPER_H */
