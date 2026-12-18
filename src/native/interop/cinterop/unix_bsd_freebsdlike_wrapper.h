#ifndef LIBC_UNIX_BSD_FREEBSDLIKE_UNIX_BSD_FREEBSDLIKE_WRAPPER_H
#define LIBC_UNIX_BSD_FREEBSDLIKE_UNIX_BSD_FREEBSDLIKE_WRAPPER_H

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
    int aiFlags;
    int aiFamily;
    int aiSocktype;
    int aiProtocol;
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

typedef struct km_c_SchedParam {
    int schedPriority;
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

typedef struct km_c_Flock {
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
    short lType;
    short lWhence;
    int lSysid;
} km_c_Flock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock_t) == 32, "km_c_Flock_t size mismatch");
_Static_assert(offsetof(km_c_Flock_t, lStart) == 0, "km_c_Flock_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lLen) == 8, "km_c_Flock_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lPid) == 16, "km_c_Flock_t.lPid offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lType) == 20, "km_c_Flock_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lWhence) == 22, "km_c_Flock_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock_t, lSysid) == 24, "km_c_Flock_t.lSysid offset mismatch");
#endif

typedef struct km_c_SfHdtr {
    void* headers;
    int hdrCnt;
    void* trailers;
    int trlCnt;
} km_c_SfHdtr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SfHdtr_t) == 32, "km_c_SfHdtr_t size mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, headers) == 0, "km_c_SfHdtr_t.headers offset mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, hdrCnt) == 8, "km_c_SfHdtr_t.hdrCnt offset mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, trailers) == 16, "km_c_SfHdtr_t.trailers offset mismatch");
_Static_assert(offsetof(km_c_SfHdtr_t, trlCnt) == 24, "km_c_SfHdtr_t.trlCnt offset mismatch");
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
    char intFracDigits;
    char fracDigits;
    char pCsPrecedes;
    char pSepBySpace;
    char nCsPrecedes;
    char nSepBySpace;
    char pSignPosn;
    char nSignPosn;
    char intPCsPrecedes;
    char intNCsPrecedes;
    char intPSepBySpace;
    char intNSepBySpace;
    char intPSignPosn;
    char intNSignPosn;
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
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 89, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 90, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 91, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 92, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 93, "km_c_Lconv_t.intNSignPosn offset mismatch");
#endif

typedef struct km_c_Rtprio {
    unsigned short type;
    unsigned short prio;
} km_c_Rtprio_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rtprio_t) == 4, "km_c_Rtprio_t size mismatch");
_Static_assert(offsetof(km_c_Rtprio_t, type) == 0, "km_c_Rtprio_t.type offset mismatch");
_Static_assert(offsetof(km_c_Rtprio_t, prio) == 2, "km_c_Rtprio_t.prio offset mismatch");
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

typedef struct km_c_BpfProgram {
    unsigned int bfLen;
    void* bfInsns;
} km_c_BpfProgram_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfProgram_t) == 16, "km_c_BpfProgram_t size mismatch");
_Static_assert(offsetof(km_c_BpfProgram_t, bfLen) == 0, "km_c_BpfProgram_t.bfLen offset mismatch");
_Static_assert(offsetof(km_c_BpfProgram_t, bfInsns) == 8, "km_c_BpfProgram_t.bfInsns offset mismatch");
#endif

typedef struct km_c_BpfStat {
    unsigned int bsRecv;
    unsigned int bsDrop;
} km_c_BpfStat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfStat_t) == 8, "km_c_BpfStat_t size mismatch");
_Static_assert(offsetof(km_c_BpfStat_t, bsRecv) == 0, "km_c_BpfStat_t.bsRecv offset mismatch");
_Static_assert(offsetof(km_c_BpfStat_t, bsDrop) == 4, "km_c_BpfStat_t.bsDrop offset mismatch");
#endif

typedef struct km_c_BpfVersion {
    unsigned short bvMajor;
    unsigned short bvMinor;
} km_c_BpfVersion_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfVersion_t) == 4, "km_c_BpfVersion_t size mismatch");
_Static_assert(offsetof(km_c_BpfVersion_t, bvMajor) == 0, "km_c_BpfVersion_t.bvMajor offset mismatch");
_Static_assert(offsetof(km_c_BpfVersion_t, bvMinor) == 2, "km_c_BpfVersion_t.bvMinor offset mismatch");
#endif

typedef struct km_c_BpfInsn {
    unsigned short code;
    unsigned char jt;
    unsigned char jf;
    uint32_t k;
} km_c_BpfInsn_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfInsn_t) == 8, "km_c_BpfInsn_t size mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, code) == 0, "km_c_BpfInsn_t.code offset mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, jt) == 2, "km_c_BpfInsn_t.jt offset mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, jf) == 3, "km_c_BpfInsn_t.jf offset mismatch");
_Static_assert(offsetof(km_c_BpfInsn_t, k) == 4, "km_c_BpfInsn_t.k offset mismatch");
#endif

typedef struct km_c_BpfDltlist {
    unsigned int bflLen;
    void* bflList;
} km_c_BpfDltlist_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_BpfDltlist_t) == 16, "km_c_BpfDltlist_t size mismatch");
_Static_assert(offsetof(km_c_BpfDltlist_t, bflLen) == 0, "km_c_BpfDltlist_t.bflLen offset mismatch");
_Static_assert(offsetof(km_c_BpfDltlist_t, bflList) == 8, "km_c_BpfDltlist_t.bflList offset mismatch");
#endif

typedef struct km_c_Elf32Phdr {
    uint32_t pType;
    uint32_t pOffset;
    uint32_t pVaddr;
    uint32_t pPaddr;
    uint32_t pFilesz;
    uint32_t pMemsz;
    uint32_t pFlags;
    uint32_t pAlign;
} km_c_Elf32Phdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf32Phdr_t) == 32, "km_c_Elf32Phdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pType) == 0, "km_c_Elf32Phdr_t.pType offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pOffset) == 4, "km_c_Elf32Phdr_t.pOffset offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pVaddr) == 8, "km_c_Elf32Phdr_t.pVaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pPaddr) == 12, "km_c_Elf32Phdr_t.pPaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pFilesz) == 16, "km_c_Elf32Phdr_t.pFilesz offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pMemsz) == 20, "km_c_Elf32Phdr_t.pMemsz offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pFlags) == 24, "km_c_Elf32Phdr_t.pFlags offset mismatch");
_Static_assert(offsetof(km_c_Elf32Phdr_t, pAlign) == 28, "km_c_Elf32Phdr_t.pAlign offset mismatch");
#endif

typedef struct km_c_Elf64Phdr {
    uint32_t pType;
    uint32_t pFlags;
    uint64_t pOffset;
    uint64_t pVaddr;
    uint64_t pPaddr;
    uint64_t pFilesz;
    uint64_t pMemsz;
    uint64_t pAlign;
} km_c_Elf64Phdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf64Phdr_t) == 56, "km_c_Elf64Phdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pType) == 0, "km_c_Elf64Phdr_t.pType offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pFlags) == 4, "km_c_Elf64Phdr_t.pFlags offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pOffset) == 8, "km_c_Elf64Phdr_t.pOffset offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pVaddr) == 16, "km_c_Elf64Phdr_t.pVaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pPaddr) == 24, "km_c_Elf64Phdr_t.pPaddr offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pFilesz) == 32, "km_c_Elf64Phdr_t.pFilesz offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pMemsz) == 40, "km_c_Elf64Phdr_t.pMemsz offset mismatch");
_Static_assert(offsetof(km_c_Elf64Phdr_t, pAlign) == 48, "km_c_Elf64Phdr_t.pAlign offset mismatch");
#endif

int32_t libcUnixBsdFreebsdlikeSemDestroy(void* sem);
int32_t libcUnixBsdFreebsdlikeSemInit(void* sem, int32_t pshared, uint32_t value);
int32_t libcUnixBsdFreebsdlikeDaemon(int32_t nochdir, int32_t noclose);
int32_t libcUnixBsdFreebsdlikeGettimeofday(void* tp, void* tz);
int32_t libcUnixBsdFreebsdlikeAccept4(int32_t s, void* addr, void* addrlen, int32_t flags);
int32_t libcUnixBsdFreebsdlikeChflags(const char* path, uint64_t flags);
int32_t libcUnixBsdFreebsdlikeChflagsat(int32_t fd, const char* path, uint64_t flags, int32_t atflag);
int32_t libcUnixBsdFreebsdlikeClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixBsdFreebsdlikeClockGetres(int32_t clkId, void* tp);
int32_t libcUnixBsdFreebsdlikeClockGettime(int32_t clkId, void* tp);
int32_t libcUnixBsdFreebsdlikeClockSettime(int32_t clkId, void* tp);
int32_t libcUnixBsdFreebsdlikeClockGetcpuclockid(int32_t pid, void* clkId);
int32_t libcUnixBsdFreebsdlikePthreadGetcpuclockid(uint64_t thread, void* clkId);
int32_t libcUnixBsdFreebsdlikeDirfd(void* dirp);
void* libcUnixBsdFreebsdlikeDuplocale(void* base);
void libcUnixBsdFreebsdlikeEndutxent(void);
int32_t libcUnixBsdFreebsdlikeFchflags(int32_t fd, uint64_t flags);
int32_t libcUnixBsdFreebsdlikeFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixBsdFreebsdlikeFutimens(int32_t fd, void* times);
int32_t libcUnixBsdFreebsdlikeGetdomainname(char* name, int32_t len);
int32_t libcUnixBsdFreebsdlikeGetgrentR(void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdFreebsdlikeGetpwentR(void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixBsdFreebsdlikeGetgrouplist(const char* name, uint32_t basegid, void* groups, void* ngroups);
int32_t libcUnixBsdFreebsdlikeGetnameinfo(void* sa, uint32_t salen, char* host, uint64_t hostlen, char* serv, uint64_t servlen, int32_t flags);
int32_t libcUnixBsdFreebsdlikeGetpriority(int32_t which, int32_t who);
int32_t libcUnixBsdFreebsdlikeGetresgid(void* rgid, void* egid, void* sgid);
int32_t libcUnixBsdFreebsdlikeGetresuid(void* ruid, void* euid, void* suid);
void* libcUnixBsdFreebsdlikeGetutxent(void);
void* libcUnixBsdFreebsdlikeGetutxid(void* ut);
void* libcUnixBsdFreebsdlikeGetutxline(void* ut);
int32_t libcUnixBsdFreebsdlikeInitgroups(const char* name, uint32_t basegid);
int32_t libcUnixBsdFreebsdlikeKevent(int32_t kq, void* changelist, int32_t nchanges, void* eventlist, int32_t nevents, void* timeout);
int32_t libcUnixBsdFreebsdlikeLchflags(const char* path, uint64_t flags);
int32_t libcUnixBsdFreebsdlikeLutimes(const char* file, void* times);
void* libcUnixBsdFreebsdlikeMemrchr(void* cx, int32_t c, uint64_t n);
int32_t libcUnixBsdFreebsdlikeMkfifoat(int32_t dirfd, const char* pathname, uint16_t mode);
int32_t libcUnixBsdFreebsdlikeMknodat(int32_t dirfd, const char* pathname, uint16_t mode, uint32_t dev);
uint64_t libcUnixBsdFreebsdlikeMallocUsableSize(void* ptr);
int32_t libcUnixBsdFreebsdlikeMincore(void* addr, uint64_t len, char* vec);
void* libcUnixBsdFreebsdlikeNewlocale(int32_t mask, const char* locale, void* base);
char* libcUnixBsdFreebsdlikeNlLanginfoL(int32_t item, void* locale);
int32_t libcUnixBsdFreebsdlikePipe2(void* fds, int32_t flags);
int32_t libcUnixBsdFreebsdlikePosixFallocate(int32_t fd, int64_t offset, int64_t len);
int32_t libcUnixBsdFreebsdlikePosixFadvise(int32_t fd, int64_t offset, int64_t len, int32_t advise);
int32_t libcUnixBsdFreebsdlikePpoll(void* fds, uint32_t nfds, void* timeout, void* sigmask);
int64_t libcUnixBsdFreebsdlikePreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixBsdFreebsdlikePthreadAttrGetNp(uint64_t tid, void* attr);
int32_t libcUnixBsdFreebsdlikePthreadAttrGetguardsize(void* attr, void* guardsize);
int32_t libcUnixBsdFreebsdlikePthreadAttrSetguardsize(void* attr, uint64_t guardsize);
int32_t libcUnixBsdFreebsdlikePthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcUnixBsdFreebsdlikePthreadCondattrGetclock(void* attr, void* clockId);
int32_t libcUnixBsdFreebsdlikePthreadCondattrGetpshared(void* attr, void* pshared);
int32_t libcUnixBsdFreebsdlikePthreadCondattrSetclock(void* attr, int32_t clockId);
int32_t libcUnixBsdFreebsdlikePthreadCondattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixBsdFreebsdlikePthreadMainNp(void);
int32_t libcUnixBsdFreebsdlikePthreadMutexTimedlock(void* lock, void* abstime);
int32_t libcUnixBsdFreebsdlikePthreadMutexattrGetpshared(void* attr, void* pshared);
int32_t libcUnixBsdFreebsdlikePthreadMutexattrSetpshared(void* attr, int32_t pshared);
int32_t libcUnixBsdFreebsdlikePthreadRwlockattrGetpshared(void* attr, void* val);
int32_t libcUnixBsdFreebsdlikePthreadRwlockattrSetpshared(void* attr, int32_t val);
int32_t libcUnixBsdFreebsdlikePthreadBarrierattrInit(void* attr);
int32_t libcUnixBsdFreebsdlikePthreadBarrierattrDestroy(void* attr);
int32_t libcUnixBsdFreebsdlikePthreadBarrierattrGetpshared(void* attr, void* shared);
int32_t libcUnixBsdFreebsdlikePthreadBarrierattrSetpshared(void* attr, int32_t shared);
int32_t libcUnixBsdFreebsdlikePthreadBarrierInit(void* barrier, void* attr, uint32_t count);
int32_t libcUnixBsdFreebsdlikePthreadBarrierDestroy(void* barrier);
int32_t libcUnixBsdFreebsdlikePthreadBarrierWait(void* barrier);
void libcUnixBsdFreebsdlikePthreadGetNameNp(uint64_t tid, char* name, uint64_t len);
void libcUnixBsdFreebsdlikePthreadSetNameNp(uint64_t tid, const char* name);
int32_t libcUnixBsdFreebsdlikePthreadGetnameNp(uint64_t thread, char* buffer, uint64_t length);
int32_t libcUnixBsdFreebsdlikePthreadSetnameNp(uint64_t thread, const char* name);
int32_t libcUnixBsdFreebsdlikePthreadSetschedparam(uint64_t native, int32_t policy, void* param);
int32_t libcUnixBsdFreebsdlikePthreadGetschedparam(uint64_t native, void* policy, void* param);
int32_t libcUnixBsdFreebsdlikePtrace(int32_t request, int32_t pid, char* addr, int32_t data);
int32_t libcUnixBsdFreebsdlikeUtrace(void* addr, uint64_t len);
void* libcUnixBsdFreebsdlikePututxline(void* ut);
int64_t libcUnixBsdFreebsdlikePwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
const char* libcUnixBsdFreebsdlikeQuerylocale(int32_t mask, void* loc);
int32_t libcUnixBsdFreebsdlikeRtprio(int32_t function, int32_t pid, void* rtp);
int32_t libcUnixBsdFreebsdlikeSchedRrGetInterval(int32_t pid, void* t);
int32_t libcUnixBsdFreebsdlikeSchedGetparam(int32_t pid, void* param);
int32_t libcUnixBsdFreebsdlikeSchedSetparam(int32_t pid, void* param);
int32_t libcUnixBsdFreebsdlikeSchedGetscheduler(int32_t pid);
int32_t libcUnixBsdFreebsdlikeSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int32_t libcUnixBsdFreebsdlikeSemGetvalue(void* sem, void* sval);
int32_t libcUnixBsdFreebsdlikeSemTimedwait(void* sem, void* abstime);
int32_t libcUnixBsdFreebsdlikeSendfile(int32_t fd, int32_t s, int64_t offset, uint64_t nbytes, void* hdtr, void* sbytes, int32_t flags);
int32_t libcUnixBsdFreebsdlikeSetdomainname(const char* name, int32_t len);
int32_t libcUnixBsdFreebsdlikeSethostname(const char* name, int32_t len);
int32_t libcUnixBsdFreebsdlikeSetpriority(int32_t which, int32_t who, int32_t prio);
int32_t libcUnixBsdFreebsdlikeSetresgid(uint32_t rgid, uint32_t egid, uint32_t sgid);
int32_t libcUnixBsdFreebsdlikeSetresuid(uint32_t ruid, uint32_t euid, uint32_t suid);
int32_t libcUnixBsdFreebsdlikeSettimeofday(void* tv, void* tz);
void libcUnixBsdFreebsdlikeSetutxent(void);
int32_t libcUnixBsdFreebsdlikeShmOpen(const char* name, int32_t oflag, uint16_t mode);
int32_t libcUnixBsdFreebsdlikeSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixBsdFreebsdlikeSigwaitinfo(void* set, void* info);
int32_t libcUnixBsdFreebsdlikeSysctl(void* name, uint32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdFreebsdlikeSysctlbyname(const char* name, void* oldp, void* oldlenp, void* newp, uint64_t newlen);
int32_t libcUnixBsdFreebsdlikeSysctlnametomib(const char* name, void* mibp, void* sizep);
void* libcUnixBsdFreebsdlikeUselocale(void* loc);
int32_t libcUnixBsdFreebsdlikeUtimensat(int32_t dirfd, const char* path, void* times, int32_t flag);
int32_t libcUnixBsdFreebsdlikeNtpAdjtime(void* buf);
int32_t libcUnixBsdFreebsdlikeNtpGettime(void* buf);
int32_t libcUnixBsdFreebsdlikeDlIteratePhdr(void* callback, void* data);
void* libcUnixBsdFreebsdlikeIconvOpen(const char* tocode, const char* fromcode);
uint64_t libcUnixBsdFreebsdlikeIconv(void* cd, void* inbuf, void* inbytesleft, void* outbuf, void* outbytesleft);
int32_t libcUnixBsdFreebsdlikeIconvClose(void* cd);
void libcUnixBsdFreebsdlikeExplicitBzero(void* s, uint64_t len);
int32_t libcUnixBsdFreebsdlikeMemsetS(void* s, uint64_t smax, int32_t c, uint64_t n);
int64_t libcUnixBsdFreebsdlikeGethostid(void);
void libcUnixBsdFreebsdlikeSethostid(int64_t hostid);
int32_t libcUnixBsdFreebsdlikeEui64Aton(const char* a, void* e);
int32_t libcUnixBsdFreebsdlikeEui64Ntoa(void* id, char* a, uint64_t len);
int32_t libcUnixBsdFreebsdlikeEui64Ntohost(char* hostname, uint64_t len, void* id);
int32_t libcUnixBsdFreebsdlikeEui64Hostton(const char* hostname, void* id);
int32_t libcUnixBsdFreebsdlikeEaccess(const char* path, int32_t mode);
int32_t libcUnixBsdFreebsdlikeKenv(int32_t action, const char* name, char* value, int32_t len);
int32_t libcUnixBsdFreebsdlikeReboot(int32_t howto);
int32_t libcUnixBsdFreebsdlikeExect(const char* path, void* argv, void* envp);
int32_t libcUnixBsdFreebsdlikeExecvP(const char* file, const char* searchPath, void* argv);
int32_t libcUnixBsdFreebsdlikeMkostemp(char* arg0Template, int32_t flags);
int32_t libcUnixBsdFreebsdlikeMkostemps(char* arg0Template, int32_t suffixlen, int32_t flags);
int32_t libcUnixBsdFreebsdlikePosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixBsdFreebsdlikePosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrInit(void* attr);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrDestroy(void* attr);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixBsdFreebsdlikePosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixBsdFreebsdlikePosixSpawnFileActionsInit(void* actions);
int32_t libcUnixBsdFreebsdlikePosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixBsdFreebsdlikePosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint16_t mode);
int32_t libcUnixBsdFreebsdlikePosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixBsdFreebsdlikePosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
int32_t libcUnixBsdFreebsdlikeMqClose(void* mqd);
int32_t libcUnixBsdFreebsdlikeMqGetattr(void* mqd, void* attr);
int32_t libcUnixBsdFreebsdlikeMqNotify(void* mqd, void* notification);
void* libcUnixBsdFreebsdlikeMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcUnixBsdFreebsdlikeMqReceive(void* mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int32_t libcUnixBsdFreebsdlikeMqSend(void* mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixBsdFreebsdlikeMqSetattr(void* mqd, void* newattr, void* oldattr);
int64_t libcUnixBsdFreebsdlikeMqTimedreceive(void* mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixBsdFreebsdlikeMqTimedsend(void* mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixBsdFreebsdlikeMqUnlink(const char* name);
int64_t libcUnixBsdFreebsdlikeGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int32_t libcUnixBsdFreebsdlikeGetentropy(void* buf, uint64_t buflen);
int32_t libcUnixBsdFreebsdlikeOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixBsdFreebsdlikeForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixBsdFreebsdlikeLoginTty(int32_t fd);
char* libcUnixBsdFreebsdlikeFparseln(void* stream, void* len, void* lineno, const char* delim, int32_t flags);
uint64_t libcUnixBsdFreebsdlikeBacktrace(void* addrlist, uint64_t len);
void* libcUnixBsdFreebsdlikeBacktraceSymbols(void* addrlist, uint64_t len);
int32_t libcUnixBsdFreebsdlikeBacktraceSymbolsFd(void* addrlist, uint64_t len, int32_t fd);
void* libcUnixBsdFreebsdlikeKvmOpen(const char* execfile, const char* corefile, const char* swapfile, int32_t flags, const char* errstr);
int32_t libcUnixBsdFreebsdlikeKvmClose(void* kd);
void* libcUnixBsdFreebsdlikeKvmGetprocs(void* kd, int32_t op, int32_t arg, void* cnt);
int32_t libcUnixBsdFreebsdlikeKvmGetloadavg(void* kd, void* loadavg, int32_t nelem);
void* libcUnixBsdFreebsdlikeKvmOpenfiles(const char* execfile, const char* corefile, const char* swapfile, int32_t flags, char* errbuf);
int64_t libcUnixBsdFreebsdlikeKvmRead(void* kd, uint64_t addr, void* buf, uint64_t nbytes);
int64_t libcUnixBsdFreebsdlikeKvmWrite(void* kd, uint64_t addr, void* buf, uint64_t nbytes);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_BSD_FREEBSDLIKE_UNIX_BSD_FREEBSDLIKE_WRAPPER_H */
