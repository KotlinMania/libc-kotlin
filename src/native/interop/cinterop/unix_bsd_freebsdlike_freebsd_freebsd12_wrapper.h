#ifndef LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD12_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD12_WRAPPER_H
#define LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD12_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD12_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_KvmPage {
    uint32_t version;
    uint64_t paddr;
    uint64_t kmapVaddr;
    uint64_t dmapVaddr;
    uint8_t prot;
    uint64_t offset;
    uint64_t len;
} km_c_KvmPage_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_KvmPage_t) == 56, "km_c_KvmPage_t size mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, version) == 0, "km_c_KvmPage_t.version offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, paddr) == 8, "km_c_KvmPage_t.paddr offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kmapVaddr) == 16, "km_c_KvmPage_t.kmapVaddr offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, dmapVaddr) == 24, "km_c_KvmPage_t.dmapVaddr offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, prot) == 32, "km_c_KvmPage_t.prot offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, offset) == 40, "km_c_KvmPage_t.offset offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, len) == 48, "km_c_KvmPage_t.len offset mismatch");
#endif

void libcUnixBsdFreebsdlikeFreebsdFreebsd12Setgrent(void);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd12Mprotect(void* addr, uint64_t len, int32_t prot);
void libcUnixBsdFreebsdlikeFreebsdFreebsd12Freelocale(void* loc);
int64_t libcUnixBsdFreebsdlikeFreebsdFreebsd12Msgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
char* libcUnixBsdFreebsdlikeFreebsdFreebsd12Dirname(char* path);
char* libcUnixBsdFreebsdlikeFreebsdFreebsd12Basename(char* path);
void libcUnixBsdFreebsdlikeFreebsdFreebsd12QsortR(void* base, uint64_t num, uint64_t size, void* arg, void* compar);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD12_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD12_WRAPPER_H */
