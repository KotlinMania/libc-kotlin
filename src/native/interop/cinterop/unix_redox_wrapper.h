#ifndef LIBC_UNIX_REDOX_UNIX_REDOX_WRAPPER_H
#define LIBC_UNIX_REDOX_UNIX_REDOX_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint64_t aiAddrlen;
    void* aiCanonname;
    void* aiAddr;
    void* aiNext;
} km_c_Addrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Addrinfo_t) == 48, "km_c_Addrinfo_t size mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFlags) == 0, "km_c_Addrinfo_t.aiFlags offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFamily) == 4, "km_c_Addrinfo_t.aiFamily offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiSocktype) == 8, "km_c_Addrinfo_t.aiSocktype offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiProtocol) == 12, "km_c_Addrinfo_t.aiProtocol offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 16, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 24, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 32, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
#endif

typedef struct km_c_DlInfo {
    void* dliFname;
    void* dliFbase;
    void* dliSname;
    void* dliSaddr;
} km_c_DlInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DlInfo_t) == 32, "km_c_DlInfo_t size mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliFname) == 0, "km_c_DlInfo_t.dliFname offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliFbase) == 8, "km_c_DlInfo_t.dliFbase offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliSname) == 16, "km_c_DlInfo_t.dliSname offset mismatch");
_Static_assert(offsetof(km_c_DlInfo_t, dliSaddr) == 24, "km_c_DlInfo_t.dliSaddr offset mismatch");
#endif

typedef struct km_c_EpollEvent {
    uint32_t events;
    uint64_t u64;
    uint64_t pad;
} km_c_EpollEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_EpollEvent_t) == 24, "km_c_EpollEvent_t size mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, events) == 0, "km_c_EpollEvent_t.events offset mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, u64) == 8, "km_c_EpollEvent_t.u64 offset mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, pad) == 16, "km_c_EpollEvent_t.pad offset mismatch");
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Lconv {
    void* currencySymbol;
    void* decimalPoint;
    uint8_t fracDigits;
    void* grouping;
    void* intCurrSymbol;
    uint8_t intFracDigits;
    void* monDecimalPoint;
    void* monGrouping;
    void* monThousandsSep;
    void* negativeSign;
    uint8_t nCsPrecedes;
    uint8_t nSepBySpace;
    uint8_t nSignPosn;
    void* positiveSign;
    uint8_t pCsPrecedes;
    uint8_t pSepBySpace;
    uint8_t pSignPosn;
    void* thousandsSep;
} km_c_Lconv_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Lconv_t) == 112, "km_c_Lconv_t size mismatch");
_Static_assert(offsetof(km_c_Lconv_t, currencySymbol) == 0, "km_c_Lconv_t.currencySymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, decimalPoint) == 8, "km_c_Lconv_t.decimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracDigits) == 16, "km_c_Lconv_t.fracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, grouping) == 24, "km_c_Lconv_t.grouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intCurrSymbol) == 32, "km_c_Lconv_t.intCurrSymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intFracDigits) == 40, "km_c_Lconv_t.intFracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monDecimalPoint) == 48, "km_c_Lconv_t.monDecimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monGrouping) == 56, "km_c_Lconv_t.monGrouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monThousandsSep) == 64, "km_c_Lconv_t.monThousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, negativeSign) == 72, "km_c_Lconv_t.negativeSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nCsPrecedes) == 80, "km_c_Lconv_t.nCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSepBySpace) == 81, "km_c_Lconv_t.nSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSignPosn) == 82, "km_c_Lconv_t.nSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, positiveSign) == 88, "km_c_Lconv_t.positiveSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pCsPrecedes) == 96, "km_c_Lconv_t.pCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSepBySpace) == 97, "km_c_Lconv_t.pSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSignPosn) == 98, "km_c_Lconv_t.pSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, thousandsSep) == 104, "km_c_Lconv_t.thousandsSep offset mismatch");
#endif

typedef struct km_c_Msghdr {
    void* msgName;
    uint32_t msgNamelen;
    void* msgIov;
    uint64_t msgIovlen;
    void* msgControl;
    uint64_t msgControllen;
    int32_t msgFlags;
} km_c_Msghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msghdr_t) == 56, "km_c_Msghdr_t size mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgName) == 0, "km_c_Msghdr_t.msgName offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgNamelen) == 8, "km_c_Msghdr_t.msgNamelen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIov) == 16, "km_c_Msghdr_t.msgIov offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgIovlen) == 24, "km_c_Msghdr_t.msgIovlen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControl) == 32, "km_c_Msghdr_t.msgControl offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgControllen) == 40, "km_c_Msghdr_t.msgControllen offset mismatch");
_Static_assert(offsetof(km_c_Msghdr_t, msgFlags) == 48, "km_c_Msghdr_t.msgFlags offset mismatch");
#endif

typedef struct km_c_Cmsghdr {
    uint64_t cmsgLen;
    int32_t cmsgLevel;
    int32_t cmsgType;
} km_c_Cmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Cmsghdr_t) == 16, "km_c_Cmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLen) == 0, "km_c_Cmsghdr_t.cmsgLen offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgLevel) == 8, "km_c_Cmsghdr_t.cmsgLevel offset mismatch");
_Static_assert(offsetof(km_c_Cmsghdr_t, cmsgType) == 12, "km_c_Cmsghdr_t.cmsgType offset mismatch");
#endif

typedef struct km_c_Passwd {
    void* pwName;
    void* pwPasswd;
    int32_t pwUid;
    int32_t pwGid;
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

typedef struct km_c_Statvfs {
    uint64_t fBsize;
    uint64_t fFrsize;
    uint64_t fBlocks;
    uint64_t fBfree;
    uint64_t fBavail;
    uint64_t fFiles;
    uint64_t fFfree;
    uint64_t fFavail;
    uint64_t fFsid;
    uint64_t fFlag;
    uint64_t fNamemax;
} km_c_Statvfs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Statvfs_t) == 88, "km_c_Statvfs_t size mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBsize) == 0, "km_c_Statvfs_t.fBsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFrsize) == 8, "km_c_Statvfs_t.fFrsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBlocks) == 16, "km_c_Statvfs_t.fBlocks offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBfree) == 24, "km_c_Statvfs_t.fBfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBavail) == 32, "km_c_Statvfs_t.fBavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFiles) == 40, "km_c_Statvfs_t.fFiles offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFfree) == 48, "km_c_Statvfs_t.fFfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFavail) == 56, "km_c_Statvfs_t.fFavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFsid) == 64, "km_c_Statvfs_t.fFsid offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFlag) == 72, "km_c_Statvfs_t.fFlag offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fNamemax) == 80, "km_c_Statvfs_t.fNamemax offset mismatch");
#endif

typedef struct km_c_Tm {
    int32_t tmSec;
    int32_t tmMin;
    int32_t tmHour;
    int32_t tmMday;
    int32_t tmMon;
    int32_t tmYear;
    int32_t tmWday;
    int32_t tmYday;
    int32_t tmIsdst;
    int64_t tmGmtoff;
    void* tmZone;
} km_c_Tm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tm_t) == 56, "km_c_Tm_t size mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmSec) == 0, "km_c_Tm_t.tmSec offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMin) == 4, "km_c_Tm_t.tmMin offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmHour) == 8, "km_c_Tm_t.tmHour offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMday) == 12, "km_c_Tm_t.tmMday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMon) == 16, "km_c_Tm_t.tmMon offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYear) == 20, "km_c_Tm_t.tmYear offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmWday) == 24, "km_c_Tm_t.tmWday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYday) == 28, "km_c_Tm_t.tmYday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmIsdst) == 32, "km_c_Tm_t.tmIsdst offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmGmtoff) == 40, "km_c_Tm_t.tmGmtoff offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmZone) == 48, "km_c_Tm_t.tmZone offset mismatch");
#endif

typedef struct km_c_Ucred {
    int32_t pid;
    int32_t uid;
    int32_t gid;
} km_c_Ucred_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ucred_t) == 12, "km_c_Ucred_t size mismatch");
_Static_assert(offsetof(km_c_Ucred_t, pid) == 0, "km_c_Ucred_t.pid offset mismatch");
_Static_assert(offsetof(km_c_Ucred_t, uid) == 4, "km_c_Ucred_t.uid offset mismatch");
_Static_assert(offsetof(km_c_Ucred_t, gid) == 8, "km_c_Ucred_t.gid offset mismatch");
#endif

void* libcUnixRedoxErrnoLocation(void);
int32_t libcUnixRedoxStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixRedoxDirfd(void* dirp);
int32_t libcUnixRedoxPipe2(void* fds, int32_t flags);
int32_t libcUnixRedoxGetdtablesize(void);
int32_t libcUnixRedoxGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixRedoxGetresuid(void* ruid, void* euid, void* suid);
int32_t libcUnixRedoxSetresgid(int32_t rgid, int32_t egid, int32_t sgid);
int32_t libcUnixRedoxSetresuid(int32_t ruid, int32_t euid, int32_t suid);
void* libcUnixRedoxGetgrent(void);
void libcUnixRedoxSetgrent(void);
void libcUnixRedoxEndgrent(void);
void* libcUnixRedoxGetgrgid(int32_t gid);
int32_t libcUnixRedoxGetgrgidR(int32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
void* libcUnixRedoxGetgrnam(const char* name);
int32_t libcUnixRedoxGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixRedoxGetgrouplist(const char* user, int32_t group, void* groups, void* ngroups);
void* libcUnixRedoxMemalign(uint64_t align, uint64_t size);
int32_t libcUnixRedoxGetnameinfo(void* addr, uint32_t addrlen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int32_t libcUnixRedoxPthreadAtfork(void* prepare, void* parent, void* child);
int32_t libcUnixRedoxPthreadCreate(void* tid, void* attr, void* start, void* arg);
int32_t libcUnixRedoxPthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixRedoxOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
void* libcUnixRedoxGetpwent(void);
void libcUnixRedoxSetpwent(void);
void libcUnixRedoxEndpwent(void);
int32_t libcUnixRedoxGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixRedoxGetpwuidR(int32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixRedoxPthreadSigmask(int32_t how, void* set, void* oldset);
int32_t libcUnixRedoxPthreadCancel(void* thread);
int32_t libcUnixRedoxPthreadKill(void* thread, int32_t sig);
int32_t libcUnixRedoxSigtimedwait(void* set, void* sig, void* timeout);
int32_t libcUnixRedoxSigwait(void* set, void* sig);
int32_t libcUnixRedoxGetsubopt(void* optionp, void* tokens, void* valuep);
int32_t libcUnixRedoxMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixRedoxMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
void* libcUnixRedoxReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
int32_t libcUnixRedoxRenameat2(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, uint32_t flags);
void libcUnixRedoxExplicitBzero(void* p, uint64_t len);
uint64_t libcUnixRedoxStrlcat(char* dst, const char* src, uint64_t siz);
uint64_t libcUnixRedoxStrlcpy(char* dst, const char* src, uint64_t siz);
int32_t libcUnixRedoxEpollCreate(int32_t size);
int32_t libcUnixRedoxEpollCreate1(int32_t flags);
int32_t libcUnixRedoxEpollWait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout);
int32_t libcUnixRedoxEpollCtl(int32_t epfd, int32_t op, int32_t fd, void* event);
int32_t libcUnixRedoxIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixRedoxMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixRedoxMsync(void* addr, uint64_t len, int32_t flags);
int32_t libcUnixRedoxMprotect(void* addr, uint64_t len, int32_t prot);
int32_t libcUnixRedoxShmOpen(const char* name, int32_t oflag, int32_t mode);
int32_t libcUnixRedoxShmUnlink(const char* name);
int32_t libcUnixRedoxGetpriority(int32_t which, uint32_t who);
int32_t libcUnixRedoxSetpriority(int32_t which, uint32_t who, int32_t prio);
int32_t libcUnixRedoxGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixRedoxSetrlimit(int32_t resource, void* rlim);
void* libcUnixRedoxCmsgData(void* cmsg);
void* libcUnixRedoxCmsgFirsthdr(void* mhdr);
void* libcUnixRedoxCmsgNxthdr(void* mhdr, void* cmsg);
int32_t libcUnixRedoxBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixRedoxRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int64_t libcUnixRedoxRecvmsg(int32_t arg0Socket, void* msg, int32_t flags);
int64_t libcUnixRedoxSendmsg(int32_t arg0Socket, void* msg, int32_t flags);
int32_t libcUnixRedoxFutimens(int32_t fd, void* times);
int64_t libcUnixRedoxPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixRedoxPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixRedoxReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixRedoxWritev(int32_t fd, void* iov, int32_t iovcnt);
int32_t libcUnixRedoxUname(void* utsname);
int32_t libcUnixRedoxGettimeofday(void* tp, void* tz);
int32_t libcUnixRedoxClockGettime(int32_t clkId, void* tp);
uint64_t libcUnixRedoxStrftime(char* s, uint64_t max, const char* format, void* tm);
int32_t libcUnixRedoxLoginTty(int32_t fd);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_REDOX_UNIX_REDOX_WRAPPER_H */
