#ifndef LIBC_UNIX_LINUXLIKE_LINUX_GNU_B32_UNIX_LINUXLIKE_LINUX_GNU_B32_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_GNU_B32_UNIX_LINUXLIKE_LINUX_GNU_B32_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Stat {
    uint64_t stDev;
    uint32_t pad1;
    uint64_t stIno;
    uint32_t stMode;
    uint32_t stNlink;
    uint32_t stUid;
    uint32_t stGid;
    uint64_t stRdev;
    uint32_t pad2;
    int64_t stSize;
    int32_t stBlksize;
    int64_t stBlocks;
    int64_t stAtime;
    int64_t stAtimeNsec;
    int32_t atimePad;
    int64_t stMtime;
    int64_t stMtimeNsec;
    int32_t mtimePad;
    int64_t stCtime;
    int64_t stCtimeNsec;
    int32_t ctimePad;
    int64_t glibcReserved4;
    int64_t glibcReserved5;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 168, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, pad1) == 8, "km_c_Stat_t.pad1 offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 16, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 24, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 28, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 32, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 36, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 40, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, pad2) == 48, "km_c_Stat_t.pad2 offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 56, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 64, "km_c_Stat_t.stBlksize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlocks) == 72, "km_c_Stat_t.stBlocks offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 80, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtimeNsec) == 88, "km_c_Stat_t.stAtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, atimePad) == 96, "km_c_Stat_t.atimePad offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 104, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtimeNsec) == 112, "km_c_Stat_t.stMtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, mtimePad) == 120, "km_c_Stat_t.mtimePad offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 128, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtimeNsec) == 136, "km_c_Stat_t.stCtimeNsec offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, ctimePad) == 144, "km_c_Stat_t.ctimePad offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, glibcReserved4) == 152, "km_c_Stat_t.glibcReserved4 offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, glibcReserved5) == 160, "km_c_Stat_t.glibcReserved5 offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxGnuB32Sysctl(void* name, int32_t namelen, void* oldp, void* oldlenp, void* newp, uint64_t newlen);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_GNU_B32_UNIX_LINUXLIKE_LINUX_GNU_B32_WRAPPER_H */
