#ifndef LIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_MIPS_MIPS32_UNIX_LINUXLIKE_LINUX_UCLIBC_MIPS_MIPS32_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_MIPS_MIPS32_UNIX_LINUXLIKE_LINUX_UCLIBC_MIPS_MIPS32_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_StackT {
    void* ssSp;
    uint64_t ssSize;
    int32_t ssFlags;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 24, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 8, "km_c_StackT_t.ssSize offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 16, "km_c_StackT_t.ssFlags offset mismatch");
#endif

typedef struct km_c_Glob64T {
    uint64_t glPathc;
    void* glPathv;
    uint64_t glOffs;
    int32_t glFlags;
    void* unused1;
    void* unused2;
    void* unused3;
    void* unused4;
    void* unused5;
} km_c_Glob64T_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Glob64T_t) == 72, "km_c_Glob64T_t size mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glPathc) == 0, "km_c_Glob64T_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glPathv) == 8, "km_c_Glob64T_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glOffs) == 16, "km_c_Glob64T_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, glFlags) == 24, "km_c_Glob64T_t.glFlags offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused1) == 32, "km_c_Glob64T_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused2) == 40, "km_c_Glob64T_t.unused2 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused3) == 48, "km_c_Glob64T_t.unused3 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused4) == 56, "km_c_Glob64T_t.unused4 offset mismatch");
_Static_assert(offsetof(km_c_Glob64T_t, unused5) == 64, "km_c_Glob64T_t.unused5 offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    int32_t key;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
    uint16_t seq;
    uint16_t pad1;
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
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 24, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, pad1) == 26, "km_c_IpcPerm_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused1) == 32, "km_c_IpcPerm_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused2) == 40, "km_c_IpcPerm_t.unused2 offset mismatch");
#endif

typedef struct km_c_Msghdr {
    void* msgName;
    uint32_t msgNamelen;
    void* msgIov;
    int32_t msgIovlen;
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

int32_t libcUnixLinuxlikeLinuxUclibcMipsMips32Sysctl(void* name, int32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixLinuxlikeLinuxUclibcMipsMips32Glob64(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixLinuxlikeLinuxUclibcMipsMips32Globfree64(void* pglob);
int32_t libcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrGetaffinityNp(void* attr, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxUclibcMipsMips32PthreadAttrSetaffinityNp(void* attr, uint64_t cpusetsize, void* cpuset);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_MIPS_MIPS32_UNIX_LINUXLIKE_LINUX_UCLIBC_MIPS_MIPS32_WRAPPER_H */
