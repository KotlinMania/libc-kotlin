#ifndef LIBC_UNIX_LINUXLIKE_EMSCRIPTEN_UNIX_LINUXLIKE_EMSCRIPTEN_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_EMSCRIPTEN_UNIX_LINUXLIKE_EMSCRIPTEN_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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

typedef struct km_c_Msginfo {
    int msgpool;
    int msgmap;
    int msgmax;
    int msgmnb;
    int msgmni;
    int msgssz;
    int msgtql;
    unsigned short msgseg;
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
    unsigned short semNum;
    short semOp;
    short semFlg;
} km_c_Sembuf_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Sembuf_t) == 6, "km_c_Sembuf_t size mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semNum) == 0, "km_c_Sembuf_t.semNum offset mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semOp) == 2, "km_c_Sembuf_t.semOp offset mismatch");
_Static_assert(offsetof(km_c_Sembuf_t, semFlg) == 4, "km_c_Sembuf_t.semFlg offset mismatch");
#endif

typedef struct km_c_Flock {
    short lType;
    short lWhence;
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
    int msgIovlen;
    void* msgControl;
    uint32_t msgControllen;
    int msgFlags;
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
    int cmsgLevel;
    int cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 12, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 4, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 8, "km_c_Cmsghdr_t.cmsgType offset mismatch");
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
