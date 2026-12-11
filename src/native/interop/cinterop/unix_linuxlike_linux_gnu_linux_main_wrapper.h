#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_GNU_LINUX_MAIN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_GNU_LINUX_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetspentR(void* fp, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternSgetspentR(const char* s, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetspentR(void* spbuf, char* buf, uint64_t buflen, void* spbufp);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternQsortR(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags, void* timeout);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrlimit64(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternSetrlimit64(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrlimit(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternSetrlimit(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPrlimit(int32_t pid, uint32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPrlimit64(int32_t pid, uint32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternUtmpname(const char* file);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternUtmpxname(const char* file);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxent(void);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxid(void* ut);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternGetutxline(void* ut);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternPututxline(void* ut);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternSetutxent(void);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternEndutxent(void);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpt(void);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMallopt(int32_t param, int32_t value);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGettimeofday(void* tp, void* tz);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetentropy(void* buf, uint64_t buflen);
int64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetrandom(void* buf, uint64_t buflen, uint32_t flags);
uint64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetauxval(uint64_t type);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternAdjtimex(void* buf);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternNtpAdjtime(void* buf);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternNtpGettime(void* buf);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternClockAdjtime(int32_t clkId, void* buf);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternFanotifyMark(int32_t fd, uint32_t flags, uint64_t mask, int32_t dirfd, const char* path);
int64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPreadv2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPwritev2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPreadv64v2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPwritev64v2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternRenameat2(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, uint32_t flags);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternExplicitBzero(void* s, uint64_t len);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
char* libcUnixLinuxlikeLinuxGnuLinuxMainExternCtermid(char* s);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktrace(void* buf, int32_t sz);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktraceSymbols(void* buffer, int32_t len);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternBacktraceSymbolsFd(void* buffer, int32_t len, int32_t fd);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGlob64(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternGlobfree64(void* pglob);
int64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPtrace(uint32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadAttrGetaffinityNp(void* attr, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadAttrSetaffinityNp(void* attr, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpriority(uint32_t which, uint32_t who);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternSetpriority(uint32_t which, uint32_t who, int32_t prio);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadRwlockattrGetkindNp(void* attr, void* val);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadRwlockattrSetkindNp(void* attr, int32_t val);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadTryjoinNp(uint64_t thread, void* retval);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPthreadTimedjoinNp(uint64_t thread, void* retval, void* abstime);
void libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocStats(void);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocInfo(int32_t options, void* stream);
uint64_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocUsableSize(void* ptr);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetpwentR(void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternGetgrentR(void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetpwentR(void* stream, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternFgetgrentR(void* stream, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPutpwent(void* p, void* stream);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPutgrent(void* grp, void* stream);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternSethostid(int64_t hostid);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMemfdCreate(const char* name, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMlock2(void* addr, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternEuidaccess(const char* pathname, int32_t mode);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternEaccess(const char* pathname, int32_t mode);
char* libcUnixLinuxlikeLinuxGnuLinuxMainExternAsctimeR(void* tm, char* buf);
char* libcUnixLinuxlikeLinuxGnuLinuxMainExternCtimeR(void* timep, char* buf);
char* libcUnixLinuxlikeLinuxGnuLinuxMainExternDirname(char* path);
char* libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixBasename(char* path);
char* libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuBasename(const char* path);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternDlmopen(int64_t lmid, const char* filename, int32_t flag);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternDlinfo(void* handle, int32_t request, void* info);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternDladdr1(void* addr, void* info, void* extraInfo, int32_t flags);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternDlvsym(void* handle, const char* symbol, const char* version);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMallocTrim(uint64_t pad);
const char* libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuGetLibcRelease(void);
const char* libcUnixLinuxlikeLinuxGnuLinuxMainExternGnuGetLibcVersion(void);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddchdirNp(void* actions, const char* path);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddfchdirNp(void* actions, int32_t fd);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddclosefromNp(void* actions, int32_t from);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternPosixSpawnFileActionsAddtcsetpgrpNp(void* actions, int32_t tcfd);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternGetmntentR(void* stream, void* mntbuf, char* buf, int32_t buflen);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternExecveat(int32_t dirfd, const char* pathname, void* argv, void* envp, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternCloseRange(uint32_t first, uint32_t last, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternMqNotify(int32_t mqdes, void* sevp);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternEpollPwait2(int32_t epfd, void* events, int32_t maxevents, void* timeout, void* sigmask);
void* libcUnixLinuxlikeLinuxGnuLinuxMainExternMempcpy(void* dest, void* src, uint64_t n);
int32_t libcUnixLinuxlikeLinuxGnuLinuxMainExternTgkill(int32_t tgid, int32_t tid, int32_t sig);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_GNU_LINUX_MAIN_WRAPPER_H */
