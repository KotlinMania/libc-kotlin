#ifndef LIBC_NEW_NETBSD_UTMPX_NEW_NETBSD_UTMPX_WRAPPER_H
#define LIBC_NEW_NETBSD_UTMPX_NEW_NETBSD_UTMPX_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_ExitStatus {
    uint16_t eTermination;
    uint16_t eExit;
} km_c_ExitStatus_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ExitStatus_t) == 4, "km_c_ExitStatus_t size mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eTermination) == 0, "km_c_ExitStatus_t.eTermination offset mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eExit) == 2, "km_c_ExitStatus_t.eExit offset mismatch");
#endif

void libcNewNetbsdUtmpxSetutxent(void);
void libcNewNetbsdUtmpxEndutxent(void);
void* libcNewNetbsdUtmpxGetutxent(void);
void* libcNewNetbsdUtmpxGetutxid(void* ut);
void* libcNewNetbsdUtmpxGetutxline(void* ut);
void* libcNewNetbsdUtmpxPututxline(void* ut);
int32_t libcNewNetbsdUtmpxUpdwtmpx(const char* file, void* ut);
void* libcNewNetbsdUtmpxGetlastlogx(const char* fname, uint32_t uid, void* ll);
int32_t libcNewNetbsdUtmpxUpdlastlogx(const char* fname, uint32_t uid, void* ll);
void libcNewNetbsdUtmpxGetutmp(void* ux, void* u);
void libcNewNetbsdUtmpxGetutmpx(void* u, void* ux);
int32_t libcNewNetbsdUtmpxUtmpxname(const char* file);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_NETBSD_UTMPX_NEW_NETBSD_UTMPX_WRAPPER_H */
