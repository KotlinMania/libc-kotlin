#ifndef LIBC_NEW_BIONICLIBC_SYS_SOCKET_NEW_BIONICLIBC_SYS_SOCKET_WRAPPER_H
#define LIBC_NEW_BIONICLIBC_SYS_SOCKET_NEW_BIONICLIBC_SYS_SOCKET_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Ucred {
    int32_t pid;
    uint32_t uid;
    uint32_t gid;
} km_c_Ucred_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ucred_t) == 12, "km_c_Ucred_t size mismatch");
_Static_assert(offsetof(km_c_Ucred_t, pid) == 0, "km_c_Ucred_t.pid offset mismatch");
_Static_assert(offsetof(km_c_Ucred_t, uid) == 4, "km_c_Ucred_t.uid offset mismatch");
_Static_assert(offsetof(km_c_Ucred_t, gid) == 8, "km_c_Ucred_t.gid offset mismatch");
#endif

int32_t libcNewBioniclibcSysSocketRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags, void* timeout);
int32_t libcNewBioniclibcSysSocketSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags);
int64_t libcNewBioniclibcSysSocketRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_BIONICLIBC_SYS_SOCKET_NEW_BIONICLIBC_SYS_SOCKET_WRAPPER_H */
