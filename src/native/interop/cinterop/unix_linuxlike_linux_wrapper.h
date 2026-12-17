#ifndef LIBC_UNIX_LINUXLIKE_LINUX_UNIX_LINUXLIKE_LINUX_WRAPPER_H
#define LIBC_UNIX_LINUXLIKE_LINUX_UNIX_LINUXLIKE_LINUX_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Dqblk {
    uint64_t dqbBhardlimit;
    uint64_t dqbBsoftlimit;
    uint64_t dqbCurspace;
    uint64_t dqbIhardlimit;
    uint64_t dqbIsoftlimit;
    uint64_t dqbCurinodes;
    uint64_t dqbBtime;
    uint64_t dqbItime;
    uint32_t dqbValid;
} km_c_Dqblk_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Dqblk_t) == 72, "km_c_Dqblk_t size mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBhardlimit) == 0, "km_c_Dqblk_t.dqbBhardlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBsoftlimit) == 8, "km_c_Dqblk_t.dqbBsoftlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbCurspace) == 16, "km_c_Dqblk_t.dqbCurspace offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbIhardlimit) == 24, "km_c_Dqblk_t.dqbIhardlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbIsoftlimit) == 32, "km_c_Dqblk_t.dqbIsoftlimit offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbCurinodes) == 40, "km_c_Dqblk_t.dqbCurinodes offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbBtime) == 48, "km_c_Dqblk_t.dqbBtime offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbItime) == 56, "km_c_Dqblk_t.dqbItime offset mismatch");
_Static_assert(offsetof(km_c_Dqblk_t, dqbValid) == 64, "km_c_Dqblk_t.dqbValid offset mismatch");
#endif

typedef struct km_c_FanoutArgs {
    unsigned short id;
    unsigned short typeFlags;
    unsigned int maxNumMembers;
} km_c_FanoutArgs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FanoutArgs_t) == 8, "km_c_FanoutArgs_t size mismatch");
_Static_assert(offsetof(km_c_FanoutArgs_t, id) == 0, "km_c_FanoutArgs_t.id offset mismatch");
_Static_assert(offsetof(km_c_FanoutArgs_t, typeFlags) == 2, "km_c_FanoutArgs_t.typeFlags offset mismatch");
_Static_assert(offsetof(km_c_FanoutArgs_t, maxNumMembers) == 4, "km_c_FanoutArgs_t.maxNumMembers offset mismatch");
#endif

typedef struct km_c_TpacketAuxdata {
    unsigned int tpStatus;
    unsigned int tpLen;
    unsigned int tpSnaplen;
    unsigned short tpMac;
    unsigned short tpNet;
    unsigned short tpVlanTci;
    unsigned short tpVlanTpid;
} km_c_TpacketAuxdata_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketAuxdata_t) == 20, "km_c_TpacketAuxdata_t size mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpStatus) == 0, "km_c_TpacketAuxdata_t.tpStatus offset mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpLen) == 4, "km_c_TpacketAuxdata_t.tpLen offset mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpSnaplen) == 8, "km_c_TpacketAuxdata_t.tpSnaplen offset mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpMac) == 12, "km_c_TpacketAuxdata_t.tpMac offset mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpNet) == 14, "km_c_TpacketAuxdata_t.tpNet offset mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpVlanTci) == 16, "km_c_TpacketAuxdata_t.tpVlanTci offset mismatch");
_Static_assert(offsetof(km_c_TpacketAuxdata_t, tpVlanTpid) == 18, "km_c_TpacketAuxdata_t.tpVlanTpid offset mismatch");
#endif

typedef struct km_c_TpacketHdrVariant1 {
    unsigned int tpRxhash;
    unsigned int tpVlanTci;
    unsigned short tpVlanTpid;
    unsigned short tpPadding;
} km_c_TpacketHdrVariant1_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketHdrVariant1_t) == 12, "km_c_TpacketHdrVariant1_t size mismatch");
_Static_assert(offsetof(km_c_TpacketHdrVariant1_t, tpRxhash) == 0, "km_c_TpacketHdrVariant1_t.tpRxhash offset mismatch");
_Static_assert(offsetof(km_c_TpacketHdrVariant1_t, tpVlanTci) == 4, "km_c_TpacketHdrVariant1_t.tpVlanTci offset mismatch");
_Static_assert(offsetof(km_c_TpacketHdrVariant1_t, tpVlanTpid) == 8, "km_c_TpacketHdrVariant1_t.tpVlanTpid offset mismatch");
_Static_assert(offsetof(km_c_TpacketHdrVariant1_t, tpPadding) == 10, "km_c_TpacketHdrVariant1_t.tpPadding offset mismatch");
#endif

typedef struct km_c_TpacketReq {
    unsigned int tpBlockSize;
    unsigned int tpBlockNr;
    unsigned int tpFrameSize;
    unsigned int tpFrameNr;
} km_c_TpacketReq_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketReq_t) == 16, "km_c_TpacketReq_t size mismatch");
_Static_assert(offsetof(km_c_TpacketReq_t, tpBlockSize) == 0, "km_c_TpacketReq_t.tpBlockSize offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq_t, tpBlockNr) == 4, "km_c_TpacketReq_t.tpBlockNr offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq_t, tpFrameSize) == 8, "km_c_TpacketReq_t.tpFrameSize offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq_t, tpFrameNr) == 12, "km_c_TpacketReq_t.tpFrameNr offset mismatch");
#endif

typedef struct km_c_TpacketReq3 {
    unsigned int tpBlockSize;
    unsigned int tpBlockNr;
    unsigned int tpFrameSize;
    unsigned int tpFrameNr;
    unsigned int tpRetireBlkTov;
    unsigned int tpSizeofPriv;
    unsigned int tpFeatureReqWord;
} km_c_TpacketReq3_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketReq3_t) == 28, "km_c_TpacketReq3_t size mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpBlockSize) == 0, "km_c_TpacketReq3_t.tpBlockSize offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpBlockNr) == 4, "km_c_TpacketReq3_t.tpBlockNr offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpFrameSize) == 8, "km_c_TpacketReq3_t.tpFrameSize offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpFrameNr) == 12, "km_c_TpacketReq3_t.tpFrameNr offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpRetireBlkTov) == 16, "km_c_TpacketReq3_t.tpRetireBlkTov offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpSizeofPriv) == 20, "km_c_TpacketReq3_t.tpSizeofPriv offset mismatch");
_Static_assert(offsetof(km_c_TpacketReq3_t, tpFeatureReqWord) == 24, "km_c_TpacketReq3_t.tpFeatureReqWord offset mismatch");
#endif

typedef struct __attribute__((aligned(8))) km_c_TpacketRolloverStats {
    unsigned long long tpAll;
    unsigned long long tpHuge;
    unsigned long long tpFailed;
} km_c_TpacketRolloverStats_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketRolloverStats_t) == 24, "km_c_TpacketRolloverStats_t size mismatch");
_Static_assert(offsetof(km_c_TpacketRolloverStats_t, tpAll) == 0, "km_c_TpacketRolloverStats_t.tpAll offset mismatch");
_Static_assert(offsetof(km_c_TpacketRolloverStats_t, tpHuge) == 8, "km_c_TpacketRolloverStats_t.tpHuge offset mismatch");
_Static_assert(offsetof(km_c_TpacketRolloverStats_t, tpFailed) == 16, "km_c_TpacketRolloverStats_t.tpFailed offset mismatch");
#endif

typedef struct km_c_TpacketStats {
    unsigned int tpPackets;
    unsigned int tpDrops;
} km_c_TpacketStats_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketStats_t) == 8, "km_c_TpacketStats_t size mismatch");
_Static_assert(offsetof(km_c_TpacketStats_t, tpPackets) == 0, "km_c_TpacketStats_t.tpPackets offset mismatch");
_Static_assert(offsetof(km_c_TpacketStats_t, tpDrops) == 4, "km_c_TpacketStats_t.tpDrops offset mismatch");
#endif

typedef struct km_c_TpacketStatsV3 {
    unsigned int tpPackets;
    unsigned int tpDrops;
    unsigned int tpFreezeQCnt;
} km_c_TpacketStatsV3_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketStatsV3_t) == 12, "km_c_TpacketStatsV3_t size mismatch");
_Static_assert(offsetof(km_c_TpacketStatsV3_t, tpPackets) == 0, "km_c_TpacketStatsV3_t.tpPackets offset mismatch");
_Static_assert(offsetof(km_c_TpacketStatsV3_t, tpDrops) == 4, "km_c_TpacketStatsV3_t.tpDrops offset mismatch");
_Static_assert(offsetof(km_c_TpacketStatsV3_t, tpFreezeQCnt) == 8, "km_c_TpacketStatsV3_t.tpFreezeQCnt offset mismatch");
#endif

typedef struct km_c_TpacketBdTs {
    unsigned int tsSec;
    unsigned int tsUsec;
} km_c_TpacketBdTs_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TpacketBdTs_t) == 8, "km_c_TpacketBdTs_t size mismatch");
_Static_assert(offsetof(km_c_TpacketBdTs_t, tsSec) == 0, "km_c_TpacketBdTs_t.tsSec offset mismatch");
_Static_assert(offsetof(km_c_TpacketBdTs_t, tsUsec) == 4, "km_c_TpacketBdTs_t.tsUsec offset mismatch");
#endif

typedef struct km_c_Msginfo {
    int msgpool;
    int msgmap;
    int msgmax;
    int msgmnb;
    int msgmni;
    int msgssz;
    int msgtql;
    unsigned short msgseg;
} km_c_Msginfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Msginfo_t) == 32, "km_c_Msginfo_t size mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgpool) == 0, "km_c_Msginfo_t.msgpool offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmap) == 4, "km_c_Msginfo_t.msgmap offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmax) == 8, "km_c_Msginfo_t.msgmax offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmnb) == 12, "km_c_Msginfo_t.msgmnb offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgmni) == 16, "km_c_Msginfo_t.msgmni offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgssz) == 20, "km_c_Msginfo_t.msgssz offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgtql) == 24, "km_c_Msginfo_t.msgtql offset mismatch");
_Static_assert(offsetof(km_c_Msginfo_t, msgseg) == 28, "km_c_Msginfo_t.msgseg offset mismatch");
#endif

typedef struct km_c_InputId {
    unsigned short bustype;
    unsigned short vendor;
    unsigned short product;
    unsigned short version;
} km_c_InputId_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InputId_t) == 8, "km_c_InputId_t size mismatch");
_Static_assert(offsetof(km_c_InputId_t, bustype) == 0, "km_c_InputId_t.bustype offset mismatch");
_Static_assert(offsetof(km_c_InputId_t, vendor) == 2, "km_c_InputId_t.vendor offset mismatch");
_Static_assert(offsetof(km_c_InputId_t, product) == 4, "km_c_InputId_t.product offset mismatch");
_Static_assert(offsetof(km_c_InputId_t, version) == 6, "km_c_InputId_t.version offset mismatch");
#endif

typedef struct km_c_InputAbsinfo {
    int value;
    int minimum;
    int maximum;
    int fuzz;
    int flat;
    int resolution;
} km_c_InputAbsinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InputAbsinfo_t) == 24, "km_c_InputAbsinfo_t size mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, value) == 0, "km_c_InputAbsinfo_t.value offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, minimum) == 4, "km_c_InputAbsinfo_t.minimum offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, maximum) == 8, "km_c_InputAbsinfo_t.maximum offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, fuzz) == 12, "km_c_InputAbsinfo_t.fuzz offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, flat) == 16, "km_c_InputAbsinfo_t.flat offset mismatch");
_Static_assert(offsetof(km_c_InputAbsinfo_t, resolution) == 20, "km_c_InputAbsinfo_t.resolution offset mismatch");
#endif

typedef struct km_c_InputMask {
    unsigned int type;
    unsigned int codesSize;
    unsigned long long codesPtr;
} km_c_InputMask_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InputMask_t) == 16, "km_c_InputMask_t size mismatch");
_Static_assert(offsetof(km_c_InputMask_t, type) == 0, "km_c_InputMask_t.type offset mismatch");
_Static_assert(offsetof(km_c_InputMask_t, codesSize) == 4, "km_c_InputMask_t.codesSize offset mismatch");
_Static_assert(offsetof(km_c_InputMask_t, codesPtr) == 8, "km_c_InputMask_t.codesPtr offset mismatch");
#endif

typedef struct km_c_FfReplay {
    unsigned short length;
    unsigned short delay;
} km_c_FfReplay_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfReplay_t) == 4, "km_c_FfReplay_t size mismatch");
_Static_assert(offsetof(km_c_FfReplay_t, length) == 0, "km_c_FfReplay_t.length offset mismatch");
_Static_assert(offsetof(km_c_FfReplay_t, delay) == 2, "km_c_FfReplay_t.delay offset mismatch");
#endif

typedef struct km_c_FfTrigger {
    unsigned short button;
    unsigned short interval;
} km_c_FfTrigger_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfTrigger_t) == 4, "km_c_FfTrigger_t size mismatch");
_Static_assert(offsetof(km_c_FfTrigger_t, button) == 0, "km_c_FfTrigger_t.button offset mismatch");
_Static_assert(offsetof(km_c_FfTrigger_t, interval) == 2, "km_c_FfTrigger_t.interval offset mismatch");
#endif

typedef struct km_c_FfEnvelope {
    unsigned short attackLength;
    unsigned short attackLevel;
    unsigned short fadeLength;
    unsigned short fadeLevel;
} km_c_FfEnvelope_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfEnvelope_t) == 8, "km_c_FfEnvelope_t size mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, attackLength) == 0, "km_c_FfEnvelope_t.attackLength offset mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, attackLevel) == 2, "km_c_FfEnvelope_t.attackLevel offset mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, fadeLength) == 4, "km_c_FfEnvelope_t.fadeLength offset mismatch");
_Static_assert(offsetof(km_c_FfEnvelope_t, fadeLevel) == 6, "km_c_FfEnvelope_t.fadeLevel offset mismatch");
#endif

typedef struct km_c_FfConditionEffect {
    unsigned short rightSaturation;
    unsigned short leftSaturation;
    short rightCoeff;
    short leftCoeff;
    unsigned short deadband;
    short center;
} km_c_FfConditionEffect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfConditionEffect_t) == 12, "km_c_FfConditionEffect_t size mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, rightSaturation) == 0, "km_c_FfConditionEffect_t.rightSaturation offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, leftSaturation) == 2, "km_c_FfConditionEffect_t.leftSaturation offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, rightCoeff) == 4, "km_c_FfConditionEffect_t.rightCoeff offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, leftCoeff) == 6, "km_c_FfConditionEffect_t.leftCoeff offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, deadband) == 8, "km_c_FfConditionEffect_t.deadband offset mismatch");
_Static_assert(offsetof(km_c_FfConditionEffect_t, center) == 10, "km_c_FfConditionEffect_t.center offset mismatch");
#endif

typedef struct km_c_FfRumbleEffect {
    unsigned short strongMagnitude;
    unsigned short weakMagnitude;
} km_c_FfRumbleEffect_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FfRumbleEffect_t) == 4, "km_c_FfRumbleEffect_t size mismatch");
_Static_assert(offsetof(km_c_FfRumbleEffect_t, strongMagnitude) == 0, "km_c_FfRumbleEffect_t.strongMagnitude offset mismatch");
_Static_assert(offsetof(km_c_FfRumbleEffect_t, weakMagnitude) == 2, "km_c_FfRumbleEffect_t.weakMagnitude offset mismatch");
#endif

typedef struct km_c_UinputFfErase {
    unsigned int requestId;
    int retval;
    unsigned int effectId;
} km_c_UinputFfErase_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_UinputFfErase_t) == 12, "km_c_UinputFfErase_t size mismatch");
_Static_assert(offsetof(km_c_UinputFfErase_t, requestId) == 0, "km_c_UinputFfErase_t.requestId offset mismatch");
_Static_assert(offsetof(km_c_UinputFfErase_t, retval) == 4, "km_c_UinputFfErase_t.retval offset mismatch");
_Static_assert(offsetof(km_c_UinputFfErase_t, effectId) == 8, "km_c_UinputFfErase_t.effectId offset mismatch");
#endif

typedef struct km_c_Genlmsghdr {
    uint8_t cmd;
    uint8_t version;
    uint16_t reserved;
} km_c_Genlmsghdr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Genlmsghdr_t) == 4, "km_c_Genlmsghdr_t size mismatch");
_Static_assert(offsetof(km_c_Genlmsghdr_t, cmd) == 0, "km_c_Genlmsghdr_t.cmd offset mismatch");
_Static_assert(offsetof(km_c_Genlmsghdr_t, version) == 1, "km_c_Genlmsghdr_t.version offset mismatch");
_Static_assert(offsetof(km_c_Genlmsghdr_t, reserved) == 2, "km_c_Genlmsghdr_t.reserved offset mismatch");
#endif

typedef struct km_c_InotifyEvent {
    int wd;
    uint32_t mask;
    uint32_t cookie;
    uint32_t len;
} km_c_InotifyEvent_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InotifyEvent_t) == 16, "km_c_InotifyEvent_t size mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, wd) == 0, "km_c_InotifyEvent_t.wd offset mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, mask) == 4, "km_c_InotifyEvent_t.mask offset mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, cookie) == 8, "km_c_InotifyEvent_t.cookie offset mismatch");
_Static_assert(offsetof(km_c_InotifyEvent_t, len) == 12, "km_c_InotifyEvent_t.len offset mismatch");
#endif

typedef struct km_c_FanotifyResponse {
    int fd;
    unsigned int response;
} km_c_FanotifyResponse_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FanotifyResponse_t) == 8, "km_c_FanotifyResponse_t size mismatch");
_Static_assert(offsetof(km_c_FanotifyResponse_t, fd) == 0, "km_c_FanotifyResponse_t.fd offset mismatch");
_Static_assert(offsetof(km_c_FanotifyResponse_t, response) == 4, "km_c_FanotifyResponse_t.response offset mismatch");
#endif

typedef struct km_c_FanotifyEventInfoHeader {
    unsigned char infoType;
    unsigned char pad;
    unsigned short len;
} km_c_FanotifyEventInfoHeader_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_FanotifyEventInfoHeader_t) == 4, "km_c_FanotifyEventInfoHeader_t size mismatch");
_Static_assert(offsetof(km_c_FanotifyEventInfoHeader_t, infoType) == 0, "km_c_FanotifyEventInfoHeader_t.infoType offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventInfoHeader_t, pad) == 1, "km_c_FanotifyEventInfoHeader_t.pad offset mismatch");
_Static_assert(offsetof(km_c_FanotifyEventInfoHeader_t, len) == 2, "km_c_FanotifyEventInfoHeader_t.len offset mismatch");
#endif

typedef struct km_c_SockExtendedErr {
    uint32_t eeErrno;
    uint8_t eeOrigin;
    uint8_t eeType;
    uint8_t eeCode;
    uint8_t eePad;
    uint32_t eeInfo;
    uint32_t eeData;
} km_c_SockExtendedErr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockExtendedErr_t) == 16, "km_c_SockExtendedErr_t size mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeErrno) == 0, "km_c_SockExtendedErr_t.eeErrno offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeOrigin) == 4, "km_c_SockExtendedErr_t.eeOrigin offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeType) == 5, "km_c_SockExtendedErr_t.eeType offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeCode) == 6, "km_c_SockExtendedErr_t.eeCode offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eePad) == 7, "km_c_SockExtendedErr_t.eePad offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeInfo) == 8, "km_c_SockExtendedErr_t.eeInfo offset mismatch");
_Static_assert(offsetof(km_c_SockExtendedErr_t, eeData) == 12, "km_c_SockExtendedErr_t.eeData offset mismatch");
#endif

typedef struct km_c_SeccompNotifSizes {
    unsigned short seccompNotif;
    unsigned short seccompNotifResp;
    unsigned short seccompData;
} km_c_SeccompNotifSizes_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SeccompNotifSizes_t) == 6, "km_c_SeccompNotifSizes_t size mismatch");
_Static_assert(offsetof(km_c_SeccompNotifSizes_t, seccompNotif) == 0, "km_c_SeccompNotifSizes_t.seccompNotif offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifSizes_t, seccompNotifResp) == 2, "km_c_SeccompNotifSizes_t.seccompNotifResp offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifSizes_t, seccompData) == 4, "km_c_SeccompNotifSizes_t.seccompData offset mismatch");
#endif

typedef struct km_c_SeccompNotifResp {
    unsigned long long id;
    long long value;
    int error;
    unsigned int flags;
} km_c_SeccompNotifResp_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SeccompNotifResp_t) == 24, "km_c_SeccompNotifResp_t size mismatch");
_Static_assert(offsetof(km_c_SeccompNotifResp_t, id) == 0, "km_c_SeccompNotifResp_t.id offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifResp_t, value) == 8, "km_c_SeccompNotifResp_t.value offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifResp_t, error) == 16, "km_c_SeccompNotifResp_t.error offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifResp_t, flags) == 20, "km_c_SeccompNotifResp_t.flags offset mismatch");
#endif

typedef struct km_c_SeccompNotifAddfd {
    unsigned long long id;
    unsigned int flags;
    unsigned int srcfd;
    unsigned int newfd;
    unsigned int newfdFlags;
} km_c_SeccompNotifAddfd_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SeccompNotifAddfd_t) == 24, "km_c_SeccompNotifAddfd_t size mismatch");
_Static_assert(offsetof(km_c_SeccompNotifAddfd_t, id) == 0, "km_c_SeccompNotifAddfd_t.id offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifAddfd_t, flags) == 8, "km_c_SeccompNotifAddfd_t.flags offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifAddfd_t, srcfd) == 12, "km_c_SeccompNotifAddfd_t.srcfd offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifAddfd_t, newfd) == 16, "km_c_SeccompNotifAddfd_t.newfd offset mismatch");
_Static_assert(offsetof(km_c_SeccompNotifAddfd_t, newfdFlags) == 20, "km_c_SeccompNotifAddfd_t.newfdFlags offset mismatch");
#endif

typedef struct km_c_OpenHow {
    unsigned long long flags;
    unsigned long long mode;
    unsigned long long resolve;
} km_c_OpenHow_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_OpenHow_t) == 24, "km_c_OpenHow_t size mismatch");
_Static_assert(offsetof(km_c_OpenHow_t, flags) == 0, "km_c_OpenHow_t.flags offset mismatch");
_Static_assert(offsetof(km_c_OpenHow_t, mode) == 8, "km_c_OpenHow_t.mode offset mismatch");
_Static_assert(offsetof(km_c_OpenHow_t, resolve) == 16, "km_c_OpenHow_t.resolve offset mismatch");
#endif

typedef struct km_c_PtpClockTime {
    long long sec;
    unsigned int nsec;
    unsigned int reserved;
} km_c_PtpClockTime_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PtpClockTime_t) == 16, "km_c_PtpClockTime_t size mismatch");
_Static_assert(offsetof(km_c_PtpClockTime_t, sec) == 0, "km_c_PtpClockTime_t.sec offset mismatch");
_Static_assert(offsetof(km_c_PtpClockTime_t, nsec) == 8, "km_c_PtpClockTime_t.nsec offset mismatch");
_Static_assert(offsetof(km_c_PtpClockTime_t, reserved) == 12, "km_c_PtpClockTime_t.reserved offset mismatch");
#endif

typedef struct km_c_SctpInitmsg {
    unsigned short sinitNumOstreams;
    unsigned short sinitMaxInstreams;
    unsigned short sinitMaxAttempts;
    unsigned short sinitMaxInitTimeo;
} km_c_SctpInitmsg_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpInitmsg_t) == 8, "km_c_SctpInitmsg_t size mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitNumOstreams) == 0, "km_c_SctpInitmsg_t.sinitNumOstreams offset mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitMaxInstreams) == 2, "km_c_SctpInitmsg_t.sinitMaxInstreams offset mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitMaxAttempts) == 4, "km_c_SctpInitmsg_t.sinitMaxAttempts offset mismatch");
_Static_assert(offsetof(km_c_SctpInitmsg_t, sinitMaxInitTimeo) == 6, "km_c_SctpInitmsg_t.sinitMaxInitTimeo offset mismatch");
#endif

typedef struct km_c_SctpSndrcvinfo {
    unsigned short sinfoStream;
    unsigned short sinfoSsn;
    unsigned short sinfoFlags;
    unsigned int sinfoPpid;
    unsigned int sinfoContext;
    unsigned int sinfoTimetolive;
    unsigned int sinfoTsn;
    unsigned int sinfoCumtsn;
    int sinfoAssocId;
} km_c_SctpSndrcvinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSndrcvinfo_t) == 32, "km_c_SctpSndrcvinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoStream) == 0, "km_c_SctpSndrcvinfo_t.sinfoStream offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoSsn) == 2, "km_c_SctpSndrcvinfo_t.sinfoSsn offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoFlags) == 4, "km_c_SctpSndrcvinfo_t.sinfoFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoPpid) == 8, "km_c_SctpSndrcvinfo_t.sinfoPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoContext) == 12, "km_c_SctpSndrcvinfo_t.sinfoContext offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoTimetolive) == 16, "km_c_SctpSndrcvinfo_t.sinfoTimetolive offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoTsn) == 20, "km_c_SctpSndrcvinfo_t.sinfoTsn offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoCumtsn) == 24, "km_c_SctpSndrcvinfo_t.sinfoCumtsn offset mismatch");
_Static_assert(offsetof(km_c_SctpSndrcvinfo_t, sinfoAssocId) == 28, "km_c_SctpSndrcvinfo_t.sinfoAssocId offset mismatch");
#endif

typedef struct km_c_SctpSndinfo {
    unsigned short sndSid;
    unsigned short sndFlags;
    unsigned int sndPpid;
    unsigned int sndContext;
    int sndAssocId;
} km_c_SctpSndinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpSndinfo_t) == 16, "km_c_SctpSndinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndSid) == 0, "km_c_SctpSndinfo_t.sndSid offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndFlags) == 2, "km_c_SctpSndinfo_t.sndFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndPpid) == 4, "km_c_SctpSndinfo_t.sndPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndContext) == 8, "km_c_SctpSndinfo_t.sndContext offset mismatch");
_Static_assert(offsetof(km_c_SctpSndinfo_t, sndAssocId) == 12, "km_c_SctpSndinfo_t.sndAssocId offset mismatch");
#endif

typedef struct km_c_SctpRcvinfo {
    unsigned short rcvSid;
    unsigned short rcvSsn;
    unsigned short rcvFlags;
    unsigned int rcvPpid;
    unsigned int rcvTsn;
    unsigned int rcvCumtsn;
    unsigned int rcvContext;
    int rcvAssocId;
} km_c_SctpRcvinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpRcvinfo_t) == 28, "km_c_SctpRcvinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvSid) == 0, "km_c_SctpRcvinfo_t.rcvSid offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvSsn) == 2, "km_c_SctpRcvinfo_t.rcvSsn offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvFlags) == 4, "km_c_SctpRcvinfo_t.rcvFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvPpid) == 8, "km_c_SctpRcvinfo_t.rcvPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvTsn) == 12, "km_c_SctpRcvinfo_t.rcvTsn offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvCumtsn) == 16, "km_c_SctpRcvinfo_t.rcvCumtsn offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvContext) == 20, "km_c_SctpRcvinfo_t.rcvContext offset mismatch");
_Static_assert(offsetof(km_c_SctpRcvinfo_t, rcvAssocId) == 24, "km_c_SctpRcvinfo_t.rcvAssocId offset mismatch");
#endif

typedef struct km_c_SctpNxtinfo {
    unsigned short nxtSid;
    unsigned short nxtFlags;
    unsigned int nxtPpid;
    unsigned int nxtLength;
    int nxtAssocId;
} km_c_SctpNxtinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpNxtinfo_t) == 16, "km_c_SctpNxtinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtSid) == 0, "km_c_SctpNxtinfo_t.nxtSid offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtFlags) == 2, "km_c_SctpNxtinfo_t.nxtFlags offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtPpid) == 4, "km_c_SctpNxtinfo_t.nxtPpid offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtLength) == 8, "km_c_SctpNxtinfo_t.nxtLength offset mismatch");
_Static_assert(offsetof(km_c_SctpNxtinfo_t, nxtAssocId) == 12, "km_c_SctpNxtinfo_t.nxtAssocId offset mismatch");
#endif

typedef struct km_c_SctpPrinfo {
    unsigned short prPolicy;
    unsigned int prValue;
} km_c_SctpPrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpPrinfo_t) == 8, "km_c_SctpPrinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpPrinfo_t, prPolicy) == 0, "km_c_SctpPrinfo_t.prPolicy offset mismatch");
_Static_assert(offsetof(km_c_SctpPrinfo_t, prValue) == 4, "km_c_SctpPrinfo_t.prValue offset mismatch");
#endif

typedef struct km_c_SctpAuthinfo {
    unsigned short authKeynumber;
} km_c_SctpAuthinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SctpAuthinfo_t) == 2, "km_c_SctpAuthinfo_t size mismatch");
_Static_assert(offsetof(km_c_SctpAuthinfo_t, authKeynumber) == 0, "km_c_SctpAuthinfo_t.authKeynumber offset mismatch");
#endif

typedef struct km_c_TlsCryptoInfo {
    unsigned short version;
    unsigned short cipherType;
} km_c_TlsCryptoInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_TlsCryptoInfo_t) == 4, "km_c_TlsCryptoInfo_t size mismatch");
_Static_assert(offsetof(km_c_TlsCryptoInfo_t, version) == 0, "km_c_TlsCryptoInfo_t.version offset mismatch");
_Static_assert(offsetof(km_c_TlsCryptoInfo_t, cipherType) == 2, "km_c_TlsCryptoInfo_t.cipherType offset mismatch");
#endif

typedef struct km_c_IwParam {
    int value;
    unsigned char fixed;
    unsigned char disabled;
    unsigned short flags;
} km_c_IwParam_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IwParam_t) == 8, "km_c_IwParam_t size mismatch");
_Static_assert(offsetof(km_c_IwParam_t, value) == 0, "km_c_IwParam_t.value offset mismatch");
_Static_assert(offsetof(km_c_IwParam_t, fixed) == 4, "km_c_IwParam_t.fixed offset mismatch");
_Static_assert(offsetof(km_c_IwParam_t, disabled) == 5, "km_c_IwParam_t.disabled offset mismatch");
_Static_assert(offsetof(km_c_IwParam_t, flags) == 6, "km_c_IwParam_t.flags offset mismatch");
#endif

typedef struct km_c_IwPoint {
    void* pointer;
    unsigned short length;
    unsigned short flags;
} km_c_IwPoint_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IwPoint_t) == 16, "km_c_IwPoint_t size mismatch");
_Static_assert(offsetof(km_c_IwPoint_t, pointer) == 0, "km_c_IwPoint_t.pointer offset mismatch");
_Static_assert(offsetof(km_c_IwPoint_t, length) == 8, "km_c_IwPoint_t.length offset mismatch");
_Static_assert(offsetof(km_c_IwPoint_t, flags) == 10, "km_c_IwPoint_t.flags offset mismatch");
#endif

typedef struct km_c_IwFreq {
    int m;
    short e;
    unsigned char i;
    unsigned char flags;
} km_c_IwFreq_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IwFreq_t) == 8, "km_c_IwFreq_t size mismatch");
_Static_assert(offsetof(km_c_IwFreq_t, m) == 0, "km_c_IwFreq_t.m offset mismatch");
_Static_assert(offsetof(km_c_IwFreq_t, e) == 4, "km_c_IwFreq_t.e offset mismatch");
_Static_assert(offsetof(km_c_IwFreq_t, i) == 6, "km_c_IwFreq_t.i offset mismatch");
_Static_assert(offsetof(km_c_IwFreq_t, flags) == 7, "km_c_IwFreq_t.flags offset mismatch");
#endif

typedef struct km_c_IwQuality {
    unsigned char qual;
    unsigned char level;
    unsigned char noise;
    unsigned char updated;
} km_c_IwQuality_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IwQuality_t) == 4, "km_c_IwQuality_t size mismatch");
_Static_assert(offsetof(km_c_IwQuality_t, qual) == 0, "km_c_IwQuality_t.qual offset mismatch");
_Static_assert(offsetof(km_c_IwQuality_t, level) == 1, "km_c_IwQuality_t.level offset mismatch");
_Static_assert(offsetof(km_c_IwQuality_t, noise) == 2, "km_c_IwQuality_t.noise offset mismatch");
_Static_assert(offsetof(km_c_IwQuality_t, updated) == 3, "km_c_IwQuality_t.updated offset mismatch");
#endif

typedef struct km_c_IwDiscarded {
    unsigned int nwid;
    unsigned int code;
    unsigned int fragment;
    unsigned int retries;
    unsigned int pubmisc;
} km_c_IwDiscarded_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IwDiscarded_t) == 20, "km_c_IwDiscarded_t size mismatch");
_Static_assert(offsetof(km_c_IwDiscarded_t, nwid) == 0, "km_c_IwDiscarded_t.nwid offset mismatch");
_Static_assert(offsetof(km_c_IwDiscarded_t, code) == 4, "km_c_IwDiscarded_t.code offset mismatch");
_Static_assert(offsetof(km_c_IwDiscarded_t, fragment) == 8, "km_c_IwDiscarded_t.fragment offset mismatch");
_Static_assert(offsetof(km_c_IwDiscarded_t, retries) == 12, "km_c_IwDiscarded_t.retries offset mismatch");
_Static_assert(offsetof(km_c_IwDiscarded_t, pubmisc) == 16, "km_c_IwDiscarded_t.pubmisc offset mismatch");
#endif

typedef struct km_c_IwMissed {
    unsigned int beacon;
} km_c_IwMissed_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IwMissed_t) == 4, "km_c_IwMissed_t size mismatch");
_Static_assert(offsetof(km_c_IwMissed_t, beacon) == 0, "km_c_IwMissed_t.beacon offset mismatch");
#endif

typedef struct km_c_EpollParams {
    uint32_t busyPollUsecs;
    uint16_t busyPollBudget;
    uint8_t preferBusyPoll;
    uint8_t pad;
} km_c_EpollParams_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_EpollParams_t) == 8, "km_c_EpollParams_t size mismatch");
_Static_assert(offsetof(km_c_EpollParams_t, busyPollUsecs) == 0, "km_c_EpollParams_t.busyPollUsecs offset mismatch");
_Static_assert(offsetof(km_c_EpollParams_t, busyPollBudget) == 4, "km_c_EpollParams_t.busyPollBudget offset mismatch");
_Static_assert(offsetof(km_c_EpollParams_t, preferBusyPoll) == 6, "km_c_EpollParams_t.preferBusyPoll offset mismatch");
_Static_assert(offsetof(km_c_EpollParams_t, pad) == 7, "km_c_EpollParams_t.pad offset mismatch");
#endif

typedef struct __attribute__((aligned(8))) km_c_FanotifyEventMetadata {
    unsigned int eventLen;
    unsigned char vers;
    unsigned char reserved;
    unsigned short metadataLen;
    unsigned long long mask;
    int fd;
    int pid;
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

typedef struct km_c_SockaddrXdp {
    unsigned short sxdpFamily;
    unsigned short sxdpFlags;
    unsigned int sxdpIfindex;
    unsigned int sxdpQueueId;
    unsigned int sxdpSharedUmemFd;
} km_c_SockaddrXdp_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockaddrXdp_t) == 16, "km_c_SockaddrXdp_t size mismatch");
_Static_assert(offsetof(km_c_SockaddrXdp_t, sxdpFamily) == 0, "km_c_SockaddrXdp_t.sxdpFamily offset mismatch");
_Static_assert(offsetof(km_c_SockaddrXdp_t, sxdpFlags) == 2, "km_c_SockaddrXdp_t.sxdpFlags offset mismatch");
_Static_assert(offsetof(km_c_SockaddrXdp_t, sxdpIfindex) == 4, "km_c_SockaddrXdp_t.sxdpIfindex offset mismatch");
_Static_assert(offsetof(km_c_SockaddrXdp_t, sxdpQueueId) == 8, "km_c_SockaddrXdp_t.sxdpQueueId offset mismatch");
_Static_assert(offsetof(km_c_SockaddrXdp_t, sxdpSharedUmemFd) == 12, "km_c_SockaddrXdp_t.sxdpSharedUmemFd offset mismatch");
#endif

typedef struct km_c_XdpRingOffset {
    unsigned long long producer;
    unsigned long long consumer;
    unsigned long long desc;
    unsigned long long flags;
} km_c_XdpRingOffset_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpRingOffset_t) == 32, "km_c_XdpRingOffset_t size mismatch");
_Static_assert(offsetof(km_c_XdpRingOffset_t, producer) == 0, "km_c_XdpRingOffset_t.producer offset mismatch");
_Static_assert(offsetof(km_c_XdpRingOffset_t, consumer) == 8, "km_c_XdpRingOffset_t.consumer offset mismatch");
_Static_assert(offsetof(km_c_XdpRingOffset_t, desc) == 16, "km_c_XdpRingOffset_t.desc offset mismatch");
_Static_assert(offsetof(km_c_XdpRingOffset_t, flags) == 24, "km_c_XdpRingOffset_t.flags offset mismatch");
#endif

typedef struct km_c_XdpRingOffsetV1 {
    unsigned long long producer;
    unsigned long long consumer;
    unsigned long long desc;
} km_c_XdpRingOffsetV1_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpRingOffsetV1_t) == 24, "km_c_XdpRingOffsetV1_t size mismatch");
_Static_assert(offsetof(km_c_XdpRingOffsetV1_t, producer) == 0, "km_c_XdpRingOffsetV1_t.producer offset mismatch");
_Static_assert(offsetof(km_c_XdpRingOffsetV1_t, consumer) == 8, "km_c_XdpRingOffsetV1_t.consumer offset mismatch");
_Static_assert(offsetof(km_c_XdpRingOffsetV1_t, desc) == 16, "km_c_XdpRingOffsetV1_t.desc offset mismatch");
#endif

typedef struct km_c_XdpUmemReg {
    unsigned long long addr;
    unsigned long long len;
    unsigned int chunkSize;
    unsigned int headroom;
    unsigned int flags;
    unsigned int txMetadataLen;
} km_c_XdpUmemReg_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpUmemReg_t) == 32, "km_c_XdpUmemReg_t size mismatch");
_Static_assert(offsetof(km_c_XdpUmemReg_t, addr) == 0, "km_c_XdpUmemReg_t.addr offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemReg_t, len) == 8, "km_c_XdpUmemReg_t.len offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemReg_t, chunkSize) == 16, "km_c_XdpUmemReg_t.chunkSize offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemReg_t, headroom) == 20, "km_c_XdpUmemReg_t.headroom offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemReg_t, flags) == 24, "km_c_XdpUmemReg_t.flags offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemReg_t, txMetadataLen) == 28, "km_c_XdpUmemReg_t.txMetadataLen offset mismatch");
#endif

typedef struct km_c_XdpUmemRegV1 {
    unsigned long long addr;
    unsigned long long len;
    unsigned int chunkSize;
    unsigned int headroom;
} km_c_XdpUmemRegV1_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpUmemRegV1_t) == 24, "km_c_XdpUmemRegV1_t size mismatch");
_Static_assert(offsetof(km_c_XdpUmemRegV1_t, addr) == 0, "km_c_XdpUmemRegV1_t.addr offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemRegV1_t, len) == 8, "km_c_XdpUmemRegV1_t.len offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemRegV1_t, chunkSize) == 16, "km_c_XdpUmemRegV1_t.chunkSize offset mismatch");
_Static_assert(offsetof(km_c_XdpUmemRegV1_t, headroom) == 20, "km_c_XdpUmemRegV1_t.headroom offset mismatch");
#endif

typedef struct km_c_XdpStatistics {
    unsigned long long rxDropped;
    unsigned long long rxInvalidDescs;
    unsigned long long txInvalidDescs;
    unsigned long long rxRingFull;
    unsigned long long rxFillRingEmptyDescs;
    unsigned long long txRingEmptyDescs;
} km_c_XdpStatistics_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpStatistics_t) == 48, "km_c_XdpStatistics_t size mismatch");
_Static_assert(offsetof(km_c_XdpStatistics_t, rxDropped) == 0, "km_c_XdpStatistics_t.rxDropped offset mismatch");
_Static_assert(offsetof(km_c_XdpStatistics_t, rxInvalidDescs) == 8, "km_c_XdpStatistics_t.rxInvalidDescs offset mismatch");
_Static_assert(offsetof(km_c_XdpStatistics_t, txInvalidDescs) == 16, "km_c_XdpStatistics_t.txInvalidDescs offset mismatch");
_Static_assert(offsetof(km_c_XdpStatistics_t, rxRingFull) == 24, "km_c_XdpStatistics_t.rxRingFull offset mismatch");
_Static_assert(offsetof(km_c_XdpStatistics_t, rxFillRingEmptyDescs) == 32, "km_c_XdpStatistics_t.rxFillRingEmptyDescs offset mismatch");
_Static_assert(offsetof(km_c_XdpStatistics_t, txRingEmptyDescs) == 40, "km_c_XdpStatistics_t.txRingEmptyDescs offset mismatch");
#endif

typedef struct km_c_XdpStatisticsV1 {
    unsigned long long rxDropped;
    unsigned long long rxInvalidDescs;
    unsigned long long txInvalidDescs;
} km_c_XdpStatisticsV1_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpStatisticsV1_t) == 24, "km_c_XdpStatisticsV1_t size mismatch");
_Static_assert(offsetof(km_c_XdpStatisticsV1_t, rxDropped) == 0, "km_c_XdpStatisticsV1_t.rxDropped offset mismatch");
_Static_assert(offsetof(km_c_XdpStatisticsV1_t, rxInvalidDescs) == 8, "km_c_XdpStatisticsV1_t.rxInvalidDescs offset mismatch");
_Static_assert(offsetof(km_c_XdpStatisticsV1_t, txInvalidDescs) == 16, "km_c_XdpStatisticsV1_t.txInvalidDescs offset mismatch");
#endif

typedef struct km_c_XdpOptions {
    unsigned int flags;
} km_c_XdpOptions_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpOptions_t) == 4, "km_c_XdpOptions_t size mismatch");
_Static_assert(offsetof(km_c_XdpOptions_t, flags) == 0, "km_c_XdpOptions_t.flags offset mismatch");
#endif

typedef struct km_c_XdpDesc {
    unsigned long long addr;
    unsigned int len;
    unsigned int options;
} km_c_XdpDesc_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XdpDesc_t) == 16, "km_c_XdpDesc_t size mismatch");
_Static_assert(offsetof(km_c_XdpDesc_t, addr) == 0, "km_c_XdpDesc_t.addr offset mismatch");
_Static_assert(offsetof(km_c_XdpDesc_t, len) == 8, "km_c_XdpDesc_t.len offset mismatch");
_Static_assert(offsetof(km_c_XdpDesc_t, options) == 12, "km_c_XdpDesc_t.options offset mismatch");
#endif

typedef struct km_c_XskTxMetadataCompletion {
    unsigned long long txTimestamp;
} km_c_XskTxMetadataCompletion_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XskTxMetadataCompletion_t) == 8, "km_c_XskTxMetadataCompletion_t size mismatch");
_Static_assert(offsetof(km_c_XskTxMetadataCompletion_t, txTimestamp) == 0, "km_c_XskTxMetadataCompletion_t.txTimestamp offset mismatch");
#endif

typedef struct km_c_XskTxMetadataRequest {
    unsigned short csumStart;
    unsigned short csumOffset;
} km_c_XskTxMetadataRequest_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_XskTxMetadataRequest_t) == 4, "km_c_XskTxMetadataRequest_t size mismatch");
_Static_assert(offsetof(km_c_XskTxMetadataRequest_t, csumStart) == 0, "km_c_XskTxMetadataRequest_t.csumStart offset mismatch");
_Static_assert(offsetof(km_c_XskTxMetadataRequest_t, csumOffset) == 2, "km_c_XskTxMetadataRequest_t.csumOffset offset mismatch");
#endif

typedef struct km_c_MountAttr {
    unsigned long long attrSet;
    unsigned long long attrClr;
    unsigned long long propagation;
    unsigned long long usernsFd;
} km_c_MountAttr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MountAttr_t) == 32, "km_c_MountAttr_t size mismatch");
_Static_assert(offsetof(km_c_MountAttr_t, attrSet) == 0, "km_c_MountAttr_t.attrSet offset mismatch");
_Static_assert(offsetof(km_c_MountAttr_t, attrClr) == 8, "km_c_MountAttr_t.attrClr offset mismatch");
_Static_assert(offsetof(km_c_MountAttr_t, propagation) == 16, "km_c_MountAttr_t.propagation offset mismatch");
_Static_assert(offsetof(km_c_MountAttr_t, usernsFd) == 24, "km_c_MountAttr_t.usernsFd offset mismatch");
#endif

typedef struct km_c_MntNsInfo {
    unsigned int size;
    unsigned int nrMounts;
    unsigned long long mntNsId;
} km_c_MntNsInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MntNsInfo_t) == 16, "km_c_MntNsInfo_t size mismatch");
_Static_assert(offsetof(km_c_MntNsInfo_t, size) == 0, "km_c_MntNsInfo_t.size offset mismatch");
_Static_assert(offsetof(km_c_MntNsInfo_t, nrMounts) == 4, "km_c_MntNsInfo_t.nrMounts offset mismatch");
_Static_assert(offsetof(km_c_MntNsInfo_t, mntNsId) == 8, "km_c_MntNsInfo_t.mntNsId offset mismatch");
#endif

typedef struct km_c_PidfdInfo {
    unsigned long long mask;
    unsigned long long cgroupid;
    unsigned int pid;
    unsigned int tgid;
    unsigned int ppid;
    unsigned int ruid;
    unsigned int rgid;
    unsigned int euid;
    unsigned int egid;
    unsigned int suid;
    unsigned int sgid;
    unsigned int fsuid;
    unsigned int fsgid;
    int exitCode;
} km_c_PidfdInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_PidfdInfo_t) == 64, "km_c_PidfdInfo_t size mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, mask) == 0, "km_c_PidfdInfo_t.mask offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, cgroupid) == 8, "km_c_PidfdInfo_t.cgroupid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, pid) == 16, "km_c_PidfdInfo_t.pid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, tgid) == 20, "km_c_PidfdInfo_t.tgid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, ppid) == 24, "km_c_PidfdInfo_t.ppid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, ruid) == 28, "km_c_PidfdInfo_t.ruid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, rgid) == 32, "km_c_PidfdInfo_t.rgid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, euid) == 36, "km_c_PidfdInfo_t.euid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, egid) == 40, "km_c_PidfdInfo_t.egid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, suid) == 44, "km_c_PidfdInfo_t.suid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, sgid) == 48, "km_c_PidfdInfo_t.sgid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, fsuid) == 52, "km_c_PidfdInfo_t.fsuid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, fsgid) == 56, "km_c_PidfdInfo_t.fsgid offset mismatch");
_Static_assert(offsetof(km_c_PidfdInfo_t, exitCode) == 60, "km_c_PidfdInfo_t.exitCode offset mismatch");
#endif

typedef struct km_c_DmabufCmsg {
    unsigned long long fragOffset;
    unsigned int fragSize;
    unsigned int fragToken;
    unsigned int dmabufId;
    unsigned int flags;
} km_c_DmabufCmsg_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DmabufCmsg_t) == 24, "km_c_DmabufCmsg_t size mismatch");
_Static_assert(offsetof(km_c_DmabufCmsg_t, fragOffset) == 0, "km_c_DmabufCmsg_t.fragOffset offset mismatch");
_Static_assert(offsetof(km_c_DmabufCmsg_t, fragSize) == 8, "km_c_DmabufCmsg_t.fragSize offset mismatch");
_Static_assert(offsetof(km_c_DmabufCmsg_t, fragToken) == 12, "km_c_DmabufCmsg_t.fragToken offset mismatch");
_Static_assert(offsetof(km_c_DmabufCmsg_t, dmabufId) == 16, "km_c_DmabufCmsg_t.dmabufId offset mismatch");
_Static_assert(offsetof(km_c_DmabufCmsg_t, flags) == 20, "km_c_DmabufCmsg_t.flags offset mismatch");
#endif

typedef struct km_c_DmabufToken {
    unsigned int tokenStart;
    unsigned int tokenCount;
} km_c_DmabufToken_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DmabufToken_t) == 8, "km_c_DmabufToken_t size mismatch");
_Static_assert(offsetof(km_c_DmabufToken_t, tokenStart) == 0, "km_c_DmabufToken_t.tokenStart offset mismatch");
_Static_assert(offsetof(km_c_DmabufToken_t, tokenCount) == 4, "km_c_DmabufToken_t.tokenCount offset mismatch");
#endif

typedef struct km_c_HwtstampConfig {
    int flags;
    int txType;
    int rxFilter;
} km_c_HwtstampConfig_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_HwtstampConfig_t) == 12, "km_c_HwtstampConfig_t size mismatch");
_Static_assert(offsetof(km_c_HwtstampConfig_t, flags) == 0, "km_c_HwtstampConfig_t.flags offset mismatch");
_Static_assert(offsetof(km_c_HwtstampConfig_t, txType) == 4, "km_c_HwtstampConfig_t.txType offset mismatch");
_Static_assert(offsetof(km_c_HwtstampConfig_t, rxFilter) == 8, "km_c_HwtstampConfig_t.rxFilter offset mismatch");
#endif

typedef struct km_c_SchedAttr {
    unsigned int size;
    unsigned int schedPolicy;
    unsigned long long schedFlags;
    int schedNice;
    unsigned int schedPriority;
    unsigned long long schedRuntime;
    unsigned long long schedDeadline;
    unsigned long long schedPeriod;
} km_c_SchedAttr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SchedAttr_t) == 48, "km_c_SchedAttr_t size mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, size) == 0, "km_c_SchedAttr_t.size offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedPolicy) == 4, "km_c_SchedAttr_t.schedPolicy offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedFlags) == 8, "km_c_SchedAttr_t.schedFlags offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedNice) == 16, "km_c_SchedAttr_t.schedNice offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedPriority) == 20, "km_c_SchedAttr_t.schedPriority offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedRuntime) == 24, "km_c_SchedAttr_t.schedRuntime offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedDeadline) == 32, "km_c_SchedAttr_t.schedDeadline offset mismatch");
_Static_assert(offsetof(km_c_SchedAttr_t, schedPeriod) == 40, "km_c_SchedAttr_t.schedPeriod offset mismatch");
#endif

typedef struct km_c_SockTxtime {
    int clockid;
    unsigned int flags;
} km_c_SockTxtime_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SockTxtime_t) == 8, "km_c_SockTxtime_t size mismatch");
_Static_assert(offsetof(km_c_SockTxtime_t, clockid) == 0, "km_c_SockTxtime_t.clockid offset mismatch");
_Static_assert(offsetof(km_c_SockTxtime_t, flags) == 4, "km_c_SockTxtime_t.flags offset mismatch");
#endif

int32_t libcUnixLinuxlikeLinuxGetspnamR(const char* name, void* spbuf, char* buf, uint64_t buflen, void* spbufp);
int32_t libcUnixLinuxlikeLinuxMqOpen(const char* name, int32_t oflag, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxMqClose(int32_t mqd);
int32_t libcUnixLinuxlikeLinuxMqUnlink(const char* name);
int64_t libcUnixLinuxlikeLinuxMqReceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio);
int64_t libcUnixLinuxlikeLinuxMqTimedreceive(int32_t mqd, char* msgPtr, uint64_t msgLen, void* msgPrio, void* absTimeout);
int32_t libcUnixLinuxlikeLinuxMqSend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio);
int32_t libcUnixLinuxlikeLinuxMqTimedsend(int32_t mqd, const char* msgPtr, uint64_t msgLen, uint32_t msgPrio, void* absTimeout);
int32_t libcUnixLinuxlikeLinuxMqGetattr(int32_t mqd, void* attr);
int32_t libcUnixLinuxlikeLinuxMqSetattr(int32_t mqd, void* newattr, void* oldattr);
int64_t libcUnixLinuxlikeLinuxMrand48(void);
void* libcUnixLinuxlikeLinuxSeed48(void* xseed);
void libcUnixLinuxlikeLinuxLcong48(void* p);
int32_t libcUnixLinuxlikeLinuxLutimes(const char* file, void* times);
int32_t libcUnixLinuxlikeLinuxShmOpen(const char* name, int32_t oflag, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxShmUnlink(const char* name);
int32_t libcUnixLinuxlikeLinuxFtok(const char* pathname, int32_t projId);
int32_t libcUnixLinuxlikeLinuxSemget(int32_t key, int32_t nsems, int32_t semflag);
int32_t libcUnixLinuxlikeLinuxSemop(int32_t semid, void* sops, uint64_t nsops);
int32_t libcUnixLinuxlikeLinuxSemctl(int32_t semid, int32_t semnum, int32_t cmd, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxMsgctl(int32_t msqid, int32_t cmd, void* buf);
int32_t libcUnixLinuxlikeLinuxMsgget(int32_t key, int32_t msgflg);
int64_t libcUnixLinuxlikeLinuxMsgrcv(int32_t msqid, void* msgp, uint64_t msgsz, int64_t msgtyp, int32_t msgflg);
int32_t libcUnixLinuxlikeLinuxMsgsnd(int32_t msqid, void* msgp, uint64_t msgsz, int32_t msgflg);
int32_t libcUnixLinuxlikeLinuxFallocate(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeLinuxPosixFallocate(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeLinuxReadahead(int32_t fd, int64_t offset, uint64_t count);
int64_t libcUnixLinuxlikeLinuxGetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeLinuxLgetxattr(const char* path, const char* name, void* value, uint64_t size);
int64_t libcUnixLinuxlikeLinuxFgetxattr(int32_t filedes, const char* name, void* value, uint64_t size);
int32_t libcUnixLinuxlikeLinuxSetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeLinuxLsetxattr(const char* path, const char* name, void* value, uint64_t size, int32_t flags);
int32_t libcUnixLinuxlikeLinuxFsetxattr(int32_t filedes, const char* name, void* value, uint64_t size, int32_t flags);
int64_t libcUnixLinuxlikeLinuxListxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeLinuxLlistxattr(const char* path, char* list, uint64_t size);
int64_t libcUnixLinuxlikeLinuxFlistxattr(int32_t filedes, char* list, uint64_t size);
int32_t libcUnixLinuxlikeLinuxRemovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeLinuxLremovexattr(const char* path, const char* name);
int32_t libcUnixLinuxlikeLinuxFremovexattr(int32_t filedes, const char* name);
int32_t libcUnixLinuxlikeLinuxSignalfd(int32_t fd, void* mask, int32_t flags);
int32_t libcUnixLinuxlikeLinuxTimerfdCreate(int32_t clockid, int32_t flags);
int32_t libcUnixLinuxlikeLinuxTimerfdGettime(int32_t fd, void* currValue);
int32_t libcUnixLinuxlikeLinuxTimerfdSettime(int32_t fd, int32_t flags, void* newValue, void* oldValue);
int32_t libcUnixLinuxlikeLinuxQuotactl(int32_t cmd, const char* special, int32_t id, char* data);
int32_t libcUnixLinuxlikeLinuxEpollPwait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout, void* sigmask);
int32_t libcUnixLinuxlikeLinuxDup3(int32_t oldfd, int32_t newfd, int32_t flags);
int32_t libcUnixLinuxlikeLinuxSigtimedwait(void* set, void* info, void* timeout);
int32_t libcUnixLinuxlikeLinuxSigwaitinfo(void* set, void* info);
int32_t libcUnixLinuxlikeLinuxAccept4(int32_t fd, void* addr, void* len, int32_t flg);
int32_t libcUnixLinuxlikeLinuxReboot(int32_t howTo);
int32_t libcUnixLinuxlikeLinuxSetfsgid(uint32_t gid);
int32_t libcUnixLinuxlikeLinuxSetfsuid(uint32_t uid);
int32_t libcUnixLinuxlikeLinuxMkfifoat(int32_t dirfd, const char* pathname, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxSyncFileRange(int32_t fd, int64_t offset, int64_t nbytes, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxPosixMadvise(void* addr, uint64_t len, int32_t advice);
int32_t libcUnixLinuxlikeLinuxRemapFilePages(void* addr, uint64_t size, int32_t prot, uint64_t pgoff, int32_t flags);
int32_t libcUnixLinuxlikeLinuxMkstemps(char* arg0Template, int32_t suffixlen);
int32_t libcUnixLinuxlikeLinuxVhangup(void);
void libcUnixLinuxlikeLinuxSync(void);
int32_t libcUnixLinuxlikeLinuxSyncfs(int32_t fd);
int64_t libcUnixLinuxlikeLinuxSyscall(int64_t num, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxSchedSetaffinity(int32_t pid, uint64_t cpusetsize, void* cpuset);
int32_t libcUnixLinuxlikeLinuxEpollCreate(int32_t size);
int32_t libcUnixLinuxlikeLinuxEpollCreate1(int32_t flags);
int32_t libcUnixLinuxlikeLinuxEpollWait(int32_t epfd, void* events, int32_t maxevents, int32_t timeout);
int32_t libcUnixLinuxlikeLinuxEpollCtl(int32_t epfd, int32_t op, int32_t fd, void* event);
int32_t libcUnixLinuxlikeLinuxUnshare(int32_t flags);
int32_t libcUnixLinuxlikeLinuxUmount(const char* target);
int64_t libcUnixLinuxlikeLinuxTee(int32_t fdIn, int32_t fdOut, uint64_t len, uint32_t flags);
int64_t libcUnixLinuxlikeLinuxSplice(int32_t fdIn, void* offIn, int32_t fdOut, void* offOut, uint64_t len, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxEventfd(uint32_t initval, int32_t flags);
int32_t libcUnixLinuxlikeLinuxEventfdRead(int32_t fd, void* value);
int32_t libcUnixLinuxlikeLinuxEventfdWrite(int32_t fd, uint64_t value);
int32_t libcUnixLinuxlikeLinuxSchedRrGetInterval(int32_t pid, void* tp);
int32_t libcUnixLinuxlikeLinuxSchedSetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeLinuxSetns(int32_t fd, int32_t nstype);
int32_t libcUnixLinuxlikeLinuxSwapoff(const char* path);
int64_t libcUnixLinuxlikeLinuxVmsplice(int32_t fd, void* iov, uint64_t nrSegs, uint32_t flags);
int32_t libcUnixLinuxlikeLinuxPersonality(uint64_t persona);
int32_t libcUnixLinuxlikeLinuxSchedGetparam(int32_t pid, void* param);
int32_t libcUnixLinuxlikeLinuxClone(void* cb, void* childStack, int32_t flags, void* arg, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcUnixLinuxlikeLinuxSchedGetscheduler(int32_t pid);
int32_t libcUnixLinuxlikeLinuxClockNanosleep(int32_t clkId, int32_t flags, void* rqtp, void* rmtp);
int32_t libcUnixLinuxlikeLinuxUmount2(const char* target, int32_t flags);
int32_t libcUnixLinuxlikeLinuxSwapon(const char* path, int32_t swapflags);
int32_t libcUnixLinuxlikeLinuxSchedSetscheduler(int32_t pid, int32_t policy, void* param);
int64_t libcUnixLinuxlikeLinuxSendfile(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
int32_t libcUnixLinuxlikeLinuxSigaltstack(void* ss, void* oss);
int32_t libcUnixLinuxlikeLinuxGetdtablesize(void);
int32_t libcUnixLinuxlikeLinuxGetgrouplist(const char* user, uint32_t group, void* groups, void* ngroups);
int32_t libcUnixLinuxlikeLinuxPosixSpawn(void* pid, const char* path, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixLinuxlikeLinuxPosixSpawnp(void* pid, const char* file, void* fileActions, void* attrp, void* argv, void* envp);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrInit(void* attr);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrDestroy(void* attr);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrGetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrSetsigdefault(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrGetsigmask(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrSetsigmask(void* attr, void* arg1Default);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrGetflags(void* attr, void* flags);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrSetflags(void* attr, int16_t flags);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrGetpgroup(void* attr, void* flags);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrSetpgroup(void* attr, int32_t flags);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrGetschedpolicy(void* attr, void* flags);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrSetschedpolicy(void* attr, int32_t flags);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrGetschedparam(void* attr, void* param);
int32_t libcUnixLinuxlikeLinuxPosixSpawnattrSetschedparam(void* attr, void* param);
int32_t libcUnixLinuxlikeLinuxPosixSpawnFileActionsInit(void* actions);
int32_t libcUnixLinuxlikeLinuxPosixSpawnFileActionsDestroy(void* actions);
int32_t libcUnixLinuxlikeLinuxPosixSpawnFileActionsAddopen(void* actions, int32_t fd, const char* path, int32_t oflag, uint32_t mode);
int32_t libcUnixLinuxlikeLinuxPosixSpawnFileActionsAddclose(void* actions, int32_t fd);
int32_t libcUnixLinuxlikeLinuxPosixSpawnFileActionsAdddup2(void* actions, int32_t fd, int32_t newfd);
uint64_t libcUnixLinuxlikeLinuxFreadUnlocked(void* buf, uint64_t size, uint64_t nobj, void* stream);
int32_t libcUnixLinuxlikeLinuxInotifyRmWatch(int32_t fd, int32_t wd);
int32_t libcUnixLinuxlikeLinuxInotifyInit(void);
int32_t libcUnixLinuxlikeLinuxInotifyInit1(int32_t flags);
int32_t libcUnixLinuxlikeLinuxInotifyAddWatch(int32_t fd, const char* path, uint32_t mask);
int32_t libcUnixLinuxlikeLinuxFanotifyInit(uint32_t flags, uint32_t eventFFlags);
int64_t libcUnixLinuxlikeLinuxGethostid(void);
int32_t libcUnixLinuxlikeLinuxKlogctl(int32_t syslogType, char* bufp, int32_t len);
int32_t libcUnixLinuxlikeLinuxFallocate64(int32_t fd, int32_t mode, int64_t offset, int64_t len);
int32_t libcUnixLinuxlikeLinuxFgetpos64(void* stream, void* ptr);
void* libcUnixLinuxlikeLinuxFopen64(const char* filename, const char* mode);
int32_t libcUnixLinuxlikeLinuxPosixFallocate64(int32_t fd, int64_t offset, int64_t len);
int64_t libcUnixLinuxlikeLinuxSendfile64(int32_t outFd, int32_t inFd, void* offset, uint64_t count);
void* libcUnixLinuxlikeLinuxTmpfile64(void);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_LINUXLIKE_LINUX_UNIX_LINUXLIKE_LINUX_WRAPPER_H */
