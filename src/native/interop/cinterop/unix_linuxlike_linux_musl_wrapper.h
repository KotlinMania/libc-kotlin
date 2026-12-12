#ifndef LIBC_UNIX_LINUXLIKE_LINUX_MUSL_UNIX_LINUXLIKE_LINUX_MUSL_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_MUSL_UNIX_LINUXLIKE_LINUX_MUSL_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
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

typedef struct __attribute__((aligned(8))) km_c_FanotifyEventMetadata {
    uint32_t eventLen;
    uint8_t vers;
    uint8_t reserved;
    uint16_t metadataLen;
    uint64_t mask;
    int32_t fd;
    int32_t pid;
} km_c_FanotifyEventMetadata_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FanotifyEventMetadata_t) == 24, "km_c_FanotifyEventMetadata_t size mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, eventLen) == 0, "km_c_FanotifyEventMetadata_t.eventLen offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, vers) == 4, "km_c_FanotifyEventMetadata_t.vers offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, reserved) == 5, "km_c_FanotifyEventMetadata_t.reserved offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, metadataLen) == 6, "km_c_FanotifyEventMetadata_t.metadataLen offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, mask) == 8, "km_c_FanotifyEventMetadata_t.mask offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, fd) == 16, "km_c_FanotifyEventMetadata_t.fd offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventMetadata_t, pid) == 20, "km_c_FanotifyEventMetadata_t.pid offset mismatch");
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

typedef struct km_c_Flock64 {
    int16_t lType;
    int16_t lWhence;
    int64_t lStart;
    int64_t lLen;
    int32_t lPid;
} km_c_Flock64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Flock64_t) == 32, "km_c_Flock64_t size mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lType) == 0, "km_c_Flock64_t.lType offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lWhence) == 2, "km_c_Flock64_t.lWhence offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lStart) == 8, "km_c_Flock64_t.lStart offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lLen) == 16, "km_c_Flock64_t.lLen offset mismatch");
_Static_assert(offsetof(km_c_Flock64_t, lPid) == 24, "km_c_Flock64_t.lPid offset mismatch");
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

typedef struct km_c_TcpInfo {
    uint8_t tcpiState;
    uint8_t tcpiCaState;
    uint8_t tcpiRetransmits;
    uint8_t tcpiProbes;
    uint8_t tcpiBackoff;
    uint8_t tcpiOptions;
    uint8_t tcpiSndRcvWscale;
    uint8_t tcpiDeliveryFastopenBitfields;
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
    uint64_t tcpiPacingRate;
    uint64_t tcpiMaxPacingRate;
    uint64_t tcpiBytesAcked;
    uint64_t tcpiBytesReceived;
    uint32_t tcpiSegsOut;
    uint32_t tcpiSegsIn;
    uint32_t tcpiNotsentBytes;
    uint32_t tcpiMinRtt;
    uint32_t tcpiDataSegsIn;
    uint32_t tcpiDataSegsOut;
    uint64_t tcpiDeliveryRate;
    uint64_t tcpiBusyTime;
    uint64_t tcpiRwndLimited;
    uint64_t tcpiSndbufLimited;
    uint32_t tcpiDelivered;
    uint32_t tcpiDeliveredCe;
    uint64_t tcpiBytesSent;
    uint64_t tcpiBytesRetrans;
    uint32_t tcpiDsackDups;
    uint32_t tcpiReordSeen;
    uint32_t tcpiRcvOoopack;
    uint32_t tcpiSndWnd;
} km_c_TcpInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TcpInfo_t) == 232, "km_c_TcpInfo_t size mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiState) == 0, "km_c_TcpInfo_t.tcpiState offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiCaState) == 1, "km_c_TcpInfo_t.tcpiCaState offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRetransmits) == 2, "km_c_TcpInfo_t.tcpiRetransmits offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiProbes) == 3, "km_c_TcpInfo_t.tcpiProbes offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBackoff) == 4, "km_c_TcpInfo_t.tcpiBackoff offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiOptions) == 5, "km_c_TcpInfo_t.tcpiOptions offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndRcvWscale) == 6, "km_c_TcpInfo_t.tcpiSndRcvWscale offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDeliveryFastopenBitfields) == 7, "km_c_TcpInfo_t.tcpiDeliveryFastopenBitfields offset mismatch");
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
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiPacingRate) == 104, "km_c_TcpInfo_t.tcpiPacingRate offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiMaxPacingRate) == 112, "km_c_TcpInfo_t.tcpiMaxPacingRate offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBytesAcked) == 120, "km_c_TcpInfo_t.tcpiBytesAcked offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBytesReceived) == 128, "km_c_TcpInfo_t.tcpiBytesReceived offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSegsOut) == 136, "km_c_TcpInfo_t.tcpiSegsOut offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSegsIn) == 140, "km_c_TcpInfo_t.tcpiSegsIn offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiNotsentBytes) == 144, "km_c_TcpInfo_t.tcpiNotsentBytes offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiMinRtt) == 148, "km_c_TcpInfo_t.tcpiMinRtt offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDataSegsIn) == 152, "km_c_TcpInfo_t.tcpiDataSegsIn offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDataSegsOut) == 156, "km_c_TcpInfo_t.tcpiDataSegsOut offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDeliveryRate) == 160, "km_c_TcpInfo_t.tcpiDeliveryRate offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBusyTime) == 168, "km_c_TcpInfo_t.tcpiBusyTime offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRwndLimited) == 176, "km_c_TcpInfo_t.tcpiRwndLimited offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndbufLimited) == 184, "km_c_TcpInfo_t.tcpiSndbufLimited offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDelivered) == 192, "km_c_TcpInfo_t.tcpiDelivered offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDeliveredCe) == 196, "km_c_TcpInfo_t.tcpiDeliveredCe offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBytesSent) == 200, "km_c_TcpInfo_t.tcpiBytesSent offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiBytesRetrans) == 208, "km_c_TcpInfo_t.tcpiBytesRetrans offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiDsackDups) == 216, "km_c_TcpInfo_t.tcpiDsackDups offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiReordSeen) == 220, "km_c_TcpInfo_t.tcpiReordSeen offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiRcvOoopack) == 224, "km_c_TcpInfo_t.tcpiRcvOoopack offset mismatch");
_Static_assert(offsetof(km_c_TcpInfo_t, tcpiSndWnd) == 228, "km_c_TcpInfo_t.tcpiSndWnd offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxMuslGetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxMuslSetrlimit(int32_t resource, void* rlim);
int32_t libcUnixLinuxlikeLinuxMuslPrlimit(int32_t pid, int32_t resource, void* newLimit, void* oldLimit);
int32_t libcUnixLinuxlikeLinuxMuslGettimeofday(void* tp, void* tz);
int64_t libcUnixLinuxlikeLinuxMuslPtrace(int32_t request, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxMuslGetpriority(int32_t which, uint32_t who);
int32_t libcUnixLinuxlikeLinuxMuslSetpriority(int32_t which, uint32_t who, int32_t prio);
int32_t libcUnixLinuxlikeLinuxMuslFanotifyMark(int32_t fd, uint32_t flags, uint64_t mask, int32_t dirfd, const char* path);
int64_t libcUnixLinuxlikeLinuxMuslPreadv2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
int64_t libcUnixLinuxlikeLinuxMuslPwritev2(int32_t fd, void* iov, int32_t iovcnt, int64_t offset, int32_t flags);
uint64_t libcUnixLinuxlikeLinuxMuslGetauxval(uint64_t type);
void libcUnixLinuxlikeLinuxMuslExplicitBzero(void* s, uint64_t len);
void* libcUnixLinuxlikeLinuxMuslReallocarray(void* ptr, uint64_t nmemb, uint64_t size);
int32_t libcUnixLinuxlikeLinuxMuslAdjtimex(void* buf);
int32_t libcUnixLinuxlikeLinuxMuslClockAdjtime(int32_t clkId, void* buf);
char* libcUnixLinuxlikeLinuxMuslCtermid(char* s);
int32_t libcUnixLinuxlikeLinuxMuslMemfdCreate(const char* name, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxMuslMlock2(void* addr, uint64_t len, uint32_t flags);
uint64_t libcUnixLinuxlikeLinuxMuslMallocUsableSize(void* ptr);
int32_t libcUnixLinuxlikeLinuxMuslEuidaccess(const char* pathname, int32_t mode);
int32_t libcUnixLinuxlikeLinuxMuslEaccess(const char* pathname, int32_t mode);
char* libcUnixLinuxlikeLinuxMuslAsctimeR(void* tm, char* buf);
char* libcUnixLinuxlikeLinuxMuslDirname(char* path);
char* libcUnixLinuxlikeLinuxMuslBasename(char* path);
int64_t libcUnixLinuxlikeLinuxMuslGetrandom(void* buf, uint64_t buflen, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddchdirNp(void* actions, const char* path);
int32_t libcUnixLinuxlikeLinuxMuslPosixSpawnFileActionsAddfchdirNp(void* actions, int32_t fd);
void* libcUnixLinuxlikeLinuxMuslGetutxent(void);
void* libcUnixLinuxlikeLinuxMuslGetutxid(void* ut);
void* libcUnixLinuxlikeLinuxMuslGetutxline(void* ut);
void* libcUnixLinuxlikeLinuxMuslPututxline(void* ut);
void libcUnixLinuxlikeLinuxMuslSetutxent(void);
void libcUnixLinuxlikeLinuxMuslEndutxent(void);
int32_t libcUnixLinuxlikeLinuxMuslUtmpxname(const char* file);
int32_t libcUnixLinuxlikeLinuxMuslPthreadTryjoinNp(void* thread, void* retval);
int32_t libcUnixLinuxlikeLinuxMuslPthreadTimedjoinNp(void* thread, void* retval, void* abstime);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_MUSL_UNIX_LINUXLIKE_LINUX_MUSL_WRAPPER_H */
