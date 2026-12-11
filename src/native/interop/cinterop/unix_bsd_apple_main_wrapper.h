#ifndef LIBC_UNIX_BSD_APPLE_MAIN_UNIX_BSD_APPLE_MAIN_WRAPPER_H
#define LIBC_UNIX_BSD_APPLE_MAIN_UNIX_BSD_APPLE_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcUnixBsdAppleMainExternGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixBsdAppleMainExternSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixBsdAppleMainExternStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixBsdAppleMainExternAbs(int32_t i);
int64_t libcUnixBsdAppleMainExternLabs(int64_t i);
int32_t libcUnixBsdAppleMainExternRand(void);
void libcUnixBsdAppleMainExternSrand(uint32_t seed);
int32_t libcUnixBsdAppleMainExternGetifaddrs(void* ifap);
void libcUnixBsdAppleMainExternFreeifaddrs(void* ifa);
int32_t libcUnixBsdAppleMainExternSetgroups(int32_t ngroups, void* ptr);
int32_t libcUnixBsdAppleMainExternSetlogin(const char* name);
int32_t libcUnixBsdAppleMainExternIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdAppleMainExternKqueue(void);
int32_t libcUnixBsdAppleMainExternUnmount(const char* target, int32_t arg);
int32_t libcUnixBsdAppleMainExternSyscall(int32_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdAppleMainExternGetpwent(void);
void libcUnixBsdAppleMainExternSetpwent(void);
void libcUnixBsdAppleMainExternEndpwent(void);
void libcUnixBsdAppleMainExternEndgrent(void);
void* libcUnixBsdAppleMainExternGetgrent(void);
const char* libcUnixBsdAppleMainExternGetprogname(void);
void libcUnixBsdAppleMainExternSetprogname(const char* name);
int32_t libcUnixBsdAppleMainExternGetloadavg(void* loadavg, int32_t nelem);
void* libcUnixBsdAppleMainExternIfNameindex(void);
void libcUnixBsdAppleMainExternIfFreenameindex(void* ptr);
int32_t libcUnixBsdAppleMainExternGetpeereid(int32_t arg0Socket, void* euid, void* egid);
int32_t libcUnixBsdAppleMainExternGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixBsdAppleMainExternGlobfree(void* pglob);
int32_t libcUnixBsdAppleMainExternPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixBsdAppleMainExternShmUnlink(const char* name);
void libcUnixBsdAppleMainExternSeekdir(void* dirp, int64_t loc);
int64_t libcUnixBsdAppleMainExternTelldir(void* dirp);
int32_t libcUnixBsdAppleMainExternMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixBsdAppleMainExternMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixBsdAppleMainExternRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcUnixBsdAppleMainExternMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixBsdAppleMainExternFutimes(int32_t fd, void* times);
char* libcUnixBsdAppleMainExternNlLanginfo(int32_t item);
int32_t libcUnixBsdAppleMainExternBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixBsdAppleMainExternWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixBsdAppleMainExternReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixBsdAppleMainExternSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixBsdAppleMainExternRecvmsg(int32_t fd, void* msg, int32_t flags);
void libcUnixBsdAppleMainExternSync(void);
int32_t libcUnixBsdAppleMainExternGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdAppleMainExternSigaltstack(void* ss, void* oss);
int32_t libcUnixBsdAppleMainExternSigsuspend(void* mask);
int32_t libcUnixBsdAppleMainExternSemClose(void* sem);
int32_t libcUnixBsdAppleMainExternGetdtablesize(void);
int32_t libcUnixBsdAppleMainExternGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdAppleMainExternPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcUnixBsdAppleMainExternSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdAppleMainExternGetgrnam(const char* name);
int32_t libcUnixBsdAppleMainExternPthreadCancel(void* thread);
int32_t libcUnixBsdAppleMainExternPthreadKill(void* thread, int32_t sig);
int32_t libcUnixBsdAppleMainExternSchedGetPriorityMin(int32_t policy);
int32_t libcUnixBsdAppleMainExternSchedGetPriorityMax(int32_t policy);
int32_t libcUnixBsdAppleMainExternSemUnlink(const char* name);
int32_t libcUnixBsdAppleMainExternGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdAppleMainExternGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdAppleMainExternSigwait(void* set, void* sig);
int32_t libcUnixBsdAppleMainExternPthreadAtfork(void* prepare, void* parent, void* child);
void* libcUnixBsdAppleMainExternGetgrgid(uint32_t gid);
void* libcUnixBsdAppleMainExternPopen(const char* command, const char* mode);
int32_t libcUnixBsdAppleMainExternFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixBsdAppleMainExternPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixBsdAppleMainExternAcct(const char* filename);
int32_t libcUnixBsdAppleMainExternWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixBsdAppleMainExternGetitimer(int32_t which, void* currValue);
int32_t libcUnixBsdAppleMainExternSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixBsdAppleMainExternRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixBsdAppleMainExternRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixBsdAppleMainExternRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixBsdAppleMainExternRegfree(void* preg);
uint32_t libcUnixBsdAppleMainExternArc4random(void);
void libcUnixBsdAppleMainExternArc4randomBuf(void* buf, uint64_t size);
uint32_t libcUnixBsdAppleMainExternArc4randomUniform(uint32_t l);
double libcUnixBsdAppleMainExternDrand48(void);
double libcUnixBsdAppleMainExternErand48(void* xseed);
int64_t libcUnixBsdAppleMainExternLrand48(void);
int64_t libcUnixBsdAppleMainExternNrand48(void* xseed);
int64_t libcUnixBsdAppleMainExternMrand48(void);
int64_t libcUnixBsdAppleMainExternJrand48(void* xseed);
void libcUnixBsdAppleMainExternSrand48(int64_t seed);
void* libcUnixBsdAppleMainExternSeed48(void* xseed);
void libcUnixBsdAppleMainExternLcong48(void* p);
int32_t libcUnixBsdAppleMainExternGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
uint64_t libcUnixBsdAppleMainExternStrftime(char* buf, uint64_t maxsize, const char* format, void* timeptr);
uint64_t libcUnixBsdAppleMainExternStrftimeL(char* buf, uint64_t maxsize, const char* format, void* timeptr, void* locale);
char* libcUnixBsdAppleMainExternDevname(int32_t dev, uint16_t modeT);
int32_t libcUnixBsdAppleMainExternIssetugid(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_APPLE_MAIN_UNIX_BSD_APPLE_MAIN_WRAPPER_H */
