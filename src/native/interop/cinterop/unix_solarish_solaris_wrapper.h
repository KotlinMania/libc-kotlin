#ifndef LIBC_UNIX_SOLARISH_SOLARIS_UNIX_SOLARISH_SOLARIS_WRAPPER_H
#define LIBC_UNIX_SOLARISH_SOLARIS_UNIX_SOLARISH_SOLARIS_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_XrsT {
    uint64_t xrsId;
    void* xrsPtr;
} km_c_XrsT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XrsT_t) == 16, "km_c_XrsT_t size mismatch");
_Static_assert(offsetof(km_c_XrsT_t, xrsId) == 0, "km_c_XrsT_t.xrsId offset mismatch");
_Static_assert(offsetof(km_c_XrsT_t, xrsPtr) == 8, "km_c_XrsT_t.xrsPtr offset mismatch");
#endif

typedef struct __attribute__((packed)) km_c_DoorDescTDDataDDesc {
    int32_t dDescriptor;
    uint64_t dId;
} km_c_DoorDescTDDataDDesc_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DoorDescTDDataDDesc_t) == 12, "km_c_DoorDescTDDataDDesc_t size mismatch");
_Static_assert(offsetof(km_c_DoorDescTDDataDDesc_t, dDescriptor) == 0, "km_c_DoorDescTDDataDDesc_t.dDescriptor offset mismatch");
_Static_assert(offsetof(km_c_DoorDescTDDataDDesc_t, dId) == 4, "km_c_DoorDescTDDataDDesc_t.dId offset mismatch");
#endif

typedef struct km_c_DoorArgT {
    void* dataPtr;
    uint64_t dataSize;
    void* descPtr;
    uint32_t decNum;
    void* rbuf;
    uint64_t rsize;
} km_c_DoorArgT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DoorArgT_t) == 48, "km_c_DoorArgT_t size mismatch");
_Static_assert(offsetof(km_c_DoorArgT_t, dataPtr) == 0, "km_c_DoorArgT_t.dataPtr offset mismatch");
_Static_assert(offsetof(km_c_DoorArgT_t, dataSize) == 8, "km_c_DoorArgT_t.dataSize offset mismatch");
_Static_assert(offsetof(km_c_DoorArgT_t, descPtr) == 16, "km_c_DoorArgT_t.descPtr offset mismatch");
_Static_assert(offsetof(km_c_DoorArgT_t, decNum) == 24, "km_c_DoorArgT_t.decNum offset mismatch");
_Static_assert(offsetof(km_c_DoorArgT_t, rbuf) == 32, "km_c_DoorArgT_t.rbuf offset mismatch");
_Static_assert(offsetof(km_c_DoorArgT_t, rsize) == 40, "km_c_DoorArgT_t.rsize offset mismatch");
#endif

int32_t libcUnixSolarishSolarisFexecve(int32_t fd, void* argv, void* envp);
int32_t libcUnixSolarishSolarisMincore(void* addr, uint64_t len, char* vec);
int32_t libcUnixSolarishSolarisDoorCall(int32_t d, void* params);
int32_t libcUnixSolarishSolarisDoorReturn(char* dataPtr, uint64_t dataSize, void* descPtr, uint32_t numDesc);
int32_t libcUnixSolarishSolarisDoorCreate(void* serverProcedure, void* cookie, uint32_t attributes);
int32_t libcUnixSolarishSolarisFattach(int32_t fildes, const char* path);
int32_t libcUnixSolarishSolarisPthreadGetattrNp(uint32_t thread, void* attr);
int32_t libcUnixSolarishSolarisEuidaccess(const char* path, int32_t amode);
int32_t libcUnixSolarishSolarisOpenpty(void* amain, void* asubord, char* name, void* termp, void* winp);
int32_t libcUnixSolarishSolarisForkpty(void* amain, char* name, void* termp, void* winp);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_SOLARISH_SOLARIS_UNIX_SOLARISH_SOLARIS_WRAPPER_H */
