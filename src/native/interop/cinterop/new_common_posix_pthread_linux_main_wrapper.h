#ifndef LIBC_NEW_COMMON_POSIX_PTHREAD_LINUX_MAIN_NEW_COMMON_POSIX_PTHREAD_LINUX_MAIN_WRAPPER_H
#define LIBC_NEW_COMMON_POSIX_PTHREAD_LINUX_MAIN_NEW_COMMON_POSIX_PTHREAD_LINUX_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetinheritsched(void* attr, void* inheritsched);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetschedparam(void* attr, void* param);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetschedpolicy(void* attr, void* policy);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetinheritsched(void* attr, int32_t inheritsched);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetschedparam(void* attr, void* param);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetschedpolicy(void* attr, int32_t policy);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadAttrSetstack(void* attr, void* stackaddr, uint64_t stacksize);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierDestroy(void* barrier);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierWait(void* barrier);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrDestroy(void* attr);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrGetpshared(void* attr, void* shared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrInit(void* attr);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadBarrierattrSetpshared(void* attr, int32_t shared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadCancel(uint64_t thread);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadGetcpuclockid(uint64_t thread, void* clkId);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadGetschedparam(uint64_t native, void* policy, void* param);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadKill(uint64_t thread, int32_t sig);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexConsistent(void* mutex);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetprotocol(void* attr, void* protocol);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrGetrobust(void* attr, void* robustness);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetprotocol(void* attr, int32_t protocol);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadMutexattrSetrobust(void* attr, int32_t robustness);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadRwlockattrSetpshared(void* attr, int32_t val);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadOnce(void* control, void* routine);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSetschedparam(uint64_t native, int32_t policy, void* param);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSetschedprio(uint64_t native, int32_t priority);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSigmask(int32_t how, void* set, void* oldset);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSpinDestroy(void* lock);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSpinLock(void* lock);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSpinTrylock(void* lock);
int32_t libcNewCommonPosixPthreadLinuxMainExternPthreadSpinUnlock(void* lock);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_COMMON_POSIX_PTHREAD_LINUX_MAIN_NEW_COMMON_POSIX_PTHREAD_LINUX_MAIN_WRAPPER_H */
