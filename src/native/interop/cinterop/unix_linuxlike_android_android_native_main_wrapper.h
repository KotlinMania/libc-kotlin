#ifndef LIBC_UNIX_LINUXLIKE_ANDROID_ANDROID_NATIVE_MAIN_UNIX_LINUXLIKE_ANDROID_ANDROID_NATIVE_MAIN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_ANDROID_ANDROID_NATIVE_MAIN_UNIX_LINUXLIKE_ANDROID_ANDROID_NATIVE_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

void libcUnixLinuxlikeAndroidAndroidNativeMainExternSetgrent(void);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternEndgrent(void);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrent(void);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrlimit64(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetrlimit64(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPrlimit(int32_t pid, int32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPrlimit64(int32_t pid, int32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGettimeofday(void* tp, void* tz);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMlock2(void* addr, uint64_t len, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMsync(void* addr, uint64_t len, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetnameinfo(void* sa, uint32_t salen, char* host, uint64_t hostlen, char* serv, uint64_t servlen, int32_t flags);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPreadv(int32_t fd, void* iov, int32_t count, int64_t offset);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPwritev(int32_t fd, void* iov, int32_t count, int64_t offset);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternProcessVmReadv(int32_t pid, void* localIov, uint64_t localIovCount, void* remoteIov, uint64_t remoteIovCount, uint64_t flags);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternProcessVmWritev(int32_t pid, void* localIov, uint64_t localIovCount, void* remoteIov, uint64_t remoteIovCount, uint64_t flags);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPtrace(int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetpriority(int32_t which, uint32_t who);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetpriority(int32_t which, uint32_t who, int32_t prio);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpualloc(uint64_t count);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpufree(void* set);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedCpucount(uint64_t setsize, void* set);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetcpu(void);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMallocInfo(int32_t options, void* stream);
uint64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMallocUsableSize(void* ptr);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternUtmpname(const char* name);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternSetutent(void);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternGetutent(void);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternSeekdir(void* dirp, int64_t loc);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternTelldir(void* dirp);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFallocate(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFallocate64(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPosixFallocate64(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternLgetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternLsetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, int32_t flags);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternListxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternLlistxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFlistxattr(int32_t filedes, char* list, uint64_t size);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternRemovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternLremovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFremovexattr(int32_t filedes, const char* name);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSignalfd(int32_t fd, void* mask, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdCreate(int32_t clock, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdGettime(int32_t fd, void* currentValue);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSyscall(int64_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCreate(int32_t size);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCreate1(int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollWait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEpollCtl(int32_t epfd, int32_t op, int32_t fd, void* event);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternUnshare(int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternUmount(const char* target);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetPriorityMax(int32_t policy);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternTee(int32_t fdIn, int32_t fdOut, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSettimeofday(void* tv, void* tz);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSplice(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfd(uint32_t initval, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfdRead(int32_t fd, void* value);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternEventfdWrite(int32_t fd, uint64_t value);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSemTimedwait(void* sem, void* abstime);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSemGetvalue(void* sem, void* sval);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetns(int32_t fd, int32_t nstype);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSwapoff(const char* puath);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternVmsplice(int32_t fd, void* iov, uint64_t nrSegs, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMount(const char* src, const char* target, const char* fstype, uint64_t flags, void* data);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPersonality(uint32_t persona);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPrctl(int32_t option, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternPpoll(void* fds, uint32_t nfds, void* timeout, void* sigmask);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternClone(void* cb, void* childStack, int32_t flags, void* arg, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetscheduler(int32_t pid);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSethostname(const char* name, uint64_t len);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedGetPriorityMin(int32_t policy);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSysinfo(void* info);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternUmount2(const char* target, int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSwapon(const char* path, int32_t swapflags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSendfile(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSendfile64(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetfsgid(uint32_t gid);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSetfsuid(uint32_t uid);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSigsuspend(void* mask);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSigaltstack(void* ss, void* oss);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSemClose(void* sem);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrnam(const char* name);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSemUnlink(const char* name);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSigwait(void* set, void* sig);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrgid(uint32_t gid);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternInitgroups(const char* user, uint32_t group);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternPopen(const char* command, const char* mode);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternErrno(void);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyRmWatch(int32_t fd, uint32_t wd);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyInit(void);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyInit1(int32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternInotifyAddWatch(int32_t fd, const char* path, uint32_t mask);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternRegfree(void* preg);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternAndroidSetAbortMessage(const char* msg);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGettid(void);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternTgkill(int32_t tgid, int32_t tid, int32_t sig);
uint64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetauxval(uint64_t type);
int64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetentropy(void* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertySet(const char* name, const char* value);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyGet(const char* name, char* value);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyFind(const char* name);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyFindNth(uint32_t n);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSystemPropertyForeach(void* callback, void* cookie);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternDlIteratePhdr(void* callback, void* data);
uint32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4random(void);
uint32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4randomUniform(uint32_t upperBound);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternArc4randomBuf(void* buf, uint64_t n);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
char* libcUnixLinuxlikeAndroidAndroidNativeMainExternDirname(const char* path);
char* libcUnixLinuxlikeAndroidAndroidNativeMainExternBasename(const char* path);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
void libcUnixLinuxlikeAndroidAndroidNativeMainExternSync(void);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternSyncfs(int32_t fd);
void* libcUnixLinuxlikeAndroidAndroidNativeMainExternMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
uint64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFreadUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
uint64_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFwriteUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternFflushUnlocked(void* stream);
char* libcUnixLinuxlikeAndroidAndroidNativeMainExternFgetsUnlocked(char* buf, int32_t size, void* stream);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternKlogctl(int32_t syslogType, char* bufp, int32_t len);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternMemfdCreate(const char* name, uint32_t flags);
int32_t libcUnixLinuxlikeAndroidAndroidNativeMainExternRenameat2(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, uint32_t flags);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_ANDROID_ANDROID_NATIVE_MAIN_UNIX_LINUXLIKE_ANDROID_ANDROID_NATIVE_MAIN_WRAPPER_H */
