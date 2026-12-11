#ifndef LIBC_UNIX_LINUXLIKE_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_MAIN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcUnixLinuxlikeLinuxMainExternIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxMainExternLibcCurrentSigrtmax(void);
int32_t libcUnixLinuxlikeLinuxMainExternLibcCurrentSigrtmin(void);
int32_t libcUnixLinuxlikeLinuxMainExternSemDestroy(void* sem);
int32_t libcUnixLinuxlikeLinuxMainExternSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixLinuxlikeLinuxMainExternFdatasync(int32_t fd);
int32_t libcUnixLinuxlikeLinuxMainExternMincore(void* addr, uint64_t len, void* vec);
int32_t libcUnixLinuxlikeLinuxMainExternClockGetres(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeLinuxMainExternClockGettime(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeLinuxMainExternClockSettime(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeLinuxMainExternClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixLinuxlikeLinuxMainExternGetitimer(int32_t which, void* currValue);
int32_t libcUnixLinuxlikeLinuxMainExternSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixLinuxlikeLinuxMainExternDirfd(void* dirp);
void* libcUnixLinuxlikeLinuxMainExternMemalign(uint64_t align, uint64_t size);
int32_t libcUnixLinuxlikeLinuxMainExternSetgroups(uint64_t ngroups, void* ptr);
int32_t libcUnixLinuxlikeLinuxMainExternPipe2(void* fds, int32_t flags);
int32_t libcUnixLinuxlikeLinuxMainExternStatfs(const char* path, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternFstatfs(int32_t fd, void* buf);
void* libcUnixLinuxlikeLinuxMainExternMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcUnixLinuxlikeLinuxMainExternPosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixLinuxlikeLinuxMainExternFutimens(int32_t fd, void* times);
int32_t libcUnixLinuxlikeLinuxMainExternUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
void* libcUnixLinuxlikeLinuxMainExternDuplocale(void* base);
void libcUnixLinuxlikeLinuxMainExternFreelocale(void* loc);
void* libcUnixLinuxlikeLinuxMainExternNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixLinuxlikeLinuxMainExternUselocale(void* loc);
int32_t libcUnixLinuxlikeLinuxMainExternMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcUnixLinuxlikeLinuxMainExternPtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeLinuxMainExternClearenv(void);
int32_t libcUnixLinuxlikeLinuxMainExternWaitid(uint32_t idtype, uint32_t id, void* infop, int32_t options);
int32_t libcUnixLinuxlikeLinuxMainExternGetresuid(void* ruid, void* euid, void* suid);
int32_t libcUnixLinuxlikeLinuxMainExternGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixLinuxlikeLinuxMainExternAcct(const char* filename);
int32_t libcUnixLinuxlikeLinuxMainExternBrk(void* addr);
void* libcUnixLinuxlikeLinuxMainExternSbrk(int64_t increment);
int32_t libcUnixLinuxlikeLinuxMainExternVfork(void);
int32_t libcUnixLinuxlikeLinuxMainExternSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcUnixLinuxlikeLinuxMainExternSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcUnixLinuxlikeLinuxMainExternWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixLinuxlikeLinuxMainExternLoginTty(int32_t fd);
int32_t libcUnixLinuxlikeLinuxMainExternExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixLinuxlikeLinuxMainExternFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixLinuxlikeLinuxMainExternGetifaddrs(void* ifap);
void libcUnixLinuxlikeLinuxMainExternFreeifaddrs(void* ifa);
int32_t libcUnixLinuxlikeLinuxMainExternBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixLinuxlikeLinuxMainExternWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixLinuxlikeLinuxMainExternReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixLinuxlikeLinuxMainExternSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixLinuxlikeLinuxMainExternRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixLinuxlikeLinuxMainExternUname(void* buf);
char* libcUnixLinuxlikeLinuxMainExternStrchrnul(const char* s, int32_t c);
uint64_t libcUnixLinuxlikeLinuxMainExternStrftime(char* s, uint64_t max, const char* format, void* tm);
uint64_t libcUnixLinuxlikeLinuxMainExternStrftimeL(char* s, uint64_t max, const char* format, void* tm, void* locale);
char* libcUnixLinuxlikeLinuxMainExternStrptime(const char* s, const char* format, void* tm);
int32_t libcUnixLinuxlikeLinuxMainExternMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixLinuxlikeLinuxMainExternMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixLinuxlikeLinuxMainExternGetdomainname(char* name, uint64_t len);
int32_t libcUnixLinuxlikeLinuxMainExternSetdomainname(const char* name, uint64_t len);
void* libcUnixLinuxlikeLinuxMainExternIfNameindex(void);
void libcUnixLinuxlikeLinuxMainExternIfFreenameindex(void* ptr);
int32_t libcUnixLinuxlikeLinuxMainExternGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxMainExternGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxMainExternFstatfs64(int32_t fd, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternStatvfs64(const char* path, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternFstatvfs64(int32_t fd, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternStatfs64(const char* path, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternCreat64(const char* path, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxMainExternFstat64(int32_t fildes, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternFstatat64(int32_t dirfd, const char* pathname, void* buf, int32_t flags);
int32_t libcUnixLinuxlikeLinuxMainExternFtruncate64(int32_t fd, int64_t length);
int64_t libcUnixLinuxlikeLinuxMainExternLseek64(int32_t fd, int64_t offset, int32_t whence);
int32_t libcUnixLinuxlikeLinuxMainExternLstat64(const char* path, void* buf);
void* libcUnixLinuxlikeLinuxMainExternMmap64(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
int32_t libcUnixLinuxlikeLinuxMainExternOpen64(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxMainExternOpenat64(int32_t fd, const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxMainExternPosixFadvise64(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int64_t libcUnixLinuxlikeLinuxMainExternPread64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixLinuxlikeLinuxMainExternPwrite64(int32_t fd, void* buf, uint64_t count, int64_t offset);
void* libcUnixLinuxlikeLinuxMainExternReaddir64(void* dirp);
int32_t libcUnixLinuxlikeLinuxMainExternReaddir64R(void* dirp, void* entry, void* result);
int32_t libcUnixLinuxlikeLinuxMainExternStat64(const char* path, void* buf);
int32_t libcUnixLinuxlikeLinuxMainExternTruncate64(const char* path, int64_t length);
int64_t libcUnixLinuxlikeLinuxMainExternPreadv64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikeLinuxMainExternPwritev64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeLinuxMainExternForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeLinuxMainExternOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeLinuxMainExternStatx(int32_t dirfd, const char* pathname, int32_t flags, uint32_t mask, void* statxbuf);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_MAIN_WRAPPER_H */
