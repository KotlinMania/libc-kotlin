#ifndef LIBC_UNIX_LINUXLIKE_ANDROID_B32_UNIX_LINUXLIKE_ANDROID_B32_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_ANDROID_B32_UNIX_LINUXLIKE_ANDROID_B32_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Rlimit64 {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit64_t) == 16, "km_c_Rlimit64_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimCur) == 0, "km_c_Rlimit64_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit64_t, rlimMax) == 8, "km_c_Rlimit64_t.rlimMax offset mismatch");
#endif

typedef struct km_c_Statvfs64 {
    uint64_t fBsize;
    uint64_t fFrsize;
    uint64_t fBlocks;
    uint64_t fBfree;
    uint64_t fBavail;
    uint64_t fFiles;
    uint64_t fFfree;
    uint64_t fFavail;
    uint64_t fFsid;
    uint64_t fFlag;
    uint64_t fNamemax;
} km_c_Statvfs64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Statvfs64_t) == 88, "km_c_Statvfs64_t size mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fBsize) == 0, "km_c_Statvfs64_t.fBsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fFrsize) == 8, "km_c_Statvfs64_t.fFrsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fBlocks) == 16, "km_c_Statvfs64_t.fBlocks offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fBfree) == 24, "km_c_Statvfs64_t.fBfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fBavail) == 32, "km_c_Statvfs64_t.fBavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fFiles) == 40, "km_c_Statvfs64_t.fFiles offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fFfree) == 48, "km_c_Statvfs64_t.fFfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fFavail) == 56, "km_c_Statvfs64_t.fFavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fFsid) == 64, "km_c_Statvfs64_t.fFsid offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fFlag) == 72, "km_c_Statvfs64_t.fFlag offset mismatch");
_Static_assert(offsetof(km_c_Statvfs64_t, fNamemax) == 80, "km_c_Statvfs64_t.fNamemax offset mismatch");
#endif

typedef struct km_c_PthreadAttrT {
    uint32_t flags;
    void* stackBase;
    uint64_t stackSize;
    uint64_t guardSize;
    int32_t schedPolicy;
    int32_t schedPriority;
} km_c_PthreadAttrT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadAttrT_t) == 40, "km_c_PthreadAttrT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, flags) == 0, "km_c_PthreadAttrT_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, stackBase) == 8, "km_c_PthreadAttrT_t.stackBase offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, stackSize) == 16, "km_c_PthreadAttrT_t.stackSize offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, guardSize) == 24, "km_c_PthreadAttrT_t.guardSize offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, schedPolicy) == 32, "km_c_PthreadAttrT_t.schedPolicy offset mismatch");
_Static_assert(offsetof(km_c_PthreadAttrT_t, schedPriority) == 36, "km_c_PthreadAttrT_t.schedPriority offset mismatch");
#endif

typedef struct km_c_PthreadMutexT {
    int32_t value;
} km_c_PthreadMutexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexT_t) == 4, "km_c_PthreadMutexT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, value) == 0, "km_c_PthreadMutexT_t.value offset mismatch");
#endif

typedef struct km_c_PthreadCondT {
    int32_t value;
} km_c_PthreadCondT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadCondT_t) == 4, "km_c_PthreadCondT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadCondT_t, value) == 0, "km_c_PthreadCondT_t.value offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    uint32_t pwUid;
    uint32_t pwGid;
    void* pwDir;
    void* pwShell;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 40, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 24, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 32, "km_c_Passwd_t.pwShell offset mismatch");
#endif

int64_t libcUnixLinuxlikeAndroidB32Timegm64(void* tm);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_ANDROID_B32_UNIX_LINUXLIKE_ANDROID_B32_WRAPPER_H */
