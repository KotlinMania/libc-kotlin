#ifndef LIBC_UNIX_BSD_UNIX_BSD_WRAPPER_H
#define LIBC_UNIX_BSD_UNIX_BSD_WRAPPER_H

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
    int64_t pwChange;
    void* pwClass;
    void* pwGecos;
    void* pwDir;
    void* pwShell;
    int64_t pwExpire;
    int32_t pwFields;
} km_c_Passwd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Passwd_t) == 80, "km_c_Passwd_t size mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwName) == 0, "km_c_Passwd_t.pwName offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwPasswd) == 8, "km_c_Passwd_t.pwPasswd offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwUid) == 16, "km_c_Passwd_t.pwUid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGid) == 20, "km_c_Passwd_t.pwGid offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwChange) == 24, "km_c_Passwd_t.pwChange offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwClass) == 32, "km_c_Passwd_t.pwClass offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwGecos) == 40, "km_c_Passwd_t.pwGecos offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwDir) == 48, "km_c_Passwd_t.pwDir offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwShell) == 56, "km_c_Passwd_t.pwShell offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwExpire) == 64, "km_c_Passwd_t.pwExpire offset mismatch");
_Static_assert(offsetof(km_c_Passwd_t, pwFields) == 72, "km_c_Passwd_t.pwFields offset mismatch");
#endif

typedef struct km_c_Ifaddrs {
    void* ifaNext;
    void* ifaName;
    uint32_t ifaFlags;
    void* ifaAddr;
    void* ifaNetmask;
    void* ifaDstaddr;
    void* ifaData;
} km_c_Ifaddrs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ifaddrs_t) == 56, "km_c_Ifaddrs_t size mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNext) == 0, "km_c_Ifaddrs_t.ifaNext offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaName) == 8, "km_c_Ifaddrs_t.ifaName offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaFlags) == 16, "km_c_Ifaddrs_t.ifaFlags offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaAddr) == 24, "km_c_Ifaddrs_t.ifaAddr offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNetmask) == 32, "km_c_Ifaddrs_t.ifaNetmask offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaDstaddr) == 40, "km_c_Ifaddrs_t.ifaDstaddr offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaData) == 48, "km_c_Ifaddrs_t.ifaData offset mismatch");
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

typedef struct km_c_IfNameindex {
    uint32_t ifIndex;
    void* ifName;
} km_c_IfNameindex_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IfNameindex_t) == 16, "km_c_IfNameindex_t size mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifIndex) == 0, "km_c_IfNameindex_t.ifIndex offset mismatch");
_Static_assert(offsetof(km_c_IfNameindex_t, ifName) == 8, "km_c_IfNameindex_t.ifName offset mismatch");
#endif

typedef struct km_c_RegexT {
    int32_t reMagic;
    uint64_t reNsub;
    void* reEndp;
    void* reG;
} km_c_RegexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegexT_t) == 32, "km_c_RegexT_t size mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reMagic) == 0, "km_c_RegexT_t.reMagic offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reNsub) == 8, "km_c_RegexT_t.reNsub offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reEndp) == 16, "km_c_RegexT_t.reEndp offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reG) == 24, "km_c_RegexT_t.reG offset mismatch");
#endif

typedef struct km_c_RegmatchT {
    int64_t rmSo;
    int64_t rmEo;
} km_c_RegmatchT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegmatchT_t) == 16, "km_c_RegmatchT_t size mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmSo) == 0, "km_c_RegmatchT_t.rmSo offset mismatch");
_Static_assert(offsetof(km_c_RegmatchT_t, rmEo) == 8, "km_c_RegmatchT_t.rmEo offset mismatch");
#endif

typedef struct km_c_Option {
    void* name;
    int32_t hasArg;
    void* flag;
    int32_t value;
} km_c_Option_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Option_t) == 32, "km_c_Option_t size mismatch");
_Static_assert(offsetof(km_c_Option_t, name) == 0, "km_c_Option_t.name offset mismatch");
_Static_assert(offsetof(km_c_Option_t, hasArg) == 8, "km_c_Option_t.hasArg offset mismatch");
_Static_assert(offsetof(km_c_Option_t, flag) == 16, "km_c_Option_t.flag offset mismatch");
_Static_assert(offsetof(km_c_Option_t, value) == 24, "km_c_Option_t.value offset mismatch");
#endif

int32_t libcUnixBsdGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixBsdSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixBsdStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixBsdAbs(int32_t i);
int64_t libcUnixBsdLabs(int64_t i);
int32_t libcUnixBsdRand(void);
void libcUnixBsdSrand(uint32_t seed);
int32_t libcUnixBsdGetifaddrs(void* ifap);
void libcUnixBsdFreeifaddrs(void* ifa);
int32_t libcUnixBsdSetgroups(int32_t ngroups, void* ptr);
int32_t libcUnixBsdSetlogin(const char* name);
int32_t libcUnixBsdIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixBsdKqueue(void);
int32_t libcUnixBsdUnmount(const char* target, int32_t arg);
int32_t libcUnixBsdSyscall(int32_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdGetpwent(void);
void libcUnixBsdSetpwent(void);
void libcUnixBsdEndpwent(void);
void libcUnixBsdEndgrent(void);
void* libcUnixBsdGetgrent(void);
const char* libcUnixBsdGetprogname(void);
void libcUnixBsdSetprogname(const char* name);
int32_t libcUnixBsdGetloadavg(void* loadavg, int32_t nelem);
void* libcUnixBsdIfNameindex(void);
void libcUnixBsdIfFreenameindex(void* ptr);
int32_t libcUnixBsdGetpeereid(int32_t arg0Socket, void* euid, void* egid);
int32_t libcUnixBsdGlob(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixBsdGlobfree(void* pglob);
int32_t libcUnixBsdPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixBsdShmUnlink(const char* name);
void libcUnixBsdSeekdir(void* dirp, int64_t loc);
int64_t libcUnixBsdTelldir(void* dirp);
int32_t libcUnixBsdMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixBsdMsync(void* addr, uint64_t len, int32_t flags);
int64_t libcUnixBsdRecvfrom(int32_t arg0Socket, void* buf, uint64_t len, int32_t flags, void* addr, void* addrlen);
int32_t libcUnixBsdMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixBsdFutimes(int32_t fd, void* times);
char* libcUnixBsdNlLanginfo(int32_t item);
int32_t libcUnixBsdBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixBsdWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixBsdReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixBsdSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixBsdRecvmsg(int32_t fd, void* msg, int32_t flags);
void libcUnixBsdSync(void);
int32_t libcUnixBsdGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdSigaltstack(void* ss, void* oss);
int32_t libcUnixBsdSigsuspend(void* mask);
int32_t libcUnixBsdSemClose(void* sem);
int32_t libcUnixBsdGetdtablesize(void);
int32_t libcUnixBsdGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcUnixBsdSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixBsdGetgrnam(const char* name);
int32_t libcUnixBsdPthreadCancel(uint64_t thread);
int32_t libcUnixBsdPthreadKill(uint64_t thread, int32_t sig);
int32_t libcUnixBsdSchedGetPriorityMin(int32_t policy);
int32_t libcUnixBsdSchedGetPriorityMax(int32_t policy);
int32_t libcUnixBsdSemUnlink(const char* name);
int32_t libcUnixBsdGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdSigwait(void* set, void* sig);
int32_t libcUnixBsdPthreadAtfork(void* prepare, void* parent, void* child);
void* libcUnixBsdGetgrgid(uint32_t gid);
void* libcUnixBsdPopen(const char* command, const char* mode);
int32_t libcUnixBsdFaccessat(int32_t dirfd, const char* pathname, int32_t mode, int32_t flags);
int32_t libcUnixBsdPthreadCreate(void* native, void* attr, void* f, void* value);
int32_t libcUnixBsdAcct(const char* filename);
int32_t libcUnixBsdWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixBsdGetitimer(int32_t which, void* currValue);
int32_t libcUnixBsdSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixBsdRegcomp(void* preg, const char* pattern, int32_t cflags);
int32_t libcUnixBsdRegexec(void* preg, const char* input, uint64_t nmatch, void* pmatch, int32_t eflags);
uint64_t libcUnixBsdRegerror(int32_t errcode, void* preg, char* errbuf, uint64_t errbufSize);
void libcUnixBsdRegfree(void* preg);
uint32_t libcUnixBsdArc4random(void);
void libcUnixBsdArc4randomBuf(void* buf, uint64_t size);
uint32_t libcUnixBsdArc4randomUniform(uint32_t l);
double libcUnixBsdDrand48(void);
double libcUnixBsdErand48(void* xseed);
int64_t libcUnixBsdLrand48(void);
int64_t libcUnixBsdNrand48(void* xseed);
int64_t libcUnixBsdMrand48(void);
int64_t libcUnixBsdJrand48(void* xseed);
void libcUnixBsdSrand48(int64_t seed);
void* libcUnixBsdSeed48(void* xseed);
void libcUnixBsdLcong48(void* p);
int32_t libcUnixBsdGetoptLong(int32_t argc, void* argv, const char* optstring, void* longopts, void* longindex);
uint64_t libcUnixBsdStrftime(char* buf, uint64_t maxsize, const char* format, void* timeptr);
uint64_t libcUnixBsdStrftimeL(char* buf, uint64_t maxsize, const char* format, void* timeptr, void* locale);
char* libcUnixBsdDevname(int32_t dev, uint16_t modeT);
int32_t libcUnixBsdIssetugid(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_UNIX_BSD_WRAPPER_H */
