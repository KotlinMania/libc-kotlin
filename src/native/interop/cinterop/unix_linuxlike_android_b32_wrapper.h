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

typedef struct km_c_PthreadMutexT {
    int value;
} km_c_PthreadMutexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PthreadMutexT_t) == 4, "km_c_PthreadMutexT_t size mismatch");
_Static_assert(offsetof(km_c_PthreadMutexT_t, value) == 0, "km_c_PthreadMutexT_t.value offset mismatch");
#endif

typedef struct km_c_PthreadCondT {
    int value;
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
