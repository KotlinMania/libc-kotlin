#ifndef LIBC_NEW_COMMON_LINUXLIKE_PTHREAD_ANDROID_NATIVE_MAIN_NEW_COMMON_LINUXLIKE_PTHREAD_ANDROID_NATIVE_MAIN_WRAPPER_H
#define LIBC_NEW_COMMON_LINUXLIKE_PTHREAD_ANDROID_NATIVE_MAIN_NEW_COMMON_LINUXLIKE_PTHREAD_ANDROID_NATIVE_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcNewCommonLinuxlikePthreadAndroidNativeMainExternPthreadGetattrNp(int64_t native, void* attr);
int32_t libcNewCommonLinuxlikePthreadAndroidNativeMainExternPthreadSetnameNp(int64_t thread, const char* name);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_COMMON_LINUXLIKE_PTHREAD_ANDROID_NATIVE_MAIN_NEW_COMMON_LINUXLIKE_PTHREAD_ANDROID_NATIVE_MAIN_WRAPPER_H */
