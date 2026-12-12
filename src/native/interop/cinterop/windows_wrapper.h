#ifndef LIBC_WINDOWS_WINDOWS_WRAPPER_H
#define LIBC_WINDOWS_WINDOWS_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Stat {
    uint32_t stDev;
    uint16_t stIno;
    uint16_t stMode;
    int16_t stNlink;
    int16_t stUid;
    int16_t stGid;
    uint32_t stRdev;
    int64_t stSize;
    int64_t stAtime;
    int64_t stMtime;
    int64_t stCtime;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 56, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 4, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 6, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 8, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 10, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 12, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 16, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 24, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 32, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 40, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 48, "km_c_Stat_t.stCtime offset mismatch");
#endif

typedef struct km_c_Utimbuf {
    int64_t actime;
    int64_t modtime;
} km_c_Utimbuf_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Utimbuf_t) == 16, "km_c_Utimbuf_t size mismatch");
_Static_assert(offsetof(km_c_Utimbuf_t, actime) == 0, "km_c_Utimbuf_t.actime offset mismatch");
_Static_assert(offsetof(km_c_Utimbuf_t, modtime) == 8, "km_c_Utimbuf_t.modtime offset mismatch");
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

typedef struct km_c_Timeval {
    int64_t tvSec;
    int64_t tvUsec;
} km_c_Timeval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval_t) == 16, "km_c_Timeval_t size mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvSec) == 0, "km_c_Timeval_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvUsec) == 8, "km_c_Timeval_t.tvUsec offset mismatch");
#endif

typedef struct km_c_Timespec {
    int64_t tvSec;
    int64_t tvNsec;
} km_c_Timespec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timespec_t) == 16, "km_c_Timespec_t size mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvSec) == 0, "km_c_Timespec_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvNsec) == 8, "km_c_Timespec_t.tvNsec offset mismatch");
#endif

int32_t libcWindowsPrintf(const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcWindowsFprintf(void* stream, const char* format, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcWindowsIsalnum(int32_t c);
int32_t libcWindowsIsalpha(int32_t c);
int32_t libcWindowsIscntrl(int32_t c);
int32_t libcWindowsIsdigit(int32_t c);
int32_t libcWindowsIsgraph(int32_t c);
int32_t libcWindowsIslower(int32_t c);
int32_t libcWindowsIsprint(int32_t c);
int32_t libcWindowsIspunct(int32_t c);
int32_t libcWindowsIsspace(int32_t c);
int32_t libcWindowsIsupper(int32_t c);
int32_t libcWindowsIsxdigit(int32_t c);
int32_t libcWindowsIsblank(int32_t c);
int32_t libcWindowsTolower(int32_t c);
int32_t libcWindowsToupper(int32_t c);
void libcWindowsQsort(void* base, uint64_t num, uint64_t size, void* compar);
void libcWindowsQsortS(void* base, uint64_t num, uint64_t size, void* compar, void* arg);
void* libcWindowsFopen(const char* filename, const char* mode);
void* libcWindowsFreopen(const char* filename, const char* mode, void* file);
int32_t libcWindowsFflush(void* file);
int32_t libcWindowsFclose(void* file);
int32_t libcWindowsRemove(const char* filename);
int32_t libcWindowsRename(const char* oldname, const char* newname);
void* libcWindowsTmpfile(void);
int32_t libcWindowsSetvbuf(void* stream, char* buffer, int32_t mode, uint64_t size);
void libcWindowsSetbuf(void* stream, char* buf);
int32_t libcWindowsGetchar(void);
int32_t libcWindowsPutchar(int32_t c);
int32_t libcWindowsFgetc(void* stream);
char* libcWindowsFgets(char* buf, int32_t n, void* stream);
int32_t libcWindowsFputc(int32_t c, void* stream);
int32_t libcWindowsFputs(const char* s, void* stream);
int32_t libcWindowsPuts(const char* s);
int32_t libcWindowsUngetc(int32_t c, void* stream);
uint64_t libcWindowsFread(void* ptr, uint64_t size, uint64_t nobj, void* stream);
uint64_t libcWindowsFwrite(void* ptr, uint64_t size, uint64_t nobj, void* stream);
int32_t libcWindowsFseek(void* stream, int64_t offset, int32_t whence);
int64_t libcWindowsFtell(void* stream);
void libcWindowsRewind(void* stream);
int32_t libcWindowsFgetpos(void* stream, void* ptr);
int32_t libcWindowsFsetpos(void* stream, void* ptr);
int32_t libcWindowsFeof(void* stream);
int32_t libcWindowsFerror(void* stream);
void libcWindowsPerror(const char* s);
double libcWindowsAtof(const char* s);
int32_t libcWindowsAtoi(const char* s);
int64_t libcWindowsAtol(const char* s);
int64_t libcWindowsAtoll(const char* s);
double libcWindowsStrtod(const char* s, void* endp);
float libcWindowsStrtof(const char* s, void* endp);
int64_t libcWindowsStrtol(const char* s, void* endp, int32_t base);
int64_t libcWindowsStrtoll(const char* s, void* endp, int32_t base);
uint64_t libcWindowsStrtoul(const char* s, void* endp, int32_t base);
uint64_t libcWindowsStrtoull(const char* s, void* endp, int32_t base);
void* libcWindowsCalloc(uint64_t nobj, uint64_t size);
void* libcWindowsMalloc(uint64_t size);
uint64_t libcWindowsMsize(void* p);
void* libcWindowsRealloc(void* p, uint64_t size);
void libcWindowsFree(void* p);
void libcWindowsAbort(void);
void libcWindowsExit(int32_t status);
int32_t libcWindowsAtexit(void* cb);
int32_t libcWindowsSystem(const char* s);
char* libcWindowsGetenv(const char* s);
char* libcWindowsStrcpy(char* dst, const char* src);
char* libcWindowsStrncpy(char* dst, const char* src, uint64_t n);
char* libcWindowsStrcat(char* s, const char* ct);
char* libcWindowsStrncat(char* s, const char* ct, uint64_t n);
int32_t libcWindowsStrcmp(const char* cs, const char* ct);
int32_t libcWindowsStrncmp(const char* cs, const char* ct, uint64_t n);
int32_t libcWindowsStrcoll(const char* cs, const char* ct);
char* libcWindowsStrchr(const char* cs, int32_t c);
char* libcWindowsStrrchr(const char* cs, int32_t c);
uint64_t libcWindowsStrspn(const char* cs, const char* ct);
uint64_t libcWindowsStrcspn(const char* cs, const char* ct);
char* libcWindowsStrdup(const char* cs);
char* libcWindowsStrpbrk(const char* cs, const char* ct);
char* libcWindowsStrstr(const char* cs, const char* ct);
uint64_t libcWindowsStrlen(const char* cs);
uint64_t libcWindowsStrnlen(const char* cs, uint64_t maxlen);
char* libcWindowsStrerror(int32_t n);
char* libcWindowsStrtok(char* s, const char* t);
uint64_t libcWindowsStrxfrm(char* s, const char* ct, uint64_t n);
uint64_t libcWindowsWcslen(void* buf);
uint64_t libcWindowsWcsnlen(void* str, uint64_t numberOfElements);
uint64_t libcWindowsWcstombs(char* dest, void* src, uint64_t n);
void* libcWindowsMemchr(void* cx, int32_t c, uint64_t n);
int32_t libcWindowsMemcmp(void* cx, void* ct, uint64_t n);
void* libcWindowsMemcpy(void* dest, void* src, uint64_t n);
void* libcWindowsMemmove(void* dest, void* src, uint64_t n);
void* libcWindowsMemset(void* dest, int32_t c, uint64_t n);
int32_t libcWindowsAbs(int32_t i);
int64_t libcWindowsLabs(int64_t i);
int32_t libcWindowsRand(void);
void libcWindowsSrand(uint32_t seed);
uint64_t libcWindowsSignal(int32_t signum, uint64_t handler);
int32_t libcWindowsRaise(int32_t signum);
int32_t libcWindowsClock(void);
char* libcWindowsCtime(void* sourceTime);
double libcWindowsDifftime(int64_t timeEnd, int64_t timeStart);
int32_t libcWindowsGmtimeS(void* destTime, void* srcTime);
int32_t libcWindowsGetDaylight(void* hours);
int32_t libcWindowsGetDstbias(void* seconds);
int32_t libcWindowsGetTimezone(void* seconds);
int32_t libcWindowsGetTzname(void* pReturnValue, char* timeZoneName, uint64_t sizeInBytes, int32_t arg3Index);
int32_t libcWindowsLocaltimeS(void* tmDest, void* sourceTime);
int64_t libcWindowsTime(void* destTime);
void libcWindowsTzset(void);
int32_t libcWindowsChmod(const char* path, int32_t mode);
int32_t libcWindowsWchmod(void* path, int32_t mode);
int32_t libcWindowsMkdir(const char* path);
int32_t libcWindowsWrmdir(void* path);
int32_t libcWindowsFstat(int32_t fildes, void* buf);
int32_t libcWindowsStat(const char* path, void* buf);
int32_t libcWindowsWstat(void* path, void* buf);
int32_t libcWindowsWutime(void* file, void* buf);
void* libcWindowsPopen(const char* command, const char* mode);
int32_t libcWindowsPclose(void* stream);
void* libcWindowsFdopen(int32_t fd, const char* mode);
int32_t libcWindowsFileno(void* stream);
int32_t libcWindowsOpen(const char* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcWindowsWopen(void* path, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcWindowsCreat(const char* path, int32_t mode);
int32_t libcWindowsAccess(const char* path, int32_t amode);
int32_t libcWindowsChdir(const char* dir);
int32_t libcWindowsClose(int32_t fd);
int32_t libcWindowsDup(int32_t fd);
int32_t libcWindowsDup2(int32_t src, int32_t dst);
int64_t libcWindowsExecl(const char* path, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsWexecl(void* path, void* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsExecle(const char* path, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsWexecle(void* path, void* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsExeclp(const char* path, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsWexeclp(void* path, void* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsExeclpe(const char* path, const char* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsWexeclpe(void* path, void* arg0, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int64_t libcWindowsExecv(const char* prog, void* argv);
int32_t libcWindowsExecve(const char* prog, void* argv, void* envp);
int32_t libcWindowsExecvp(const char* c, void* argv);
int32_t libcWindowsExecvpe(const char* c, void* argv, void* envp);
int64_t libcWindowsWexecv(void* prog, void* argv);
int64_t libcWindowsWexecve(void* prog, void* argv, void* envp);
int64_t libcWindowsWexecvp(void* c, void* argv);
int64_t libcWindowsWexecvpe(void* c, void* argv, void* envp);
char* libcWindowsGetcwd(char* buf, int32_t size);
int32_t libcWindowsGetpid(void);
int32_t libcWindowsIsatty(int32_t fd);
int64_t libcWindowsLseek(int32_t fd, int64_t offset, int32_t origin);
int64_t libcWindowsLseek64(int32_t fd, int64_t offset, int32_t origin);
int32_t libcWindowsPipe(void* fds, uint32_t psize, int32_t textmode);
int32_t libcWindowsRead(int32_t fd, void* buf, uint32_t count);
int32_t libcWindowsRmdir(const char* path);
int32_t libcWindowsUnlink(const char* c);
int32_t libcWindowsWrite(int32_t fd, void* buf, uint32_t count);
int32_t libcWindowsCommit(int32_t fd);
int64_t libcWindowsGetOsfhandle(int32_t fd);
int32_t libcWindowsOpenOsfhandle(int64_t osfhandle, int32_t flags);
char* libcWindowsSetlocale(int32_t category, const char* locale);
void* libcWindowsWsetlocale(int32_t category, void* locale);
void* libcWindowsAlignedMalloc(uint64_t size, uint64_t alignment);
void libcWindowsAlignedFree(void* ptr);
void* libcWindowsAlignedRealloc(void* memblock, uint64_t size, uint64_t alignment);
int32_t libcWindowsPutenv(const char* envstring);
int32_t libcWindowsWputenv(void* envstring);
int32_t libcWindowsPutenvS(const char* envstring, const char* valueString);
int32_t libcWindowsWputenvS(void* envstring, void* valueString);
int32_t libcWindowsListen(uint64_t s, int32_t backlog);
uint64_t libcWindowsAccept(uint64_t s, void* addr, void* addrlen);
int32_t libcWindowsBind(uint64_t s, void* name, int32_t namelen);
int32_t libcWindowsConnect(uint64_t s, void* name, int32_t namelen);
int32_t libcWindowsGetpeername(uint64_t s, void* name, void* nameln);
int32_t libcWindowsGetsockname(uint64_t s, void* name, void* nameln);
int32_t libcWindowsGetsockopt(uint64_t s, int32_t level, int32_t optname, char* optval, void* optlen);
int32_t libcWindowsRecvfrom(uint64_t s, char* buf, int32_t len, int32_t flags, void* from, void* fromlen);
int32_t libcWindowsSendto(uint64_t s, const char* buf, int32_t len, int32_t flags, void* to, int32_t tolen);
int32_t libcWindowsSetsockopt(uint64_t s, int32_t level, int32_t optname, const char* optval, int32_t optlen);
uint64_t libcWindowsSocket(int32_t af, int32_t socketType, int32_t protocol);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_WINDOWS_WINDOWS_WRAPPER_H */
