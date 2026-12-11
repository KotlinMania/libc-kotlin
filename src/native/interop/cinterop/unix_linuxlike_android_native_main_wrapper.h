#ifndef LIBC_UNIX_LINUXLIKE_ANDROID_NATIVE_MAIN_UNIX_LINUXLIKE_ANDROID_NATIVE_MAIN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_ANDROID_NATIVE_MAIN_UNIX_LINUXLIKE_ANDROID_NATIVE_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcUnixLinuxlikeAndroidNativeMainExternIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidNativeMainExternLibcCurrentSigrtmax(void);
int32_t libcUnixLinuxlikeAndroidNativeMainExternLibcCurrentSigrtmin(void);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSemDestroy(void* sem);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFdatasync(int32_t fd);
int32_t libcUnixLinuxlikeAndroidNativeMainExternMincore(void* addr, uint64_t len, void* vec);
int32_t libcUnixLinuxlikeAndroidNativeMainExternClockGetres(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternClockGettime(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternClockSettime(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetitimer(int32_t which, void* currValue);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixLinuxlikeAndroidNativeMainExternDirfd(void* dirp);
void* libcUnixLinuxlikeAndroidNativeMainExternMemalign(uint64_t align, uint64_t size);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSetgroups(uint64_t ngroups, void* ptr);
int32_t libcUnixLinuxlikeAndroidNativeMainExternPipe2(void* fds, int32_t flags);
int32_t libcUnixLinuxlikeAndroidNativeMainExternStatfs(const char* path, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFstatfs(int32_t fd, void* buf);
void* libcUnixLinuxlikeAndroidNativeMainExternMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcUnixLinuxlikeAndroidNativeMainExternPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFutimens(int32_t fd, void* times);
int32_t libcUnixLinuxlikeAndroidNativeMainExternUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
void* libcUnixLinuxlikeAndroidNativeMainExternDuplocale(void* base);
void libcUnixLinuxlikeAndroidNativeMainExternFreelocale(void* loc);
void* libcUnixLinuxlikeAndroidNativeMainExternNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixLinuxlikeAndroidNativeMainExternUselocale(void* loc);
int32_t libcUnixLinuxlikeAndroidNativeMainExternMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcUnixLinuxlikeAndroidNativeMainExternPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeAndroidNativeMainExternClearenv(void);
int32_t libcUnixLinuxlikeAndroidNativeMainExternWaitid(int32_t idtype, uint32_t id, void* infop, int32_t options);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetresuid(void* ruid, void* euid, void* suid);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixLinuxlikeAndroidNativeMainExternAcct(const char* filename);
int32_t libcUnixLinuxlikeAndroidNativeMainExternBrk(void* addr);
void* libcUnixLinuxlikeAndroidNativeMainExternSbrk(int64_t increment);
int32_t libcUnixLinuxlikeAndroidNativeMainExternVfork(void);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcUnixLinuxlikeAndroidNativeMainExternWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixLinuxlikeAndroidNativeMainExternLoginTty(int32_t fd);
int32_t libcUnixLinuxlikeAndroidNativeMainExternExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetifaddrs(void* ifap);
void libcUnixLinuxlikeAndroidNativeMainExternFreeifaddrs(void* ifa);
int32_t libcUnixLinuxlikeAndroidNativeMainExternBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixLinuxlikeAndroidNativeMainExternWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixLinuxlikeAndroidNativeMainExternReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixLinuxlikeAndroidNativeMainExternSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixLinuxlikeAndroidNativeMainExternRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixLinuxlikeAndroidNativeMainExternUname(void* buf);
char* libcUnixLinuxlikeAndroidNativeMainExternStrchrnul(const char* s, int32_t c);
uint64_t libcUnixLinuxlikeAndroidNativeMainExternStrftime(char* s, uint64_t max, const char* format, void* tm);
uint64_t libcUnixLinuxlikeAndroidNativeMainExternStrftimeL(char* s, uint64_t max, const char* format, void* tm, void* locale);
char* libcUnixLinuxlikeAndroidNativeMainExternStrptime(const char* s, const char* format, void* tm);
int32_t libcUnixLinuxlikeAndroidNativeMainExternMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixLinuxlikeAndroidNativeMainExternMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetdomainname(char* name, uint64_t len);
int32_t libcUnixLinuxlikeAndroidNativeMainExternSetdomainname(const char* name, uint64_t len);
void* libcUnixLinuxlikeAndroidNativeMainExternIfNameindex(void);
void libcUnixLinuxlikeAndroidNativeMainExternIfFreenameindex(void* ptr);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeAndroidNativeMainExternGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFstatfs64(int32_t fd, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternStatvfs64(const char* path, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFstatvfs64(int32_t fd, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternStatfs64(const char* path, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternCreat64(const char* path, uint32_t mode);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFstat64(int32_t fildes, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFstatat64(int32_t dirfd, const char* pathname, void* buf, int32_t flags);
int32_t libcUnixLinuxlikeAndroidNativeMainExternFtruncate64(int32_t fd, int64_t length);
int64_t libcUnixLinuxlikeAndroidNativeMainExternLseek64(int32_t fd, int64_t offset, int32_t whence);
int32_t libcUnixLinuxlikeAndroidNativeMainExternLstat64(const char* path, void* buf);
void* libcUnixLinuxlikeAndroidNativeMainExternMmap64(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
int32_t libcUnixLinuxlikeAndroidNativeMainExternOpen64(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidNativeMainExternOpenat64(int32_t fd, const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidNativeMainExternPosixFadvise64(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int64_t libcUnixLinuxlikeAndroidNativeMainExternPread64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixLinuxlikeAndroidNativeMainExternPwrite64(int32_t fd, void* buf, uint64_t count, int64_t offset);
void* libcUnixLinuxlikeAndroidNativeMainExternReaddir64(void* dirp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternReaddir64R(void* dirp, void* entry, void* result);
int32_t libcUnixLinuxlikeAndroidNativeMainExternStat64(const char* path, void* buf);
int32_t libcUnixLinuxlikeAndroidNativeMainExternTruncate64(const char* path, int64_t length);
int64_t libcUnixLinuxlikeAndroidNativeMainExternPreadv64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikeAndroidNativeMainExternPwritev64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeAndroidNativeMainExternForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeAndroidNativeMainExternStatx(int32_t dirfd, const char* pathname, int32_t flags, uint32_t mask, void* statxbuf);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_ANDROID_NATIVE_MAIN_UNIX_LINUXLIKE_ANDROID_NATIVE_MAIN_WRAPPER_H */
