#ifndef LIBC_NEW_BIONICLIBC_SYS_SOCKET_NEW_BIONICLIBC_SYS_SOCKET_WRAPPER_H
#define LIBC_NEW_BIONICLIBC_SYS_SOCKET_NEW_BIONICLIBC_SYS_SOCKET_WRAPPER_H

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
    uint64_t msgIovlen;
    void* msgControl;
    uint64_t msgControllen;
    int32_t msgFlags;
} km_c_Msghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msghdr_t) == 56, "km_c_Msghdr_t size mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgName) == 0, "km_c_Msghdr_t.msgName offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgNamelen) == 8, "km_c_Msghdr_t.msgNamelen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIov) == 16, "km_c_Msghdr_t.msgIov offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIovlen) == 24, "km_c_Msghdr_t.msgIovlen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControl) == 32, "km_c_Msghdr_t.msgControl offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControllen) == 40, "km_c_Msghdr_t.msgControllen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgFlags) == 48, "km_c_Msghdr_t.msgFlags offset mismatch");
#endif

typedef struct km_c_Cmsghdr {
    uint64_t cmsgLen;
    int32_t cmsgLevel;
    int32_t cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 16, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 8, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 12, "km_c_Cmsghdr_t.cmsgType offset mismatch");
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
