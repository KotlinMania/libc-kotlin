#ifndef LIBC_UNIX_LINUXLIKE_EMSCRIPTEN_UNIX_LINUXLIKE_EMSCRIPTEN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_EMSCRIPTEN_UNIX_LINUXLIKE_EMSCRIPTEN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_GlobT {
    uint64_t glPathc;
    void* glPathv;
    uint64_t glOffs;
    int32_t glFlags;
    void* unused1;
    void* unused2;
    void* unused3;
    void* unused4;
    void* unused5;
} km_c_GlobT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GlobT_t) == 72, "km_c_GlobT_t size mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathc) == 0, "km_c_GlobT_t.glPathc offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glPathv) == 8, "km_c_GlobT_t.glPathv offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glOffs) == 16, "km_c_GlobT_t.glOffs offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, glFlags) == 24, "km_c_GlobT_t.glFlags offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused1) == 32, "km_c_GlobT_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused2) == 40, "km_c_GlobT_t.unused2 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused3) == 48, "km_c_GlobT_t.unused3 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused4) == 56, "km_c_GlobT_t.unused4 offset mismatch");
_Static_assert(offsetof(km_c_GlobT_t, unused5) == 64, "km_c_GlobT_t.unused5 offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    uint32_t pwUid;
    uint32_t pwGid;
    void* pwGecos;
    void* pwDir;
    void* pwShell;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 48, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGecos) == 24, "km_c_Passwd_t.pwGecos offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 32, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 40, "km_c_Passwd_t.pwShell offset mismatch");
#endif

typedef struct km_c_Spwd {
    void* spNamp;
    void* spPwdp;
    int64_t spLstchg;
    int64_t spMin;
    int64_t spMax;
    int64_t spWarn;
    int64_t spInact;
    int64_t spExpire;
    uint64_t spFlag;
} km_c_Spwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Spwd_t) == 72, "km_c_Spwd_t size mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spNamp) == 0, "km_c_Spwd_t.spNamp offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spPwdp) == 8, "km_c_Spwd_t.spPwdp offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spLstchg) == 16, "km_c_Spwd_t.spLstchg offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spMin) == 24, "km_c_Spwd_t.spMin offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spMax) == 32, "km_c_Spwd_t.spMax offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spWarn) == 40, "km_c_Spwd_t.spWarn offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spInact) == 48, "km_c_Spwd_t.spInact offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spExpire) == 56, "km_c_Spwd_t.spExpire offset mismatch");
_Static_assert(offsetof(km_c_Spwd_t, spFlag) == 64, "km_c_Spwd_t.spFlag offset mismatch");
#endif

typedef struct km_c_Msginfo {
    int32_t msgpool;
    int32_t msgmap;
    int32_t msgmax;
    int32_t msgmnb;
    int32_t msgmni;
    int32_t msgssz;
    int32_t msgtql;
    uint16_t msgseg;
} km_c_Msginfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msginfo_t) == 32, "km_c_Msginfo_t size mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgpool) == 0, "km_c_Msginfo_t.msgpool offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmap) == 4, "km_c_Msginfo_t.msgmap offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmax) == 8, "km_c_Msginfo_t.msgmax offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmnb) == 12, "km_c_Msginfo_t.msgmnb offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmni) == 16, "km_c_Msginfo_t.msgmni offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgssz) == 20, "km_c_Msginfo_t.msgssz offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgtql) == 24, "km_c_Msginfo_t.msgtql offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgseg) == 28, "km_c_Msginfo_t.msgseg offset mismatch");
#endif

typedef struct km_c_Sembuf {
    uint16_t semNum;
    int16_t semOp;
    int16_t semFlg;
} km_c_Sembuf_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sembuf_t) == 6, "km_c_Sembuf_t size mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semNum) == 0, "km_c_Sembuf_t.semNum offset mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semOp) == 2, "km_c_Sembuf_t.semOp offset mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semFlg) == 4, "km_c_Sembuf_t.semFlg offset mismatch");
#endif

typedef struct km_c_IpcPerm {
    int32_t ipcPermKey;
    uint32_t uid;
    uint32_t gid;
    uint32_t cuid;
    uint32_t cgid;
    uint32_t mode;
    int32_t seq;
    int64_t unused1;
    int64_t unused2;
} km_c_IpcPerm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IpcPerm_t) == 48, "km_c_IpcPerm_t size mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, ipcPermKey) == 0, "km_c_IpcPerm_t.ipcPermKey offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, uid) == 4, "km_c_IpcPerm_t.uid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, gid) == 8, "km_c_IpcPerm_t.gid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cuid) == 12, "km_c_IpcPerm_t.cuid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, cgid) == 16, "km_c_IpcPerm_t.cgid offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, mode) == 20, "km_c_IpcPerm_t.mode offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, seq) == 24, "km_c_IpcPerm_t.seq offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused1) == 32, "km_c_IpcPerm_t.unused1 offset mismatch");
_Static_assert(offsetof(km_c_IpcPerm_t, unused2) == 40, "km_c_IpcPerm_t.unused2 offset mismatch");
#endif

typedef struct km_c_Flock {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 32, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 0, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 2, "km_c_Flock_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 8, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 16, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 24, "km_c_Flock_t.lPid offset mismatch");
#endif

typedef struct km_c_Msghdr {
    void* msgName;
    uint32_t msgNamelen;
    void* msgIov;
    int32_t msgIovlen;
    void* msgControl;
    uint32_t msgControllen;
    int32_t msgFlags;
} km_c_Msghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msghdr_t) == 48, "km_c_Msghdr_t size mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgName) == 0, "km_c_Msghdr_t.msgName offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgNamelen) == 8, "km_c_Msghdr_t.msgNamelen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIov) == 16, "km_c_Msghdr_t.msgIov offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIovlen) == 24, "km_c_Msghdr_t.msgIovlen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControl) == 32, "km_c_Msghdr_t.msgControl offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControllen) == 40, "km_c_Msghdr_t.msgControllen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgFlags) == 44, "km_c_Msghdr_t.msgFlags offset mismatch");
#endif

typedef struct km_c_Cmsghdr {
    uint32_t cmsgLen;
    int32_t cmsgLevel;
    int32_t cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 12, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 4, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 8, "km_c_Cmsghdr_t.cmsgType offset mismatch");
#endif

typedef struct km_c_Stat {
    uint32_t stDev;
    int32_t stDevPadding;
    int64_t stInoTruncated;
    uint32_t stMode;
    uint32_t stNlink;
    uint32_t stUid;
    uint32_t stGid;
    uint32_t stRdev;
    int32_t stRdevPadding;
    int64_t stSize;
    int64_t stBlksize;
    int32_t stBlocks;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int64_t stCtime;
    int64_t stCtimeNsec;
    uint64_t stIno;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 120, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDevPadding) == 4, "km_c_Stat_t.stDevPadding offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stInoTruncated) == 8, "km_c_Stat_t.stInoTruncated offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 16, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 20, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 24, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 28, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 32, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdevPadding) == 36, "km_c_Stat_t.stRdevPadding offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 40, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 48, "km_c_Stat_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlocks) == 56, "km_c_Stat_t.stBlocks offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 64, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtimeNsec) == 72, "km_c_Stat_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 80, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtimeNsec) == 88, "km_c_Stat_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 96, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtimeNsec) == 104, "km_c_Stat_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 112, "km_c_Stat_t.stIno offset mismatch");
#endif

typedef struct km_c_StackT {
    void* ssSp;
    int32_t ssFlags;
    uint64_t ssSize;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 24, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 8, "km_c_StackT_t.ssFlags offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 16, "km_c_StackT_t.ssSize offset mismatch");
#endif

int32_t libcUnixLinuxlikeEmscriptenGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeEmscriptenSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeEmscriptenStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeEmscriptenAbs(int32_t i);
int64_t libcUnixLinuxlikeEmscriptenLabs(int64_t i);
int32_t libcUnixLinuxlikeEmscriptenRand(void);
void libcUnixLinuxlikeEmscriptenSrand(uint32_t seed);
int32_t libcUnixLinuxlikeEmscriptenGettimeofday(void* tp, void* tz);
void libcUnixLinuxlikeEmscriptenSetpwent(void);
void libcUnixLinuxlikeEmscriptenEndpwent(void);
void* libcUnixLinuxlikeEmscriptenGetpwent(void);
int32_t libcUnixLinuxlikeEmscriptenShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixLinuxlikeEmscriptenMprotect(void* addr, uint64_t len, int32_t prot);
void* libcUnixLinuxlikeEmscriptenErrnoLocation(void);
int32_t libcUnixLinuxlikeEmscriptenPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeEmscriptenPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikeEmscriptenPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeEmscriptenDup3(int32_t oldfd, int32_t newfd, int32_t flags);
char* libcUnixLinuxlikeEmscriptenNlLanginfoL(int32_t item, void* locale);
int32_t libcUnixLinuxlikeEmscriptenAccept4(int32_t fd, void* addr, void* len, int32_t flg);
int32_t libcUnixLinuxlikeEmscriptenGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixLinuxlikeEmscriptenGetloadavg(void* loadavg, int32_t nelem);
int32_t libcUnixLinuxlikeEmscriptenMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
void* libcUnixLinuxlikeEmscriptenMremap(void* addr, uint64_t len, uint64_t newLen, int32_t flags, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeEmscriptenGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixLinuxlikeEmscriptenGlobfree(void* pglob);
int32_t libcUnixLinuxlikeEmscriptenPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeEmscriptenShmUnlink(const char* name);
void libcUnixLinuxlikeEmscriptenSeekdir(void* dirp, int64_t loc);
int64_t libcUnixLinuxlikeEmscriptenTelldir(void* dirp);
int32_t libcUnixLinuxlikeEmscriptenMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeEmscriptenMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixLinuxlikeEmscriptenRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcUnixLinuxlikeEmscriptenMkstemps(char* arg0Template, int32_t suffixlen);
char* libcUnixLinuxlikeEmscriptenNlLanginfo(int32_t item);
int32_t libcUnixLinuxlikeEmscriptenSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, uint32_t flags);
int32_t libcUnixLinuxlikeEmscriptenRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, uint32_t flags, void* timeout);
void libcUnixLinuxlikeEmscriptenSync(void);
int32_t libcUnixLinuxlikeEmscriptenIoctl(int32_t fd, int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeEmscriptenGetpriority(int32_t which, uint32_t who);
int32_t libcUnixLinuxlikeEmscriptenSetpriority(int32_t which, uint32_t who, int32_t prio);
int32_t libcUnixLinuxlikeEmscriptenGetentropy(void* buf, uint64_t buflen);
void* libcUnixLinuxlikeEmscriptenGetgrgid(uint32_t gid);
void* libcUnixLinuxlikeEmscriptenGetgrnam(const char* name);
int32_t libcUnixLinuxlikeEmscriptenGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeEmscriptenGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_EMSCRIPTEN_UNIX_LINUXLIKE_EMSCRIPTEN_WRAPPER_H */
