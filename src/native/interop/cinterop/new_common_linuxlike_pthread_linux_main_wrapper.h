#ifndef LIBC_NEW_COMMON_LINUXLIKE_PTHREAD_LINUX_MAIN_NEW_COMMON_LINUXLIKE_PTHREAD_LINUX_MAIN_WRAPPER_H
#define LIBC_NEW_COMMON_LINUXLIKE_PTHREAD_LINUX_MAIN_NEW_COMMON_LINUXLIKE_PTHREAD_LINUX_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetaffinityNp(uint64_t thread, uint64_t cpusetsize, void* cpuset);
int32_t libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetattrNp(uint64_t native, void* attr);
int32_t libcNewCommonLinuxlikePthreadLinuxMainExternPthreadGetnameNp(uint64_t thread, char* name, uint64_t len);
int32_t libcNewCommonLinuxlikePthreadLinuxMainExternPthreadSetaffinityNp(uint64_t thread, uint64_t cpusetsize, void* cpuset);
int32_t libcNewCommonLinuxlikePthreadLinuxMainExternPthreadSetnameNp(uint64_t thread, const char* name);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_COMMON_LINUXLIKE_PTHREAD_LINUX_MAIN_NEW_COMMON_LINUXLIKE_PTHREAD_LINUX_MAIN_WRAPPER_H */
