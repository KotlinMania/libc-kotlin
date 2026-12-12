#ifndef LIBC_NEW_QURT_SYS_SCHED_NEW_QURT_SYS_SCHED_WRAPPER_H
#define LIBC_NEW_QURT_SYS_SCHED_NEW_QURT_SYS_SCHED_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_SchedParam {
    void* unsupportedBranch;
    int32_t schedPriority;
} km_c_SchedParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedParam_t) == 16, "km_c_SchedParam_t size mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, unsupportedBranch) == 0, "km_c_SchedParam_t.unsupportedBranch offset mismatch");
_Static_assert(offsetof(km_c_SchedParam_t, schedPriority) == 8, "km_c_SchedParam_t.schedPriority offset mismatch");
#endif

int32_t libcNewQurtSysSchedSchedYield(void);
int32_t libcNewQurtSysSchedSchedGetPriorityMax(int32_t policy);
int32_t libcNewQurtSysSchedSchedGetPriorityMin(int32_t policy);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_NEW_QURT_SYS_SCHED_NEW_QURT_SYS_SCHED_WRAPPER_H */
