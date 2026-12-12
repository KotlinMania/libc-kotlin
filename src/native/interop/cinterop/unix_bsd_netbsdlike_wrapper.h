#ifndef LIBC_UNIX_BSD_NETBSDLIKE_UNIX_BSD_NETBSDLIKE_WRAPPER_H
#define LIBC_UNIX_BSD_NETBSDLIKE_UNIX_BSD_NETBSDLIKE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_SchedParam {
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 4, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 0, "km_c_SchedParam_t.schedPriority offset mismatch");
#endif

typedef struct km_c_StackT {
    void* ssSp;
    uint64_t ssSize;
    int32_t ssFlags;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 24, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 8, "km_c_StackT_t.ssSize offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 16, "km_c_StackT_t.ssFlags offset mismatch");
#endif

typedef struct km_c_Flock {
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
    int16_t lType;
    int16_t lWhence;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 24, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 0, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 8, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 16, "km_c_Flock_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 20, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 22, "km_c_Flock_t.lWhence offset mismatch");
#endif

typedef struct km_c_PtraceIoDesc {
    int32_t piodOp;
    void* piodOffs;
    void* piodAddr;
    uint64_t piodLen;
} km_c_PtraceIoDesc_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceIoDesc_t) == 32, "km_c_PtraceIoDesc_t size mismatch");
_Static_assert(offsetof(km_c_PtraceIoDesc_t, piodOp) == 0, "km_c_PtraceIoDesc_t.piodOp offset mismatch");
_Static_assert(offsetof(km_c_PtraceIoDesc_t, piodOffs) == 8, "km_c_PtraceIoDesc_t.piodOffs offset mismatch");
_Static_assert(offsetof(km_c_PtraceIoDesc_t, piodAddr) == 16, "km_c_PtraceIoDesc_t.piodAddr offset mismatch");
_Static_assert(offsetof(km_c_PtraceIoDesc_t, piodLen) == 24, "km_c_PtraceIoDesc_t.piodLen offset mismatch");
#endif

void libcUnixBsdNetbsdlikeSetgrent(void);
int32_t libcUnixBsdNetbsdlikeSemDestroy(void* sem);
int32_t libcUnixBsdNetbsdlikeSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixBsdNetbsdlikeDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixBsdNetbsdlikeAccept4(int32_t s, void* addr, void* addrlen, int32_t flags);
int32_t libcUnixBsdNetbsdlikeMincore(void* addr, uint64_t len, char* vec);
int32_t libcUnixBsdNetbsdlikeClockGetres(int32_t clkId, void* tp);
int32_t libcUnixBsdNetbsdlikeClockGettime(int32_t clkId, void* tp);
int32_t libcUnixBsdNetbsdlikeClockSettime(int32_t clkId, void* tp);
void* libcUnixBsdNetbsdlikeErrno(void);
int32_t libcUnixBsdNetbsdlikeShmOpen(const char* name, int32_t oflag, uint32_t mode);
void* libcUnixBsdNetbsdlikeMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcUnixBsdNetbsdlikeMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixBsdNetbsdlikeMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int64_t libcUnixBsdNetbsdlikePwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixBsdNetbsdlikePreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixBsdNetbsdlikeFutimens(int32_t fd, void* times);
int32_t libcUnixBsdNetbsdlikeUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixBsdNetbsdlikeFdatasync(int32_t fd);
int32_t libcUnixBsdNetbsdlikeLoginTty(int32_t fd);
int32_t libcUnixBsdNetbsdlikeGetpriority(int32_t which, uint32_t who);
int32_t libcUnixBsdNetbsdlikeSetpriority(int32_t which, uint32_t who, int32_t prio);
int32_t libcUnixBsdNetbsdlikeMknodat(int32_t dirfd, const char* pathname, uint32_t mode, int32_t dev);
int32_t libcUnixBsdNetbsdlikeMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixBsdNetbsdlikeSemTimedwait(void* sem, void* abstime);
int32_t libcUnixBsdNetbsdlikeSemGetvalue(void* sem, void* sval);
int32_t libcUnixBsdNetbsdlikePthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixBsdNetbsdlikeSethostname(const char* name, uint64_t len);
int32_t libcUnixBsdNetbsdlikePthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixBsdNetbsdlikePthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixBsdNetbsdlikePthreadSpinDestroy(void* lock);
int32_t libcUnixBsdNetbsdlikePthreadSpinLock(void* lock);
int32_t libcUnixBsdNetbsdlikePthreadSpinTrylock(void* lock);
int32_t libcUnixBsdNetbsdlikePthreadSpinUnlock(void* lock);
int32_t libcUnixBsdNetbsdlikePthreadSetschedparam(uint64_t native, int32_t policy, void* param);
int32_t libcUnixBsdNetbsdlikePthreadGetschedparam(uint64_t native, void* policy, void* param);
int32_t libcUnixBsdNetbsdlikePipe2(void* fds, int32_t flags);
int32_t libcUnixBsdNetbsdlikePpoll(void* fds, uint32_t nfds, void* ts, void* sigmask);
int32_t libcUnixBsdNetbsdlikeGetgrouplist(const char* name, uint32_t basegid, void* groups, void* ngroups);
int32_t libcUnixBsdNetbsdlikeInitgroups(const char* name, uint32_t basegid);
int32_t libcUnixBsdNetbsdlikeGetdomainname(char* name, uint64_t len);
int32_t libcUnixBsdNetbsdlikeSetdomainname(const char* name, uint64_t len);
int32_t libcUnixBsdNetbsdlikeUname(void* buf);
int32_t libcUnixBsdNetbsdlikeShmget(int64_t key, uint64_t size, int32_t shmflg);
void* libcUnixBsdNetbsdlikeShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixBsdNetbsdlikeShmdt(void* shmaddr);
int32_t libcUnixBsdNetbsdlikeShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixBsdNetbsdlikeExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixBsdNetbsdlikeWaitid(int32_t idtype, uint32_t id, void* infop, int32_t options);
int32_t libcUnixBsdNetbsdlikePosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixBsdNetbsdlikePosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrInit(void* attr);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrDestroy(void* attr);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixBsdNetbsdlikePosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixBsdNetbsdlikePosixSpawnFileActionsInit(void* actions);
int32_t libcUnixBsdNetbsdlikePosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixBsdNetbsdlikePosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixBsdNetbsdlikePosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixBsdNetbsdlikePosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
void* libcUnixBsdNetbsdlikeReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
int64_t libcUnixBsdNetbsdlikeGethostid(void);
int32_t libcUnixBsdNetbsdlikeSethostid(int64_t hostid);
int64_t libcUnixBsdNetbsdlikeFtok(const char* path, int32_t id);
char* libcUnixBsdNetbsdlikeDirname(char* path);
char* libcUnixBsdNetbsdlikeBasename(char* path);
int32_t libcUnixBsdNetbsdlikeGetentropy(void* buf, uint64_t buflen);
int32_t libcUnixBsdNetbsdlikeSendmmsg(int32_t sockfd, void* mmsg, uint32_t vlen, int32_t flags);
int32_t libcUnixBsdNetbsdlikeRecvmmsg(int32_t sockfd, void* mmsg, uint32_t vlen, int32_t flags, void* timeout);
int32_t libcUnixBsdNetbsdlikeClosefrom(int32_t lowfd);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_NETBSDLIKE_UNIX_BSD_NETBSDLIKE_WRAPPER_H */
