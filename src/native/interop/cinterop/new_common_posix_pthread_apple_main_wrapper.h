#ifndef LIBC_NEW_COMMON_POSIX_PTHREAD_APPLE_MAIN_NEW_COMMON_POSIX_PTHREAD_APPLE_MAIN_WRAPPER_H
#define LIBC_NEW_COMMON_POSIX_PTHREAD_APPLE_MAIN_NEW_COMMON_POSIX_PTHREAD_APPLE_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetinheritsched(void* attr, void* inheritsched);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetschedparam(void* attr, void* param);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetschedpolicy(void* attr, void* policy);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetinheritsched(void* attr, int32_t inheritsched);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetschedparam(void* attr, void* param);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetschedpolicy(void* attr, int32_t policy);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadAttrSetstack(void* attr, void* stackaddr, uint64_t stacksize);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierDestroy(void* barrier);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierWait(void* barrier);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrDestroy(void* attr);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrGetpshared(void* attr, void* shared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrInit(void* attr);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadBarrierattrSetpshared(void* attr, int32_t shared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadCancel(void* thread);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadCondattrSetclock(void* attr, uint32_t clockId);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadGetcpuclockid(void* thread, void* clkId);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadGetschedparam(void* native, void* policy, void* param);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadKill(void* thread, int32_t sig);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexConsistent(void* mutex);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetprotocol(void* attr, void* protocol);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrGetrobust(void* attr, void* robustness);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetprotocol(void* attr, int32_t protocol);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadMutexattrSetrobust(void* attr, int32_t robustness);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadRwlockattrSetpshared(void* attr, int32_t val);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadOnce(void* control, void* routine);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSetschedparam(void* native, int32_t policy, void* param);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSetschedprio(void* native, int32_t priority);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSigmask(int32_t how, void* set, void* oldset);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSpinDestroy(void* lock);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSpinLock(void* lock);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSpinTrylock(void* lock);
int32_t libcNewCommonPosixPthreadAppleMainExternPthreadSpinUnlock(void* lock);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_COMMON_POSIX_PTHREAD_APPLE_MAIN_NEW_COMMON_POSIX_PTHREAD_APPLE_MAIN_WRAPPER_H */
