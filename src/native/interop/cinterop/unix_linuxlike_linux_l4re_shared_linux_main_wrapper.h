#ifndef LIBC_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_LINUX_MAIN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_LINUX_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIopl(int32_t level);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIoperm(uint64_t from, uint64_t num, int32_t turnOn);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioRead(void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioWrite(void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioError(void* aiocbp);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioReturn(void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetloadavg(void* loadavg, int32_t nelem);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternProcessVmReadv(int32_t pid, void* localIov, uint64_t liovcnt, void* remoteIov, uint64_t riovcnt, uint64_t flags);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternProcessVmWritev(int32_t pid, void* localIov, uint64_t liovcnt, void* remoteIov, uint64_t riovcnt, uint64_t flags);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFutimes(int32_t fd, void* times);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAbs(int32_t i);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLabs(int64_t i);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRand(void);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSrand(uint32_t seed);
double libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDrand48(void);
double libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternErand48(void* xseed);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternLrand48(void);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNrand48(void* xseed);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternJrand48(void* xseed);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSrand48(int64_t seed);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetpwent(void);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndpwent(void);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetpwent(void);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetgrent(void);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndgrent(void);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrent(void);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetspent(void);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndspent(void);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetspent(void);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetspnam(const char* name);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmget(int32_t key, uint64_t size, int32_t shmflg);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmdt(void* shmaddr);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMprotect(void* addr, uint64_t len, int32_t prot);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternErrnoLocation(void);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMremap(void* addr, uint64_t len, uint64_t newLen, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGlobfree(void* pglob);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSeekdir(void* dirp, int64_t loc);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTelldir(void* dirp);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
char* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNlLanginfo(int32_t item);
char* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternNlLanginfoL(int32_t item, void* locale);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetPriorityMax(int32_t policy);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSettimeofday(void* tv, void* tz);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemTimedwait(void* sem, void* abstime);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemGetvalue(void* sem, void* sval);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMount(const char* src, const char* target, const char* fstype, uint64_t flags, void* data);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPrctl(int32_t option, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPpoll(void* fds, uint64_t nfds, void* timeout, void* sigmask);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSethostname(const char* name, uint64_t len);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetPriorityMin(int32_t policy);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSysinfo(void* info);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSigsuspend(void* mask);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemClose(void* sem);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternInitgroups(const char* user, uint32_t group);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrnam(const char* name);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSemUnlink(const char* name);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSigwait(void* set, void* sig);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetgrgid(uint32_t gid);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternPopen(const char* command, const char* mode);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternDlIteratePhdr(void* callback, void* data);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSetmntent(const char* filename, const char* ty);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetmntent(void* stream);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternAddmntent(void* stream, void* mnt);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternEndmntent(void* streamp);
char* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternHasmntopt(void* mnt, const char* opt);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternRegfree(void* preg);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconvOpen(const char* tocode, const char* fromcode);
uint64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternIconvClose(void* cd);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGettid(void);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerCreate(int32_t clockid, void* sevp, void* timerid);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerDelete(void* timerid);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerGetoverrun(void* timerid);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerGettime(void* timerid, void* currValue);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternTimerSettime(void* timerid, int32_t flags, void* newValue, void* oldValue);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternSchedGetcpu(void);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternCopyFileRange(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
void* libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFreopen64(const char* filename, const char* mode, void* file);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFseeko64(void* stream, int64_t offset, int32_t whence);
int32_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFsetpos64(void* stream, void* ptr);
int64_t libcUnixLinuxlikeLinuxL4reSharedLinuxMainExternFtello64(void* stream);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_L4RE_SHARED_LINUX_MAIN_WRAPPER_H */
