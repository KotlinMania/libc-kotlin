#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_UNIX_LINUXLIKE_LINUX_GNU_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_UNIX_LINUXLIKE_LINUX_GNU_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_ExitStatus {
    short eTermination;
    short eExit;
} km_c_ExitStatus_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ExitStatus_t) == 4, "km_c_ExitStatus_t size mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eTermination) == 0, "km_c_ExitStatus_t.eTermination offset mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eExit) == 2, "km_c_ExitStatus_t.eExit offset mismatch");
#endif

typedef struct km_c_Timeval {
    int32_t tvSec;
    int32_t tvUsec;
} km_c_Timeval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval_t) == 8, "km_c_Timeval_t size mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvSec) == 0, "km_c_Timeval_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvUsec) == 4, "km_c_Timeval_t.tvUsec offset mismatch");
#endif

typedef struct km_c_Mallinfo {
    int arena;
    int ordblks;
    int smblks;
    int hblks;
    int hblkhd;
    int usmblks;
    int fsmblks;
    int uordblks;
    int fordblks;
    int keepcost;
} km_c_Mallinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Mallinfo_t) == 40, "km_c_Mallinfo_t size mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, arena) == 0, "km_c_Mallinfo_t.arena offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, ordblks) == 4, "km_c_Mallinfo_t.ordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, smblks) == 8, "km_c_Mallinfo_t.smblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblks) == 12, "km_c_Mallinfo_t.hblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, hblkhd) == 16, "km_c_Mallinfo_t.hblkhd offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, usmblks) == 20, "km_c_Mallinfo_t.usmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fsmblks) == 24, "km_c_Mallinfo_t.fsmblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, uordblks) == 28, "km_c_Mallinfo_t.uordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, fordblks) == 32, "km_c_Mallinfo_t.fordblks offset mismatch");
_Static_assert(offsetof(km_c_Mallinfo_t, keepcost) == 36, "km_c_Mallinfo_t.keepcost offset mismatch");
#endif

typedef struct km_c_Elf64Chdr {
    uint32_t chType;
    uint32_t chReserved;
    uint64_t chSize;
    uint64_t chAddralign;
} km_c_Elf64Chdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf64Chdr_t) == 24, "km_c_Elf64Chdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf64Chdr_t, chType) == 0, "km_c_Elf64Chdr_t.chType offset mismatch");
_Static_assert(offsetof(km_c_Elf64Chdr_t, chReserved) == 4, "km_c_Elf64Chdr_t.chReserved offset mismatch");
_Static_assert(offsetof(km_c_Elf64Chdr_t, chSize) == 8, "km_c_Elf64Chdr_t.chSize offset mismatch");
_Static_assert(offsetof(km_c_Elf64Chdr_t, chAddralign) == 16, "km_c_Elf64Chdr_t.chAddralign offset mismatch");
#endif

typedef struct km_c_Elf32Chdr {
    uint32_t chType;
    uint32_t chSize;
    uint32_t chAddralign;
} km_c_Elf32Chdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Elf32Chdr_t) == 12, "km_c_Elf32Chdr_t size mismatch");
_Static_assert(offsetof(km_c_Elf32Chdr_t, chType) == 0, "km_c_Elf32Chdr_t.chType offset mismatch");
_Static_assert(offsetof(km_c_Elf32Chdr_t, chSize) == 4, "km_c_Elf32Chdr_t.chSize offset mismatch");
_Static_assert(offsetof(km_c_Elf32Chdr_t, chAddralign) == 8, "km_c_Elf32Chdr_t.chAddralign offset mismatch");
#endif

typedef struct km_c_Seminfo {
    int semmap;
    int semmni;
    int semmns;
    int semmnu;
    int semmsl;
    int semopm;
    int semume;
    int semusz;
    int semvmx;
    int semaem;
} km_c_Seminfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Seminfo_t) == 40, "km_c_Seminfo_t size mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmap) == 0, "km_c_Seminfo_t.semmap offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmni) == 4, "km_c_Seminfo_t.semmni offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmns) == 8, "km_c_Seminfo_t.semmns offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmnu) == 12, "km_c_Seminfo_t.semmnu offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semmsl) == 16, "km_c_Seminfo_t.semmsl offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semopm) == 20, "km_c_Seminfo_t.semopm offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semume) == 24, "km_c_Seminfo_t.semume offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semusz) == 28, "km_c_Seminfo_t.semusz offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semvmx) == 32, "km_c_Seminfo_t.semvmx offset mismatch");
_Static_assert(offsetof(km_c_Seminfo_t, semaem) == 36, "km_c_Seminfo_t.semaem offset mismatch");
#endif

typedef struct km_c_PtracePeeksiginfoArgs {
    unsigned long long off;
    unsigned int flags;
    int nr;
} km_c_PtracePeeksiginfoArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtracePeeksiginfoArgs_t) == 16, "km_c_PtracePeeksiginfoArgs_t size mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, off) == 0, "km_c_PtracePeeksiginfoArgs_t.off offset mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, flags) == 8, "km_c_PtracePeeksiginfoArgs_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, nr) == 12, "km_c_PtracePeeksiginfoArgs_t.nr offset mismatch");
#endif

typedef struct km_c_CAnonymousPtraceSyscallInfoExit {
    long long sval;
    unsigned char isError;
} km_c_CAnonymousPtraceSyscallInfoExit_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousPtraceSyscallInfoExit_t) == 16, "km_c_CAnonymousPtraceSyscallInfoExit_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousPtraceSyscallInfoExit_t, sval) == 0, "km_c_CAnonymousPtraceSyscallInfoExit_t.sval offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousPtraceSyscallInfoExit_t, isError) == 8, "km_c_CAnonymousPtraceSyscallInfoExit_t.isError offset mismatch");
#endif

typedef struct km_c_PtraceSudConfig {
    unsigned long long mode;
    unsigned long long selector;
    unsigned long long offset;
    unsigned long long len;
} km_c_PtraceSudConfig_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtraceSudConfig_t) == 32, "km_c_PtraceSudConfig_t size mismatch");
_Static_assert(offsetof(km_c_PtraceSudConfig_t, mode) == 0, "km_c_PtraceSudConfig_t.mode offset mismatch");
_Static_assert(offsetof(km_c_PtraceSudConfig_t, selector) == 8, "km_c_PtraceSudConfig_t.selector offset mismatch");
_Static_assert(offsetof(km_c_PtraceSudConfig_t, offset) == 16, "km_c_PtraceSudConfig_t.offset offset mismatch");
_Static_assert(offsetof(km_c_PtraceSudConfig_t, len) == 24, "km_c_PtraceSudConfig_t.len offset mismatch");
#endif

typedef struct km_c_Iocb {
    unsigned long long aioData;
    unsigned int aioKey;
    int aioRwFlags;
    unsigned short aioLioOpcode;
    short aioReqprio;
    unsigned int aioFildes;
    unsigned long long aioBuf;
    unsigned long long aioNbytes;
    long long aioOffset;
    unsigned long long aioReserved2;
    unsigned int aioFlags;
    unsigned int aioResfd;
} km_c_Iocb_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Iocb_t) == 64, "km_c_Iocb_t size mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioData) == 0, "km_c_Iocb_t.aioData offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioKey) == 8, "km_c_Iocb_t.aioKey offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioRwFlags) == 12, "km_c_Iocb_t.aioRwFlags offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioLioOpcode) == 16, "km_c_Iocb_t.aioLioOpcode offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioReqprio) == 18, "km_c_Iocb_t.aioReqprio offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioFildes) == 20, "km_c_Iocb_t.aioFildes offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioBuf) == 24, "km_c_Iocb_t.aioBuf offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioNbytes) == 32, "km_c_Iocb_t.aioNbytes offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioOffset) == 40, "km_c_Iocb_t.aioOffset offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioReserved2) == 48, "km_c_Iocb_t.aioReserved2 offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioFlags) == 56, "km_c_Iocb_t.aioFlags offset mismatch");
_Static_assert(offsetof(km_c_Iocb_t, aioResfd) == 60, "km_c_Iocb_t.aioResfd offset mismatch");
#endif

typedef struct km_c_TcpInfo {
    uint8_t tcpiState;
    uint8_t tcpiCaState;
    uint8_t tcpiRetransmits;
    uint8_t tcpiProbes;
    uint8_t tcpiBackoff;
    uint8_t tcpiOptions;
    uint8_t tcpiSndRcvWscale;
    uint32_t tcpiRto;
    uint32_t tcpiAto;
    uint32_t tcpiSndMss;
    uint32_t tcpiRcvMss;
    uint32_t tcpiUnacked;
    uint32_t tcpiSacked;
    uint32_t tcpiLost;
    uint32_t tcpiRetrans;
    uint32_t tcpiFackets;
    uint32_t tcpiLastDataSent;
    uint32_t tcpiLastAckSent;
    uint32_t tcpiLastDataRecv;
    uint32_t tcpiLastAckRecv;
    uint32_t tcpiPmtu;
    uint32_t tcpiRcvSsthresh;
    uint32_t tcpiRtt;
    uint32_t tcpiRttvar;
    uint32_t tcpiSndSsthresh;
    uint32_t tcpiSndCwnd;
    uint32_t tcpiAdvmss;
    uint32_t tcpiReordering;
    uint32_t tcpiRcvRtt;
    uint32_t tcpiRcvSpace;
    uint32_t tcpiTotalRetrans;
} km_c_TcpInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TcpInfo_t) == 104, "km_c_TcpInfo_t size mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiState) == 0, "km_c_TcpInfo_t.tcpiState offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiCaState) == 1, "km_c_TcpInfo_t.tcpiCaState offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRetransmits) == 2, "km_c_TcpInfo_t.tcpiRetransmits offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiProbes) == 3, "km_c_TcpInfo_t.tcpiProbes offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBackoff) == 4, "km_c_TcpInfo_t.tcpiBackoff offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiOptions) == 5, "km_c_TcpInfo_t.tcpiOptions offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndRcvWscale) == 6, "km_c_TcpInfo_t.tcpiSndRcvWscale offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRto) == 8, "km_c_TcpInfo_t.tcpiRto offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiAto) == 12, "km_c_TcpInfo_t.tcpiAto offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndMss) == 16, "km_c_TcpInfo_t.tcpiSndMss offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvMss) == 20, "km_c_TcpInfo_t.tcpiRcvMss offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiUnacked) == 24, "km_c_TcpInfo_t.tcpiUnacked offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSacked) == 28, "km_c_TcpInfo_t.tcpiSacked offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLost) == 32, "km_c_TcpInfo_t.tcpiLost offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRetrans) == 36, "km_c_TcpInfo_t.tcpiRetrans offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiFackets) == 40, "km_c_TcpInfo_t.tcpiFackets offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastDataSent) == 44, "km_c_TcpInfo_t.tcpiLastDataSent offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastAckSent) == 48, "km_c_TcpInfo_t.tcpiLastAckSent offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastDataRecv) == 52, "km_c_TcpInfo_t.tcpiLastDataRecv offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiLastAckRecv) == 56, "km_c_TcpInfo_t.tcpiLastAckRecv offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiPmtu) == 60, "km_c_TcpInfo_t.tcpiPmtu offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvSsthresh) == 64, "km_c_TcpInfo_t.tcpiRcvSsthresh offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRtt) == 68, "km_c_TcpInfo_t.tcpiRtt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRttvar) == 72, "km_c_TcpInfo_t.tcpiRttvar offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndSsthresh) == 76, "km_c_TcpInfo_t.tcpiSndSsthresh offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndCwnd) == 80, "km_c_TcpInfo_t.tcpiSndCwnd offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiAdvmss) == 84, "km_c_TcpInfo_t.tcpiAdvmss offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiReordering) == 88, "km_c_TcpInfo_t.tcpiReordering offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvRtt) == 92, "km_c_TcpInfo_t.tcpiRcvRtt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvSpace) == 96, "km_c_TcpInfo_t.tcpiRcvSpace offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiTotalRetrans) == 100, "km_c_TcpInfo_t.tcpiTotalRetrans offset mismatch");
#endif

typedef struct km_v_Sigval {
    void* m0;
} km_v_Sigval_t;

typedef struct km_v_Mallinfo {
    int m0;
    int m1;
    int m2;
    int m3;
    int m4;
    int m5;
    int m6;
    int m7;
    int m8;
    int m9;
} km_v_Mallinfo_t;

typedef struct km_v_Mallinfo2 {
    size_t m0;
    size_t m1;
    size_t m2;
    size_t m3;
    size_t m4;
    size_t m5;
    size_t m6;
    size_t m7;
    size_t m8;
    size_t m9;
} km_v_Mallinfo2_t;

int32_t libcUnixLinuxlikeLinuxGnuFgetspentR(void* fp, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixLinuxlikeLinuxGnuSgetspentR(const char* s, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixLinuxlikeLinuxGnuGetspentR(void* spbuf, char* buf, uint64_t buflen, void* spbufp);
void libcUnixLinuxlikeLinuxGnuQsortR(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
int32_t libcUnixLinuxlikeLinuxGnuSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags, void* timeout);
int32_t libcUnixLinuxlikeLinuxGnuGetrlimit64(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuSetrlimit64(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuGetrlimit(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuSetrlimit(uint32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxGnuPrlimit(int32_t pid, uint32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeLinuxGnuPrlimit64(int32_t pid, uint32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeLinuxGnuUtmpname(const char* file);
int32_t libcUnixLinuxlikeLinuxGnuUtmpxname(const char* file);
void* libcUnixLinuxlikeLinuxGnuGetutxent(void);
void* libcUnixLinuxlikeLinuxGnuGetutxid(void* ut);
void* libcUnixLinuxlikeLinuxGnuGetutxline(void* ut);
void* libcUnixLinuxlikeLinuxGnuPututxline(void* ut);
void libcUnixLinuxlikeLinuxGnuSetutxent(void);
void libcUnixLinuxlikeLinuxGnuEndutxent(void);
int32_t libcUnixLinuxlikeLinuxGnuGetpt(void);
int32_t libcUnixLinuxlikeLinuxGnuMallopt(int32_t param, int32_t value);
int32_t libcUnixLinuxlikeLinuxGnuGettimeofday(void* tp, void* tz);
int32_t libcUnixLinuxlikeLinuxGnuGetentropy(void* buf, uint64_t buflen);
int64_t libcUnixLinuxlikeLinuxGnuGetrandom(void* buf, uint64_t buflen, uint32_t flags);
uint64_t libcUnixLinuxlikeLinuxGnuGetauxval(uint64_t type);
int32_t libcUnixLinuxlikeLinuxGnuAdjtimex(void* buf);
int32_t libcUnixLinuxlikeLinuxGnuNtpAdjtime(void* buf);
int32_t libcUnixLinuxlikeLinuxGnuNtpGettime(void* buf);
int32_t libcUnixLinuxlikeLinuxGnuClockAdjtime(int32_t clkId, void* buf);
int32_t libcUnixLinuxlikeLinuxGnuFanotifyMark(int32_t fd, uint32_t flags, uint64_t mask, int32_t dirfd, const char* path);
int64_t libcUnixLinuxlikeLinuxGnuPreadv2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxGnuPwritev2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxGnuPreadv64v2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxGnuPwritev64v2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuRenameat2(int32_t olddirfd, const char* oldpath, int32_t newdirfd, const char* newpath, uint32_t flags);
void libcUnixLinuxlikeLinuxGnuExplicitBzero(void* s, uint64_t len);
void* libcUnixLinuxlikeLinuxGnuReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
char* libcUnixLinuxlikeLinuxGnuCtermid(char* s);
int32_t libcUnixLinuxlikeLinuxGnuBacktrace(void* buf, int32_t sz);
void* libcUnixLinuxlikeLinuxGnuBacktraceSymbols(void* buffer, int32_t len);
void libcUnixLinuxlikeLinuxGnuBacktraceSymbolsFd(void* buffer, int32_t len, int32_t fd);
int32_t libcUnixLinuxlikeLinuxGnuGlob64(const char* pattern, int32_t flags, void* errfunc, void* pglob);
void libcUnixLinuxlikeLinuxGnuGlobfree64(void* pglob);
int64_t libcUnixLinuxlikeLinuxGnuPtrace(uint32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxGnuPthreadAttrGetaffinityNp(void* attr, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxGnuPthreadAttrSetaffinityNp(void* attr, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxGnuGetpriority(uint32_t which, uint32_t who);
int32_t libcUnixLinuxlikeLinuxGnuSetpriority(uint32_t which, uint32_t who, int32_t prio);
int32_t libcUnixLinuxlikeLinuxGnuPthreadRwlockattrGetkindNp(void* attr, void* val);
int32_t libcUnixLinuxlikeLinuxGnuPthreadRwlockattrSetkindNp(void* attr, int32_t val);
int32_t libcUnixLinuxlikeLinuxGnuPthreadSigqueue(uint64_t thread, int32_t sig, void* value);
int32_t libcUnixLinuxlikeLinuxGnuPthreadTryjoinNp(uint64_t thread, void* retval);
int32_t libcUnixLinuxlikeLinuxGnuPthreadTimedjoinNp(uint64_t thread, void* retval, void* abstime);
void libcUnixLinuxlikeLinuxGnuMallinfo(void* km_ret);
void libcUnixLinuxlikeLinuxGnuMallinfo2(void* km_ret);
void libcUnixLinuxlikeLinuxGnuMallocStats(void);
int32_t libcUnixLinuxlikeLinuxGnuMallocInfo(int32_t options, void* stream);
uint64_t libcUnixLinuxlikeLinuxGnuMallocUsableSize(void* ptr);
int32_t libcUnixLinuxlikeLinuxGnuGetpwentR(void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuGetgrentR(void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuFgetpwentR(void* stream, void* pwd, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuFgetgrentR(void* stream, void* grp, char* buf, uint64_t buflen, void* result);
int32_t libcUnixLinuxlikeLinuxGnuPutpwent(void* p, void* stream);
int32_t libcUnixLinuxlikeLinuxGnuPutgrent(void* grp, void* stream);
int32_t libcUnixLinuxlikeLinuxGnuSethostid(int64_t hostid);
int32_t libcUnixLinuxlikeLinuxGnuMemfdCreate(const char* name, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuMlock2(void* addr, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuEuidaccess(const char* pathname, int32_t mode);
int32_t libcUnixLinuxlikeLinuxGnuEaccess(const char* pathname, int32_t mode);
char* libcUnixLinuxlikeLinuxGnuAsctimeR(void* tm, char* buf);
char* libcUnixLinuxlikeLinuxGnuCtimeR(void* timep, char* buf);
char* libcUnixLinuxlikeLinuxGnuDirname(char* path);
char* libcUnixLinuxlikeLinuxGnuPosixBasename(char* path);
char* libcUnixLinuxlikeLinuxGnuGnuBasename(const char* path);
void* libcUnixLinuxlikeLinuxGnuDlmopen(int64_t lmid, const char* filename, int32_t flag);
int32_t libcUnixLinuxlikeLinuxGnuDlinfo(void* handle, int32_t request, void* info);
int32_t libcUnixLinuxlikeLinuxGnuDladdr1(void* addr, void* info, void* extraInfo, int32_t flags);
void* libcUnixLinuxlikeLinuxGnuDlvsym(void* handle, const char* symbol, const char* version);
int32_t libcUnixLinuxlikeLinuxGnuMallocTrim(uint64_t pad);
const char* libcUnixLinuxlikeLinuxGnuGnuGetLibcRelease(void);
const char* libcUnixLinuxlikeLinuxGnuGnuGetLibcVersion(void);
int32_t libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddchdirNp(void* actions, const char* path);
int32_t libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddfchdirNp(void* actions, int32_t fd);
int32_t libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddclosefromNp(void* actions, int32_t from);
int32_t libcUnixLinuxlikeLinuxGnuPosixSpawnFileActionsAddtcsetpgrpNp(void* actions, int32_t tcfd);
void* libcUnixLinuxlikeLinuxGnuGetmntentR(void* stream, void* mntbuf, char* buf, int32_t buflen);
int32_t libcUnixLinuxlikeLinuxGnuExecveat(int32_t dirfd, const char* pathname, void* argv, void* envp, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuCloseRange(uint32_t first, uint32_t last, int32_t flags);
int32_t libcUnixLinuxlikeLinuxGnuMqNotify(int32_t mqdes, void* sevp);
int32_t libcUnixLinuxlikeLinuxGnuEpollPwait2(int32_t epfd, void* events, int32_t maxevents, void* timeout, void* sigmask);
void* libcUnixLinuxlikeLinuxGnuMempcpy(void* dest, void* src, uint64_t n);
int32_t libcUnixLinuxlikeLinuxGnuTgkill(int32_t tgid, int32_t tid, int32_t sig);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_UNIX_LINUXLIKE_LINUX_GNU_WRAPPER_H */
