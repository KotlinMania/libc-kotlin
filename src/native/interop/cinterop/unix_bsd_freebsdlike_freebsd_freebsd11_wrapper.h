#ifndef LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD11_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD11_WRAPPER_H
#define LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD11_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD11_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Kevent {
    uint64_t ident;
    int16_t filter;
    uint16_t flags;
    uint32_t fflags;
    int64_t data;
    void* udata;
} km_c_Kevent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Kevent_t) == 32, "km_c_Kevent_t size mismatch");
_Static_assert(offsetof(km_c_Kevent_t, ident) == 0, "km_c_Kevent_t.ident offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, filter) == 8, "km_c_Kevent_t.filter offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, flags) == 10, "km_c_Kevent_t.flags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, fflags) == 12, "km_c_Kevent_t.fflags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, data) == 16, "km_c_Kevent_t.data offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, udata) == 24, "km_c_Kevent_t.udata offset mismatch");
#endif

int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd11Setgrent(void);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd11Mprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd11Freelocale(void* loc);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd11Msgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
char* libcUnixBsdFreebsdlikeFreebsdFreebsd11Dirname(const char* path);
char* libcUnixBsdFreebsdlikeFreebsdFreebsd11Basename(const char* path);
void libcUnixBsdFreebsdlikeFreebsdFreebsd11QsortR(void* base, uint64_t num, uint64_t size, void* arg, void* compar);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD11_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD11_WRAPPER_H */
