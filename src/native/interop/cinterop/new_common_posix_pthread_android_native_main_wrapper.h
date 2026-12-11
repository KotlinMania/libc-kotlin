#ifndef LIBC_NEW_COMMON_POSIX_PTHREAD_ANDROID_NATIVE_MAIN_NEW_COMMON_POSIX_PTHREAD_ANDROID_NATIVE_MAIN_WRAPPER_H
#define LIBC_NEW_COMMON_POSIX_PTHREAD_ANDROID_NATIVE_MAIN_NEW_COMMON_POSIX_PTHREAD_ANDROID_NATIVE_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetinheritsched(void* attr, void* inheritsched);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetinheritsched(void* attr, int32_t inheritsched);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadAttrSetstack(void* attr, void* stackaddr, uint64_t stacksize);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierDestroy(void* barrier);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierWait(void* barrier);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrDestroy(void* attr);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrGetpshared(void* attr, void* shared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrInit(void* attr);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadBarrierattrSetpshared(void* attr, int32_t shared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadGetcpuclockid(int64_t thread, void* clkId);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadGetschedparam(int64_t native, void* policy, void* param);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadKill(int64_t thread, int32_t sig);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadRwlockattrSetpshared(void* attr, int32_t val);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSetschedparam(int64_t native, int32_t policy, void* param);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSigmask(int32_t how, void* set, void* oldset);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinDestroy(void* lock);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinLock(void* lock);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinTrylock(void* lock);
int32_t libcNewCommonPosixPthreadAndroidNativeMainExternPthreadSpinUnlock(void* lock);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_COMMON_POSIX_PTHREAD_ANDROID_NATIVE_MAIN_NEW_COMMON_POSIX_PTHREAD_ANDROID_NATIVE_MAIN_WRAPPER_H */
