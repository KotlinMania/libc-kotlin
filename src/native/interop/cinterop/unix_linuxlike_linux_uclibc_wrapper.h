#ifndef LIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_RegexT {
    void* buffer;
    uint64_t allocated;
    uint64_t used;
    uint64_t syntax;
    void* fastmap;
    void* translate;
    uint64_t reNsub;
    uint8_t bitfield;
} km_c_RegexT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_RegexT_t) == 64, "km_c_RegexT_t size mismatch");
_Static_assert(offsetof(km_c_RegexT_t, buffer) == 0, "km_c_RegexT_t.buffer offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, allocated) == 8, "km_c_RegexT_t.allocated offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, used) == 16, "km_c_RegexT_t.used offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, syntax) == 24, "km_c_RegexT_t.syntax offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, fastmap) == 32, "km_c_RegexT_t.fastmap offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, translate) == 40, "km_c_RegexT_t.translate offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, reNsub) == 48, "km_c_RegexT_t.reNsub offset mismatch");
_Static_assert(offsetof(km_c_RegexT_t, bitfield) == 56, "km_c_RegexT_t.bitfield offset mismatch");
#endif

typedef struct km_c_ExitStatus {
    int16_t eTermination;
    int16_t eExit;
} km_c_ExitStatus_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ExitStatus_t) == 4, "km_c_ExitStatus_t size mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eTermination) == 0, "km_c_ExitStatus_t.eTermination offset mismatch");
_Static_assert(offsetof(km_c_ExitStatus_t, eExit) == 2, "km_c_ExitStatus_t.eExit offset mismatch");
#endif

typedef struct km_c_PtracePeeksiginfoArgs {
    uint64_t off;
    uint32_t flags;
    int32_t nr;
} km_c_PtracePeeksiginfoArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtracePeeksiginfoArgs_t) == 16, "km_c_PtracePeeksiginfoArgs_t size mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, off) == 0, "km_c_PtracePeeksiginfoArgs_t.off offset mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, flags) == 8, "km_c_PtracePeeksiginfoArgs_t.flags offset mismatch");
_Static_assert(offsetof(km_c_PtracePeeksiginfoArgs_t, nr) == 12, "km_c_PtracePeeksiginfoArgs_t.nr offset mismatch");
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

typedef struct km_c_SifieldsSigchld {
    int32_t siPid;
    uint32_t siUid;
    int32_t siStatus;
    int64_t siUtime;
    int64_t siStime;
} km_c_SifieldsSigchld_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SifieldsSigchld_t) == 32, "km_c_SifieldsSigchld_t size mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siPid) == 0, "km_c_SifieldsSigchld_t.siPid offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siUid) == 4, "km_c_SifieldsSigchld_t.siUid offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siStatus) == 8, "km_c_SifieldsSigchld_t.siStatus offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siUtime) == 16, "km_c_SifieldsSigchld_t.siUtime offset mismatch");
_Static_assert(offsetof(km_c_SifieldsSigchld_t, siStime) == 24, "km_c_SifieldsSigchld_t.siStime offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxUclibcGettimeofday(void* tp, void* tz);
int32_t libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrGetkindNp(void* attr, void* val);
int32_t libcUnixLinuxlikeLinuxUclibcPthreadRwlockattrSetkindNp(void* attr, int32_t val);
int64_t libcUnixLinuxlikeLinuxUclibcPtrace(uint32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxUclibcSendmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags);
int32_t libcUnixLinuxlikeLinuxUclibcRecvmmsg(int32_t sockfd, void* msgvec, uint32_t vlen, int32_t flags, void* timeout);
int32_t libcUnixLinuxlikeLinuxUclibcOpenpty(void* amaster, void* aslave, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeLinuxUclibcForkpty(void* amaster, char* name, void* termp, void* winp);
int32_t libcUnixLinuxlikeLinuxUclibcGetnameinfo(void* sa, uint32_t salen, char* host, uint32_t hostlen, char* serv, uint32_t servlen, int32_t flags);
int64_t libcUnixLinuxlikeLinuxUclibcPwritev(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int64_t libcUnixLinuxlikeLinuxUclibcPreadv(int32_t fd, void* iov, int32_t iovcnt, int64_t offset);
int32_t libcUnixLinuxlikeLinuxUclibcSethostid(int64_t hostid);
int32_t libcUnixLinuxlikeLinuxUclibcFanotifyMark(int32_t fd, uint32_t flags, uint64_t mask, int32_t dirfd, const char* path);
int32_t libcUnixLinuxlikeLinuxUclibcGetrlimit64(uint64_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxUclibcSetrlimit64(uint64_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxUclibcGetrlimit(uint64_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxUclibcSetrlimit(uint64_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxUclibcGetpriority(uint32_t which, uint32_t who);
int32_t libcUnixLinuxlikeLinuxUclibcSetpriority(uint32_t which, uint32_t who, int32_t prio);
uint64_t libcUnixLinuxlikeLinuxUclibcGetauxval(uint64_t type);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_UNIX_LINUXLIKE_LINUX_UCLIBC_WRAPPER_H */
