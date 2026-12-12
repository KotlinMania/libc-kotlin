#ifndef LIBC_UNIX_NEWLIB_UNIX_NEWLIB_WRAPPER_H
#define LIBC_UNIX_NEWLIB_UNIX_NEWLIB_WRAPPER_H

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
    uint32_t aiAddrlen;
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

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Lconv {
    void* decimalPoint;
    void* thousandsSep;
    void* grouping;
    void* intCurrSymbol;
    void* currencySymbol;
    void* monDecimalPoint;
    void* monThousandsSep;
    void* monGrouping;
    void* positiveSign;
    void* negativeSign;
    uint8_t intFracDigits;
    uint8_t fracDigits;
    uint8_t pCsPrecedes;
    uint8_t pSepBySpace;
    uint8_t nCsPrecedes;
    uint8_t nSepBySpace;
    uint8_t pSignPosn;
    uint8_t nSignPosn;
    uint8_t intNCsPrecedes;
    uint8_t intNSepBySpace;
    uint8_t intNSignPosn;
    uint8_t intPCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intPSignPosn;
} km_c_Lconv_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Lconv_t) == 96, "km_c_Lconv_t size mismatch");
_Static_assert(offsetof(km_c_Lconv_t, decimalPoint) == 0, "km_c_Lconv_t.decimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, thousandsSep) == 8, "km_c_Lconv_t.thousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, grouping) == 16, "km_c_Lconv_t.grouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intCurrSymbol) == 24, "km_c_Lconv_t.intCurrSymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, currencySymbol) == 32, "km_c_Lconv_t.currencySymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monDecimalPoint) == 40, "km_c_Lconv_t.monDecimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monThousandsSep) == 48, "km_c_Lconv_t.monThousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monGrouping) == 56, "km_c_Lconv_t.monGrouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, positiveSign) == 64, "km_c_Lconv_t.positiveSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, negativeSign) == 72, "km_c_Lconv_t.negativeSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intFracDigits) == 80, "km_c_Lconv_t.intFracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracDigits) == 81, "km_c_Lconv_t.fracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pCsPrecedes) == 82, "km_c_Lconv_t.pCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSepBySpace) == 83, "km_c_Lconv_t.pSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nCsPrecedes) == 84, "km_c_Lconv_t.nCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSepBySpace) == 85, "km_c_Lconv_t.nSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSignPosn) == 86, "km_c_Lconv_t.pSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSignPosn) == 87, "km_c_Lconv_t.nSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 88, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 89, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 90, "km_c_Lconv_t.intNSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 91, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 92, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 93, "km_c_Lconv_t.intPSignPosn offset mismatch");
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
} km_c_Tm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tm_t) == 36, "km_c_Tm_t size mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmSec) == 0, "km_c_Tm_t.tmSec offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMin) == 4, "km_c_Tm_t.tmMin offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmHour) == 8, "km_c_Tm_t.tmHour offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMday) == 12, "km_c_Tm_t.tmMday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMon) == 16, "km_c_Tm_t.tmMon offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYear) == 20, "km_c_Tm_t.tmYear offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmWday) == 24, "km_c_Tm_t.tmWday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYday) == 28, "km_c_Tm_t.tmYday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmIsdst) == 32, "km_c_Tm_t.tmIsdst offset mismatch");
#endif

typedef struct km_c_Statvfs {
    uint64_t fBsize;
    uint64_t fFrsize;
    uint64_t fBlocks;
    uint64_t fBfree;
    uint64_t fBavail;
    uint32_t fFiles;
    uint32_t fFfree;
    uint32_t fFavail;
    uint64_t fFsid;
    uint64_t fFlag;
    uint64_t fNamemax;
} km_c_Statvfs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Statvfs_t) == 80, "km_c_Statvfs_t size mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBsize) == 0, "km_c_Statvfs_t.fBsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFrsize) == 8, "km_c_Statvfs_t.fFrsize offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBlocks) == 16, "km_c_Statvfs_t.fBlocks offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBfree) == 24, "km_c_Statvfs_t.fBfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fBavail) == 32, "km_c_Statvfs_t.fBavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFiles) == 40, "km_c_Statvfs_t.fFiles offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFfree) == 44, "km_c_Statvfs_t.fFfree offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFavail) == 48, "km_c_Statvfs_t.fFavail offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFsid) == 56, "km_c_Statvfs_t.fFsid offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fFlag) == 64, "km_c_Statvfs_t.fFlag offset mismatch");
_Static_assert(offsetof(km_c_Statvfs_t, fNamemax) == 72, "km_c_Statvfs_t.fNamemax offset mismatch");
#endif

typedef struct km_c_StackT {
    void* ssSp;
    int32_t ssFlags;
    int32_t ssSize;
} km_c_StackT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_StackT_t) == 16, "km_c_StackT_t size mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSp) == 0, "km_c_StackT_t.ssSp offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssFlags) == 8, "km_c_StackT_t.ssFlags offset mismatch");
_Static_assert(offsetof(km_c_StackT_t, ssSize) == 12, "km_c_StackT_t.ssSize offset mismatch");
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

int32_t libcUnixNewlibGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixNewlibSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixNewlibStrerrorR(int32_t errnum, char* buf, uint64_t buflen);
int32_t libcUnixNewlibSemDestroy(void* sem);
int32_t libcUnixNewlibSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixNewlibAbs(int32_t i);
int64_t libcUnixNewlibLabs(int64_t i);
int32_t libcUnixNewlibRand(void);
void libcUnixNewlibSrand(uint32_t seed);
int32_t libcUnixNewlibBind(int32_t fd, void* addr, uint32_t len);
int32_t libcUnixNewlibClockSettime(uint64_t clockId, void* tp);
int32_t libcUnixNewlibClockGettime(uint64_t clockId, void* tp);
int32_t libcUnixNewlibClockGetres(uint64_t clockId, void* res);
int32_t libcUnixNewlibClosesocket(int32_t sockfd);
int32_t libcUnixNewlibIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcUnixNewlibRecvfrom(int32_t fd, void* buf, uint64_t n, int32_t flags, void* addr, void* addrLen);
int32_t libcUnixNewlibGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
void* libcUnixNewlibMemalign(uint64_t align, uint64_t size);
int32_t libcUnixNewlibFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixNewlibGettimeofday(void* tp, void* tz);
int32_t libcUnixNewlibGetgrgidR(uint32_t gid, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNewlibSigaltstack(void* ss, void* oss);
int32_t libcUnixNewlibSemClose(void* sem);
int32_t libcUnixNewlibGetdtablesize(void);
int32_t libcUnixNewlibGetgrnamR(const char* name, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNewlibPthreadSigmask(int32_t how, void* set, void* oldset);
void* libcUnixNewlibSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcUnixNewlibGetgrnam(const char* name);
int32_t libcUnixNewlibPthreadKill(uint64_t thread, int32_t sig);
int32_t libcUnixNewlibSemUnlink(const char* name);
int32_t libcUnixNewlibDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixNewlibGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNewlibGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixNewlibSigwait(void* set, void* sig);
int32_t libcUnixNewlibPthreadAtfork(void* prepare, void* parent, void* child);
void* libcUnixNewlibGetgrgid(uint32_t gid);
void* libcUnixNewlibPopen(const char* command, const char* mode);
int32_t libcUnixNewlibUname(void* buf);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_NEWLIB_UNIX_NEWLIB_WRAPPER_H */
