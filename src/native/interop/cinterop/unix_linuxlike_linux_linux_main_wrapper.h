#ifndef LIBC_UNIX_LINUXLIKE_LINUX_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_LINUX_MAIN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_LINUX_MAIN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

int32_t libcUnixLinuxlikeLinuxLinuxMainExternGetspnamR(const char* name, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqClose(int32_t mqd);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqUnlink(const char* name);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternMqReceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternMqTimedreceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqSend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqTimedsend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqGetattr(int32_t mqd, void* attr);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMqSetattr(int32_t mqd, void* newattr, void* oldattr);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternMrand48(void);
void* libcUnixLinuxlikeLinuxLinuxMainExternSeed48(void* xseed);
void libcUnixLinuxlikeLinuxLinuxMainExternLcong48(void* p);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternLutimes(const char* file, void* times);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternShmUnlink(const char* name);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFtok(const char* pathname, int32_t projId);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSemget(int32_t key, int32_t nsems, int32_t semflag);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSemop(int32_t semid, void* sops, uint64_t nsops);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMsgctl(int32_t msqid, int32_t cmd, void* buf);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMsgget(int32_t key, int32_t msgflg);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternMsgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMsgsnd(int32_t msqid, void* msgp, uint64_t msgsz, int32_t msgflg);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFallocate(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternReadahead(int32_t fd, int64_t offset, uint64_t count);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternGetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternLgetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternLsetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, int32_t flags);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternListxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternLlistxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternFlistxattr(int32_t filedes, char* list, uint64_t size);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternRemovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternLremovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFremovexattr(int32_t filedes, const char* name);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSignalfd(int32_t fd, void* mask, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternTimerfdCreate(int32_t clockid, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternTimerfdGettime(int32_t fd, void* currValue);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternQuotactl(int32_t cmd, const char* special, int32_t id, char* data);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEpollPwait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout, void* sigmask);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternDup3(int32_t oldfd, int32_t newfd, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSigwaitinfo(void* set, void* info);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternAccept4(int32_t fd, void* addr, void* len, int32_t flg);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternReboot(int32_t howTo);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSetfsgid(uint32_t gid);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSetfsuid(uint32_t uid);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSyncFileRange(int32_t fd, int64_t offset, int64_t nbytes, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternRemapFilePages(void* addr, uint64_t size, int32_t prot, uint64_t pgoff, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternVhangup(void);
void libcUnixLinuxlikeLinuxLinuxMainExternSync(void);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSyncfs(int32_t fd);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternSyscall(int64_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEpollCreate(int32_t size);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEpollCreate1(int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEpollWait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEpollCtl(int32_t epfd, int32_t op, int32_t fd, void* event);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternUnshare(int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternUmount(const char* target);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternTee(int32_t fdIn, int32_t fdOut, uint64_t len, uint32_t flags);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternSplice(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEventfd(uint32_t initval, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEventfdRead(int32_t fd, void* value);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternEventfdWrite(int32_t fd, uint64_t value);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSchedSetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSetns(int32_t fd, int32_t nstype);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSwapoff(const char* path);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternVmsplice(int32_t fd, void* iov, uint64_t nrSegs, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPersonality(uint64_t persona);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSchedGetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternClone(void* cb, void* childStack, int32_t flags, void* arg, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSchedGetscheduler(int32_t pid);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternUmount2(const char* target, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSwapon(const char* path, int32_t swapflags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternSendfile(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternSigaltstack(void* ss, void* oss);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternGetdtablesize(void);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrInit(void* attr);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrDestroy(void* attr);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsInit(void* actions);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
uint64_t libcUnixLinuxlikeLinuxLinuxMainExternFreadUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternInotifyRmWatch(int32_t fd, int32_t wd);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternInotifyInit(void);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternInotifyInit1(int32_t flags);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternInotifyAddWatch(int32_t fd, const char* path, uint32_t mask);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFanotifyInit(uint32_t flags, uint32_t eventFFlags);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternGethostid(void);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternKlogctl(int32_t syslogType, char* bufp, int32_t len);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFallocate64(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternFgetpos64(void* stream, void* ptr);
void* libcUnixLinuxlikeLinuxLinuxMainExternFopen64(const char* filename, const char* mode);
int32_t libcUnixLinuxlikeLinuxLinuxMainExternPosixFallocate64(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeLinuxLinuxMainExternSendfile64(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
void* libcUnixLinuxlikeLinuxLinuxMainExternTmpfile64(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_LINUX_MAIN_UNIX_LINUXLIKE_LINUX_LINUX_MAIN_WRAPPER_H */
