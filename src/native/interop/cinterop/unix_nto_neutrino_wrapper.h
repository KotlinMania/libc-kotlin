#ifndef LIBC_UNIX_NTO_NEUTRINO_UNIX_NTO_NEUTRINO_WRAPPER_H
#define LIBC_UNIX_NTO_NEUTRINO_UNIX_NTO_NEUTRINO_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_SyspageEntryInfo {
    uint16_t entryOff;
    uint16_t entrySize;
} km_c_SyspageEntryInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SyspageEntryInfo_t) == 4, "km_c_SyspageEntryInfo_t size mismatch");
_Static_assert(offsetof(km_c_SyspageEntryInfo_t, entryOff) == 0, "km_c_SyspageEntryInfo_t.entryOff offset mismatch");
_Static_assert(offsetof(km_c_SyspageEntryInfo_t, entrySize) == 2, "km_c_SyspageEntryInfo_t.entrySize offset mismatch");
#endif

typedef struct km_c_SyspageArrayInfo {
    uint16_t entryOff;
    uint16_t entrySize;
    uint16_t elementSize;
} km_c_SyspageArrayInfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_SyspageArrayInfo_t) == 6, "km_c_SyspageArrayInfo_t size mismatch");
_Static_assert(offsetof(km_c_SyspageArrayInfo_t, entryOff) == 0, "km_c_SyspageArrayInfo_t.entryOff offset mismatch");
_Static_assert(offsetof(km_c_SyspageArrayInfo_t, entrySize) == 2, "km_c_SyspageArrayInfo_t.entrySize offset mismatch");
_Static_assert(offsetof(km_c_SyspageArrayInfo_t, elementSize) == 4, "km_c_SyspageArrayInfo_t.elementSize offset mismatch");
#endif

typedef struct km_c_Intrspin {
    uint32_t value;
} km_c_Intrspin_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Intrspin_t) == 4, "km_c_Intrspin_t size mismatch");
_Static_assert(offsetof(km_c_Intrspin_t, value) == 0, "km_c_Intrspin_t.value offset mismatch");
#endif

typedef struct km_c_IovT {
    void* iovBase;
    uint64_t iovLen;
} km_c_IovT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_IovT_t) == 16, "km_c_IovT_t size mismatch");
_Static_assert(offsetof(km_c_IovT_t, iovBase) == 0, "km_c_IovT_t.iovBase offset mismatch");
_Static_assert(offsetof(km_c_IovT_t, iovLen) == 8, "km_c_IovT_t.iovLen offset mismatch");
#endif

typedef struct km_c_Itimer {
    uint64_t nsec;
    uint64_t intervalNsec;
} km_c_Itimer_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Itimer_t) == 16, "km_c_Itimer_t size mismatch");
_Static_assert(offsetof(km_c_Itimer_t, nsec) == 0, "km_c_Itimer_t.nsec offset mismatch");
_Static_assert(offsetof(km_c_Itimer_t, intervalNsec) == 8, "km_c_Itimer_t.intervalNsec offset mismatch");
#endif

typedef struct km_c_MsgInfo64 {
    uint32_t nd;
    uint32_t srcnd;
    int32_t pid;
    int32_t tid;
    int32_t chid;
    int32_t scoid;
    int32_t coid;
    int16_t priority;
    int16_t flags;
    int32_t msglen;
    int32_t srcmsglen;
    int32_t dstmsglen;
    uint32_t typeId;
    uint32_t reserved;
} km_c_MsgInfo64_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_MsgInfo64_t) == 52, "km_c_MsgInfo64_t size mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, nd) == 0, "km_c_MsgInfo64_t.nd offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, srcnd) == 4, "km_c_MsgInfo64_t.srcnd offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, pid) == 8, "km_c_MsgInfo64_t.pid offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, tid) == 12, "km_c_MsgInfo64_t.tid offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, chid) == 16, "km_c_MsgInfo64_t.chid offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, scoid) == 20, "km_c_MsgInfo64_t.scoid offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, coid) == 24, "km_c_MsgInfo64_t.coid offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, priority) == 28, "km_c_MsgInfo64_t.priority offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, flags) == 30, "km_c_MsgInfo64_t.flags offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, msglen) == 32, "km_c_MsgInfo64_t.msglen offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, srcmsglen) == 36, "km_c_MsgInfo64_t.srcmsglen offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, dstmsglen) == 40, "km_c_MsgInfo64_t.dstmsglen offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, typeId) == 44, "km_c_MsgInfo64_t.typeId offset mismatch");
_Static_assert(offsetof(km_c_MsgInfo64_t, reserved) == 48, "km_c_MsgInfo64_t.reserved offset mismatch");
#endif

typedef struct km_c_ClientAble {
    uint32_t ability;
    uint32_t flags;
    uint64_t rangeLo;
    uint64_t rangeHi;
} km_c_ClientAble_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_ClientAble_t) == 24, "km_c_ClientAble_t size mismatch");
_Static_assert(offsetof(km_c_ClientAble_t, ability) == 0, "km_c_ClientAble_t.ability offset mismatch");
_Static_assert(offsetof(km_c_ClientAble_t, flags) == 4, "km_c_ClientAble_t.flags offset mismatch");
_Static_assert(offsetof(km_c_ClientAble_t, rangeLo) == 8, "km_c_ClientAble_t.rangeLo offset mismatch");
_Static_assert(offsetof(km_c_ClientAble_t, rangeHi) == 16, "km_c_ClientAble_t.rangeHi offset mismatch");
#endif

typedef struct km_c_CAnonymousStructTime {
    uint32_t length;
    uint32_t scale;
} km_c_CAnonymousStructTime_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_CAnonymousStructTime_t) == 8, "km_c_CAnonymousStructTime_t size mismatch");
_Static_assert(offsetof(km_c_CAnonymousStructTime_t, length) == 0, "km_c_CAnonymousStructTime_t.length offset mismatch");
_Static_assert(offsetof(km_c_CAnonymousStructTime_t, scale) == 4, "km_c_CAnonymousStructTime_t.scale offset mismatch");
#endif

typedef struct km_c_Clockadjust {
    uint32_t tickCount;
    int32_t tickNsecInc;
} km_c_Clockadjust_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Clockadjust_t) == 8, "km_c_Clockadjust_t size mismatch");
_Static_assert(offsetof(km_c_Clockadjust_t, tickCount) == 0, "km_c_Clockadjust_t.tickCount offset mismatch");
_Static_assert(offsetof(km_c_Clockadjust_t, tickNsecInc) == 4, "km_c_Clockadjust_t.tickNsecInc offset mismatch");
#endif

typedef struct km_c_Clockperiod {
    uint32_t nsec;
    int32_t fract;
} km_c_Clockperiod_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Clockperiod_t) == 8, "km_c_Clockperiod_t size mismatch");
_Static_assert(offsetof(km_c_Clockperiod_t, nsec) == 0, "km_c_Clockperiod_t.nsec offset mismatch");
_Static_assert(offsetof(km_c_Clockperiod_t, fract) == 4, "km_c_Clockperiod_t.fract offset mismatch");
#endif

int32_t libcUnixNtoNeutrinoChannelCreate(uint32_t flags);
int32_t libcUnixNtoNeutrinoChannelCreateR(uint32_t flags);
int32_t libcUnixNtoNeutrinoChannelCreatePulsePool(uint32_t flags, void* config);
int32_t libcUnixNtoNeutrinoChannelCreateExt(uint32_t flags, uint32_t mode, uint64_t bufsize, uint32_t maxnumbuf, void* ev, void* cred);
int32_t libcUnixNtoNeutrinoChannelDestroy(int32_t chid);
int32_t libcUnixNtoNeutrinoChannelDestroyR(int32_t chid);
int32_t libcUnixNtoNeutrinoConnectAttach(uint32_t nd, int32_t pid, int32_t chid, uint32_t arg3Index, int32_t flags);
int32_t libcUnixNtoNeutrinoConnectAttachR(uint32_t nd, int32_t pid, int32_t chid, uint32_t arg3Index, int32_t flags);
int32_t libcUnixNtoNeutrinoConnectDetach(int32_t coid);
int32_t libcUnixNtoNeutrinoConnectDetachR(int32_t coid);
int32_t libcUnixNtoNeutrinoConnectServerInfo(int32_t pid, int32_t coid, void* info);
int32_t libcUnixNtoNeutrinoConnectServerInfoR(int32_t pid, int32_t coid, void* info);
int32_t libcUnixNtoNeutrinoConnectClientInfoExtraArgs(int32_t scoid, void* infoPp, int32_t ngroups, void* abilities, int32_t nable, void* typeId);
int32_t libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(int32_t scoid, void* infoPp, int32_t ngroups, void* abilities, int32_t nable, void* typeId);
int32_t libcUnixNtoNeutrinoConnectClientInfo(int32_t scoid, void* info, int32_t ngroups);
int32_t libcUnixNtoNeutrinoConnectClientInfoR(int32_t scoid, void* info, int32_t ngroups);
int32_t libcUnixNtoNeutrinoConnectClientInfoExt(int32_t scoid, void* infoPp, int32_t flags);
int32_t libcUnixNtoNeutrinoClientInfoExtFree(void* infoPp);
int32_t libcUnixNtoNeutrinoConnectClientInfoAble(int32_t scoid, void* infoPp, int32_t flags, void* abilities, int32_t nable);
int32_t libcUnixNtoNeutrinoConnectFlags(int32_t pid, int32_t coid, uint32_t mask, uint32_t bits);
int32_t libcUnixNtoNeutrinoConnectFlagsR(int32_t pid, int32_t coid, uint32_t mask, uint32_t bits);
int32_t libcUnixNtoNeutrinoChannelConnectAttr(uint32_t id, void* oldAttr, void* newAttr, uint32_t flags);
int64_t libcUnixNtoNeutrinoMsgSend(int32_t coid, void* smsg, uint64_t sbytes, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendR(int32_t coid, void* smsg, uint64_t sbytes, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendnc(int32_t coid, void* smsg, uint64_t sbytes, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendncR(int32_t coid, void* smsg, uint64_t sbytes, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendsv(int32_t coid, void* smsg, uint64_t sbytes, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendsvR(int32_t coid, void* smsg, uint64_t sbytes, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendsvnc(int32_t coid, void* smsg, uint64_t sbytes, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendsvncR(int32_t coid, void* smsg, uint64_t sbytes, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendvs(int32_t coid, void* siov, uint64_t sparts, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendvsR(int32_t coid, void* siov, uint64_t sparts, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendvsnc(int32_t coid, void* siov, uint64_t sparts, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendvsncR(int32_t coid, void* siov, uint64_t sparts, void* rmsg, uint64_t rbytes);
int64_t libcUnixNtoNeutrinoMsgSendv(int32_t coid, void* siov, uint64_t sparts, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendvR(int32_t coid, void* siov, uint64_t sparts, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendvnc(int32_t coid, void* siov, uint64_t sparts, void* riov, uint64_t rparts);
int64_t libcUnixNtoNeutrinoMsgSendvncR(int32_t coid, void* siov, uint64_t sparts, void* riov, uint64_t rparts);
int32_t libcUnixNtoNeutrinoMsgReceive(int32_t chid, void* msg, uint64_t bytes, void* info);
int32_t libcUnixNtoNeutrinoMsgReceiveR(int32_t chid, void* msg, uint64_t bytes, void* info);
int32_t libcUnixNtoNeutrinoMsgReceivev(int32_t chid, void* iov, uint64_t parts, void* info);
int32_t libcUnixNtoNeutrinoMsgReceivevR(int32_t chid, void* iov, uint64_t parts, void* info);
int32_t libcUnixNtoNeutrinoMsgReceivePulse(int32_t chid, void* pulse, uint64_t bytes, void* info);
int32_t libcUnixNtoNeutrinoMsgReceivePulseR(int32_t chid, void* pulse, uint64_t bytes, void* info);
int32_t libcUnixNtoNeutrinoMsgReceivePulsev(int32_t chid, void* iov, uint64_t parts, void* info);
int32_t libcUnixNtoNeutrinoMsgReceivePulsevR(int32_t chid, void* iov, uint64_t parts, void* info);
int32_t libcUnixNtoNeutrinoMsgReply(int32_t rcvid, int64_t status, void* msg, uint64_t bytes);
int32_t libcUnixNtoNeutrinoMsgReplyR(int32_t rcvid, int64_t status, void* msg, uint64_t bytes);
int32_t libcUnixNtoNeutrinoMsgReplyv(int32_t rcvid, int64_t status, void* iov, uint64_t parts);
int32_t libcUnixNtoNeutrinoMsgReplyvR(int32_t rcvid, int64_t status, void* iov, uint64_t parts);
int64_t libcUnixNtoNeutrinoMsgReadiov(int32_t rcvid, void* iov, uint64_t parts, uint64_t offset, int32_t flags);
int64_t libcUnixNtoNeutrinoMsgReadiovR(int32_t rcvid, void* iov, uint64_t parts, uint64_t offset, int32_t flags);
int64_t libcUnixNtoNeutrinoMsgRead(int32_t rcvid, void* msg, uint64_t bytes, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgReadR(int32_t rcvid, void* msg, uint64_t bytes, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgReadv(int32_t rcvid, void* iov, uint64_t parts, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgReadvR(int32_t rcvid, void* iov, uint64_t parts, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgWrite(int32_t rcvid, void* msg, uint64_t bytes, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgWriteR(int32_t rcvid, void* msg, uint64_t bytes, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgWritev(int32_t rcvid, void* iov, uint64_t parts, uint64_t offset);
int64_t libcUnixNtoNeutrinoMsgWritevR(int32_t rcvid, void* iov, uint64_t parts, uint64_t offset);
int32_t libcUnixNtoNeutrinoMsgSendPulse(int32_t coid, int32_t priority, int32_t code, int32_t value);
int32_t libcUnixNtoNeutrinoMsgSendPulseR(int32_t coid, int32_t priority, int32_t code, int32_t value);
int32_t libcUnixNtoNeutrinoMsgSendPulsePtr(int32_t coid, int32_t priority, int32_t code, void* value);
int32_t libcUnixNtoNeutrinoMsgSendPulsePtrR(int32_t coid, int32_t priority, int32_t code, void* value);
int32_t libcUnixNtoNeutrinoMsgDeliverEvent(int32_t rcvid, void* event);
int32_t libcUnixNtoNeutrinoMsgDeliverEventR(int32_t rcvid, void* event);
int32_t libcUnixNtoNeutrinoMsgVerifyEvent(int32_t rcvid, void* event);
int32_t libcUnixNtoNeutrinoMsgVerifyEventR(int32_t rcvid, void* event);
int32_t libcUnixNtoNeutrinoMsgRegisterEvent(void* event, int32_t coid);
int32_t libcUnixNtoNeutrinoMsgRegisterEventR(void* event, int32_t coid);
int32_t libcUnixNtoNeutrinoMsgUnregisterEvent(void* event);
int32_t libcUnixNtoNeutrinoMsgUnregisterEventR(void* event);
int32_t libcUnixNtoNeutrinoMsgInfo(int32_t rcvid, void* info);
int32_t libcUnixNtoNeutrinoMsgInfoR(int32_t rcvid, void* info);
int32_t libcUnixNtoNeutrinoMsgKeyData(int32_t rcvid, int32_t oper, uint32_t key, void* newkey, void* iov, int32_t parts);
int32_t libcUnixNtoNeutrinoMsgKeyDataR(int32_t rcvid, int32_t oper, uint32_t key, void* newkey, void* iov, int32_t parts);
int32_t libcUnixNtoNeutrinoMsgError(int32_t rcvid, int32_t err);
int32_t libcUnixNtoNeutrinoMsgErrorR(int32_t rcvid, int32_t err);
int32_t libcUnixNtoNeutrinoMsgCurrent(int32_t rcvid);
int32_t libcUnixNtoNeutrinoMsgCurrentR(int32_t rcvid);
int32_t libcUnixNtoNeutrinoMsgSendAsyncGbl(int32_t coid, void* smsg, uint64_t sbytes, uint32_t msgPrio);
int32_t libcUnixNtoNeutrinoMsgSendAsync(int32_t coid);
int32_t libcUnixNtoNeutrinoMsgReceiveAsyncGbl(int32_t chid, void* rmsg, uint64_t rbytes, void* info, int32_t coid);
int32_t libcUnixNtoNeutrinoMsgReceiveAsync(int32_t chid, void* iov, uint32_t parts);
int32_t libcUnixNtoNeutrinoMsgPause(int32_t rcvid, uint32_t cookie);
int32_t libcUnixNtoNeutrinoMsgPauseR(int32_t rcvid, uint32_t cookie);
int32_t libcUnixNtoNeutrinoSignalKill(uint32_t nd, int32_t pid, int32_t tid, int32_t signo, int32_t code, int32_t value);
int32_t libcUnixNtoNeutrinoSignalKillR(uint32_t nd, int32_t pid, int32_t tid, int32_t signo, int32_t code, int32_t value);
int32_t libcUnixNtoNeutrinoSignalKillSigval(uint32_t nd, int32_t pid, int32_t tid, int32_t signo, int32_t code, void* value);
int32_t libcUnixNtoNeutrinoSignalKillSigvalR(uint32_t nd, int32_t pid, int32_t tid, int32_t signo, int32_t code, void* value);
int32_t libcUnixNtoNeutrinoSignalReturn(void* info);
int32_t libcUnixNtoNeutrinoSignalFault(uint32_t sigcode, void* regs, uint64_t refaddr);
int32_t libcUnixNtoNeutrinoSignalAction(int32_t pid, void* sigstub, int32_t signo, void* act, void* oact);
int32_t libcUnixNtoNeutrinoSignalActionR(int32_t pid, void* sigstub, int32_t signo, void* act, void* oact);
int32_t libcUnixNtoNeutrinoSignalProcmask(int32_t pid, int32_t tid, int32_t how, void* set, void* oldset);
int32_t libcUnixNtoNeutrinoSignalProcmaskR(int32_t pid, int32_t tid, int32_t how, void* set, void* oldset);
int32_t libcUnixNtoNeutrinoSignalSuspend(void* set);
int32_t libcUnixNtoNeutrinoSignalSuspendR(void* set);
int32_t libcUnixNtoNeutrinoSignalWaitinfo(void* set, void* info);
int32_t libcUnixNtoNeutrinoSignalWaitinfoR(void* set, void* info);
int32_t libcUnixNtoNeutrinoSignalWaitinfoMask(void* set, void* info, void* mask);
int32_t libcUnixNtoNeutrinoSignalWaitinfoMaskR(void* set, void* info, void* mask);
int32_t libcUnixNtoNeutrinoThreadCreate(int32_t pid, void* func, void* arg, void* attr);
int32_t libcUnixNtoNeutrinoThreadCreateR(int32_t pid, void* func, void* arg, void* attr);
int32_t libcUnixNtoNeutrinoThreadDestroy(int32_t tid, int32_t priority, void* status);
int32_t libcUnixNtoNeutrinoThreadDestroyR(int32_t tid, int32_t priority, void* status);
int32_t libcUnixNtoNeutrinoThreadDetach(int32_t tid);
int32_t libcUnixNtoNeutrinoThreadDetachR(int32_t tid);
int32_t libcUnixNtoNeutrinoThreadJoin(int32_t tid, void* status);
int32_t libcUnixNtoNeutrinoThreadJoinR(int32_t tid, void* status);
int32_t libcUnixNtoNeutrinoThreadCancel(int32_t tid, void* canstub);
int32_t libcUnixNtoNeutrinoThreadCancelR(int32_t tid, void* canstub);
int32_t libcUnixNtoNeutrinoThreadCtl(int32_t cmd, void* data);
int32_t libcUnixNtoNeutrinoThreadCtlR(int32_t cmd, void* data);
int32_t libcUnixNtoNeutrinoThreadCtlExt(int32_t pid, int32_t tid, int32_t cmd, void* data);
int32_t libcUnixNtoNeutrinoThreadCtlExtR(int32_t pid, int32_t tid, int32_t cmd, void* data);
int32_t libcUnixNtoNeutrinoInterruptHookTrace(void* handler, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptHookIdle(void* handler, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptHookIdle2(void* handler, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptHookOverdriveEvent(void* event, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptAttachEvent(int32_t intr, void* event, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptAttachEventR(int32_t intr, void* event, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptAttach(int32_t intr, void* handler, void* area, int32_t size, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptAttachR(int32_t intr, void* handler, void* area, int32_t size, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptAttachArray(int32_t intr, void* handler, void* area, int32_t size, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptAttachArrayR(int32_t intr, void* handler, void* area, int32_t size, uint32_t flags);
int32_t libcUnixNtoNeutrinoInterruptDetach(int32_t id);
int32_t libcUnixNtoNeutrinoInterruptDetachR(int32_t id);
int32_t libcUnixNtoNeutrinoInterruptWait(int32_t flags, void* timeout);
int32_t libcUnixNtoNeutrinoInterruptWaitR(int32_t flags, void* timeout);
int32_t libcUnixNtoNeutrinoInterruptCharacteristic(int32_t type, int32_t id, void* arg2New, void* old);
int32_t libcUnixNtoNeutrinoInterruptCharacteristicR(int32_t type, int32_t id, void* arg2New, void* old);
int32_t libcUnixNtoNeutrinoSchedGet(int32_t pid, int32_t tid, void* param);
int32_t libcUnixNtoNeutrinoSchedGetR(int32_t pid, int32_t tid, void* param);
uint32_t libcUnixNtoNeutrinoSchedGetCpuNum(void);
int32_t libcUnixNtoNeutrinoSchedSet(int32_t pid, int32_t tid, int32_t algorithm, void* param);
int32_t libcUnixNtoNeutrinoSchedSetR(int32_t pid, int32_t tid, int32_t algorithm, void* param);
int32_t libcUnixNtoNeutrinoSchedInfo(int32_t pid, int32_t algorithm, void* info);
int32_t libcUnixNtoNeutrinoSchedInfoR(int32_t pid, int32_t algorithm, void* info);
int32_t libcUnixNtoNeutrinoSchedYield(void);
int32_t libcUnixNtoNeutrinoSchedYieldR(void);
int32_t libcUnixNtoNeutrinoSchedCtl(int32_t cmd, void* data, uint64_t length);
int32_t libcUnixNtoNeutrinoSchedCtlR(int32_t cmd, void* data, uint64_t length);
int32_t libcUnixNtoNeutrinoSchedJobCreate(void* job);
int32_t libcUnixNtoNeutrinoSchedJobCreateR(void* job);
int32_t libcUnixNtoNeutrinoSchedJobDestroy(void* job);
int32_t libcUnixNtoNeutrinoSchedJobDestroyR(void* job);
int32_t libcUnixNtoNeutrinoSchedWaypoint(void* job, void* arg1New, void* max, void* old);
int32_t libcUnixNtoNeutrinoSchedWaypointR(void* job, void* arg1New, void* max, void* old);
int32_t libcUnixNtoNeutrinoTimerCreate(int32_t id, void* notify);
int32_t libcUnixNtoNeutrinoTimerCreateR(int32_t id, void* notify);
int32_t libcUnixNtoNeutrinoTimerDestroy(int32_t id);
int32_t libcUnixNtoNeutrinoTimerDestroyR(int32_t id);
int32_t libcUnixNtoNeutrinoTimerSettime(int32_t id, int32_t flags, void* itime, void* oitime);
int32_t libcUnixNtoNeutrinoTimerSettimeR(int32_t id, int32_t flags, void* itime, void* oitime);
int32_t libcUnixNtoNeutrinoTimerInfo(int32_t pid, int32_t id, int32_t flags, void* info);
int32_t libcUnixNtoNeutrinoTimerInfoR(int32_t pid, int32_t id, int32_t flags, void* info);
int32_t libcUnixNtoNeutrinoTimerAlarm(int32_t id, void* itime, void* otime);
int32_t libcUnixNtoNeutrinoTimerAlarmR(int32_t id, void* itime, void* otime);
int32_t libcUnixNtoNeutrinoTimerTimeout(int32_t id, int32_t flags, void* notify, void* ntime, void* otime);
int32_t libcUnixNtoNeutrinoTimerTimeoutR(int32_t id, int32_t flags, void* notify, void* ntime, void* otime);
int32_t libcUnixNtoNeutrinoSyncTypeCreate(uint32_t type, void* sync, void* attr);
int32_t libcUnixNtoNeutrinoSyncTypeCreateR(uint32_t type, void* sync, void* attr);
int32_t libcUnixNtoNeutrinoSyncDestroy(void* sync);
int32_t libcUnixNtoNeutrinoSyncDestroyR(void* sync);
int32_t libcUnixNtoNeutrinoSyncCtl(int32_t cmd, void* sync, void* data);
int32_t libcUnixNtoNeutrinoSyncCtlR(int32_t cmd, void* sync, void* data);
int32_t libcUnixNtoNeutrinoSyncMutexEvent(void* sync, void* event);
int32_t libcUnixNtoNeutrinoSyncMutexEventR(void* sync, void* event);
int32_t libcUnixNtoNeutrinoSyncMutexLock(void* sync);
int32_t libcUnixNtoNeutrinoSyncMutexLockR(void* sync);
int32_t libcUnixNtoNeutrinoSyncMutexUnlock(void* sync);
int32_t libcUnixNtoNeutrinoSyncMutexUnlockR(void* sync);
int32_t libcUnixNtoNeutrinoSyncMutexRevive(void* sync);
int32_t libcUnixNtoNeutrinoSyncMutexReviveR(void* sync);
int32_t libcUnixNtoNeutrinoSyncCondvarWait(void* sync, void* mutex);
int32_t libcUnixNtoNeutrinoSyncCondvarWaitR(void* sync, void* mutex);
int32_t libcUnixNtoNeutrinoSyncCondvarSignal(void* sync, int32_t all);
int32_t libcUnixNtoNeutrinoSyncCondvarSignalR(void* sync, int32_t all);
int32_t libcUnixNtoNeutrinoSyncSemPost(void* sync);
int32_t libcUnixNtoNeutrinoSyncSemPostR(void* sync);
int32_t libcUnixNtoNeutrinoSyncSemWait(void* sync, int32_t tryto);
int32_t libcUnixNtoNeutrinoSyncSemWaitR(void* sync, int32_t tryto);
int32_t libcUnixNtoNeutrinoClockTime(int32_t id, void* arg1New, void* old);
int32_t libcUnixNtoNeutrinoClockTimeR(int32_t id, void* arg1New, void* old);
int32_t libcUnixNtoNeutrinoClockAdjust(int32_t id, void* arg1New, void* old);
int32_t libcUnixNtoNeutrinoClockAdjustR(int32_t id, void* arg1New, void* old);
int32_t libcUnixNtoNeutrinoClockPeriod(int32_t id, void* arg1New, void* old, int32_t reserved);
int32_t libcUnixNtoNeutrinoClockPeriodR(int32_t id, void* arg1New, void* old, int32_t reserved);
int32_t libcUnixNtoNeutrinoClockId(int32_t pid, int32_t tid);
int32_t libcUnixNtoNeutrinoClockIdR(int32_t pid, int32_t tid);
int32_t libcUnixNtoNeutrinoInterruptMask(int32_t intr, int32_t id);
int32_t libcUnixNtoNeutrinoInterruptUnmask(int32_t intr, int32_t id);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_UNIX_NTO_NEUTRINO_UNIX_NTO_NEUTRINO_WRAPPER_H */
