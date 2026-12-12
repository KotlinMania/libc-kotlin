#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_SPARC64_UNIX_LINUXLIKE_LINUX_GNU_B64_SPARC64_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_SPARC64_UNIX_LINUXLIKE_LINUX_GNU_B64_SPARC64_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Flock {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 32, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 0, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 2, "km_c_Flock_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 8, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 16, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 24, "km_c_Flock_t.lPid offset mismatch");
#endif

typedef struct km_c_Flock64 {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
    int16_t reserved;
} km_c_Flock64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock64_t) == 32, "km_c_Flock64_t size mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lType) == 0, "km_c_Flock64_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lWhence) == 2, "km_c_Flock64_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lStart) == 8, "km_c_Flock64_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lLen) == 16, "km_c_Flock64_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lPid) == 24, "km_c_Flock64_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, reserved) == 28, "km_c_Flock64_t.reserved offset mismatch");
#endif

typedef struct km_c_StackT {
    void* ssSp;
    int32_t ssFlags;
    uint64_t ssSize;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 24, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 8, "km_c_StackT_t.ssFlags offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 16, "km_c_StackT_t.ssSize offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    int32_t key;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
    uint16_t pad0;
    uint16_t seq;
    uint64_t unused1;
    uint64_t unused2;
} km_c_IpcPerm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IpcPerm_t) == 48, "km_c_IpcPerm_t size mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, key) == 0, "km_c_IpcPerm_t.key offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, uid) == 4, "km_c_IpcPerm_t.uid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, gid) == 8, "km_c_IpcPerm_t.gid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cuid) == 12, "km_c_IpcPerm_t.cuid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cgid) == 16, "km_c_IpcPerm_t.cgid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, mode) == 20, "km_c_IpcPerm_t.mode offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, pad0) == 24, "km_c_IpcPerm_t.pad0 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 26, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused1) == 32, "km_c_IpcPerm_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused2) == 40, "km_c_IpcPerm_t.unused2 offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxGnuB64Sparc64Sysctl(void* name, int32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B64_SPARC64_UNIX_LINUXLIKE_LINUX_GNU_B64_SPARC64_WRAPPER_H */
