#ifndef LIBC_UNIX_LINUXLIKE_UNIX_LINUXLIKE_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_UNIX_LINUXLIKE_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint32_t aiAddrlen;
    void* aiAddr;
    void* aiCanonname;
    void* aiNext;
} km_c_Addrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Addrinfo_t) == 48, "km_c_Addrinfo_t size mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFlags) == 0, "km_c_Addrinfo_t.aiFlags offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFamily) == 4, "km_c_Addrinfo_t.aiFamily offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiSocktype) == 8, "km_c_Addrinfo_t.aiSocktype offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiProtocol) == 12, "km_c_Addrinfo_t.aiProtocol offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 16, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 24, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 32, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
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

typedef struct km_c_SchedParam {
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 4, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 0, "km_c_SchedParam_t.schedPriority offset mismatch");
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
    uint8_t intPCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intNCsPrecedes;
    uint8_t intNSepBySpace;
    uint8_t intPSignPosn;
    uint8_t intNSignPosn;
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
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 88, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 89, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 90, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 91, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 92, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 93, "km_c_Lconv_t.intNSignPosn offset mismatch");
#endif

typedef struct km_c_Ifaddrs {
    void* ifaNext;
    void* ifaName;
    uint32_t ifaFlags;
    void* ifaAddr;
    void* ifaNetmask;
    void* ifaIfu;
    void* ifaData;
} km_c_Ifaddrs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Ifaddrs_t) == 56, "km_c_Ifaddrs_t size mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNext) == 0, "km_c_Ifaddrs_t.ifaNext offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaName) == 8, "km_c_Ifaddrs_t.ifaName offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaFlags) == 16, "km_c_Ifaddrs_t.ifaFlags offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaAddr) == 24, "km_c_Ifaddrs_t.ifaAddr offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaNetmask) == 32, "km_c_Ifaddrs_t.ifaNetmask offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaIfu) == 40, "km_c_Ifaddrs_t.ifaIfu offset mismatch");
_Static_assert(offsetof(km_c_Ifaddrs_t, ifaData) == 48, "km_c_Ifaddrs_t.ifaData offset mismatch");
#endif

typedef struct km_c_Arphdr {
    uint16_t arHrd;
    uint16_t arPro;
    uint8_t arHln;
    uint8_t arPln;
    uint16_t arOp;
} km_c_Arphdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Arphdr_t) == 8, "km_c_Arphdr_t size mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arHrd) == 0, "km_c_Arphdr_t.arHrd offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arPro) == 2, "km_c_Arphdr_t.arPro offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arHln) == 4, "km_c_Arphdr_t.arHln offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arPln) == 5, "km_c_Arphdr_t.arPln offset mismatch");
_Static_assert(offsetof(km_c_Arphdr_t, arOp) == 6, "km_c_Arphdr_t.arOp offset mismatch");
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

typedef struct km_c_FileCloneRange {
    int64_t srcFd;
    uint64_t srcOffset;
    uint64_t srcLength;
    uint64_t destOffset;
} km_c_FileCloneRange_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FileCloneRange_t) == 32, "km_c_FileCloneRange_t size mismatch");
_Static_assert(offsetof(km_c_FileCloneRange_t, srcFd) == 0, "km_c_FileCloneRange_t.srcFd offset mismatch");
_Static_assert(offsetof(km_c_FileCloneRange_t, srcOffset) == 8, "km_c_FileCloneRange_t.srcOffset offset mismatch");
_Static_assert(offsetof(km_c_FileCloneRange_t, srcLength) == 16, "km_c_FileCloneRange_t.srcLength offset mismatch");
_Static_assert(offsetof(km_c_FileCloneRange_t, destOffset) == 24, "km_c_FileCloneRange_t.destOffset offset mismatch");
#endif

typedef struct km_c_SockFilter {
    uint16_t code;
    uint8_t jt;
    uint8_t jf;
    uint32_t k;
} km_c_SockFilter_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockFilter_t) == 8, "km_c_SockFilter_t size mismatch");
_Static_assert(offsetof(km_c_SockFilter_t, code) == 0, "km_c_SockFilter_t.code offset mismatch");
_Static_assert(offsetof(km_c_SockFilter_t, jt) == 2, "km_c_SockFilter_t.jt offset mismatch");
_Static_assert(offsetof(km_c_SockFilter_t, jf) == 3, "km_c_SockFilter_t.jf offset mismatch");
_Static_assert(offsetof(km_c_SockFilter_t, k) == 4, "km_c_SockFilter_t.k offset mismatch");
#endif

typedef struct km_c_SockFprog {
    uint16_t len;
    void* filter;
} km_c_SockFprog_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockFprog_t) == 16, "km_c_SockFprog_t size mismatch");
_Static_assert(offsetof(km_c_SockFprog_t, len) == 0, "km_c_SockFprog_t.len offset mismatch");
_Static_assert(offsetof(km_c_SockFprog_t, filter) == 8, "km_c_SockFprog_t.filter offset mismatch");
#endif

typedef struct km_c_EpollEvent {
    uint32_t events;
    uint64_t u64;
} km_c_EpollEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_EpollEvent_t) == 16, "km_c_EpollEvent_t size mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, events) == 0, "km_c_EpollEvent_t.events offset mismatch");
_Static_assert(offsetof(km_c_EpollEvent_t, u64) == 8, "km_c_EpollEvent_t.u64 offset mismatch");
#endif

int32_t libcUnixLinuxlikeIoctl(int32_t fd, uint64_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLibcCurrentSigrtmax(void);
int32_t libcUnixLinuxlikeLibcCurrentSigrtmin(void);
int32_t libcUnixLinuxlikeSemDestroy(void* sem);
int32_t libcUnixLinuxlikeSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixLinuxlikeFdatasync(int32_t fd);
int32_t libcUnixLinuxlikeMincore(void* addr, uint64_t len, void* vec);
int32_t libcUnixLinuxlikeClockGetres(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeClockGettime(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeClockSettime(int32_t clkId, void* tp);
int32_t libcUnixLinuxlikeClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixLinuxlikeGetitimer(int32_t which, void* currValue);
int32_t libcUnixLinuxlikeSetitimer(int32_t which, void* newValue, void* oldValue);
int32_t libcUnixLinuxlikeDirfd(void* dirp);
void* libcUnixLinuxlikeMemalign(uint64_t align, uint64_t size);
int32_t libcUnixLinuxlikeSetgroups(uint64_t ngroups, void* ptr);
int32_t libcUnixLinuxlikePipe2(void* fds, int32_t flags);
int32_t libcUnixLinuxlikeStatfs(const char* path, void* buf);
int32_t libcUnixLinuxlikeFstatfs(int32_t fd, void* buf);
void* libcUnixLinuxlikeMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcUnixLinuxlikePosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixLinuxlikeFutimens(int32_t fd, void* times);
int32_t libcUnixLinuxlikeUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
void* libcUnixLinuxlikeDuplocale(void* base);
void libcUnixLinuxlikeFreelocale(void* loc);
void* libcUnixLinuxlikeNewlocale(int32_t mask, const char* locale, void* base);
void* libcUnixLinuxlikeUselocale(void* loc);
int32_t libcUnixLinuxlikeMknodat(int32_t dirfd, const char* pathname, uint32_t mode, uint64_t dev);
int32_t libcUnixLinuxlikePtsnameR(int32_t fd, char* buf, uint64_t buflen);
int32_t libcUnixLinuxlikeClearenv(void);
int32_t libcUnixLinuxlikeWaitid(uint32_t idtype, uint32_t id, void* infop, int32_t options);
int32_t libcUnixLinuxlikeGetresuid(void* ruid, void* euid, void* suid);
int32_t libcUnixLinuxlikeGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixLinuxlikeAcct(const char* filename);
int32_t libcUnixLinuxlikeBrk(void* addr);
void* libcUnixLinuxlikeSbrk(int64_t increment);
int32_t libcUnixLinuxlikeVfork(void);
int32_t libcUnixLinuxlikeSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcUnixLinuxlikeSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcUnixLinuxlikeWait4(int32_t pid, void* status, int32_t options, void* rusage);
int32_t libcUnixLinuxlikeLoginTty(int32_t fd);
int32_t libcUnixLinuxlikeExecvpe(const char* file, void* argv, void* envp);
int32_t libcUnixLinuxlikeFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixLinuxlikeGetifaddrs(void* ifap);
void libcUnixLinuxlikeFreeifaddrs(void* ifa);
int32_t libcUnixLinuxlikeBind(int32_t arg0Socket, void* address, uint32_t addressLen);
int64_t libcUnixLinuxlikeWritev(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixLinuxlikeReadv(int32_t fd, void* iov, int32_t iovcnt);
int64_t libcUnixLinuxlikeSendmsg(int32_t fd, void* msg, int32_t flags);
int64_t libcUnixLinuxlikeRecvmsg(int32_t fd, void* msg, int32_t flags);
int32_t libcUnixLinuxlikeUname(void* buf);
char* libcUnixLinuxlikeStrchrnul(const char* s, int32_t c);
uint64_t libcUnixLinuxlikeStrftime(char* s, uint64_t max, const char* format, void* tm);
uint64_t libcUnixLinuxlikeStrftimeL(char* s, uint64_t max, const char* format, void* tm, void* locale);
char* libcUnixLinuxlikeStrptime(const char* s, const char* format, void* tm);
int32_t libcUnixLinuxlikeMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixLinuxlikeMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixLinuxlikeGetdomainname(char* name, uint64_t len);
int32_t libcUnixLinuxlikeSetdomainname(const char* name, uint64_t len);
void* libcUnixLinuxlikeIfNameindex(void);
void libcUnixLinuxlikeIfFreenameindex(void* ptr);
int32_t libcUnixLinuxlikeGetpwnamR(const char* name, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeGetpwuidR(uint32_t uid, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeFstatfs64(int32_t fd, void* buf);
int32_t libcUnixLinuxlikeStatvfs64(const char* path, void* buf);
int32_t libcUnixLinuxlikeFstatvfs64(int32_t fd, void* buf);
int32_t libcUnixLinuxlikeStatfs64(const char* path, void* buf);
int32_t libcUnixLinuxlikeCreat64(const char* path, uint32_t mode);
int32_t libcUnixLinuxlikeFstat64(int32_t fildes, void* buf);
int32_t libcUnixLinuxlikeFstatat64(int32_t dirfd, const char* pathname, void* buf, int32_t flags);
int32_t libcUnixLinuxlikeFtruncate64(int32_t fd, int64_t length);
int64_t libcUnixLinuxlikeLseek64(int32_t fd, int64_t offset, int32_t whence);
int32_t libcUnixLinuxlikeLstat64(const char* path, void* buf);
void* libcUnixLinuxlikeMmap64(void* addr, uint64_t len, int32_t prot, int32_t flags, int32_t fd, int64_t offset);
int32_t libcUnixLinuxlikeOpen64(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeOpenat64(int32_t fd, const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikePosixFadvise64(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int64_t libcUnixLinuxlikePread64(int32_t fd, void* buf, uint64_t count, int64_t offset);
int64_t libcUnixLinuxlikePwrite64(int32_t fd, void* buf, uint64_t count, int64_t offset);
void* libcUnixLinuxlikeReaddir64(void* dirp);
int32_t libcUnixLinuxlikeReaddir64R(void* dirp, void* entry, void* result);
int32_t libcUnixLinuxlikeStat64(const char* path, void* buf);
int32_t libcUnixLinuxlikeTruncate64(const char* path, int64_t length);
int64_t libcUnixLinuxlikePreadv64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikePwritev64(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeStatx(int32_t dirfd, const char* pathname, int32_t flags, uint32_t mask, void* statxbuf);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_UNIX_LINUXLIKE_WRAPPER_H */
