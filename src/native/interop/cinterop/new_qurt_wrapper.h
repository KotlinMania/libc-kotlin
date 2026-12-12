#ifndef LIBC_NEW_QURT_NEW_QURT_WRAPPER_H
#define LIBC_NEW_QURT_NEW_QURT_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_DivT {
    int32_t quot;
    int32_t rem;
} km_c_DivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DivT_t) == 8, "km_c_DivT_t size mismatch");
_Static_assert(offsetof(km_c_DivT_t, quot) == 0, "km_c_DivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_DivT_t, rem) == 4, "km_c_DivT_t.rem offset mismatch");
#endif

typedef struct km_c_LdivT {
    int64_t quot;
    int64_t rem;
} km_c_LdivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LdivT_t) == 16, "km_c_LdivT_t size mismatch");
_Static_assert(offsetof(km_c_LdivT_t, quot) == 0, "km_c_LdivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_LdivT_t, rem) == 8, "km_c_LdivT_t.rem offset mismatch");
#endif

typedef struct km_c_LldivT {
    int64_t quot;
    int64_t rem;
} km_c_LldivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LldivT_t) == 16, "km_c_LldivT_t size mismatch");
_Static_assert(offsetof(km_c_LldivT_t, quot) == 0, "km_c_LldivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_LldivT_t, rem) == 8, "km_c_LldivT_t.rem offset mismatch");
#endif

typedef struct km_c_Stat {
    uint64_t stDev;
    uint64_t stIno;
    uint32_t stMode;
    uint32_t stNlink;
    uint64_t stRdev;
    int64_t stSize;
    int64_t stAtime;
    int64_t stMtime;
    int64_t stCtime;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 64, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 8, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 16, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 20, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 24, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 32, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 40, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 48, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 56, "km_c_Stat_t.stCtime offset mismatch");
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

typedef struct km_c_Timespec {
    int64_t tvSec;
    int64_t tvNsec;
} km_c_Timespec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timespec_t) == 16, "km_c_Timespec_t size mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvSec) == 0, "km_c_Timespec_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timespec_t, tvNsec) == 8, "km_c_Timespec_t.tvNsec offset mismatch");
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

typedef struct km_c_Rlimit {
    uint64_t rlimCur;
    uint64_t rlimMax;
} km_c_Rlimit_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Rlimit_t) == 16, "km_c_Rlimit_t size mismatch");
_Static_assert(offsetof(km_c_Rlimit_t, rlimCur) == 0, "km_c_Rlimit_t.rlimCur offset mismatch");
_Static_assert(offsetof(km_c_Rlimit_t, rlimMax) == 8, "km_c_Rlimit_t.rlimMax offset mismatch");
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

void* libcNewQurtOpendir(const char* name);
void* libcNewQurtReaddir(void* dirp);
int32_t libcNewQurtClosedir(void* dirp);
int32_t libcNewQurtMkdir(const char* path, uint32_t mode);
int32_t libcNewQurtPthreadAttrGetstack(void* attr, void* stackaddr, void* stacksize);
int32_t libcNewQurtPthreadAttrSetstack(void* attr, void* stackaddr, uint64_t stacksize);
int32_t libcNewQurtClockGetcpuclockid(int32_t pid, void* clockId);
void* libcNewQurtSemOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcNewQurtSemClose(void* sem);
int32_t libcNewQurtSemUnlink(const char* name);
void* libcNewQurtAlignedAlloc(uint64_t alignment, uint64_t size);
uint64_t libcNewQurtStrlen(const char* s);
char* libcNewQurtStrcpy(char* dest, const char* src);
char* libcNewQurtStrncpy(char* dest, const char* src, uint64_t n);
char* libcNewQurtStrcat(char* dest, const char* src);
char* libcNewQurtStrncat(char* dest, const char* src, uint64_t n);
int32_t libcNewQurtStrcmp(const char* s1, const char* s2);
int32_t libcNewQurtStrncmp(const char* s1, const char* s2, uint64_t n);
int32_t libcNewQurtStrcoll(const char* s1, const char* s2);
uint64_t libcNewQurtStrxfrm(char* dest, const char* src, uint64_t n);
char* libcNewQurtStrchr(const char* s, int32_t c);
char* libcNewQurtStrrchr(const char* s, int32_t c);
uint64_t libcNewQurtStrspn(const char* s, const char* arg1Accept);
uint64_t libcNewQurtStrcspn(const char* s, const char* reject);
char* libcNewQurtStrpbrk(const char* s, const char* arg1Accept);
char* libcNewQurtStrstr(const char* haystack, const char* needle);
char* libcNewQurtStrtok(char* s, const char* delim);
char* libcNewQurtStrerror(int32_t errnum);
void* libcNewQurtMemchr(void* s, int32_t c, uint64_t n);
int32_t libcNewQurtMemcmp(void* s1, void* s2, uint64_t n);
void* libcNewQurtMemcpy(void* dest, void* src, uint64_t n);
void* libcNewQurtMemmove(void* dest, void* src, uint64_t n);
void* libcNewQurtMemset(void* s, int32_t c, uint64_t n);
int32_t libcNewQurtFork(void);
int32_t libcNewQurtExecve(const char* filename, void* argv, void* envp);
int32_t libcNewQurtIsalnum(int32_t c);
int32_t libcNewQurtIsalpha(int32_t c);
int32_t libcNewQurtIscntrl(int32_t c);
int32_t libcNewQurtIsdigit(int32_t c);
int32_t libcNewQurtIsgraph(int32_t c);
int32_t libcNewQurtIslower(int32_t c);
int32_t libcNewQurtIsprint(int32_t c);
int32_t libcNewQurtIspunct(int32_t c);
int32_t libcNewQurtIsspace(int32_t c);
int32_t libcNewQurtIsupper(int32_t c);
int32_t libcNewQurtIsxdigit(int32_t c);
int32_t libcNewQurtTolower(int32_t c);
int32_t libcNewQurtToupper(int32_t c);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_QURT_NEW_QURT_WRAPPER_H */
