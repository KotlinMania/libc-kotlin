#ifndef LIBC_PSP_PSP_WRAPPER_H
#define LIBC_PSP_PSP_WRAPPER_H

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

typedef struct km_c_AudioInputParams {
    int32_t unknown1;
    int32_t gain;
    int32_t unknown2;
    int32_t unknown3;
    int32_t unknown4;
    int32_t unknown5;
} km_c_AudioInputParams_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AudioInputParams_t) == 24, "km_c_AudioInputParams_t size mismatch");
_Static_assert(offsetof(km_c_AudioInputParams_t, unknown1) == 0, "km_c_AudioInputParams_t.unknown1 offset mismatch");
_Static_assert(offsetof(km_c_AudioInputParams_t, gain) == 4, "km_c_AudioInputParams_t.gain offset mismatch");
_Static_assert(offsetof(km_c_AudioInputParams_t, unknown2) == 8, "km_c_AudioInputParams_t.unknown2 offset mismatch");
_Static_assert(offsetof(km_c_AudioInputParams_t, unknown3) == 12, "km_c_AudioInputParams_t.unknown3 offset mismatch");
_Static_assert(offsetof(km_c_AudioInputParams_t, unknown4) == 16, "km_c_AudioInputParams_t.unknown4 offset mismatch");
_Static_assert(offsetof(km_c_AudioInputParams_t, unknown5) == 20, "km_c_AudioInputParams_t.unknown5 offset mismatch");
#endif

typedef struct km_c_Atrac3BufferInfo {
    void* pucWritePositionFirstBuf;
    uint32_t uiWritableByteFirstBuf;
    uint32_t uiMinWriteByteFirstBuf;
    uint32_t uiReadPositionFirstBuf;
    void* pucWritePositionSecondBuf;
    uint32_t uiWritableByteSecondBuf;
    uint32_t uiMinWriteByteSecondBuf;
    uint32_t uiReadPositionSecondBuf;
} km_c_Atrac3BufferInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Atrac3BufferInfo_t) == 48, "km_c_Atrac3BufferInfo_t size mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, pucWritePositionFirstBuf) == 0, "km_c_Atrac3BufferInfo_t.pucWritePositionFirstBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, uiWritableByteFirstBuf) == 8, "km_c_Atrac3BufferInfo_t.uiWritableByteFirstBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, uiMinWriteByteFirstBuf) == 12, "km_c_Atrac3BufferInfo_t.uiMinWriteByteFirstBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, uiReadPositionFirstBuf) == 16, "km_c_Atrac3BufferInfo_t.uiReadPositionFirstBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, pucWritePositionSecondBuf) == 24, "km_c_Atrac3BufferInfo_t.pucWritePositionSecondBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, uiWritableByteSecondBuf) == 32, "km_c_Atrac3BufferInfo_t.uiWritableByteSecondBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, uiMinWriteByteSecondBuf) == 36, "km_c_Atrac3BufferInfo_t.uiMinWriteByteSecondBuf offset mismatch");
_Static_assert(offsetof(km_c_Atrac3BufferInfo_t, uiReadPositionSecondBuf) == 40, "km_c_Atrac3BufferInfo_t.uiReadPositionSecondBuf offset mismatch");
#endif

typedef struct km_c_SceCtrlLatch {
    uint32_t uiMake;
    uint32_t uiBreak;
    uint32_t uiPress;
    uint32_t uiRelease;
} km_c_SceCtrlLatch_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceCtrlLatch_t) == 16, "km_c_SceCtrlLatch_t size mismatch");
_Static_assert(offsetof(km_c_SceCtrlLatch_t, uiMake) == 0, "km_c_SceCtrlLatch_t.uiMake offset mismatch");
_Static_assert(offsetof(km_c_SceCtrlLatch_t, uiBreak) == 4, "km_c_SceCtrlLatch_t.uiBreak offset mismatch");
_Static_assert(offsetof(km_c_SceCtrlLatch_t, uiPress) == 8, "km_c_SceCtrlLatch_t.uiPress offset mismatch");
_Static_assert(offsetof(km_c_SceCtrlLatch_t, uiRelease) == 12, "km_c_SceCtrlLatch_t.uiRelease offset mismatch");
#endif

typedef struct km_c_GeListArgs {
    uint32_t size;
    void* context;
    uint32_t numStacks;
    void* stacks;
} km_c_GeListArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_GeListArgs_t) == 32, "km_c_GeListArgs_t size mismatch");
_Static_assert(offsetof(km_c_GeListArgs_t, size) == 0, "km_c_GeListArgs_t.size offset mismatch");
_Static_assert(offsetof(km_c_GeListArgs_t, context) == 8, "km_c_GeListArgs_t.context offset mismatch");
_Static_assert(offsetof(km_c_GeListArgs_t, numStacks) == 16, "km_c_GeListArgs_t.numStacks offset mismatch");
_Static_assert(offsetof(km_c_GeListArgs_t, stacks) == 24, "km_c_GeListArgs_t.stacks offset mismatch");
#endif

typedef struct km_c_SceKernelLoadExecParam {
    int32_t size;
    int32_t args;
    void* argp;
    void* key;
} km_c_SceKernelLoadExecParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelLoadExecParam_t) == 24, "km_c_SceKernelLoadExecParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelLoadExecParam_t, size) == 0, "km_c_SceKernelLoadExecParam_t.size offset mismatch");
_Static_assert(offsetof(km_c_SceKernelLoadExecParam_t, args) == 4, "km_c_SceKernelLoadExecParam_t.args offset mismatch");
_Static_assert(offsetof(km_c_SceKernelLoadExecParam_t, argp) == 8, "km_c_SceKernelLoadExecParam_t.argp offset mismatch");
_Static_assert(offsetof(km_c_SceKernelLoadExecParam_t, key) == 16, "km_c_SceKernelLoadExecParam_t.key offset mismatch");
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

typedef struct km_c_Timezone {
    int32_t tzMinutesWest;
    int32_t tzDstTime;
} km_c_Timezone_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timezone_t) == 8, "km_c_Timezone_t size mismatch");
_Static_assert(offsetof(km_c_Timezone_t, tzMinutesWest) == 0, "km_c_Timezone_t.tzMinutesWest offset mismatch");
_Static_assert(offsetof(km_c_Timezone_t, tzDstTime) == 4, "km_c_Timezone_t.tzDstTime offset mismatch");
#endif

typedef struct km_c_IntrHandlerOptionParam {
    int32_t size;
    uint32_t entry;
    uint32_t common;
    uint32_t gp;
    uint16_t intrCode;
    uint16_t subCount;
    uint16_t intrLevel;
    uint16_t enabled;
    uint32_t calls;
    uint32_t field1c;
    uint32_t totalClockLo;
    uint32_t totalClockHi;
    uint32_t minClockLo;
    uint32_t minClockHi;
    uint32_t maxClockLo;
    uint32_t maxClockHi;
} km_c_IntrHandlerOptionParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IntrHandlerOptionParam_t) == 56, "km_c_IntrHandlerOptionParam_t size mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, size) == 0, "km_c_IntrHandlerOptionParam_t.size offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, entry) == 4, "km_c_IntrHandlerOptionParam_t.entry offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, common) == 8, "km_c_IntrHandlerOptionParam_t.common offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, gp) == 12, "km_c_IntrHandlerOptionParam_t.gp offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, intrCode) == 16, "km_c_IntrHandlerOptionParam_t.intrCode offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, subCount) == 18, "km_c_IntrHandlerOptionParam_t.subCount offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, intrLevel) == 20, "km_c_IntrHandlerOptionParam_t.intrLevel offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, enabled) == 22, "km_c_IntrHandlerOptionParam_t.enabled offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, calls) == 24, "km_c_IntrHandlerOptionParam_t.calls offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, field1c) == 28, "km_c_IntrHandlerOptionParam_t.field1c offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, totalClockLo) == 32, "km_c_IntrHandlerOptionParam_t.totalClockLo offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, totalClockHi) == 36, "km_c_IntrHandlerOptionParam_t.totalClockHi offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, minClockLo) == 40, "km_c_IntrHandlerOptionParam_t.minClockLo offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, minClockHi) == 44, "km_c_IntrHandlerOptionParam_t.minClockHi offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, maxClockLo) == 48, "km_c_IntrHandlerOptionParam_t.maxClockLo offset mismatch");
_Static_assert(offsetof(km_c_IntrHandlerOptionParam_t, maxClockHi) == 52, "km_c_IntrHandlerOptionParam_t.maxClockHi offset mismatch");
#endif

typedef struct km_c_DebugProfilerRegs {
    uint32_t enable;
    uint32_t systemck;
    uint32_t cpuck;
    uint32_t internal;
    uint32_t memory;
    uint32_t copz;
    uint32_t vfpu;
    uint32_t sleep;
    uint32_t busAccess;
    uint32_t uncachedLoad;
    uint32_t uncachedStore;
    uint32_t cachedLoad;
    uint32_t cachedStore;
    uint32_t iMiss;
    uint32_t dMiss;
    uint32_t dWriteback;
    uint32_t cop0Inst;
    uint32_t fpuInst;
    uint32_t vfpuInst;
    uint32_t localBus;
} km_c_DebugProfilerRegs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DebugProfilerRegs_t) == 80, "km_c_DebugProfilerRegs_t size mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, enable) == 0, "km_c_DebugProfilerRegs_t.enable offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, systemck) == 4, "km_c_DebugProfilerRegs_t.systemck offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, cpuck) == 8, "km_c_DebugProfilerRegs_t.cpuck offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, internal) == 12, "km_c_DebugProfilerRegs_t.internal offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, memory) == 16, "km_c_DebugProfilerRegs_t.memory offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, copz) == 20, "km_c_DebugProfilerRegs_t.copz offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, vfpu) == 24, "km_c_DebugProfilerRegs_t.vfpu offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, sleep) == 28, "km_c_DebugProfilerRegs_t.sleep offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, busAccess) == 32, "km_c_DebugProfilerRegs_t.busAccess offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, uncachedLoad) == 36, "km_c_DebugProfilerRegs_t.uncachedLoad offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, uncachedStore) == 40, "km_c_DebugProfilerRegs_t.uncachedStore offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, cachedLoad) == 44, "km_c_DebugProfilerRegs_t.cachedLoad offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, cachedStore) == 48, "km_c_DebugProfilerRegs_t.cachedStore offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, iMiss) == 52, "km_c_DebugProfilerRegs_t.iMiss offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, dMiss) == 56, "km_c_DebugProfilerRegs_t.dMiss offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, dWriteback) == 60, "km_c_DebugProfilerRegs_t.dWriteback offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, cop0Inst) == 64, "km_c_DebugProfilerRegs_t.cop0Inst offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, fpuInst) == 68, "km_c_DebugProfilerRegs_t.fpuInst offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, vfpuInst) == 72, "km_c_DebugProfilerRegs_t.vfpuInst offset mismatch");
_Static_assert(offsetof(km_c_DebugProfilerRegs_t, localBus) == 76, "km_c_DebugProfilerRegs_t.localBus offset mismatch");
#endif

typedef struct km_c_SceKernelSysClock {
    uint32_t low;
    uint32_t hi;
} km_c_SceKernelSysClock_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelSysClock_t) == 8, "km_c_SceKernelSysClock_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelSysClock_t, low) == 0, "km_c_SceKernelSysClock_t.low offset mismatch");
_Static_assert(offsetof(km_c_SceKernelSysClock_t, hi) == 4, "km_c_SceKernelSysClock_t.hi offset mismatch");
#endif

typedef struct km_c_SceKernelSemaOptParam {
    int32_t size;
} km_c_SceKernelSemaOptParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelSemaOptParam_t) == 4, "km_c_SceKernelSemaOptParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelSemaOptParam_t, size) == 0, "km_c_SceKernelSemaOptParam_t.size offset mismatch");
#endif

typedef struct km_c_SceKernelEventFlagOptParam {
    int32_t size;
} km_c_SceKernelEventFlagOptParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelEventFlagOptParam_t) == 4, "km_c_SceKernelEventFlagOptParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelEventFlagOptParam_t, size) == 0, "km_c_SceKernelEventFlagOptParam_t.size offset mismatch");
#endif

typedef struct km_c_SceKernelMbxOptParam {
    int32_t size;
} km_c_SceKernelMbxOptParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelMbxOptParam_t) == 4, "km_c_SceKernelMbxOptParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelMbxOptParam_t, size) == 0, "km_c_SceKernelMbxOptParam_t.size offset mismatch");
#endif

typedef struct km_c_SceKernelVplOptParam {
    int32_t size;
} km_c_SceKernelVplOptParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelVplOptParam_t) == 4, "km_c_SceKernelVplOptParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelVplOptParam_t, size) == 0, "km_c_SceKernelVplOptParam_t.size offset mismatch");
#endif

typedef struct km_c_SceKernelFplOptParam {
    int32_t size;
} km_c_SceKernelFplOptParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelFplOptParam_t) == 4, "km_c_SceKernelFplOptParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelFplOptParam_t, size) == 0, "km_c_SceKernelFplOptParam_t.size offset mismatch");
#endif

typedef struct km_c_SceKernelVTimerOptParam {
    int32_t size;
} km_c_SceKernelVTimerOptParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceKernelVTimerOptParam_t) == 4, "km_c_SceKernelVTimerOptParam_t size mismatch");
_Static_assert(offsetof(km_c_SceKernelVTimerOptParam_t, size) == 0, "km_c_SceKernelVTimerOptParam_t.size offset mismatch");
#endif

typedef struct km_c_ScePspDateTime {
    uint16_t year;
    uint16_t month;
    uint16_t day;
    uint16_t hour;
    uint16_t minutes;
    uint16_t seconds;
    uint32_t microseconds;
} km_c_ScePspDateTime_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspDateTime_t) == 16, "km_c_ScePspDateTime_t size mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, year) == 0, "km_c_ScePspDateTime_t.year offset mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, month) == 2, "km_c_ScePspDateTime_t.month offset mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, day) == 4, "km_c_ScePspDateTime_t.day offset mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, hour) == 6, "km_c_ScePspDateTime_t.hour offset mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, minutes) == 8, "km_c_ScePspDateTime_t.minutes offset mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, seconds) == 10, "km_c_ScePspDateTime_t.seconds offset mismatch");
_Static_assert(offsetof(km_c_ScePspDateTime_t, microseconds) == 12, "km_c_ScePspDateTime_t.microseconds offset mismatch");
#endif

typedef struct km_c_SceMpegAu {
    uint32_t ptsMsb;
    uint32_t pts;
    uint32_t dtsMsb;
    uint32_t dts;
    uint32_t esBuffer;
    uint32_t auSize;
} km_c_SceMpegAu_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceMpegAu_t) == 24, "km_c_SceMpegAu_t size mismatch");
_Static_assert(offsetof(km_c_SceMpegAu_t, ptsMsb) == 0, "km_c_SceMpegAu_t.ptsMsb offset mismatch");
_Static_assert(offsetof(km_c_SceMpegAu_t, pts) == 4, "km_c_SceMpegAu_t.pts offset mismatch");
_Static_assert(offsetof(km_c_SceMpegAu_t, dtsMsb) == 8, "km_c_SceMpegAu_t.dtsMsb offset mismatch");
_Static_assert(offsetof(km_c_SceMpegAu_t, dts) == 12, "km_c_SceMpegAu_t.dts offset mismatch");
_Static_assert(offsetof(km_c_SceMpegAu_t, esBuffer) == 16, "km_c_SceMpegAu_t.esBuffer offset mismatch");
_Static_assert(offsetof(km_c_SceMpegAu_t, auSize) == 20, "km_c_SceMpegAu_t.auSize offset mismatch");
#endif

typedef struct __attribute__((aligned(64))) km_c_SceMpegLLI {
    void* src;
    void* dst;
    void* next;
    int32_t size;
} km_c_SceMpegLLI_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceMpegLLI_t) == 64, "km_c_SceMpegLLI_t size mismatch");
_Static_assert(offsetof(km_c_SceMpegLLI_t, src) == 0, "km_c_SceMpegLLI_t.src offset mismatch");
_Static_assert(offsetof(km_c_SceMpegLLI_t, dst) == 8, "km_c_SceMpegLLI_t.dst offset mismatch");
_Static_assert(offsetof(km_c_SceMpegLLI_t, next) == 16, "km_c_SceMpegLLI_t.next offset mismatch");
_Static_assert(offsetof(km_c_SceMpegLLI_t, size) == 24, "km_c_SceMpegLLI_t.size offset mismatch");
#endif

typedef struct km_c_ScePspSRect {
    int16_t x;
    int16_t y;
    int16_t w;
    int16_t h;
} km_c_ScePspSRect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspSRect_t) == 8, "km_c_ScePspSRect_t size mismatch");
_Static_assert(offsetof(km_c_ScePspSRect_t, x) == 0, "km_c_ScePspSRect_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspSRect_t, y) == 2, "km_c_ScePspSRect_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspSRect_t, w) == 4, "km_c_ScePspSRect_t.w offset mismatch");
_Static_assert(offsetof(km_c_ScePspSRect_t, h) == 6, "km_c_ScePspSRect_t.h offset mismatch");
#endif

typedef struct km_c_ScePspIRect {
    int32_t x;
    int32_t y;
    int32_t w;
    int32_t h;
} km_c_ScePspIRect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspIRect_t) == 16, "km_c_ScePspIRect_t size mismatch");
_Static_assert(offsetof(km_c_ScePspIRect_t, x) == 0, "km_c_ScePspIRect_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspIRect_t, y) == 4, "km_c_ScePspIRect_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspIRect_t, w) == 8, "km_c_ScePspIRect_t.w offset mismatch");
_Static_assert(offsetof(km_c_ScePspIRect_t, h) == 12, "km_c_ScePspIRect_t.h offset mismatch");
#endif

typedef struct km_c_ScePspL64Rect {
    uint64_t x;
    uint64_t y;
    uint64_t w;
    uint64_t h;
} km_c_ScePspL64Rect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspL64Rect_t) == 32, "km_c_ScePspL64Rect_t size mismatch");
_Static_assert(offsetof(km_c_ScePspL64Rect_t, x) == 0, "km_c_ScePspL64Rect_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Rect_t, y) == 8, "km_c_ScePspL64Rect_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Rect_t, w) == 16, "km_c_ScePspL64Rect_t.w offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Rect_t, h) == 24, "km_c_ScePspL64Rect_t.h offset mismatch");
#endif

typedef struct km_c_ScePspSVector2 {
    int16_t x;
    int16_t y;
} km_c_ScePspSVector2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspSVector2_t) == 4, "km_c_ScePspSVector2_t size mismatch");
_Static_assert(offsetof(km_c_ScePspSVector2_t, x) == 0, "km_c_ScePspSVector2_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspSVector2_t, y) == 2, "km_c_ScePspSVector2_t.y offset mismatch");
#endif

typedef struct km_c_ScePspIVector2 {
    int32_t x;
    int32_t y;
} km_c_ScePspIVector2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspIVector2_t) == 8, "km_c_ScePspIVector2_t size mismatch");
_Static_assert(offsetof(km_c_ScePspIVector2_t, x) == 0, "km_c_ScePspIVector2_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspIVector2_t, y) == 4, "km_c_ScePspIVector2_t.y offset mismatch");
#endif

typedef struct km_c_ScePspL64Vector2 {
    uint64_t x;
    uint64_t y;
} km_c_ScePspL64Vector2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspL64Vector2_t) == 16, "km_c_ScePspL64Vector2_t size mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector2_t, x) == 0, "km_c_ScePspL64Vector2_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector2_t, y) == 8, "km_c_ScePspL64Vector2_t.y offset mismatch");
#endif

typedef struct km_c_ScePspSVector3 {
    int16_t x;
    int16_t y;
    int16_t z;
} km_c_ScePspSVector3_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspSVector3_t) == 6, "km_c_ScePspSVector3_t size mismatch");
_Static_assert(offsetof(km_c_ScePspSVector3_t, x) == 0, "km_c_ScePspSVector3_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspSVector3_t, y) == 2, "km_c_ScePspSVector3_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspSVector3_t, z) == 4, "km_c_ScePspSVector3_t.z offset mismatch");
#endif

typedef struct km_c_ScePspIVector3 {
    int32_t x;
    int32_t y;
    int32_t z;
} km_c_ScePspIVector3_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspIVector3_t) == 12, "km_c_ScePspIVector3_t size mismatch");
_Static_assert(offsetof(km_c_ScePspIVector3_t, x) == 0, "km_c_ScePspIVector3_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspIVector3_t, y) == 4, "km_c_ScePspIVector3_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspIVector3_t, z) == 8, "km_c_ScePspIVector3_t.z offset mismatch");
#endif

typedef struct km_c_ScePspL64Vector3 {
    uint64_t x;
    uint64_t y;
    uint64_t z;
} km_c_ScePspL64Vector3_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspL64Vector3_t) == 24, "km_c_ScePspL64Vector3_t size mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector3_t, x) == 0, "km_c_ScePspL64Vector3_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector3_t, y) == 8, "km_c_ScePspL64Vector3_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector3_t, z) == 16, "km_c_ScePspL64Vector3_t.z offset mismatch");
#endif

typedef struct km_c_ScePspSVector4 {
    int16_t x;
    int16_t y;
    int16_t z;
    int16_t w;
} km_c_ScePspSVector4_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspSVector4_t) == 8, "km_c_ScePspSVector4_t size mismatch");
_Static_assert(offsetof(km_c_ScePspSVector4_t, x) == 0, "km_c_ScePspSVector4_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspSVector4_t, y) == 2, "km_c_ScePspSVector4_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspSVector4_t, z) == 4, "km_c_ScePspSVector4_t.z offset mismatch");
_Static_assert(offsetof(km_c_ScePspSVector4_t, w) == 6, "km_c_ScePspSVector4_t.w offset mismatch");
#endif

typedef struct km_c_ScePspIVector4 {
    int32_t x;
    int32_t y;
    int32_t z;
    int32_t w;
} km_c_ScePspIVector4_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspIVector4_t) == 16, "km_c_ScePspIVector4_t size mismatch");
_Static_assert(offsetof(km_c_ScePspIVector4_t, x) == 0, "km_c_ScePspIVector4_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspIVector4_t, y) == 4, "km_c_ScePspIVector4_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspIVector4_t, z) == 8, "km_c_ScePspIVector4_t.z offset mismatch");
_Static_assert(offsetof(km_c_ScePspIVector4_t, w) == 12, "km_c_ScePspIVector4_t.w offset mismatch");
#endif

typedef struct km_c_ScePspL64Vector4 {
    uint64_t x;
    uint64_t y;
    uint64_t z;
    uint64_t w;
} km_c_ScePspL64Vector4_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspL64Vector4_t) == 32, "km_c_ScePspL64Vector4_t size mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector4_t, x) == 0, "km_c_ScePspL64Vector4_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector4_t, y) == 8, "km_c_ScePspL64Vector4_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector4_t, z) == 16, "km_c_ScePspL64Vector4_t.z offset mismatch");
_Static_assert(offsetof(km_c_ScePspL64Vector4_t, w) == 24, "km_c_ScePspL64Vector4_t.w offset mismatch");
#endif

typedef struct km_c_SceMp3InitArg {
    uint32_t mp3StreamStart;
    uint32_t unk1;
    uint32_t mp3StreamEnd;
    uint32_t unk2;
    void* mp3Buf;
    int32_t mp3BufSize;
    void* pcmBuf;
    int32_t pcmBufSize;
} km_c_SceMp3InitArg_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceMp3InitArg_t) == 48, "km_c_SceMp3InitArg_t size mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, mp3StreamStart) == 0, "km_c_SceMp3InitArg_t.mp3StreamStart offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, unk1) == 4, "km_c_SceMp3InitArg_t.unk1 offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, mp3StreamEnd) == 8, "km_c_SceMp3InitArg_t.mp3StreamEnd offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, unk2) == 12, "km_c_SceMp3InitArg_t.unk2 offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, mp3Buf) == 16, "km_c_SceMp3InitArg_t.mp3Buf offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, mp3BufSize) == 24, "km_c_SceMp3InitArg_t.mp3BufSize offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, pcmBuf) == 32, "km_c_SceMp3InitArg_t.pcmBuf offset mismatch");
_Static_assert(offsetof(km_c_SceMp3InitArg_t, pcmBufSize) == 40, "km_c_SceMp3InitArg_t.pcmBufSize offset mismatch");
#endif

typedef struct km_c_UtilitySavedataFileData {
    void* buf;
    int32_t bufSize;
    int32_t size;
    int32_t unknown;
} km_c_UtilitySavedataFileData_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_UtilitySavedataFileData_t) == 24, "km_c_UtilitySavedataFileData_t size mismatch");
_Static_assert(offsetof(km_c_UtilitySavedataFileData_t, buf) == 0, "km_c_UtilitySavedataFileData_t.buf offset mismatch");
_Static_assert(offsetof(km_c_UtilitySavedataFileData_t, bufSize) == 8, "km_c_UtilitySavedataFileData_t.bufSize offset mismatch");
_Static_assert(offsetof(km_c_UtilitySavedataFileData_t, size) == 12, "km_c_UtilitySavedataFileData_t.size offset mismatch");
_Static_assert(offsetof(km_c_UtilitySavedataFileData_t, unknown) == 16, "km_c_UtilitySavedataFileData_t.unknown offset mismatch");
#endif

typedef struct km_c_SceNetMallocStat {
    int32_t pool;
    int32_t maximum;
    int32_t field2Free;
} km_c_SceNetMallocStat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SceNetMallocStat_t) == 12, "km_c_SceNetMallocStat_t size mismatch");
_Static_assert(offsetof(km_c_SceNetMallocStat_t, pool) == 0, "km_c_SceNetMallocStat_t.pool offset mismatch");
_Static_assert(offsetof(km_c_SceNetMallocStat_t, maximum) == 4, "km_c_SceNetMallocStat_t.maximum offset mismatch");
_Static_assert(offsetof(km_c_SceNetMallocStat_t, field2Free) == 8, "km_c_SceNetMallocStat_t.field2Free offset mismatch");
#endif

typedef struct km_c_AdhocPoolStat {
    int32_t size;
    int32_t maxsize;
    int32_t freesize;
} km_c_AdhocPoolStat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_AdhocPoolStat_t) == 12, "km_c_AdhocPoolStat_t size mismatch");
_Static_assert(offsetof(km_c_AdhocPoolStat_t, size) == 0, "km_c_AdhocPoolStat_t.size offset mismatch");
_Static_assert(offsetof(km_c_AdhocPoolStat_t, maxsize) == 4, "km_c_AdhocPoolStat_t.maxsize offset mismatch");
_Static_assert(offsetof(km_c_AdhocPoolStat_t, freesize) == 8, "km_c_AdhocPoolStat_t.freesize offset mismatch");
#endif

typedef struct km_c_ScePspFRect {
    float x;
    float y;
    float w;
    float h;
} km_c_ScePspFRect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspFRect_t) == 16, "km_c_ScePspFRect_t size mismatch");
_Static_assert(offsetof(km_c_ScePspFRect_t, x) == 0, "km_c_ScePspFRect_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspFRect_t, y) == 4, "km_c_ScePspFRect_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspFRect_t, w) == 8, "km_c_ScePspFRect_t.w offset mismatch");
_Static_assert(offsetof(km_c_ScePspFRect_t, h) == 12, "km_c_ScePspFRect_t.h offset mismatch");
#endif

typedef struct __attribute__((aligned(16))) km_c_ScePspFVector3 {
    float x;
    float y;
    float z;
} km_c_ScePspFVector3_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspFVector3_t) == 16, "km_c_ScePspFVector3_t size mismatch");
_Static_assert(offsetof(km_c_ScePspFVector3_t, x) == 0, "km_c_ScePspFVector3_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector3_t, y) == 4, "km_c_ScePspFVector3_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector3_t, z) == 8, "km_c_ScePspFVector3_t.z offset mismatch");
#endif

typedef struct __attribute__((aligned(16))) km_c_ScePspFVector4 {
    float x;
    float y;
    float z;
    float w;
} km_c_ScePspFVector4_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspFVector4_t) == 16, "km_c_ScePspFVector4_t size mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4_t, x) == 0, "km_c_ScePspFVector4_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4_t, y) == 4, "km_c_ScePspFVector4_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4_t, z) == 8, "km_c_ScePspFVector4_t.z offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4_t, w) == 12, "km_c_ScePspFVector4_t.w offset mismatch");
#endif

typedef struct km_c_ScePspFVector4Unaligned {
    float x;
    float y;
    float z;
    float w;
} km_c_ScePspFVector4Unaligned_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspFVector4Unaligned_t) == 16, "km_c_ScePspFVector4Unaligned_t size mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4Unaligned_t, x) == 0, "km_c_ScePspFVector4Unaligned_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4Unaligned_t, y) == 4, "km_c_ScePspFVector4Unaligned_t.y offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4Unaligned_t, z) == 8, "km_c_ScePspFVector4Unaligned_t.z offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector4Unaligned_t, w) == 12, "km_c_ScePspFVector4Unaligned_t.w offset mismatch");
#endif

typedef struct km_c_ScePspFVector2 {
    float x;
    float y;
} km_c_ScePspFVector2_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ScePspFVector2_t) == 8, "km_c_ScePspFVector2_t size mismatch");
_Static_assert(offsetof(km_c_ScePspFVector2_t, x) == 0, "km_c_ScePspFVector2_t.x offset mismatch");
_Static_assert(offsetof(km_c_ScePspFVector2_t, y) == 4, "km_c_ScePspFVector2_t.y offset mismatch");
#endif

int32_t libcPspSceAudioChReserve(int32_t channel, int32_t sampleCount, uint32_t format);
int32_t libcPspSceAudioChRelease(int32_t channel);
int32_t libcPspSceAudioOutput(int32_t channel, int32_t vol, void* buf);
int32_t libcPspSceAudioOutputBlocking(int32_t channel, int32_t vol, void* buf);
int32_t libcPspSceAudioOutputPanned(int32_t channel, int32_t leftVol, int32_t rightVol, void* buf);
int32_t libcPspSceAudioOutputPannedBlocking(int32_t channel, int32_t leftVol, int32_t rightVol, void* buf);
int32_t libcPspSceAudioGetChannelRestLen(int32_t channel);
int32_t libcPspSceAudioGetChannelRestLength(int32_t channel);
int32_t libcPspSceAudioSetChannelDataLen(int32_t channel, int32_t sampleCount);
int32_t libcPspSceAudioChangeChannelConfig(int32_t channel, uint32_t format);
int32_t libcPspSceAudioChangeChannelVolume(int32_t channel, int32_t leftVol, int32_t rightVol);
int32_t libcPspSceAudioOutput2Reserve(int32_t sampleCount);
int32_t libcPspSceAudioOutput2Release(void);
int32_t libcPspSceAudioOutput2ChangeLength(int32_t sampleCount);
int32_t libcPspSceAudioOutput2OutputBlocking(int32_t vol, void* buf);
int32_t libcPspSceAudioOutput2GetRestSample(void);
int32_t libcPspSceAudioSRCChReserve(int32_t sampleCount, int32_t freq, int32_t channels);
int32_t libcPspSceAudioSRCChRelease(void);
int32_t libcPspSceAudioSRCOutputBlocking(int32_t vol, void* buf);
int32_t libcPspSceAudioInputInit(int32_t unknown1, int32_t gain, int32_t unknown2);
int32_t libcPspSceAudioInputInitEx(void* params);
void libcPspSceAudioInputBlocking(int32_t sampleCount, int32_t freq, void* buf);
void libcPspSceAudioInput(int32_t sampleCount, int32_t freq, void* buf);
int32_t libcPspSceAudioGetInputLength(void);
int32_t libcPspSceAudioWaitInputEnd(void);
int32_t libcPspSceAudioPollInputEnd(void);
int32_t libcPspSceAtracGetAtracID(uint32_t uiCodecType);
int32_t libcPspSceAtracSetDataAndGetID(void* buf, uint64_t bufsize);
int32_t libcPspSceAtracDecodeData(int32_t atracId, void* outSamples, void* outN, void* outEnd, void* outRemainFrame);
int32_t libcPspSceAtracGetRemainFrame(int32_t atracId, void* outRemainFrame);
int32_t libcPspSceAtracGetStreamDataInfo(int32_t atracId, void* writePointer, void* availableBytes, void* readOffset);
int32_t libcPspSceAtracAddStreamData(int32_t atracId, uint32_t bytesToAdd);
int32_t libcPspSceAtracGetBitrate(int32_t atracId, void* outBitrate);
int32_t libcPspSceAtracSetLoopNum(int32_t atracId, int32_t nloops);
int32_t libcPspSceAtracReleaseAtracID(int32_t atracId);
int32_t libcPspSceAtracGetNextSample(int32_t atracId, void* outN);
int32_t libcPspSceAtracGetMaxSample(int32_t atracId, void* outMax);
int32_t libcPspSceAtracGetBufferInfoForReseting(int32_t atracId, uint32_t uiSample, void* pbufferInfo);
int32_t libcPspSceAtracGetChannel(int32_t atracId, void* puiChannel);
int32_t libcPspSceAtracGetInternalErrorInfo(int32_t atracId, void* piResult);
int32_t libcPspSceAtracGetLoopStatus(int32_t atracId, void* piLoopNum, void* puiLoopStatus);
int32_t libcPspSceAtracGetNextDecodePosition(int32_t atracId, void* puiSamplePosition);
int32_t libcPspSceAtracGetSecondBufferInfo(int32_t atracId, void* puiPosition, void* puiDataByte);
int32_t libcPspSceAtracGetSoundSample(int32_t atracId, void* piEndSample, void* piLoopStartSample, void* piLoopEndSample);
int32_t libcPspSceAtracResetPlayPosition(int32_t atracId, uint32_t uiSample, uint32_t uiWriteByteFirstBuf, uint32_t uiWriteByteSecondBuf);
int32_t libcPspSceAtracSetData(int32_t atracId, void* pucBufferAddr, uint32_t uiBufferByte);
int32_t libcPspSceAtracSetHalfwayBuffer(int32_t atracId, void* pucBufferAddr, uint32_t uiReadByte, uint32_t uiBufferByte);
int32_t libcPspSceAtracSetHalfwayBufferAndGetID(void* pucBufferAddr, uint32_t uiReadByte, uint32_t uiBufferByte);
int32_t libcPspSceAtracSetSecondBuffer(int32_t atracId, void* pucSecondBufferAddr, uint32_t uiSecondBufferByte);
int32_t libcPspSceCtrlSetSamplingCycle(int32_t cycle);
int32_t libcPspSceCtrlGetSamplingCycle(void* pcycle);
int32_t libcPspSceCtrlSetSamplingMode(uint32_t mode);
int32_t libcPspSceCtrlGetSamplingMode(void* pmode);
int32_t libcPspSceCtrlPeekBufferPositive(void* padData, int32_t count);
int32_t libcPspSceCtrlPeekBufferNegative(void* padData, int32_t count);
int32_t libcPspSceCtrlReadBufferPositive(void* padData, int32_t count);
int32_t libcPspSceCtrlReadBufferNegative(void* padData, int32_t count);
int32_t libcPspSceCtrlPeekLatch(void* latchData);
int32_t libcPspSceCtrlReadLatch(void* latchData);
int32_t libcPspSceCtrlSetIdleCancelThreshold(int32_t idlereset, int32_t idleback);
int32_t libcPspSceCtrlGetIdleCancelThreshold(void* idlereset, void* idleback);
uint32_t libcPspSceDisplaySetMode(uint32_t mode, uint64_t width, uint64_t height);
int32_t libcPspSceDisplayGetMode(void* pmode, void* pwidth, void* pheight);
uint32_t libcPspSceDisplaySetFrameBuf(void* topAddr, uint64_t bufferWidth, uint32_t pixelFormat, uint32_t sync);
int32_t libcPspSceDisplayGetFrameBuf(void* topAddr, void* bufferWidth, void* pixelFormat, uint32_t sync);
uint32_t libcPspSceDisplayGetVcount(void);
int32_t libcPspSceDisplayWaitVblank(void);
int32_t libcPspSceDisplayWaitVblankCB(void);
int32_t libcPspSceDisplayWaitVblankStart(void);
int32_t libcPspSceDisplayWaitVblankStartCB(void);
int32_t libcPspSceDisplayGetAccumulatedHcount(void);
int32_t libcPspSceDisplayGetCurrentHcount(void);
float libcPspSceDisplayGetFramePerSec(void);
int32_t libcPspSceDisplayIsForeground(void);
int32_t libcPspSceDisplayIsVblank(void);
uint32_t libcPspSceGeEdramGetSize(void);
void* libcPspSceGeEdramGetAddr(void);
int32_t libcPspSceGeEdramSetAddrTranslation(int32_t width);
uint32_t libcPspSceGeGetCmd(int32_t cmd);
int32_t libcPspSceGeGetMtx(int32_t type, void* matrix);
int32_t libcPspSceGeGetStack(int32_t stackId, void* stack);
int32_t libcPspSceGeSaveContext(void* context);
int32_t libcPspSceGeRestoreContext(void* context);
int32_t libcPspSceGeListEnQueue(void* list, void* stall, int32_t cbid, void* arg);
int32_t libcPspSceGeListEnQueueHead(void* list, void* stall, int32_t cbid, void* arg);
int32_t libcPspSceGeListDeQueue(int32_t qid);
int32_t libcPspSceGeListUpdateStallAddr(int32_t qid, void* stall);
int32_t libcPspSceGeListSync(int32_t qid, int32_t syncType);
int32_t libcPspSceGeDrawSync(int32_t syncType);
int32_t libcPspSceGeBreak(int32_t mode, void* pParam);
int32_t libcPspSceGeContinue(void);
int32_t libcPspSceGeSetCallback(void* cb);
int32_t libcPspSceGeUnsetCallback(int32_t cbid);
void libcPspSceKernelExitGame(void);
int32_t libcPspSceKernelRegisterExitCallback(int32_t id);
int32_t libcPspSceKernelLoadExec(void* file, void* param);
int32_t libcPspSceKernelAllocPartitionMemory(int32_t partition, void* name, int32_t type, uint32_t size, void* addr);
void* libcPspSceKernelGetBlockHeadAddr(int32_t blockid);
int32_t libcPspSceKernelFreePartitionMemory(int32_t blockid);
uint64_t libcPspSceKernelTotalFreeMemSize(void);
uint64_t libcPspSceKernelMaxFreeMemSize(void);
uint32_t libcPspSceKernelDevkitVersion(void);
int32_t libcPspSceKernelSetCompiledSdkVersion(uint32_t version);
uint32_t libcPspSceKernelGetCompiledSdkVersion(void);
int32_t libcPspSceKernelLibcTime(void* t);
uint32_t libcPspSceKernelLibcClock(void);
int32_t libcPspSceKernelLibcGettimeofday(void* tp, void* tzp);
void libcPspSceKernelDcacheWritebackAll(void);
void libcPspSceKernelDcacheWritebackInvalidateAll(void);
void libcPspSceKernelDcacheWritebackRange(void* p, uint32_t size);
void libcPspSceKernelDcacheWritebackInvalidateRange(void* p, uint32_t size);
void libcPspSceKernelDcacheInvalidateRange(void* p, uint32_t size);
void libcPspSceKernelIcacheInvalidateAll(void);
void libcPspSceKernelIcacheInvalidateRange(void* p, uint32_t size);
int32_t libcPspSceKernelUtilsMt19937Init(void* ctx, uint32_t seed);
uint32_t libcPspSceKernelUtilsMt19937UInt(void* ctx);
int32_t libcPspSceKernelUtilsMd5Digest(void* data, uint32_t size, void* digest);
int32_t libcPspSceKernelUtilsMd5BlockInit(void* ctx);
int32_t libcPspSceKernelUtilsMd5BlockUpdate(void* ctx, void* data, uint32_t size);
int32_t libcPspSceKernelUtilsMd5BlockResult(void* ctx, void* digest);
int32_t libcPspSceKernelUtilsSha1Digest(void* data, uint32_t size, void* digest);
int32_t libcPspSceKernelUtilsSha1BlockInit(void* ctx);
int32_t libcPspSceKernelUtilsSha1BlockUpdate(void* ctx, void* data, uint32_t size);
int32_t libcPspSceKernelUtilsSha1BlockResult(void* ctx, void* digest);
int32_t libcPspSceKernelRegisterSubIntrHandler(int32_t intNo, int32_t no, void* handler, void* arg);
int32_t libcPspSceKernelReleaseSubIntrHandler(int32_t intNo, int32_t no);
int32_t libcPspSceKernelEnableSubIntr(int32_t intNo, int32_t no);
int32_t libcPspSceKernelDisableSubIntr(int32_t intNo, int32_t no);
int32_t libcPspQueryIntrHandlerInfo(int32_t intrCode, int32_t subIntrCode, void* data);
uint32_t libcPspSceKernelCpuSuspendIntr(void);
void libcPspSceKernelCpuResumeIntr(uint32_t flags);
void libcPspSceKernelCpuResumeIntrWithSync(uint32_t flags);
int32_t libcPspSceKernelIsCpuIntrSuspended(uint32_t flags);
int32_t libcPspSceKernelIsCpuIntrEnable(void);
int32_t libcPspSceKernelLoadModule(void* path, int32_t flags, void* option);
int32_t libcPspSceKernelLoadModuleMs(void* path, int32_t flags, void* option);
int32_t libcPspSceKernelLoadModuleByID(int32_t fid, int32_t flags, void* option);
int32_t libcPspSceKernelLoadModuleBufferUsbWlan(uint64_t bufSize, void* buf, int32_t flags, void* option);
int32_t libcPspSceKernelStartModule(int32_t modId, uint64_t argSize, void* argp, void* status, void* option);
int32_t libcPspSceKernelStopModule(int32_t modId, uint64_t argSize, void* argp, void* status, void* option);
int32_t libcPspSceKernelUnloadModule(int32_t modId);
int32_t libcPspSceKernelSelfStopUnloadModule(int32_t unknown, uint64_t argSize, void* argp);
int32_t libcPspSceKernelStopUnloadSelfModule(uint64_t argSize, void* argp, void* status, void* option);
int32_t libcPspSceKernelQueryModuleInfo(int32_t modId, void* info);
int32_t libcPspSceKernelGetModuleIdList(void* readBuf, int32_t readBufSize, void* idCount);
int32_t libcPspSceKernelVolatileMemLock(int32_t unk, void* ptr, void* size);
int32_t libcPspSceKernelVolatileMemTryLock(int32_t unk, void* ptr, void* size);
int32_t libcPspSceKernelVolatileMemUnlock(int32_t unk);
int32_t libcPspSceKernelStdin(void);
int32_t libcPspSceKernelStdout(void);
int32_t libcPspSceKernelStderr(void);
uint32_t libcPspSceKernelGetThreadmanIdType(int32_t uid);
int32_t libcPspSceKernelCreateThread(void* name, void* entry, int32_t initPriority, int32_t stackSize, int32_t attr, void* option);
int32_t libcPspSceKernelDeleteThread(int32_t thid);
int32_t libcPspSceKernelStartThread(int32_t id, uint64_t argLen, void* argP);
int32_t libcPspSceKernelExitThread(int32_t status);
int32_t libcPspSceKernelExitDeleteThread(int32_t status);
int32_t libcPspSceKernelTerminateThread(int32_t thid);
int32_t libcPspSceKernelTerminateDeleteThread(int32_t thid);
int32_t libcPspSceKernelSuspendDispatchThread(void);
int32_t libcPspSceKernelResumeDispatchThread(int32_t state);
int32_t libcPspSceKernelSleepThread(void);
int32_t libcPspSceKernelSleepThreadCB(void);
int32_t libcPspSceKernelWakeupThread(int32_t thid);
int32_t libcPspSceKernelCancelWakeupThread(int32_t thid);
int32_t libcPspSceKernelSuspendThread(int32_t thid);
int32_t libcPspSceKernelResumeThread(int32_t thid);
int32_t libcPspSceKernelWaitThreadEnd(int32_t thid, void* timeout);
int32_t libcPspSceKernelWaitThreadEndCB(int32_t thid, void* timeout);
int32_t libcPspSceKernelDelayThread(uint32_t delay);
int32_t libcPspSceKernelDelayThreadCB(uint32_t delay);
int32_t libcPspSceKernelDelaySysClockThread(void* delay);
int32_t libcPspSceKernelDelaySysClockThreadCB(void* delay);
int32_t libcPspSceKernelChangeCurrentThreadAttr(int32_t unknown, int32_t attr);
int32_t libcPspSceKernelChangeThreadPriority(int32_t thid, int32_t priority);
int32_t libcPspSceKernelRotateThreadReadyQueue(int32_t priority);
int32_t libcPspSceKernelReleaseWaitThread(int32_t thid);
int32_t libcPspSceKernelGetThreadId(void);
int32_t libcPspSceKernelGetThreadCurrentPriority(void);
int32_t libcPspSceKernelGetThreadExitStatus(int32_t thid);
int32_t libcPspSceKernelCheckThreadStack(void);
int32_t libcPspSceKernelGetThreadStackFreeSize(int32_t thid);
int32_t libcPspSceKernelReferThreadStatus(int32_t thid, void* info);
int32_t libcPspSceKernelReferThreadRunStatus(int32_t thid, void* status);
int32_t libcPspSceKernelCreateSema(void* name, uint32_t attr, int32_t initVal, int32_t maxVal, void* option);
int32_t libcPspSceKernelDeleteSema(int32_t semaId);
int32_t libcPspSceKernelSignalSema(int32_t semaId, int32_t signal);
int32_t libcPspSceKernelWaitSema(int32_t semaId, int32_t signal, void* timeout);
int32_t libcPspSceKernelWaitSemaCB(int32_t semaId, int32_t signal, void* timeout);
int32_t libcPspSceKernelPollSema(int32_t semaId, int32_t signal);
int32_t libcPspSceKernelReferSemaStatus(int32_t semaId, void* info);
int32_t libcPspSceKernelCreateEventFlag(void* name, int32_t attr, int32_t bits, void* opt);
int32_t libcPspSceKernelSetEventFlag(int32_t evId, uint32_t bits);
int32_t libcPspSceKernelClearEventFlag(int32_t evId, uint32_t bits);
int32_t libcPspSceKernelPollEventFlag(int32_t evId, uint32_t bits, int32_t wait, void* outBits);
int32_t libcPspSceKernelWaitEventFlag(int32_t evId, uint32_t bits, int32_t wait, void* outBits, void* timeout);
int32_t libcPspSceKernelWaitEventFlagCB(int32_t evId, uint32_t bits, int32_t wait, void* outBits, void* timeout);
int32_t libcPspSceKernelDeleteEventFlag(int32_t evId);
int32_t libcPspSceKernelReferEventFlagStatus(int32_t event, void* status);
int32_t libcPspSceKernelCreateMbx(void* name, uint32_t attr, void* option);
int32_t libcPspSceKernelDeleteMbx(int32_t mbxId);
int32_t libcPspSceKernelSendMbx(int32_t mbxId, void* message);
int32_t libcPspSceKernelReceiveMbx(int32_t mbxId, void* message, void* timeout);
int32_t libcPspSceKernelReceiveMbxCB(int32_t mbxId, void* message, void* timeout);
int32_t libcPspSceKernelPollMbx(int32_t mbxId, void* pmessage);
int32_t libcPspSceKernelCancelReceiveMbx(int32_t mbxId, void* num);
int32_t libcPspSceKernelReferMbxStatus(int32_t mbxId, void* info);
int32_t libcPspSceKernelSetAlarm(uint32_t clock, void* handler, void* common);
int32_t libcPspSceKernelSetSysClockAlarm(void* clock, void* handler, void* common);
int32_t libcPspSceKernelCancelAlarm(int32_t alarmId);
int32_t libcPspSceKernelReferAlarmStatus(int32_t alarmId, void* info);
int32_t libcPspSceKernelCreateCallback(void* name, void* func, void* arg);
int32_t libcPspSceKernelReferCallbackStatus(int32_t cb, void* status);
int32_t libcPspSceKernelDeleteCallback(int32_t cb);
int32_t libcPspSceKernelNotifyCallback(int32_t cb, int32_t arg2);
int32_t libcPspSceKernelCancelCallback(int32_t cb);
int32_t libcPspSceKernelGetCallbackCount(int32_t cb);
int32_t libcPspSceKernelCheckCallback(void);
int32_t libcPspSceKernelGetThreadmanIdList(uint32_t type, void* readBuf, int32_t readBufSize, void* idCount);
int32_t libcPspSceKernelReferSystemStatus(void* status);
int32_t libcPspSceKernelCreateMsgPipe(void* name, int32_t part, int32_t attr, void* unk1, void* opt);
int32_t libcPspSceKernelDeleteMsgPipe(int32_t uid);
int32_t libcPspSceKernelSendMsgPipe(int32_t uid, void* message, uint32_t size, int32_t unk1, void* unk2, void* timeout);
int32_t libcPspSceKernelSendMsgPipeCB(int32_t uid, void* message, uint32_t size, int32_t unk1, void* unk2, void* timeout);
int32_t libcPspSceKernelTrySendMsgPipe(int32_t uid, void* message, uint32_t size, int32_t unk1, void* unk2);
int32_t libcPspSceKernelReceiveMsgPipe(int32_t uid, void* message, uint32_t size, int32_t unk1, void* unk2, void* timeout);
int32_t libcPspSceKernelReceiveMsgPipeCB(int32_t uid, void* message, uint32_t size, int32_t unk1, void* unk2, void* timeout);
int32_t libcPspSceKernelTryReceiveMsgPipe(int32_t uid, void* message, uint32_t size, int32_t unk1, void* unk2);
int32_t libcPspSceKernelCancelMsgPipe(int32_t uid, void* arg1Send, void* arg2Recv);
int32_t libcPspSceKernelReferMsgPipeStatus(int32_t uid, void* info);
int32_t libcPspSceKernelCreateVpl(void* name, int32_t part, int32_t attr, uint32_t size, void* opt);
int32_t libcPspSceKernelDeleteVpl(int32_t uid);
int32_t libcPspSceKernelAllocateVpl(int32_t uid, uint32_t size, void* data, void* timeout);
int32_t libcPspSceKernelAllocateVplCB(int32_t uid, uint32_t size, void* data, void* timeout);
int32_t libcPspSceKernelTryAllocateVpl(int32_t uid, uint32_t size, void* data);
int32_t libcPspSceKernelFreeVpl(int32_t uid, void* data);
int32_t libcPspSceKernelCancelVpl(int32_t uid, void* num);
int32_t libcPspSceKernelReferVplStatus(int32_t uid, void* info);
int32_t libcPspSceKernelCreateFpl(void* name, int32_t part, int32_t attr, uint32_t size, uint32_t blocks, void* opt);
int32_t libcPspSceKernelDeleteFpl(int32_t uid);
int32_t libcPspSceKernelAllocateFpl(int32_t uid, void* data, void* timeout);
int32_t libcPspSceKernelAllocateFplCB(int32_t uid, void* data, void* timeout);
int32_t libcPspSceKernelTryAllocateFpl(int32_t uid, void* data);
int32_t libcPspSceKernelFreeFpl(int32_t uid, void* data);
int32_t libcPspSceKernelCancelFpl(int32_t uid, void* pnum);
int32_t libcPspSceKernelReferFplStatus(int32_t uid, void* info);
int32_t libcPspSceKernelUSec2SysClock(uint32_t usec, void* clock);
int64_t libcPspSceKernelUSec2SysClockWide(uint32_t usec);
int32_t libcPspSceKernelSysClock2USec(void* clock, void* low, void* high);
int32_t libcPspSceKernelSysClock2USecWide(int64_t clock, void* low, void* high);
int32_t libcPspSceKernelGetSystemTime(void* arg0Time);
int64_t libcPspSceKernelGetSystemTimeWide(void);
uint32_t libcPspSceKernelGetSystemTimeLow(void);
int32_t libcPspSceKernelCreateVTimer(void* name, void* opt);
int32_t libcPspSceKernelDeleteVTimer(int32_t uid);
int32_t libcPspSceKernelGetVTimerBase(int32_t uid, void* base);
int64_t libcPspSceKernelGetVTimerBaseWide(int32_t uid);
int32_t libcPspSceKernelGetVTimerTime(int32_t uid, void* arg1Time);
int64_t libcPspSceKernelGetVTimerTimeWide(int32_t uid);
int32_t libcPspSceKernelSetVTimerTime(int32_t uid, void* arg1Time);
int64_t libcPspSceKernelSetVTimerTimeWide(int32_t uid, int64_t arg1Time);
int32_t libcPspSceKernelStartVTimer(int32_t uid);
int32_t libcPspSceKernelStopVTimer(int32_t uid);
int32_t libcPspSceKernelSetVTimerHandler(int32_t uid, void* arg1Time, void* handler, void* common);
int32_t libcPspSceKernelSetVTimerHandlerWide(int32_t uid, int64_t arg1Time, void* handler, void* common);
int32_t libcPspSceKernelCancelVTimerHandler(int32_t uid);
int32_t libcPspSceKernelReferVTimerStatus(int32_t uid, void* info);
int32_t libcPspSceKernelRegisterThreadEventHandler(void* name, int32_t threadId, int32_t mask, void* handler, void* common);
int32_t libcPspSceKernelReleaseThreadEventHandler(int32_t uid);
int32_t libcPspSceKernelReferThreadEventHandlerStatus(int32_t uid, void* info);
void* libcPspSceKernelReferThreadProfiler(void);
void* libcPspSceKernelReferGlobalProfiler(void);
int32_t libcPspSceUsbStart(void* driverName, int32_t size, void* args);
int32_t libcPspSceUsbStop(void* driverName, int32_t size, void* args);
int32_t libcPspSceUsbActivate(uint32_t pid);
int32_t libcPspSceUsbDeactivate(uint32_t pid);
int32_t libcPspSceUsbGetState(void);
int32_t libcPspSceUsbGetDrvState(void* driverName);
int32_t libcPspSceUsbCamSetupStill(void* param);
int32_t libcPspSceUsbCamSetupStillEx(void* param);
int32_t libcPspSceUsbCamStillInputBlocking(void* buf, uint64_t size);
int32_t libcPspSceUsbCamStillInput(void* buf, uint64_t size);
int32_t libcPspSceUsbCamStillWaitInputEnd(void);
int32_t libcPspSceUsbCamStillPollInputEnd(void);
int32_t libcPspSceUsbCamStillCancelInput(void);
int32_t libcPspSceUsbCamStillGetInputLength(void);
int32_t libcPspSceUsbCamSetupVideo(void* param, void* workArea, int32_t workAreaSize);
int32_t libcPspSceUsbCamSetupVideoEx(void* param, void* workArea, int32_t workAreaSize);
int32_t libcPspSceUsbCamStartVideo(void);
int32_t libcPspSceUsbCamStopVideo(void);
int32_t libcPspSceUsbCamReadVideoFrameBlocking(void* buf, uint64_t size);
int32_t libcPspSceUsbCamReadVideoFrame(void* buf, uint64_t size);
int32_t libcPspSceUsbCamWaitReadVideoFrameEnd(void);
int32_t libcPspSceUsbCamPollReadVideoFrameEnd(void);
int32_t libcPspSceUsbCamGetReadVideoFrameSize(void);
int32_t libcPspSceUsbCamSetSaturation(int32_t saturation);
int32_t libcPspSceUsbCamSetBrightness(int32_t brightness);
int32_t libcPspSceUsbCamSetContrast(int32_t contrast);
int32_t libcPspSceUsbCamSetSharpness(int32_t sharpness);
int32_t libcPspSceUsbCamSetImageEffectMode(int32_t effectMode);
int32_t libcPspSceUsbCamSetEvLevel(int32_t exposureLevel);
int32_t libcPspSceUsbCamSetReverseMode(int32_t reverseFlags);
int32_t libcPspSceUsbCamSetZoom(int32_t zoom);
int32_t libcPspSceUsbCamGetSaturation(void* saturation);
int32_t libcPspSceUsbCamGetBrightness(void* brightness);
int32_t libcPspSceUsbCamGetContrast(void* contrast);
int32_t libcPspSceUsbCamGetSharpness(void* sharpness);
int32_t libcPspSceUsbCamGetImageEffectMode(void* effectMode);
int32_t libcPspSceUsbCamGetEvLevel(void* exposureLevel);
int32_t libcPspSceUsbCamGetReverseMode(void* reverseFlags);
int32_t libcPspSceUsbCamGetZoom(void* zoom);
int32_t libcPspSceUsbCamAutoImageReverseSW(int32_t on);
int32_t libcPspSceUsbCamGetAutoImageReverseState(void);
int32_t libcPspSceUsbCamGetLensDirection(void);
int32_t libcPspSceUsbstorBootRegisterNotify(int32_t eventFlag);
int32_t libcPspSceUsbstorBootUnregisterNotify(uint32_t eventFlag);
int32_t libcPspSceUsbstorBootSetCapacity(uint32_t size);
int32_t libcPspScePowerRegisterCallback(int32_t slot, int32_t cbid);
int32_t libcPspScePowerUnregisterCallback(int32_t slot);
int32_t libcPspScePowerIsPowerOnline(void);
int32_t libcPspScePowerIsBatteryExist(void);
int32_t libcPspScePowerIsBatteryCharging(void);
int32_t libcPspScePowerGetBatteryChargingStatus(void);
int32_t libcPspScePowerIsLowBattery(void);
int32_t libcPspScePowerGetBatteryLifePercent(void);
int32_t libcPspScePowerGetBatteryLifeTime(void);
int32_t libcPspScePowerGetBatteryTemp(void);
int32_t libcPspScePowerGetBatteryElec(void);
int32_t libcPspScePowerGetBatteryVolt(void);
int32_t libcPspScePowerSetCpuClockFrequency(int32_t cpufreq);
int32_t libcPspScePowerSetBusClockFrequency(int32_t busfreq);
int32_t libcPspScePowerGetCpuClockFrequency(void);
int32_t libcPspScePowerGetCpuClockFrequencyInt(void);
float libcPspScePowerGetCpuClockFrequencyFloat(void);
int32_t libcPspScePowerGetBusClockFrequency(void);
int32_t libcPspScePowerGetBusClockFrequencyInt(void);
float libcPspScePowerGetBusClockFrequencyFloat(void);
int32_t libcPspScePowerSetClockFrequency(int32_t pllfreq, int32_t cpufreq, int32_t busfreq);
int32_t libcPspScePowerLock(int32_t unknown);
int32_t libcPspScePowerUnlock(int32_t unknown);
int32_t libcPspScePowerTick(uint32_t t);
int32_t libcPspScePowerGetIdleTimer(void);
int32_t libcPspScePowerIdleTimerEnable(int32_t unknown);
int32_t libcPspScePowerIdleTimerDisable(int32_t unknown);
int32_t libcPspScePowerRequestStandby(void);
int32_t libcPspScePowerRequestSuspend(void);
int32_t libcPspSceWlanDevIsPowerOn(void);
int32_t libcPspSceWlanGetSwitchState(void);
int32_t libcPspSceWlanGetEtherAddr(void* etherAddr);
int32_t libcPspSceWlanDevAttach(void);
int32_t libcPspSceWlanDevDetach(void);
uint32_t libcPspSceRtcGetTickResolution(void);
int32_t libcPspSceRtcGetCurrentTick(void* tick);
int32_t libcPspSceRtcGetCurrentClock(void* tm, int32_t tz);
int32_t libcPspSceRtcGetCurrentClockLocalTime(void* tm);
int32_t libcPspSceRtcConvertUtcToLocalTime(void* tickUtc, void* tickLocal);
int32_t libcPspSceRtcConvertLocalTimeToUTC(void* tickLocal, void* tickUtc);
int32_t libcPspSceRtcIsLeapYear(int32_t year);
int32_t libcPspSceRtcGetDaysInMonth(int32_t year, int32_t month);
int32_t libcPspSceRtcGetDayOfWeek(int32_t year, int32_t month, int32_t day);
int32_t libcPspSceRtcCheckValid(void* date);
int32_t libcPspSceRtcSetTick(void* date, void* tick);
int32_t libcPspSceRtcGetTick(void* date, void* tick);
int32_t libcPspSceRtcCompareTick(void* tick1, void* tick2);
int32_t libcPspSceRtcTickAddTicks(void* destTick, void* srcTick, uint64_t numTicks);
int32_t libcPspSceRtcTickAddMicroseconds(void* destTick, void* srcTick, uint64_t numMs);
int32_t libcPspSceRtcTickAddSeconds(void* destTick, void* srcTick, uint64_t numSeconds);
int32_t libcPspSceRtcTickAddMinutes(void* destTick, void* srcTick, uint64_t numMinutes);
int32_t libcPspSceRtcTickAddHours(void* destTick, void* srcTick, uint64_t numHours);
int32_t libcPspSceRtcTickAddDays(void* destTick, void* srcTick, uint64_t numDays);
int32_t libcPspSceRtcTickAddWeeks(void* destTick, void* srcTick, uint64_t numWeeks);
int32_t libcPspSceRtcTickAddMonths(void* destTick, void* srcTick, uint64_t numMonths);
int32_t libcPspSceRtcTickAddYears(void* destTick, void* srcTick, uint64_t numYears);
int32_t libcPspSceRtcSetTimeT(void* date, uint32_t arg1Time);
int32_t libcPspSceRtcGetTimeT(void* date, void* arg1Time);
int32_t libcPspSceRtcSetTime64T(void* date, uint64_t arg1Time);
int32_t libcPspSceRtcGetTime64T(void* date, void* arg1Time);
int32_t libcPspSceRtcSetDosTime(void* date, uint32_t dosTime);
int32_t libcPspSceRtcGetDosTime(void* date, uint32_t dosTime);
int32_t libcPspSceRtcSetWin32FileTime(void* date, void* arg1Time);
int32_t libcPspSceRtcGetWin32FileTime(void* date, void* arg1Time);
int32_t libcPspSceRtcParseDateTime(void* destTick, void* dateString);
int32_t libcPspSceRtcFormatRFC3339(char* pszDateTime, void* pUtc, int32_t timeZoneMinutes);
int32_t libcPspSceRtcFormatRFC3339LocalTime(char* pszDateTime, void* pUtc);
int32_t libcPspSceRtcParseRFC3339(void* pUtc, void* pszDateTime);
int32_t libcPspSceRtcFormatRFC2822(char* pszDateTime, void* pUtc, int32_t timeZoneMinutes);
int32_t libcPspSceRtcFormatRFC2822LocalTime(char* pszDateTime, void* pUtc);
int32_t libcPspSceIoOpen(void* file, int32_t flags, int32_t permissions);
int32_t libcPspSceIoOpenAsync(void* file, int32_t flags, int32_t permissions);
int32_t libcPspSceIoClose(int32_t fd);
int32_t libcPspSceIoCloseAsync(int32_t fd);
int32_t libcPspSceIoRead(int32_t fd, void* data, uint32_t size);
int32_t libcPspSceIoReadAsync(int32_t fd, void* data, uint32_t size);
int32_t libcPspSceIoWrite(int32_t fd, void* data, uint64_t size);
int32_t libcPspSceIoWriteAsync(int32_t fd, void* data, uint32_t size);
int64_t libcPspSceIoLseek(int32_t fd, int64_t offset, uint32_t whence);
int32_t libcPspSceIoLseekAsync(int32_t fd, int64_t offset, uint32_t whence);
int32_t libcPspSceIoLseek32(int32_t fd, int32_t offset, uint32_t whence);
int32_t libcPspSceIoLseek32Async(int32_t fd, int32_t offset, uint32_t whence);
int32_t libcPspSceIoRemove(void* file);
int32_t libcPspSceIoMkdir(void* dir, int32_t mode);
int32_t libcPspSceIoRmdir(void* path);
int32_t libcPspSceIoChdir(void* path);
int32_t libcPspSceIoRename(void* oldname, void* newname);
int32_t libcPspSceIoDopen(void* dirname);
int32_t libcPspSceIoDread(int32_t fd, void* dir);
int32_t libcPspSceIoDclose(int32_t fd);
int32_t libcPspSceIoDevctl(void* dev, uint32_t cmd, void* indata, int32_t inlen, void* outdata, int32_t outlen);
int32_t libcPspSceIoAssign(void* dev1, void* dev2, void* dev3, uint32_t mode, void* unk1, int32_t unk2);
int32_t libcPspSceIoUnassign(void* dev);
int32_t libcPspSceIoGetstat(void* file, void* arg1Stat);
int32_t libcPspSceIoChstat(void* file, void* arg1Stat, int32_t bits);
int32_t libcPspSceIoIoctl(int32_t fd, uint32_t cmd, void* indata, int32_t inlen, void* outdata, int32_t outlen);
int32_t libcPspSceIoIoctlAsync(int32_t fd, uint32_t cmd, void* indata, int32_t inlen, void* outdata, int32_t outlen);
int32_t libcPspSceIoSync(void* device, uint32_t unk);
int32_t libcPspSceIoWaitAsync(int32_t fd, void* res);
int32_t libcPspSceIoWaitAsyncCB(int32_t fd, void* res);
int32_t libcPspSceIoPollAsync(int32_t fd, void* res);
int32_t libcPspSceIoGetAsyncStat(int32_t fd, int32_t arg1Poll, void* res);
int32_t libcPspSceIoCancel(int32_t fd);
int32_t libcPspSceIoGetDevType(int32_t fd);
int32_t libcPspSceIoChangeAsyncPriority(int32_t fd, int32_t pri);
int32_t libcPspSceIoSetAsyncCallback(int32_t fd, int32_t cb, void* argp);
int32_t libcPspSceJpegInitMJpeg(void);
int32_t libcPspSceJpegFinishMJpeg(void);
int32_t libcPspSceJpegCreateMJpeg(int32_t width, int32_t height);
int32_t libcPspSceJpegDeleteMJpeg(void);
int32_t libcPspSceJpegDecodeMJpeg(void* jpegBuf, uint64_t size, void* rgba, uint32_t unk);
int32_t libcPspSceUmdCheckMedium(void);
int32_t libcPspSceUmdGetDiscInfo(void* info);
int32_t libcPspSceUmdActivate(int32_t unit, void* drive);
int32_t libcPspSceUmdDeactivate(int32_t unit, void* drive);
int32_t libcPspSceUmdWaitDriveStat(int32_t state);
int32_t libcPspSceUmdWaitDriveStatWithTimer(int32_t state, uint32_t timeout);
int32_t libcPspSceUmdWaitDriveStatCB(int32_t state, uint32_t timeout);
int32_t libcPspSceUmdCancelWaitDriveStat(void);
int32_t libcPspSceUmdGetDriveStat(void);
int32_t libcPspSceUmdGetErrorStat(void);
int32_t libcPspSceUmdRegisterUMDCallBack(int32_t cbid);
int32_t libcPspSceUmdUnRegisterUMDCallBack(int32_t cbid);
int32_t libcPspSceUmdReplacePermit(void);
int32_t libcPspSceUmdReplaceProhibit(void);
int32_t libcPspSceMpegInit(void);
void libcPspSceMpegFinish(void);
int32_t libcPspSceMpegRingbufferQueryMemSize(int32_t packets);
int32_t libcPspSceMpegRingbufferConstruct(void* ringbuffer, int32_t packets, void* data, int32_t size, void* callback, void* cbParam);
void libcPspSceMpegRingbufferDestruct(void* ringbuffer);
int32_t libcPspSceMpegRingbufferAvailableSize(void* ringbuffer);
int32_t libcPspSceMpegRingbufferPut(void* ringbuffer, int32_t numPackets, int32_t available);
int32_t libcPspSceMpegQueryMemSize(int32_t unk);
int32_t libcPspSceMpegCreate(void* handle, void* data, int32_t size, void* ringbuffer, int32_t frameWidth, int32_t unk1, int32_t unk2);
void libcPspSceMpegDelete(void* handle);
int32_t libcPspSceMpegQueryStreamOffset(void* handle, void* buffer, void* offset);
int32_t libcPspSceMpegQueryStreamSize(void* buffer, void* size);
void* libcPspSceMpegRegistStream(void* handle, int32_t streamId, int32_t unk);
void libcPspSceMpegUnRegistStream(void* handle, void* stream);
int32_t libcPspSceMpegFlushAllStream(void* handle);
void* libcPspSceMpegMallocAvcEsBuf(void* handle);
void libcPspSceMpegFreeAvcEsBuf(void* handle, void* buf);
int32_t libcPspSceMpegQueryAtracEsSize(void* handle, void* esSize, void* outSize);
int32_t libcPspSceMpegInitAu(void* handle, void* esBuffer, void* au);
int32_t libcPspSceMpegGetAvcAu(void* handle, void* stream, void* au, void* unk);
int32_t libcPspSceMpegAvcDecodeMode(void* handle, void* mode);
int32_t libcPspSceMpegAvcDecode(void* handle, void* au, int32_t iframeWidth, void* buffer, void* init);
int32_t libcPspSceMpegAvcDecodeStop(void* handle, int32_t frameWidth, void* buffer, void* status);
int32_t libcPspSceMpegGetAtracAu(void* handle, void* stream, void* au, void* unk);
int32_t libcPspSceMpegAtracDecode(void* handle, void* au, void* buffer, int32_t init);
int32_t libcPspSceMpegBaseYCrCbCopyVme(void* yuvBuffer, void* buffer, int32_t type);
int32_t libcPspSceMpegBaseCscInit(int32_t width);
int32_t libcPspSceMpegBaseCscVme(void* rgbBuffer, void* rgbBuffer2, int32_t width, void* yCrCbBuffer);
int32_t libcPspSceMpegbaseBea18f91(void* lli);
int32_t libcPspSceHprmPeekCurrentKey(void* key);
int32_t libcPspSceHprmPeekLatch(void* latch);
int32_t libcPspSceHprmReadLatch(void* latch);
int32_t libcPspSceHprmIsHeadphoneExist(void);
int32_t libcPspSceHprmIsRemoteExist(void);
int32_t libcPspSceHprmIsMicrophoneExist(void);
void libcPspSceGuDepthBuffer(void* zbp, int32_t zbw);
void libcPspSceGuDispBuffer(int32_t width, int32_t height, void* dispbp, int32_t dispbw);
void libcPspSceGuDrawBuffer(uint32_t psm, void* fbp, int32_t fbw);
void libcPspSceGuDrawBufferList(uint32_t psm, void* fbp, int32_t fbw);
bool libcPspSceGuDisplay(bool state);
void libcPspSceGuDepthFunc(uint32_t function);
void libcPspSceGuDepthMask(int32_t mask);
void libcPspSceGuDepthOffset(int32_t offset);
void libcPspSceGuDepthRange(int32_t arg0Near, int32_t arg1Far);
void libcPspSceGuFog(float arg0Near, float arg1Far, uint32_t color);
void libcPspSceGuInit(void);
void libcPspSceGuTerm(void);
void libcPspSceGuBreak(int32_t mode);
void libcPspSceGuContinue(void);
void* libcPspSceGuSetCallback(uint32_t signal, void* callback);
void libcPspSceGuSignal(uint32_t behavior, int32_t signal);
void libcPspSceGuSendCommandf(uint8_t cmd, float argument);
void libcPspSceGuSendCommandi(uint8_t cmd, int32_t argument);
void* libcPspSceGuGetMemory(int32_t size);
void libcPspSceGuStart(uint32_t contextType, void* list);
int32_t libcPspSceGuFinish(void);
int32_t libcPspSceGuFinishId(uint32_t id);
void libcPspSceGuCallList(void* list);
void libcPspSceGuCallMode(int32_t mode);
int32_t libcPspSceGuCheckList(void);
void libcPspSceGuSendList(uint32_t mode, void* list, void* context);
void* libcPspSceGuSwapBuffers(void);
int32_t libcPspSceGuSync(uint32_t mode, uint32_t behavior);
void libcPspSceGuDrawArray(uint32_t prim, int32_t vtype, int32_t count, void* indices, void* vertices);
void libcPspSceGuBeginObject(int32_t vtype, int32_t count, void* indices, void* vertices);
void libcPspSceGuEndObject(void);
void libcPspSceGuSetStatus(uint32_t state, int32_t status);
bool libcPspSceGuGetStatus(uint32_t state);
void libcPspSceGuSetAllStatus(int32_t status);
int32_t libcPspSceGuGetAllStatus(void);
void libcPspSceGuEnable(uint32_t state);
void libcPspSceGuDisable(uint32_t state);
void libcPspSceGuLight(int32_t light, uint32_t type, int32_t components, void* position);
void libcPspSceGuLightAtt(int32_t light, float atten0, float atten1, float atten2);
void libcPspSceGuLightColor(int32_t light, int32_t component, uint32_t color);
void libcPspSceGuLightMode(uint32_t mode);
void libcPspSceGuLightSpot(int32_t light, void* direction, float exponent, float cutoff);
void libcPspSceGuClear(int32_t flags);
void libcPspSceGuClearColor(uint32_t color);
void libcPspSceGuClearDepth(uint32_t depth);
void libcPspSceGuClearStencil(uint32_t stencil);
void libcPspSceGuPixelMask(uint32_t mask);
void libcPspSceGuColor(uint32_t color);
void libcPspSceGuColorFunc(uint32_t func, uint32_t color, uint32_t mask);
void libcPspSceGuColorMaterial(int32_t components);
void libcPspSceGuAlphaFunc(uint32_t func, int32_t value, int32_t mask);
void libcPspSceGuAmbient(uint32_t color);
void libcPspSceGuAmbientColor(uint32_t color);
void libcPspSceGuBlendFunc(uint32_t op, uint32_t src, uint32_t dest, uint32_t srcFix, uint32_t destFix);
void libcPspSceGuMaterial(int32_t components, uint32_t color);
void libcPspSceGuModelColor(uint32_t emissive, uint32_t ambient, uint32_t diffuse, uint32_t specular);
void libcPspSceGuStencilFunc(uint32_t func, int32_t ref, int32_t mask);
void libcPspSceGuStencilOp(uint32_t fail, uint32_t zfail, uint32_t zpass);
void libcPspSceGuSpecular(float power);
void libcPspSceGuFrontFace(uint32_t order);
void libcPspSceGuLogicalOp(uint32_t op);
void libcPspSceGuSetDither(void* matrix);
void libcPspSceGuShadeModel(uint32_t mode);
void libcPspSceGuCopyImage(uint32_t psm, int32_t sx, int32_t sy, int32_t width, int32_t height, int32_t srcw, void* src, int32_t dx, int32_t dy, int32_t destw, void* dest);
void libcPspSceGuTexEnvColor(uint32_t color);
void libcPspSceGuTexFilter(uint32_t min, uint32_t mag);
void libcPspSceGuTexFlush(void);
void libcPspSceGuTexFunc(uint32_t tfx, uint32_t tcc);
void libcPspSceGuTexImage(uint32_t mipmap, int32_t width, int32_t height, int32_t tbw, void* tbp);
void libcPspSceGuTexLevelMode(uint32_t mode, float bias);
void libcPspSceGuTexMapMode(uint32_t mode, uint32_t a1, uint32_t a2);
void libcPspSceGuTexMode(uint32_t tpsm, int32_t maxmips, int32_t a2, int32_t swizzle);
void libcPspSceGuTexOffset(float u, float v);
void libcPspSceGuTexProjMapMode(uint32_t mode);
void libcPspSceGuTexScale(float u, float v);
void libcPspSceGuTexSlope(float slope);
void libcPspSceGuTexSync(void);
void libcPspSceGuTexWrap(uint32_t u, uint32_t v);
void libcPspSceGuClutLoad(int32_t numBlocks, void* cbp);
void libcPspSceGuClutMode(uint32_t cpsm, uint32_t shift, uint32_t mask, uint32_t a3);
void libcPspSceGuOffset(uint32_t x, uint32_t y);
void libcPspSceGuScissor(int32_t x, int32_t y, int32_t w, int32_t h);
void libcPspSceGuViewport(int32_t cx, int32_t cy, int32_t width, int32_t height);
void libcPspSceGuDrawBezier(int32_t vType, int32_t uCount, int32_t vCount, void* indices, void* vertices);
void libcPspSceGuPatchDivide(uint32_t ulevel, uint32_t vlevel);
void libcPspSceGuPatchFrontFace(uint32_t a0);
void libcPspSceGuPatchPrim(uint32_t prim);
void libcPspSceGuDrawSpline(int32_t vType, int32_t uCount, int32_t vCount, int32_t uEdge, int32_t vEdge, void* indices, void* vertices);
void libcPspSceGuSetMatrix(uint32_t type, void* matrix);
void libcPspSceGuBoneMatrix(uint32_t arg0Index, void* matrix);
void libcPspSceGuMorphWeight(int32_t arg0Index, float weight);
void libcPspSceGuDrawArrayN(uint32_t primitiveType, int32_t vType, int32_t count, int32_t a3, void* indices, void* vertices);
void libcPspSceGumDrawArray(uint32_t prim, int32_t vType, int32_t count, void* indices, void* vertices);
void libcPspSceGumDrawArrayN(uint32_t prim, int32_t vType, int32_t count, int32_t a3, void* indices, void* vertices);
void libcPspSceGumDrawBezier(int32_t vType, int32_t uCount, int32_t vCount, void* indices, void* vertices);
void libcPspSceGumDrawSpline(int32_t vType, int32_t uCount, int32_t vCount, int32_t uEdge, int32_t vEdge, void* indices, void* vertices);
void libcPspSceGumFastInverse(void);
void libcPspSceGumFullInverse(void);
void libcPspSceGumLoadIdentity(void);
void libcPspSceGumLoadMatrix(void* m);
void libcPspSceGumLookAt(void* eye, void* center, void* up);
void libcPspSceGumMatrixMode(uint32_t mode);
void libcPspSceGumMultMatrix(void* m);
void libcPspSceGumOrtho(float left, float right, float bottom, float top, float arg4Near, float arg5Far);
void libcPspSceGumPerspective(float fovy, float aspect, float arg2Near, float arg3Far);
void libcPspSceGumPopMatrix(void);
void libcPspSceGumPushMatrix(void);
void libcPspSceGumRotateX(float angle);
void libcPspSceGumRotateY(float angle);
void libcPspSceGumRotateZ(float angle);
void libcPspSceGumRotateXYZ(void* v);
void libcPspSceGumRotateZYX(void* v);
void libcPspSceGumScale(void* v);
void libcPspSceGumStoreMatrix(void* m);
void libcPspSceGumTranslate(void* v);
void libcPspSceGumUpdateMatrix(void);
int32_t libcPspSceMp3ReserveMp3Handle(void* args);
int32_t libcPspSceMp3ReleaseMp3Handle(int32_t handle);
int32_t libcPspSceMp3InitResource(void);
int32_t libcPspSceMp3TermResource(void);
int32_t libcPspSceMp3Init(int32_t handle);
int32_t libcPspSceMp3Decode(int32_t handle, void* dst);
int32_t libcPspSceMp3GetInfoToAddStreamData(int32_t handle, void* dst, void* toWrite, void* srcPos);
int32_t libcPspSceMp3NotifyAddStreamData(int32_t handle, int32_t size);
int32_t libcPspSceMp3CheckStreamDataNeeded(int32_t handle);
int32_t libcPspSceMp3SetLoopNum(int32_t handle, int32_t loop);
int32_t libcPspSceMp3GetLoopNum(int32_t handle);
int32_t libcPspSceMp3GetSumDecodedSample(int32_t handle);
int32_t libcPspSceMp3GetMaxOutputSample(int32_t handle);
int32_t libcPspSceMp3GetSamplingRate(int32_t handle);
int32_t libcPspSceMp3GetBitRate(int32_t handle);
int32_t libcPspSceMp3GetMp3ChannelNum(int32_t handle);
int32_t libcPspSceMp3ResetPlayPosition(int32_t handle);
int32_t libcPspSceRegOpenRegistry(void* reg, int32_t mode, void* handle);
int32_t libcPspSceRegFlushRegistry(uint32_t handle);
int32_t libcPspSceRegCloseRegistry(uint32_t handle);
int32_t libcPspSceRegOpenCategory(uint32_t handle, void* name, int32_t mode, void* dirHandle);
int32_t libcPspSceRegRemoveCategory(uint32_t handle, void* name);
int32_t libcPspSceRegCloseCategory(uint32_t dirHandle);
int32_t libcPspSceRegFlushCategory(uint32_t dirHandle);
int32_t libcPspSceRegGetKeyInfo(uint32_t dirHandle, void* name, void* keyHandle, void* type, void* size);
int32_t libcPspSceRegGetKeyInfoByName(uint32_t dirHandle, void* name, void* type, void* size);
int32_t libcPspSceRegGetKeyValue(uint32_t dirHandle, uint32_t keyHandle, void* buf, uint64_t size);
int32_t libcPspSceRegGetKeyValueByName(uint32_t dirHandle, void* name, void* buf, uint64_t size);
int32_t libcPspSceRegSetKeyValue(uint32_t dirHandle, void* name, void* buf, uint64_t size);
int32_t libcPspSceRegGetKeysNum(uint32_t dirHandle, void* num);
int32_t libcPspSceRegGetKeys(uint32_t dirHandle, void* buf, int32_t num);
int32_t libcPspSceRegCreateKey(uint32_t dirHandle, void* name, int32_t type, uint64_t size);
int32_t libcPspSceRegRemoveRegistry(void* key);
int32_t libcPspSceOpenPSIDGetOpenPSID(void* openpsid);
int32_t libcPspSceUtilityMsgDialogInitStart(void* params);
void libcPspSceUtilityMsgDialogShutdownStart(void);
int32_t libcPspSceUtilityMsgDialogGetStatus(void);
void libcPspSceUtilityMsgDialogUpdate(int32_t n);
int32_t libcPspSceUtilityMsgDialogAbort(void);
int32_t libcPspSceUtilityNetconfInitStart(void* data);
int32_t libcPspSceUtilityNetconfShutdownStart(void);
int32_t libcPspSceUtilityNetconfUpdate(int32_t unknown);
int32_t libcPspSceUtilityNetconfGetStatus(void);
int32_t libcPspSceUtilityCheckNetParam(int32_t id);
int32_t libcPspSceUtilityGetNetParam(int32_t conf, uint32_t param, void* data);
int32_t libcPspSceUtilitySavedataInitStart(void* params);
int32_t libcPspSceUtilitySavedataGetStatus(void);
int32_t libcPspSceUtilitySavedataShutdownStart(void);
void libcPspSceUtilitySavedataUpdate(int32_t unknown);
int32_t libcPspSceUtilityGameSharingInitStart(void* params);
void libcPspSceUtilityGameSharingShutdownStart(void);
int32_t libcPspSceUtilityGameSharingGetStatus(void);
void libcPspSceUtilityGameSharingUpdate(int32_t n);
int32_t libcPspSceUtilityHtmlViewerInitStart(void* params);
int32_t libcPspSceUtilityHtmlViewerShutdownStart(void);
int32_t libcPspSceUtilityHtmlViewerUpdate(int32_t n);
int32_t libcPspSceUtilityHtmlViewerGetStatus(void);
int32_t libcPspSceUtilitySetSystemParamInt(uint32_t id, int32_t value);
int32_t libcPspSceUtilitySetSystemParamString(uint32_t id, void* str);
int32_t libcPspSceUtilityGetSystemParamInt(uint32_t id, void* value);
int32_t libcPspSceUtilityGetSystemParamString(uint32_t id, void* str, int32_t len);
int32_t libcPspSceUtilityOskInitStart(void* params);
int32_t libcPspSceUtilityOskShutdownStart(void);
int32_t libcPspSceUtilityOskUpdate(int32_t n);
int32_t libcPspSceUtilityOskGetStatus(void);
int32_t libcPspSceUtilityLoadNetModule(uint32_t module);
int32_t libcPspSceUtilityUnloadNetModule(uint32_t module);
int32_t libcPspSceUtilityLoadAvModule(uint32_t module);
int32_t libcPspSceUtilityUnloadAvModule(uint32_t module);
int32_t libcPspSceUtilityLoadUsbModule(uint32_t module);
int32_t libcPspSceUtilityUnloadUsbModule(uint32_t module);
int32_t libcPspSceUtilityLoadModule(uint32_t module);
int32_t libcPspSceUtilityUnloadModule(uint32_t module);
int32_t libcPspSceUtilityCreateNetParam(int32_t conf);
int32_t libcPspSceUtilitySetNetParam(uint32_t param, void* val);
int32_t libcPspSceUtilityCopyNetParam(int32_t src, int32_t dest);
int32_t libcPspSceUtilityDeleteNetParam(int32_t conf);
int32_t libcPspSceNetInit(int32_t poolsize, int32_t calloutprio, int32_t calloutstack, int32_t netintrprio, int32_t netintrstack);
int32_t libcPspSceNetTerm(void);
int32_t libcPspSceNetFreeThreadinfo(int32_t thid);
int32_t libcPspSceNetThreadAbort(int32_t thid);
void libcPspSceNetEtherStrton(void* name, void* mac);
void libcPspSceNetEtherNtostr(void* mac, void* name);
int32_t libcPspSceNetGetLocalEtherAddr(void* mac);
int32_t libcPspSceNetGetMallocStat(void* arg0Stat);
int32_t libcPspSceNetAdhocctlInit(int32_t stacksize, int32_t priority, void* adhocId);
int32_t libcPspSceNetAdhocctlTerm(void);
int32_t libcPspSceNetAdhocctlConnect(void* name);
int32_t libcPspSceNetAdhocctlDisconnect(void);
int32_t libcPspSceNetAdhocctlGetState(void* event);
int32_t libcPspSceNetAdhocctlCreate(void* name);
int32_t libcPspSceNetAdhocctlJoin(void* scaninfo);
int32_t libcPspSceNetAdhocctlGetAdhocId(void* id);
int32_t libcPspSceNetAdhocctlCreateEnterGameMode(void* name, int32_t unknown, int32_t num, void* macs, uint32_t timeout, int32_t unknown2);
int32_t libcPspSceNetAdhocctlJoinEnterGameMode(void* name, void* hostmac, uint32_t timeout, int32_t unknown);
int32_t libcPspSceNetAdhocctlGetGameModeInfo(void* gamemodeinfo);
int32_t libcPspSceNetAdhocctlExitGameMode(void);
int32_t libcPspSceNetAdhocctlGetPeerList(void* length, void* buf);
int32_t libcPspSceNetAdhocctlGetPeerInfo(void* mac, int32_t size, void* peerinfo);
int32_t libcPspSceNetAdhocctlScan(void);
int32_t libcPspSceNetAdhocctlGetScanInfo(void* length, void* buf);
int32_t libcPspSceNetAdhocctlAddHandler(void* handler, void* unknown);
int32_t libcPspSceNetAdhocctlDelHandler(int32_t id);
int32_t libcPspSceNetAdhocctlGetNameByAddr(void* mac, void* nickname);
int32_t libcPspSceNetAdhocctlGetAddrByName(void* nickname, void* length, void* buf);
int32_t libcPspSceNetAdhocctlGetParameter(void* params);
int32_t libcPspSceNetAdhocInit(void);
int32_t libcPspSceNetAdhocTerm(void);
int32_t libcPspSceNetAdhocPdpCreate(void* mac, uint16_t port, uint32_t bufSize, int32_t unk1);
int32_t libcPspSceNetAdhocPdpDelete(int32_t id, int32_t unk1);
int32_t libcPspSceNetAdhocPdpSend(int32_t id, void* destMacAddr, uint16_t port, void* data, uint32_t len, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocPdpRecv(int32_t id, void* srcMacAddr, void* port, void* data, void* dataLength, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocGetPdpStat(void* size, void* arg1Stat);
int32_t libcPspSceNetAdhocGameModeCreateMaster(void* data, int32_t size);
int32_t libcPspSceNetAdhocGameModeCreateReplica(void* mac, void* data, int32_t size);
int32_t libcPspSceNetAdhocGameModeUpdateMaster(void);
int32_t libcPspSceNetAdhocGameModeUpdateReplica(int32_t id, int32_t unk1);
int32_t libcPspSceNetAdhocGameModeDeleteMaster(void);
int32_t libcPspSceNetAdhocGameModeDeleteReplica(int32_t id);
int32_t libcPspSceNetAdhocPtpOpen(void* srcmac, uint16_t srcport, void* destmac, uint16_t destport, uint32_t bufSize, uint32_t delay, int32_t count, int32_t unk1);
int32_t libcPspSceNetAdhocPtpConnect(int32_t id, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocPtpListen(void* srcmac, uint16_t srcport, uint32_t bufSize, uint32_t delay, int32_t count, int32_t queue, int32_t unk1);
int32_t libcPspSceNetAdhocPtpAccept(int32_t id, void* mac, void* port, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocPtpSend(int32_t id, void* data, void* dataSize, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocPtpRecv(int32_t id, void* data, void* dataSize, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocPtpFlush(int32_t id, uint32_t timeout, int32_t nonblock);
int32_t libcPspSceNetAdhocPtpClose(int32_t id, int32_t unk1);
int32_t libcPspSceNetAdhocGetPtpStat(void* size, void* arg1Stat);
int32_t libcPspSceNetAdhocMatchingInit(int32_t memsize);
int32_t libcPspSceNetAdhocMatchingTerm(void);
int32_t libcPspSceNetAdhocMatchingCreate(uint32_t mode, int32_t maxPeers, uint16_t port, int32_t bufSize, uint32_t helloDelay, uint32_t pingDelay, int32_t initCount, uint32_t msgDelay, void* callback);
int32_t libcPspSceNetAdhocMatchingDelete(int32_t matchingId);
int32_t libcPspSceNetAdhocMatchingStart(int32_t matchingId, int32_t evthPri, int32_t evthStack, int32_t inthPri, int32_t inthStack, int32_t optLen, void* optData);
int32_t libcPspSceNetAdhocMatchingStop(int32_t matchingId);
int32_t libcPspSceNetAdhocMatchingSelectTarget(int32_t matchingId, void* mac, int32_t optLen, void* optData);
int32_t libcPspSceNetAdhocMatchingCancelTarget(int32_t matchingId, void* mac);
int32_t libcPspSceNetAdhocMatchingCancelTargetWithOpt(int32_t matchingId, void* mac, int32_t optLen, void* optData);
int32_t libcPspSceNetAdhocMatchingSendData(int32_t matchingId, void* mac, int32_t dataLen, void* data);
int32_t libcPspSceNetAdhocMatchingAbortSendData(int32_t matchingId, void* mac);
int32_t libcPspSceNetAdhocMatchingSetHelloOpt(int32_t matchingId, int32_t optLen, void* optData);
int32_t libcPspSceNetAdhocMatchingGetHelloOpt(int32_t matchingId, void* optLen, void* optData);
int32_t libcPspSceNetAdhocMatchingGetMembers(int32_t matchingId, void* length, void* buf);
int32_t libcPspSceNetAdhocMatchingGetPoolMaxAlloc(void);
int32_t libcPspSceNetAdhocMatchingGetPoolStat(void* poolstat);
int32_t libcPspSceNetApctlInit(int32_t stackSize, int32_t initPriority);
int32_t libcPspSceNetApctlTerm(void);
int32_t libcPspSceNetApctlGetInfo(uint32_t code, void* pinfo);
int32_t libcPspSceNetApctlAddHandler(void* handler, void* parg);
int32_t libcPspSceNetApctlDelHandler(int32_t handlerId);
int32_t libcPspSceNetApctlConnect(int32_t connIndex);
int32_t libcPspSceNetApctlDisconnect(void);
int32_t libcPspSceNetApctlGetState(void* pstate);
int32_t libcPspSceNetInetInit(void);
int32_t libcPspSceNetInetTerm(void);
int32_t libcPspSceNetInetAccept(int32_t s, void* addr, void* addrLen);
int32_t libcPspSceNetInetBind(int32_t s, void* myAddr, uint32_t addrLen);
int32_t libcPspSceNetInetConnect(int32_t s, void* servAddr, uint32_t addrLen);
int32_t libcPspSceNetInetGetsockopt(int32_t s, int32_t level, int32_t optName, void* optVal, void* optlEn);
int32_t libcPspSceNetInetListen(int32_t s, int32_t backlog);
uint64_t libcPspSceNetInetRecv(int32_t s, void* buf, uint64_t len, int32_t flags);
uint64_t libcPspSceNetInetRecvfrom(int32_t s, void* buf, uint64_t flags, int32_t arg1, void* from, void* fromLen);
uint64_t libcPspSceNetInetSend(int32_t s, void* buf, uint64_t len, int32_t flags);
uint64_t libcPspSceNetInetSendto(int32_t s, void* buf, uint64_t len, int32_t flags, void* to, uint32_t toLen);
int32_t libcPspSceNetInetSetsockopt(int32_t s, int32_t level, int32_t optName, void* optVal, uint32_t optLen);
int32_t libcPspSceNetInetShutdown(int32_t s, int32_t how);
int32_t libcPspSceNetInetSocket(int32_t domain, int32_t type, int32_t protocol);
int32_t libcPspSceNetInetClose(int32_t s);
int32_t libcPspSceNetInetGetErrno(void);
int32_t libcPspSceSslInit(int32_t unknown1);
int32_t libcPspSceSslEnd(void);
int32_t libcPspSceSslGetUsedMemoryMax(void* memory);
int32_t libcPspSceSslGetUsedMemoryCurrent(void* memory);
int32_t libcPspSceHttpInit(uint32_t unknown1);
int32_t libcPspSceHttpEnd(void);
int32_t libcPspSceHttpCreateTemplate(void* agent, int32_t unknown1, int32_t unknown2);
int32_t libcPspSceHttpDeleteTemplate(int32_t templateid);
int32_t libcPspSceHttpCreateConnection(int32_t templateid, void* host, void* unknown1, uint16_t port, int32_t unknown2);
int32_t libcPspSceHttpCreateConnectionWithURL(int32_t templateid, void* url, int32_t unknown1);
int32_t libcPspSceHttpDeleteConnection(int32_t connectionId);
int32_t libcPspSceHttpCreateRequest(int32_t connectionId, uint32_t method, void* path, uint64_t contentLength);
int32_t libcPspSceHttpCreateRequestWithURL(int32_t connectionId, uint32_t method, void* url, uint64_t contentLength);
int32_t libcPspSceHttpDeleteRequest(int32_t requestId);
int32_t libcPspSceHttpSendRequest(int32_t requestId, void* data, uint32_t dataSize);
int32_t libcPspSceHttpAbortRequest(int32_t requestId);
int32_t libcPspSceHttpReadData(int32_t requestId, void* data, uint32_t dataSize);
int32_t libcPspSceHttpGetContentLength(int32_t requestId, void* contentLength);
int32_t libcPspSceHttpGetStatusCode(int32_t requestId, void* statusCode);
int32_t libcPspSceHttpSetResolveTimeOut(int32_t id, uint32_t timeout);
int32_t libcPspSceHttpSetResolveRetry(int32_t id, int32_t count);
int32_t libcPspSceHttpSetConnectTimeOut(int32_t id, uint32_t timeout);
int32_t libcPspSceHttpSetSendTimeOut(int32_t id, uint32_t timeout);
int32_t libcPspSceHttpSetRecvTimeOut(int32_t id, uint32_t timeout);
int32_t libcPspSceHttpEnableKeepAlive(int32_t id);
int32_t libcPspSceHttpDisableKeepAlive(int32_t id);
int32_t libcPspSceHttpEnableRedirect(int32_t id);
int32_t libcPspSceHttpDisableRedirect(int32_t id);
int32_t libcPspSceHttpEnableCookie(int32_t id);
int32_t libcPspSceHttpDisableCookie(int32_t id);
int32_t libcPspSceHttpSaveSystemCookie(void);
int32_t libcPspSceHttpLoadSystemCookie(void);
int32_t libcPspSceHttpAddExtraHeader(int32_t id, void* name, void* value, int32_t unknown1);
int32_t libcPspSceHttpDeleteHeader(int32_t id, void* name);
int32_t libcPspSceHttpsInit(int32_t unknown1, int32_t unknown2, int32_t unknown3, int32_t unknown4);
int32_t libcPspSceHttpsEnd(void);
int32_t libcPspSceHttpsLoadDefaultCert(int32_t unknown1, int32_t unknown2);
int32_t libcPspSceHttpDisableAuth(int32_t id);
int32_t libcPspSceHttpDisableCache(int32_t id);
int32_t libcPspSceHttpEnableAuth(int32_t id);
int32_t libcPspSceHttpEnableCache(int32_t id);
int32_t libcPspSceHttpEndCache(void);
int32_t libcPspSceHttpGetAllHeader(int32_t request, void* header, void* headerSize);
int32_t libcPspSceHttpGetNetworkErrno(int32_t request, void* errNum);
int32_t libcPspSceHttpGetProxy(int32_t id, void* activateFlag, void* mode, void* proxyHost, uint64_t len, void* proxyPort);
int32_t libcPspSceHttpInitCache(uint64_t maxSize);
int32_t libcPspSceHttpSetAuthInfoCB(int32_t id, void* cbfunc);
int32_t libcPspSceHttpSetProxy(int32_t id, int32_t activateFlag, int32_t mode, void* newProxyHost, uint16_t newProxyPort);
int32_t libcPspSceHttpSetResHeaderMaxSize(int32_t id, uint32_t headerSize);
int32_t libcPspSceHttpSetMallocFunction(void* mallocFunc, void* freeFunc, void* reallocFunc);
int32_t libcPspSceNetResolverInit(void);
int32_t libcPspSceNetResolverCreate(void* rid, void* buf, uint32_t bufLength);
int32_t libcPspSceNetResolverDelete(int32_t rid);
int32_t libcPspSceNetResolverStartNtoA(int32_t rid, void* hostname, void* addr, uint32_t timeout, int32_t retry);
int32_t libcPspSceNetResolverStartAtoN(int32_t rid, void* addr, void* hostname, uint32_t hostnameLen, uint32_t timeout, int32_t retry);
int32_t libcPspSceNetResolverStop(int32_t rid);
int32_t libcPspSceNetResolverTerm(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_PSP_PSP_WRAPPER_H */
