#ifndef LIBC_UNIX_BSD_FREEBSDLIKE_DRAGONFLY_UNIX_BSD_FREEBSDLIKE_DRAGONFLY_WRAPPER_H
#define LIBC_UNIX_BSD_FREEBSDLIKE_DRAGONFLY_UNIX_BSD_FREEBSDLIKE_DRAGONFLY_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Kevent {
    uint64_t ident;
    int16_t filter;
    uint16_t flags;
    uint32_t fflags;
    int64_t data;
    void* udata;
} km_c_Kevent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Kevent_t) == 32, "km_c_Kevent_t size mismatch");
_Static_assert(offsetof(km_c_Kevent_t, ident) == 0, "km_c_Kevent_t.ident offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, filter) == 8, "km_c_Kevent_t.filter offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, flags) == 10, "km_c_Kevent_t.flags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, fflags) == 12, "km_c_Kevent_t.fflags offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, data) == 16, "km_c_Kevent_t.data offset mismatch");
_Static_assert(offsetof(km_c_Kevent_t, udata) == 24, "km_c_Kevent_t.udata offset mismatch");
#endif

typedef struct km_c_ExitStatus {
    uint16_t eTermination;
    uint16_t eExit;
} km_c_ExitStatus_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ExitStatus_t) == 4, "km_c_ExitStatus_t size mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eTermination) == 0, "km_c_ExitStatus_t.eTermination offset mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eExit) == 2, "km_c_ExitStatus_t.eExit offset mismatch");
#endif

typedef struct km_c_MqAttr {
    int64_t mqFlags;
    int64_t mqMaxmsg;
    int64_t mqMsgsize;
    int64_t mqCurmsgs;
} km_c_MqAttr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MqAttr_t) == 32, "km_c_MqAttr_t size mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqFlags) == 0, "km_c_MqAttr_t.mqFlags offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMaxmsg) == 8, "km_c_MqAttr_t.mqMaxmsg offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqMsgsize) == 16, "km_c_MqAttr_t.mqMsgsize offset mismatch");
_Static_assert(offsetof(km_c_MqAttr_t, mqCurmsgs) == 24, "km_c_MqAttr_t.mqCurmsgs offset mismatch");
#endif

typedef struct km_c_Stat {
    uint64_t stIno;
    uint32_t stNlink;
    uint32_t stDev;
    uint16_t stMode;
    uint16_t stPadding1;
    uint32_t stUid;
    uint32_t stGid;
    uint32_t stRdev;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int64_t stCtime;
    int64_t stCtimeNsec;
    int64_t stSize;
    int64_t stBlocks;
    uint32_t oldStBlksize;
    uint32_t stFlags;
    uint32_t stGen;
    int32_t stLspare;
    int64_t stBlksize;
    int64_t stQspare2;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 128, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 0, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 8, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 12, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 16, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stPadding1) == 18, "km_c_Stat_t.stPadding1 offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 20, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 24, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 28, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 32, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtimeNsec) == 40, "km_c_Stat_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 48, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtimeNsec) == 56, "km_c_Stat_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 64, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtimeNsec) == 72, "km_c_Stat_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 80, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlocks) == 88, "km_c_Stat_t.stBlocks offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, oldStBlksize) == 96, "km_c_Stat_t.oldStBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stFlags) == 100, "km_c_Stat_t.stFlags offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGen) == 104, "km_c_Stat_t.stGen offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stLspare) == 108, "km_c_Stat_t.stLspare offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 112, "km_c_Stat_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stQspare2) == 120, "km_c_Stat_t.stQspare2 offset mismatch");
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

typedef struct km_c_KinfoFile {
    uint64_t fSize;
    int32_t fPid;
    uint32_t fUid;
    int32_t fFd;
    void* fFile;
    int16_t fType;
    int32_t fCount;
    int32_t fMsgcount;
    int64_t fOffset;
    void* fData;
    uint32_t fFlag;
} km_c_KinfoFile_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_KinfoFile_t) == 72, "km_c_KinfoFile_t size mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fSize) == 0, "km_c_KinfoFile_t.fSize offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fPid) == 8, "km_c_KinfoFile_t.fPid offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fUid) == 12, "km_c_KinfoFile_t.fUid offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fFd) == 16, "km_c_KinfoFile_t.fFd offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fFile) == 24, "km_c_KinfoFile_t.fFile offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fType) == 32, "km_c_KinfoFile_t.fType offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fCount) == 36, "km_c_KinfoFile_t.fCount offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fMsgcount) == 40, "km_c_KinfoFile_t.fMsgcount offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fOffset) == 48, "km_c_KinfoFile_t.fOffset offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fData) == 56, "km_c_KinfoFile_t.fData offset mismatch");
_Static_assert(offsetof(km_c_KinfoFile_t, fFlag) == 64, "km_c_KinfoFile_t.fFlag offset mismatch");
#endif

typedef struct km_c_CpuctlMsrArgsT {
    int32_t msr;
    uint64_t data;
} km_c_CpuctlMsrArgsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CpuctlMsrArgsT_t) == 16, "km_c_CpuctlMsrArgsT_t size mismatch");
_Static_assert(offsetof(km_c_CpuctlMsrArgsT_t, msr) == 0, "km_c_CpuctlMsrArgsT_t.msr offset mismatch");
_Static_assert(offsetof(km_c_CpuctlMsrArgsT_t, data) == 8, "km_c_CpuctlMsrArgsT_t.data offset mismatch");
#endif

typedef struct km_c_CpuctlUpdateArgsT {
    void* data;
    uint64_t size;
} km_c_CpuctlUpdateArgsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CpuctlUpdateArgsT_t) == 16, "km_c_CpuctlUpdateArgsT_t size mismatch");
_Static_assert(offsetof(km_c_CpuctlUpdateArgsT_t, data) == 0, "km_c_CpuctlUpdateArgsT_t.data offset mismatch");
_Static_assert(offsetof(km_c_CpuctlUpdateArgsT_t, size) == 8, "km_c_CpuctlUpdateArgsT_t.size offset mismatch");
#endif

typedef struct km_v_ExitStatus {
    uint16_t m0;
    uint16_t m1;
} km_v_ExitStatus_t;

typedef struct km_v_SockaddrStorage {
    uint8_t m0;
    uint8_t m1;
    uint8_t m2[6];
    int64_t m3;
    uint8_t m4[112];
} km_v_SockaddrStorage_t;

typedef struct km_v_Timeval {
    int64_t m0;
    int64_t m1;
} km_v_Timeval_t;

typedef struct km_v_Utmpx {
    uint8_t m0[32];
    uint8_t m1[4];
    uint8_t m2[32];
    uint8_t m3[256];
    uint8_t m4[16];
    uint16_t m5;
    uint16_t m6;
    int32_t m7;
    km_v_ExitStatus_t m8;
    km_v_SockaddrStorage_t m9;
    km_v_Timeval_t m10;
    uint8_t m11[16];
} km_v_Utmpx_t;

void* libcUnixBsdFreebsdlikeDragonflyErrnoLocation(void);
void libcUnixBsdFreebsdlikeDragonflySetgrent(void);
int32_t libcUnixBsdFreebsdlikeDragonflyMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixBsdFreebsdlikeDragonflySetutxdb(uint32_t type, char* file);
int32_t libcUnixBsdFreebsdlikeDragonflyAioWaitcomplete(void* iocbp, void* timeout);
char* libcUnixBsdFreebsdlikeDragonflyDevnameR(uint32_t dev, uint16_t mode, char* buf, uint64_t len);
int32_t libcUnixBsdFreebsdlikeDragonflyWaitid(uint32_t idtype, int64_t id, void* infop, int32_t options);
void libcUnixBsdFreebsdlikeDragonflyFreelocale(void* loc);
int32_t libcUnixBsdFreebsdlikeDragonflyLwpRtprio(int32_t function, int32_t pid, int32_t lwpid, void* rtp);
int32_t libcUnixBsdFreebsdlikeDragonflyStatfs(const char* path, void* buf);
int32_t libcUnixBsdFreebsdlikeDragonflyFstatfs(int32_t fd, void* buf);
int32_t libcUnixBsdFreebsdlikeDragonflyUname(void* buf);
void* libcUnixBsdFreebsdlikeDragonflyMemmem(void* haystack, uint64_t haystacklen, void* needle, uint64_t needlelen);
int32_t libcUnixBsdFreebsdlikeDragonflyPthreadSpinInit(void* lock, int32_t pshared);
int32_t libcUnixBsdFreebsdlikeDragonflyPthreadSpinDestroy(void* lock);
int32_t libcUnixBsdFreebsdlikeDragonflyPthreadSpinLock(void* lock);
int32_t libcUnixBsdFreebsdlikeDragonflyPthreadSpinTrylock(void* lock);
int32_t libcUnixBsdFreebsdlikeDragonflyPthreadSpinUnlock(void* lock);
int32_t libcUnixBsdFreebsdlikeDragonflySchedGetaffinity(int32_t pid, uint64_t cpusetsize, void* mask);
int32_t libcUnixBsdFreebsdlikeDragonflySchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* mask);
int32_t libcUnixBsdFreebsdlikeDragonflySchedGetcpu(void);
void libcUnixBsdFreebsdlikeDragonflySetproctitle(const char* fmt, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdFreebsdlikeDragonflyShmget(int64_t key, uint64_t size, int32_t shmflg);
void* libcUnixBsdFreebsdlikeDragonflyShmat(int32_t shmid, void* shmaddr, int32_t shmflg);
int32_t libcUnixBsdFreebsdlikeDragonflyShmdt(void* shmaddr);
int32_t libcUnixBsdFreebsdlikeDragonflyShmctl(int32_t shmid, int32_t cmd, void* buf);
int32_t libcUnixBsdFreebsdlikeDragonflyProcctl(uint32_t idtype, int64_t id, int32_t cmd, void* data);
int32_t libcUnixBsdFreebsdlikeDragonflyUpdwtmpx(const char* file, void* ut);
void* libcUnixBsdFreebsdlikeDragonflyGetlastlogx(const char* fname, uint32_t uid, void* ll);
int32_t libcUnixBsdFreebsdlikeDragonflyUpdlastlogx(const char* fname, uint32_t uid, void* ll);
void libcUnixBsdFreebsdlikeDragonflyGetutxuser(const char* name, void* km_ret);
int32_t libcUnixBsdFreebsdlikeDragonflyUtmpxname(const char* file);
int32_t libcUnixBsdFreebsdlikeDragonflySysCheckpoint(int32_t tpe, int32_t fd, int32_t pid, int32_t retval);
int32_t libcUnixBsdFreebsdlikeDragonflyUmtxSleep(void* ptr, int32_t value, int32_t timeout);
int32_t libcUnixBsdFreebsdlikeDragonflyUmtxWakeup(void* ptr, int32_t count);
char* libcUnixBsdFreebsdlikeDragonflyDirname(char* path);
char* libcUnixBsdFreebsdlikeDragonflyBasename(char* path);
int32_t libcUnixBsdFreebsdlikeDragonflyGetmntinfo(void* mntbufp, int32_t flags);
int32_t libcUnixBsdFreebsdlikeDragonflyGetmntvinfo(void* mntbufp, void* mntvbufp, int32_t flags);
int32_t libcUnixBsdFreebsdlikeDragonflyClosefrom(int32_t lowfd);
int32_t libcUnixBsdFreebsdlikeDragonflyAioCancel(int32_t fd, void* aiocbp);
int32_t libcUnixBsdFreebsdlikeDragonflyAioError(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeDragonflyAioFsync(int32_t op, void* aiocbp);
int32_t libcUnixBsdFreebsdlikeDragonflyAioRead(void* aiocbp);
int64_t libcUnixBsdFreebsdlikeDragonflyAioReturn(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeDragonflyAioSuspend(void* aiocbList, int32_t nitems, void* timeout);
int32_t libcUnixBsdFreebsdlikeDragonflyAioWrite(void* aiocbp);
int32_t libcUnixBsdFreebsdlikeDragonflyLioListio(int32_t mode, void* aiocbList, int32_t nitems, void* sevp);
void* libcUnixBsdFreebsdlikeDragonflyReallocf(void* ptr, uint64_t size);
void libcUnixBsdFreebsdlikeDragonflyFreezero(void* ptr, uint64_t size);
void* libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryFirst(void* kvm, void* map, void* entry);
void* libcUnixBsdFreebsdlikeDragonflyKvmVmMapEntryNext(void* kvm, void* map, void* entry);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_FREEBSDLIKE_DRAGONFLY_UNIX_BSD_FREEBSDLIKE_DRAGONFLY_WRAPPER_H */
