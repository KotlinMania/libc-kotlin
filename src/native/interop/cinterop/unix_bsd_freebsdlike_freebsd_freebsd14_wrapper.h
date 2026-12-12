#ifndef LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD14_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD14_WRAPPER_H
#define LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD14_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD14_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_KvmPage {
    uint32_t kpVersion;
    uint64_t kpPaddr;
    uint64_t kpKmapVaddr;
    uint64_t kpDmapVaddr;
    uint8_t kpProt;
    int64_t kpOffset;
    uint64_t kpLen;
} km_c_KvmPage_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_KvmPage_t) == 56, "km_c_KvmPage_t size mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpVersion) == 0, "km_c_KvmPage_t.kpVersion offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpPaddr) == 8, "km_c_KvmPage_t.kpPaddr offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpKmapVaddr) == 16, "km_c_KvmPage_t.kpKmapVaddr offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpDmapVaddr) == 24, "km_c_KvmPage_t.kpDmapVaddr offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpProt) == 32, "km_c_KvmPage_t.kpProt offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpOffset) == 40, "km_c_KvmPage_t.kpOffset offset mismatch");
_Static_assert(offsetof(km_c_KvmPage_t, kpLen) == 48, "km_c_KvmPage_t.kpLen offset mismatch");
#endif

void libcUnixBsdFreebsdlikeFreebsdFreebsd14Setgrent(void);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd14Mprotect(void* addr, uint64_t len, int32_t prot);
void libcUnixBsdFreebsdlikeFreebsdFreebsd14Freelocale(void* loc);
int64_t libcUnixBsdFreebsdlikeFreebsdFreebsd14Msgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetGetdomain(int32_t level, int32_t which, int64_t id, uint64_t setsize, void* mask, void* policy);
int32_t libcUnixBsdFreebsdlikeFreebsdFreebsd14CpusetSetdomain(int32_t level, int32_t which, int64_t id, uint64_t setsize, void* mask, int32_t policy);
char* libcUnixBsdFreebsdlikeFreebsdFreebsd14Dirname(char* path);
char* libcUnixBsdFreebsdlikeFreebsdFreebsd14Basename(char* path);
void libcUnixBsdFreebsdlikeFreebsdFreebsd14QsortR(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
int64_t libcUnixBsdFreebsdlikeFreebsdFreebsd14KvmKerndisp(void* kd);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD14_UNIX_BSD_FREEBSDLIKE_FREEBSD_FREEBSD14_WRAPPER_H */
