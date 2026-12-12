#ifndef LIBC_UNIX_NUTTX_UNIX_NUTTX_WRAPPER_H
#define LIBC_UNIX_NUTTX_UNIX_NUTTX_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_DlInfo {
    void* dliFname;
    void* dliFbase;
    void* dliSname;
    void* dliSaddr;
} km_c_DlInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DlInfo_t) == 32, "km_c_DlInfo_t size mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliFname) == 0, "km_c_DlInfo_t.dliFname offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliFbase) == 8, "km_c_DlInfo_t.dliFbase offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliSname) == 16, "km_c_DlInfo_t.dliSname offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliSaddr) == 24, "km_c_DlInfo_t.dliSaddr offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

void* libcUnixNuttxErrno(void);
int32_t libcUnixNuttxBind(int32_t sockfd, void* addr, uint32_t addrlen);
int32_t libcUnixNuttxIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixNuttxDirfd(void* dirp);
int32_t libcUnixNuttxRecvfrom(int32_t sockfd, void* buf, uint64_t len, int32_t flags, void* srcAddr, void* addrlen);
int32_t libcUnixNuttxPthreadCreate(void* thread, void* attr, void* startRoutine, void* arg);
int32_t libcUnixNuttxClockGettime(int32_t clockid, void* tp);
int32_t libcUnixNuttxFutimens(int32_t fd, void* times);
int32_t libcUnixNuttxPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixNuttxPthreadSetnameNp(int32_t thread, const char* name);
int32_t libcUnixNuttxPthreadGetnameNp(int32_t thread, char* name, uint64_t len);
int64_t libcUnixNuttxGetrandom(void* buf, uint64_t buflen, uint32_t flags);
uint32_t libcUnixNuttxArc4random(void);
void libcUnixNuttxArc4randomBuf(void* bytes, uint64_t nbytes);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_NUTTX_UNIX_NUTTX_WRAPPER_H */
