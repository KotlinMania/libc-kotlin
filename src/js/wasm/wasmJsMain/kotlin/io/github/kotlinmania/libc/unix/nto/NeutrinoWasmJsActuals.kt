@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.nto

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.rustlang.core.Isize
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toIsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixNtoNeutrinoNapiAddon(): JsAny?

private val unixNtoNeutrinoNapiAddon: JsAny? = loadUnixNtoNeutrinoNapiAddon()

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoChannelCreate(p0)")
private external fun wasmLibcUnixNtoNeutrinoChannelCreate(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoChannelCreateR(p0)")
private external fun wasmLibcUnixNtoNeutrinoChannelCreateR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoChannelCreatePulsePool(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoChannelCreatePulsePool(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoChannelCreateExt(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoChannelCreateExt(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int, p4: String, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoChannelDestroy(p0)")
private external fun wasmLibcUnixNtoNeutrinoChannelDestroy(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoChannelDestroyR(p0)")
private external fun wasmLibcUnixNtoNeutrinoChannelDestroyR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoConnectAttach(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoConnectAttach(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoConnectAttachR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoConnectAttachR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoConnectDetach(p0)")
private external fun wasmLibcUnixNtoNeutrinoConnectDetach(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoConnectDetachR(p0)")
private external fun wasmLibcUnixNtoNeutrinoConnectDetachR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoConnectServerInfo(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoConnectServerInfo(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoConnectServerInfoR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoConnectServerInfoR(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoConnectClientInfoExtraArgs(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoConnectClientInfoExtraArgs(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoConnectClientInfoExtraArgsR(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoConnectClientInfoExtraArgsR(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoConnectClientInfo(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoConnectClientInfo(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoConnectClientInfoR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoConnectClientInfoR(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoConnectClientInfoExt(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoConnectClientInfoExt(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoClientInfoExtFree(p0)")
private external fun wasmLibcUnixNtoNeutrinoClientInfoExtFree(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoConnectClientInfoAble(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoConnectClientInfoAble(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoConnectFlags(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoConnectFlags(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoConnectFlagsR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoConnectFlagsR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoChannelConnectAttr(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoChannelConnectAttr(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSend(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSend(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendnc(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendnc(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendncR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendncR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendsv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendsv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendsvR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendsvR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendsvnc(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendsvnc(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendsvncR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendsvncR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvs(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvs(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvsR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvsR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvsnc(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvsnc(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvsncR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvsncR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendv(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvnc(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvnc(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgSendvncR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendvncR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceive(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceive(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceiveR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceiveR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceivev(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceivev(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceivevR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceivevR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceivePulse(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceivePulse(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceivePulseR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceivePulseR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceivePulsev(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceivePulsev(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReceivePulsevR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceivePulsevR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReply(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReply(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReplyR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReplyR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReplyv(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReplyv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReplyvR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReplyvR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgReadiov(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgReadiov(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgReadiovR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgReadiovR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgRead(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgRead(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReadR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReadR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReadv(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReadv(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgReadvR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgReadvR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgWrite(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgWrite(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgWriteR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgWriteR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgWritev(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgWritev(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgWritevR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgWritevR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgSendPulse(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendPulse(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgSendPulseR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendPulseR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgSendPulsePtr(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendPulsePtr(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgSendPulsePtrR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendPulsePtrR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgDeliverEvent(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgDeliverEvent(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgDeliverEventR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgDeliverEventR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgVerifyEvent(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgVerifyEvent(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgVerifyEventR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgVerifyEventR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgRegisterEvent(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgRegisterEvent(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgRegisterEventR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgRegisterEventR(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoMsgUnregisterEvent(p0)")
private external fun wasmLibcUnixNtoNeutrinoMsgUnregisterEvent(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoMsgUnregisterEventR(p0)")
private external fun wasmLibcUnixNtoNeutrinoMsgUnregisterEventR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgInfo(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgInfo(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgInfoR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgInfoR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoMsgKeyData(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoMsgKeyData(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoMsgKeyDataR(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoMsgKeyDataR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String, p5: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgError(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgError(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgErrorR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgErrorR(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoMsgCurrent(p0)")
private external fun wasmLibcUnixNtoNeutrinoMsgCurrent(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoMsgCurrentR(p0)")
private external fun wasmLibcUnixNtoNeutrinoMsgCurrentR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoMsgSendAsyncGbl(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendAsyncGbl(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoMsgSendAsync(p0)")
private external fun wasmLibcUnixNtoNeutrinoMsgSendAsync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoMsgReceiveAsyncGbl(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceiveAsyncGbl(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoMsgReceiveAsync(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoMsgReceiveAsync(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgPause(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgPause(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoMsgPauseR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoMsgPauseR(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoSignalKill(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoSignalKill(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoSignalKillR(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoSignalKillR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoSignalKillSigval(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoSignalKillSigval(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixNtoNeutrinoSignalKillSigvalR(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixNtoNeutrinoSignalKillSigvalR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSignalReturn(p0)")
private external fun wasmLibcUnixNtoNeutrinoSignalReturn(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSignalFault(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSignalFault(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoSignalAction(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoSignalAction(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoSignalActionR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoSignalActionR(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoSignalProcmask(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoSignalProcmask(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoSignalProcmaskR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoSignalProcmaskR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String, p4: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSignalSuspend(p0)")
private external fun wasmLibcUnixNtoNeutrinoSignalSuspend(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSignalSuspendR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSignalSuspendR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSignalWaitinfo(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSignalWaitinfo(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSignalWaitinfoR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSignalWaitinfoR(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSignalWaitinfoMask(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSignalWaitinfoMask(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSignalWaitinfoMaskR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSignalWaitinfoMaskR(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoThreadCreate(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoThreadCreate(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoThreadCreateR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoThreadCreateR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoThreadDestroy(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoThreadDestroy(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoThreadDestroyR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoThreadDestroyR(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoThreadDetach(p0)")
private external fun wasmLibcUnixNtoNeutrinoThreadDetach(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoThreadDetachR(p0)")
private external fun wasmLibcUnixNtoNeutrinoThreadDetachR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoThreadJoin(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoThreadJoin(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoThreadJoinR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoThreadJoinR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoThreadCancel(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoThreadCancel(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoThreadCancelR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoThreadCancelR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoThreadCtl(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoThreadCtl(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoThreadCtlR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoThreadCtlR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoThreadCtlExt(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoThreadCtlExt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoThreadCtlExtR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoThreadCtlExtR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptHookTrace(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptHookTrace(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptHookIdle(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptHookIdle(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptHookIdle2(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptHookIdle2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptHookOverdriveEvent(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptHookOverdriveEvent(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoInterruptAttachEvent(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoInterruptAttachEvent(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoInterruptAttachEventR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoInterruptAttachEventR(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoInterruptAttach(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoInterruptAttach(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoInterruptAttachR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoInterruptAttachR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoInterruptAttachArray(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoInterruptAttachArray(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoInterruptAttachArrayR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoInterruptAttachArrayR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int, p4: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoInterruptDetach(p0)")
private external fun wasmLibcUnixNtoNeutrinoInterruptDetach(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoInterruptDetachR(p0)")
private external fun wasmLibcUnixNtoNeutrinoInterruptDetachR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptWait(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptWait(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptWaitR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptWaitR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoInterruptCharacteristic(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoInterruptCharacteristic(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoInterruptCharacteristicR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoInterruptCharacteristicR(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSchedGet(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSchedGet(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSchedGetR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSchedGetR(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcUnixNtoNeutrinoSchedGetCpuNum()")
private external fun wasmLibcUnixNtoNeutrinoSchedGetCpuNum(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoSchedSet(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoSchedSet(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoSchedSetR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoSchedSetR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSchedInfo(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSchedInfo(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSchedInfoR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSchedInfoR(addon: JsAny?, p0: Int, p1: Int, p2: String): Int

@JsFun("(addon) => addon.libcUnixNtoNeutrinoSchedYield()")
private external fun wasmLibcUnixNtoNeutrinoSchedYield(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixNtoNeutrinoSchedYieldR()")
private external fun wasmLibcUnixNtoNeutrinoSchedYieldR(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSchedCtl(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSchedCtl(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSchedCtlR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSchedCtlR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSchedJobCreate(p0)")
private external fun wasmLibcUnixNtoNeutrinoSchedJobCreate(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSchedJobCreateR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSchedJobCreateR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSchedJobDestroy(p0)")
private external fun wasmLibcUnixNtoNeutrinoSchedJobDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSchedJobDestroyR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSchedJobDestroyR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoSchedWaypoint(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoSchedWaypoint(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoSchedWaypointR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoSchedWaypointR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoTimerCreate(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoTimerCreate(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoTimerCreateR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoTimerCreateR(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoTimerDestroy(p0)")
private external fun wasmLibcUnixNtoNeutrinoTimerDestroy(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoTimerDestroyR(p0)")
private external fun wasmLibcUnixNtoNeutrinoTimerDestroyR(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoTimerSettime(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoTimerSettime(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoTimerSettimeR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoTimerSettimeR(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoTimerInfo(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoTimerInfo(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoTimerInfoR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoTimerInfoR(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoTimerAlarm(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoTimerAlarm(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoTimerAlarmR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoTimerAlarmR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoTimerTimeout(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoTimerTimeout(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixNtoNeutrinoTimerTimeoutR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixNtoNeutrinoTimerTimeoutR(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSyncTypeCreate(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSyncTypeCreate(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSyncTypeCreateR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSyncTypeCreateR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncDestroy(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncDestroyR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncDestroyR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSyncCtl(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSyncCtl(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoSyncCtlR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoSyncCtlR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncMutexEvent(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexEvent(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncMutexEventR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexEventR(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncMutexLock(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexLock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncMutexLockR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexLockR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncMutexUnlock(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexUnlock(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncMutexUnlockR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexUnlockR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncMutexRevive(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexRevive(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncMutexReviveR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncMutexReviveR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncCondvarWait(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncCondvarWait(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncCondvarWaitR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncCondvarWaitR(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncCondvarSignal(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncCondvarSignal(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncCondvarSignalR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncCondvarSignalR(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncSemPost(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncSemPost(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixNtoNeutrinoSyncSemPostR(p0)")
private external fun wasmLibcUnixNtoNeutrinoSyncSemPostR(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncSemWait(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncSemWait(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoSyncSemWaitR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoSyncSemWaitR(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoClockTime(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoClockTime(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoClockTimeR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoClockTimeR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoClockAdjust(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoClockAdjust(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixNtoNeutrinoClockAdjustR(p0, p1, p2)")
private external fun wasmLibcUnixNtoNeutrinoClockAdjustR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoClockPeriod(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoClockPeriod(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixNtoNeutrinoClockPeriodR(p0, p1, p2, p3)")
private external fun wasmLibcUnixNtoNeutrinoClockPeriodR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoClockId(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoClockId(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoClockIdR(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoClockIdR(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptMask(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptMask(addon: JsAny?, p0: Int, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixNtoNeutrinoInterruptUnmask(p0, p1)")
private external fun wasmLibcUnixNtoNeutrinoInterruptUnmask(addon: JsAny?, p0: Int, p1: Int): Int

public actual fun channelCreate(flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoChannelCreate(unixNtoNeutrinoNapiAddon, flags.toInt()).toCInt()

public actual fun channelCreateR(flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoChannelCreateR(unixNtoNeutrinoNapiAddon, flags.toInt()).toCInt()

public actual fun channelCreatePulsePool(flags: CUint, config: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoChannelCreatePulsePool(unixNtoNeutrinoNapiAddon, flags.toInt(), config.rawAddress.toString()).toCInt()

public actual fun channelCreateExt(flags: CUint, mode: ModeT, bufsize: Usize, maxnumbuf: CUint, ev: ConstPtr, cred: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoChannelCreateExt(unixNtoNeutrinoNapiAddon, flags.toInt(), mode.toInt(), bufsize.toLong().toString(), maxnumbuf.toInt(), ev.rawAddress.toString(), cred.rawAddress.toString()).toCInt()

public actual fun channelDestroy(chid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoChannelDestroy(unixNtoNeutrinoNapiAddon, chid.toInt()).toCInt()

public actual fun channelDestroyR(chid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoChannelDestroyR(unixNtoNeutrinoNapiAddon, chid.toInt()).toCInt()

public actual fun connectAttach(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectAttach(unixNtoNeutrinoNapiAddon, nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()).toCInt()

public actual fun connectAttachR(nd: UInt, pid: PidT, chid: CInt, index: CUint, flags: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectAttachR(unixNtoNeutrinoNapiAddon, nd.toInt(), pid, chid.toInt(), index.toInt(), flags.toInt()).toCInt()

public actual fun connectDetach(coid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectDetach(unixNtoNeutrinoNapiAddon, coid.toInt()).toCInt()

public actual fun connectDetachR(coid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectDetachR(unixNtoNeutrinoNapiAddon, coid.toInt()).toCInt()

public actual fun connectServerInfo(pid: PidT, coid: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoConnectServerInfo(unixNtoNeutrinoNapiAddon, pid, coid.toInt(), info.rawAddress.toString()).toCInt()

public actual fun connectServerInfoR(pid: PidT, coid: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoConnectServerInfoR(unixNtoNeutrinoNapiAddon, pid, coid.toInt(), info.rawAddress.toString()).toCInt()

public actual fun connectClientInfoExtraArgs(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoConnectClientInfoExtraArgs(unixNtoNeutrinoNapiAddon, scoid.toInt(), infoPp.rawAddress.toString(), ngroups.toInt(), abilities.rawAddress.toString(), nable.toInt(), typeId.rawAddress.toString()).toCInt()

public actual fun connectClientInfoExtraArgsR(scoid: CInt, infoPp: MutPtr, ngroups: CInt, abilities: MutPtr, nable: CInt, typeId: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoConnectClientInfoExtraArgsR(unixNtoNeutrinoNapiAddon, scoid.toInt(), infoPp.rawAddress.toString(), ngroups.toInt(), abilities.rawAddress.toString(), nable.toInt(), typeId.rawAddress.toString()).toCInt()

public actual fun connectClientInfo(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectClientInfo(unixNtoNeutrinoNapiAddon, scoid.toInt(), info.rawAddress.toString(), ngroups.toInt()).toCInt()

public actual fun connectClientInfoR(scoid: CInt, info: MutPtr, ngroups: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectClientInfoR(unixNtoNeutrinoNapiAddon, scoid.toInt(), info.rawAddress.toString(), ngroups.toInt()).toCInt()

public actual fun connectClientInfoExt(scoid: CInt, infoPp: MutPtr, flags: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectClientInfoExt(unixNtoNeutrinoNapiAddon, scoid.toInt(), infoPp.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun clientInfoExtFree(infoPp: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoClientInfoExtFree(unixNtoNeutrinoNapiAddon, infoPp.rawAddress.toString()).toCInt()

public actual fun connectClientInfoAble(scoid: CInt, infoPp: MutPtr, flags: CInt, abilities: MutPtr, nable: CInt): CInt =
    wasmLibcUnixNtoNeutrinoConnectClientInfoAble(unixNtoNeutrinoNapiAddon, scoid.toInt(), infoPp.rawAddress.toString(), flags.toInt(), abilities.rawAddress.toString(), nable.toInt()).toCInt()

public actual fun connectFlags(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    wasmLibcUnixNtoNeutrinoConnectFlags(unixNtoNeutrinoNapiAddon, pid, coid.toInt(), mask.toInt(), bits.toInt()).toCInt()

public actual fun connectFlagsR(pid: PidT, coid: CInt, mask: CUint, bits: CUint): CInt =
    wasmLibcUnixNtoNeutrinoConnectFlagsR(unixNtoNeutrinoNapiAddon, pid, coid.toInt(), mask.toInt(), bits.toInt()).toCInt()

public actual fun channelConnectAttr(id: CUint, oldAttr: MutPtr, newAttr: MutPtr, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoChannelConnectAttr(unixNtoNeutrinoNapiAddon, id.toInt(), oldAttr.rawAddress.toString(), newAttr.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun msgSend(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSend(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendR(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendnc(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendncR(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendsv(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendsv(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendsvR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendsvR(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendsvnc(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendsvnc(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendsvncR(coid: CInt, smsg: ConstPtr, sbytes: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendsvncR(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendvs(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvs(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendvsR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvsR(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendvsnc(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvsnc(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendvsncR(coid: CInt, siov: ConstPtr, sparts: Usize, rmsg: MutPtr, rbytes: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvsncR(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), rmsg.rawAddress.toString(), rbytes.toLong().toString()).toLong().toCLong()

public actual fun msgSendv(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendv(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendvR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvR(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendvnc(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvnc(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgSendvncR(coid: CInt, siov: ConstPtr, sparts: Usize, riov: ConstPtr, rparts: Usize): CLong =
    wasmLibcUnixNtoNeutrinoMsgSendvncR(unixNtoNeutrinoNapiAddon, coid.toInt(), siov.rawAddress.toString(), sparts.toLong().toString(), riov.rawAddress.toString(), rparts.toLong().toString()).toLong().toCLong()

public actual fun msgReceive(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceive(unixNtoNeutrinoNapiAddon, chid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceiveR(chid: CInt, msg: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceiveR(unixNtoNeutrinoNapiAddon, chid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceivev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceivev(unixNtoNeutrinoNapiAddon, chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceivevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceivevR(unixNtoNeutrinoNapiAddon, chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceivePulse(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceivePulse(unixNtoNeutrinoNapiAddon, chid.toInt(), pulse.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceivePulseR(chid: CInt, pulse: MutPtr, bytes: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceivePulseR(unixNtoNeutrinoNapiAddon, chid.toInt(), pulse.rawAddress.toString(), bytes.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceivePulsev(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceivePulsev(unixNtoNeutrinoNapiAddon, chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReceivePulsevR(chid: CInt, iov: ConstPtr, parts: Usize, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceivePulsevR(unixNtoNeutrinoNapiAddon, chid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), info.rawAddress.toString()).toCInt()

public actual fun msgReply(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    wasmLibcUnixNtoNeutrinoMsgReply(unixNtoNeutrinoNapiAddon, rcvid.toInt(), status.toLong().toString(), msg.rawAddress.toString(), bytes.toLong().toString()).toCInt()

public actual fun msgReplyR(rcvid: CInt, status: CLong, msg: ConstPtr, bytes: Usize): CInt =
    wasmLibcUnixNtoNeutrinoMsgReplyR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), status.toLong().toString(), msg.rawAddress.toString(), bytes.toLong().toString()).toCInt()

public actual fun msgReplyv(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    wasmLibcUnixNtoNeutrinoMsgReplyv(unixNtoNeutrinoNapiAddon, rcvid.toInt(), status.toLong().toString(), iov.rawAddress.toString(), parts.toLong().toString()).toCInt()

public actual fun msgReplyvR(rcvid: CInt, status: CLong, iov: ConstPtr, parts: Usize): CInt =
    wasmLibcUnixNtoNeutrinoMsgReplyvR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), status.toLong().toString(), iov.rawAddress.toString(), parts.toLong().toString()).toCInt()

public actual fun msgReadiov(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    wasmLibcUnixNtoNeutrinoMsgReadiov(unixNtoNeutrinoNapiAddon, rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun msgReadiovR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize, flags: CInt): Isize =
    wasmLibcUnixNtoNeutrinoMsgReadiovR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString(), flags.toInt()).toLong().toIsize()

public actual fun msgRead(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgRead(unixNtoNeutrinoNapiAddon, rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgReadR(rcvid: CInt, msg: MutPtr, bytes: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgReadR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgReadv(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgReadv(unixNtoNeutrinoNapiAddon, rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgReadvR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgReadvR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgWrite(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgWrite(unixNtoNeutrinoNapiAddon, rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgWriteR(rcvid: CInt, msg: ConstPtr, bytes: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgWriteR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), msg.rawAddress.toString(), bytes.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgWritev(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgWritev(unixNtoNeutrinoNapiAddon, rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgWritevR(rcvid: CInt, iov: ConstPtr, parts: Usize, offset: Usize): Isize =
    wasmLibcUnixNtoNeutrinoMsgWritevR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), iov.rawAddress.toString(), parts.toLong().toString(), offset.toLong().toString()).toLong().toIsize()

public actual fun msgSendPulse(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgSendPulse(unixNtoNeutrinoNapiAddon, coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun msgSendPulseR(coid: CInt, priority: CInt, code: CInt, value: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgSendPulseR(unixNtoNeutrinoNapiAddon, coid.toInt(), priority.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun msgSendPulsePtr(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgSendPulsePtr(unixNtoNeutrinoNapiAddon, coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toString()).toCInt()

public actual fun msgSendPulsePtrR(coid: CInt, priority: CInt, code: CInt, value: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgSendPulsePtrR(unixNtoNeutrinoNapiAddon, coid.toInt(), priority.toInt(), code.toInt(), value.rawAddress.toString()).toCInt()

public actual fun msgDeliverEvent(rcvid: CInt, event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgDeliverEvent(unixNtoNeutrinoNapiAddon, rcvid.toInt(), event.rawAddress.toString()).toCInt()

public actual fun msgDeliverEventR(rcvid: CInt, event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgDeliverEventR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), event.rawAddress.toString()).toCInt()

public actual fun msgVerifyEvent(rcvid: CInt, event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgVerifyEvent(unixNtoNeutrinoNapiAddon, rcvid.toInt(), event.rawAddress.toString()).toCInt()

public actual fun msgVerifyEventR(rcvid: CInt, event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgVerifyEventR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), event.rawAddress.toString()).toCInt()

public actual fun msgRegisterEvent(event: MutPtr, coid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgRegisterEvent(unixNtoNeutrinoNapiAddon, event.rawAddress.toString(), coid.toInt()).toCInt()

public actual fun msgRegisterEventR(event: MutPtr, coid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgRegisterEventR(unixNtoNeutrinoNapiAddon, event.rawAddress.toString(), coid.toInt()).toCInt()

public actual fun msgUnregisterEvent(event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgUnregisterEvent(unixNtoNeutrinoNapiAddon, event.rawAddress.toString()).toCInt()

public actual fun msgUnregisterEventR(event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgUnregisterEventR(unixNtoNeutrinoNapiAddon, event.rawAddress.toString()).toCInt()

public actual fun msgInfo(rcvid: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgInfo(unixNtoNeutrinoNapiAddon, rcvid.toInt(), info.rawAddress.toString()).toCInt()

public actual fun msgInfoR(rcvid: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoMsgInfoR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), info.rawAddress.toString()).toCInt()

public actual fun msgKeyData(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgKeyData(unixNtoNeutrinoNapiAddon, rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress.toString(), iov.rawAddress.toString(), parts.toInt()).toCInt()

public actual fun msgKeyDataR(rcvid: CInt, oper: CInt, key: UInt, newkey: MutPtr, iov: ConstPtr, parts: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgKeyDataR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), oper.toInt(), key.toInt(), newkey.rawAddress.toString(), iov.rawAddress.toString(), parts.toInt()).toCInt()

public actual fun msgError(rcvid: CInt, err: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgError(unixNtoNeutrinoNapiAddon, rcvid.toInt(), err.toInt()).toCInt()

public actual fun msgErrorR(rcvid: CInt, err: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgErrorR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), err.toInt()).toCInt()

public actual fun msgCurrent(rcvid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgCurrent(unixNtoNeutrinoNapiAddon, rcvid.toInt()).toCInt()

public actual fun msgCurrentR(rcvid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgCurrentR(unixNtoNeutrinoNapiAddon, rcvid.toInt()).toCInt()

public actual fun msgSendAsyncGbl(coid: CInt, smsg: ConstPtr, sbytes: Usize, msgPrio: CUint): CInt =
    wasmLibcUnixNtoNeutrinoMsgSendAsyncGbl(unixNtoNeutrinoNapiAddon, coid.toInt(), smsg.rawAddress.toString(), sbytes.toLong().toString(), msgPrio.toInt()).toCInt()

public actual fun msgSendAsync(coid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgSendAsync(unixNtoNeutrinoNapiAddon, coid.toInt()).toCInt()

public actual fun msgReceiveAsyncGbl(chid: CInt, rmsg: MutPtr, rbytes: Usize, info: MutPtr, coid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceiveAsyncGbl(unixNtoNeutrinoNapiAddon, chid.toInt(), rmsg.rawAddress.toString(), rbytes.toLong().toString(), info.rawAddress.toString(), coid.toInt()).toCInt()

public actual fun msgReceiveAsync(chid: CInt, iov: ConstPtr, parts: CUint): CInt =
    wasmLibcUnixNtoNeutrinoMsgReceiveAsync(unixNtoNeutrinoNapiAddon, chid.toInt(), iov.rawAddress.toString(), parts.toInt()).toCInt()

public actual fun msgPause(rcvid: CInt, cookie: CUint): CInt =
    wasmLibcUnixNtoNeutrinoMsgPause(unixNtoNeutrinoNapiAddon, rcvid.toInt(), cookie.toInt()).toCInt()

public actual fun msgPauseR(rcvid: CInt, cookie: CUint): CInt =
    wasmLibcUnixNtoNeutrinoMsgPauseR(unixNtoNeutrinoNapiAddon, rcvid.toInt(), cookie.toInt()).toCInt()

public actual fun signalKill(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    wasmLibcUnixNtoNeutrinoSignalKill(unixNtoNeutrinoNapiAddon, nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun signalKillR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: CInt): CInt =
    wasmLibcUnixNtoNeutrinoSignalKillR(unixNtoNeutrinoNapiAddon, nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.toInt()).toCInt()

public actual fun signalKillSigval(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalKillSigval(unixNtoNeutrinoNapiAddon, nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toString()).toCInt()

public actual fun signalKillSigvalR(nd: UInt, pid: PidT, tid: CInt, signo: CInt, code: CInt, value: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalKillSigvalR(unixNtoNeutrinoNapiAddon, nd.toInt(), pid, tid.toInt(), signo.toInt(), code.toInt(), value.rawAddress.toString()).toCInt()

public actual fun signalReturn(info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalReturn(unixNtoNeutrinoNapiAddon, info.rawAddress.toString()).toCInt()

public actual fun signalFault(sigcode: CUint, regs: MutPtr, refaddr: Usize): CInt =
    wasmLibcUnixNtoNeutrinoSignalFault(unixNtoNeutrinoNapiAddon, sigcode.toInt(), regs.rawAddress.toString(), refaddr.toLong().toString()).toCInt()

public actual fun signalAction(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalAction(unixNtoNeutrinoNapiAddon, pid, sigstub.rawAddress.toString(), signo.toInt(), act.rawAddress.toString(), oact.rawAddress.toString()).toCInt()

public actual fun signalActionR(pid: PidT, sigstub: CFnPtr, signo: CInt, act: ConstPtr, oact: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalActionR(unixNtoNeutrinoNapiAddon, pid, sigstub.rawAddress.toString(), signo.toInt(), act.rawAddress.toString(), oact.rawAddress.toString()).toCInt()

public actual fun signalProcmask(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalProcmask(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun signalProcmaskR(pid: PidT, tid: CInt, how: CInt, set: ConstPtr, oldset: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalProcmaskR(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), how.toInt(), set.rawAddress.toString(), oldset.rawAddress.toString()).toCInt()

public actual fun signalSuspend(set: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalSuspend(unixNtoNeutrinoNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun signalSuspendR(set: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalSuspendR(unixNtoNeutrinoNapiAddon, set.rawAddress.toString()).toCInt()

public actual fun signalWaitinfo(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalWaitinfo(unixNtoNeutrinoNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun signalWaitinfoR(set: ConstPtr, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalWaitinfoR(unixNtoNeutrinoNapiAddon, set.rawAddress.toString(), info.rawAddress.toString()).toCInt()

public actual fun signalWaitinfoMask(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalWaitinfoMask(unixNtoNeutrinoNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), mask.rawAddress.toString()).toCInt()

public actual fun signalWaitinfoMaskR(set: ConstPtr, info: MutPtr, mask: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSignalWaitinfoMaskR(unixNtoNeutrinoNapiAddon, set.rawAddress.toString(), info.rawAddress.toString(), mask.rawAddress.toString()).toCInt()

public actual fun threadCreate(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCreate(unixNtoNeutrinoNapiAddon, pid, func.rawAddress.toString(), arg.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun threadCreateR(pid: PidT, func: CFnPtr, arg: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCreateR(unixNtoNeutrinoNapiAddon, pid, func.rawAddress.toString(), arg.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun threadDestroy(tid: CInt, priority: CInt, status: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadDestroy(unixNtoNeutrinoNapiAddon, tid.toInt(), priority.toInt(), status.rawAddress.toString()).toCInt()

public actual fun threadDestroyR(tid: CInt, priority: CInt, status: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadDestroyR(unixNtoNeutrinoNapiAddon, tid.toInt(), priority.toInt(), status.rawAddress.toString()).toCInt()

public actual fun threadDetach(tid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoThreadDetach(unixNtoNeutrinoNapiAddon, tid.toInt()).toCInt()

public actual fun threadDetachR(tid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoThreadDetachR(unixNtoNeutrinoNapiAddon, tid.toInt()).toCInt()

public actual fun threadJoin(tid: CInt, status: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadJoin(unixNtoNeutrinoNapiAddon, tid.toInt(), status.rawAddress.toString()).toCInt()

public actual fun threadJoinR(tid: CInt, status: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadJoinR(unixNtoNeutrinoNapiAddon, tid.toInt(), status.rawAddress.toString()).toCInt()

public actual fun threadCancel(tid: CInt, canstub: CFnPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCancel(unixNtoNeutrinoNapiAddon, tid.toInt(), canstub.rawAddress.toString()).toCInt()

public actual fun threadCancelR(tid: CInt, canstub: CFnPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCancelR(unixNtoNeutrinoNapiAddon, tid.toInt(), canstub.rawAddress.toString()).toCInt()

public actual fun threadCtl(cmd: CInt, data: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCtl(unixNtoNeutrinoNapiAddon, cmd.toInt(), data.rawAddress.toString()).toCInt()

public actual fun threadCtlR(cmd: CInt, data: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCtlR(unixNtoNeutrinoNapiAddon, cmd.toInt(), data.rawAddress.toString()).toCInt()

public actual fun threadCtlExt(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCtlExt(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), cmd.toInt(), data.rawAddress.toString()).toCInt()

public actual fun threadCtlExtR(pid: PidT, tid: CInt, cmd: CInt, data: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoThreadCtlExtR(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), cmd.toInt(), data.rawAddress.toString()).toCInt()

public actual fun interruptHookTrace(handler: CFnPtr?, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptHookTrace(unixNtoNeutrinoNapiAddon, (handler?.rawAddress ?: 0L).toString(), flags.toInt()).toCInt()

public actual fun interruptHookIdle(handler: CFnPtr?, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptHookIdle(unixNtoNeutrinoNapiAddon, (handler?.rawAddress ?: 0L).toString(), flags.toInt()).toCInt()

public actual fun interruptHookIdle2(handler: CFnPtr?, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptHookIdle2(unixNtoNeutrinoNapiAddon, (handler?.rawAddress ?: 0L).toString(), flags.toInt()).toCInt()

public actual fun interruptHookOverdriveEvent(event: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptHookOverdriveEvent(unixNtoNeutrinoNapiAddon, event.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun interruptAttachEvent(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptAttachEvent(unixNtoNeutrinoNapiAddon, intr.toInt(), event.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun interruptAttachEventR(intr: CInt, event: ConstPtr, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptAttachEventR(unixNtoNeutrinoNapiAddon, intr.toInt(), event.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun interruptAttach(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptAttach(unixNtoNeutrinoNapiAddon, intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()).toCInt()

public actual fun interruptAttachR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptAttachR(unixNtoNeutrinoNapiAddon, intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()).toCInt()

public actual fun interruptAttachArray(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptAttachArray(unixNtoNeutrinoNapiAddon, intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()).toCInt()

public actual fun interruptAttachArrayR(intr: CInt, handler: CFnPtr?, area: ConstPtr, size: CInt, flags: CUint): CInt =
    wasmLibcUnixNtoNeutrinoInterruptAttachArrayR(unixNtoNeutrinoNapiAddon, intr.toInt(), (handler?.rawAddress ?: 0L).toString(), area.rawAddress.toString(), size.toInt(), flags.toInt()).toCInt()

public actual fun interruptDetach(id: CInt): CInt =
    wasmLibcUnixNtoNeutrinoInterruptDetach(unixNtoNeutrinoNapiAddon, id.toInt()).toCInt()

public actual fun interruptDetachR(id: CInt): CInt =
    wasmLibcUnixNtoNeutrinoInterruptDetachR(unixNtoNeutrinoNapiAddon, id.toInt()).toCInt()

public actual fun interruptWait(flags: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoInterruptWait(unixNtoNeutrinoNapiAddon, flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun interruptWaitR(flags: CInt, timeout: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoInterruptWaitR(unixNtoNeutrinoNapiAddon, flags.toInt(), timeout.rawAddress.toString()).toCInt()

public actual fun interruptCharacteristic(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoInterruptCharacteristic(unixNtoNeutrinoNapiAddon, type.toInt(), id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun interruptCharacteristicR(type: CInt, id: CInt, new: MutPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoInterruptCharacteristicR(unixNtoNeutrinoNapiAddon, type.toInt(), id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun schedGet(pid: PidT, tid: CInt, param: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedGet(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedGetR(pid: PidT, tid: CInt, param: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedGetR(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedGetCpuNum(): CUint =
    wasmLibcUnixNtoNeutrinoSchedGetCpuNum(unixNtoNeutrinoNapiAddon).toCUint()

public actual fun schedSet(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedSet(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedSetR(pid: PidT, tid: CInt, algorithm: CInt, param: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedSetR(unixNtoNeutrinoNapiAddon, pid, tid.toInt(), algorithm.toInt(), param.rawAddress.toString()).toCInt()

public actual fun schedInfo(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedInfo(unixNtoNeutrinoNapiAddon, pid, algorithm.toInt(), info.rawAddress.toString()).toCInt()

public actual fun schedInfoR(pid: PidT, algorithm: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedInfoR(unixNtoNeutrinoNapiAddon, pid, algorithm.toInt(), info.rawAddress.toString()).toCInt()

public actual fun schedYield(): CInt =
    wasmLibcUnixNtoNeutrinoSchedYield(unixNtoNeutrinoNapiAddon).toCInt()

public actual fun schedYieldR(): CInt =
    wasmLibcUnixNtoNeutrinoSchedYieldR(unixNtoNeutrinoNapiAddon).toCInt()

public actual fun schedCtl(cmd: CInt, data: MutPtr, length: Usize): CInt =
    wasmLibcUnixNtoNeutrinoSchedCtl(unixNtoNeutrinoNapiAddon, cmd.toInt(), data.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun schedCtlR(cmd: CInt, data: MutPtr, length: Usize): CInt =
    wasmLibcUnixNtoNeutrinoSchedCtlR(unixNtoNeutrinoNapiAddon, cmd.toInt(), data.rawAddress.toString(), length.toLong().toString()).toCInt()

public actual fun schedJobCreate(job: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedJobCreate(unixNtoNeutrinoNapiAddon, job.rawAddress.toString()).toCInt()

public actual fun schedJobCreateR(job: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedJobCreateR(unixNtoNeutrinoNapiAddon, job.rawAddress.toString()).toCInt()

public actual fun schedJobDestroy(job: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedJobDestroy(unixNtoNeutrinoNapiAddon, job.rawAddress.toString()).toCInt()

public actual fun schedJobDestroyR(job: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedJobDestroyR(unixNtoNeutrinoNapiAddon, job.rawAddress.toString()).toCInt()

public actual fun schedWaypoint(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedWaypoint(unixNtoNeutrinoNapiAddon, job.rawAddress.toString(), new.rawAddress.toString(), max.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun schedWaypointR(job: MutPtr, new: ConstPtr, max: ConstPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSchedWaypointR(unixNtoNeutrinoNapiAddon, job.rawAddress.toString(), new.rawAddress.toString(), max.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun timerCreate(id: ClockidT, notify: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerCreate(unixNtoNeutrinoNapiAddon, id.toInt(), notify.rawAddress.toString()).toCInt()

public actual fun timerCreateR(id: ClockidT, notify: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerCreateR(unixNtoNeutrinoNapiAddon, id.toInt(), notify.rawAddress.toString()).toCInt()

public actual fun timerDestroy(id: TimerT): CInt =
    wasmLibcUnixNtoNeutrinoTimerDestroy(unixNtoNeutrinoNapiAddon, id.toInt()).toCInt()

public actual fun timerDestroyR(id: TimerT): CInt =
    wasmLibcUnixNtoNeutrinoTimerDestroyR(unixNtoNeutrinoNapiAddon, id.toInt()).toCInt()

public actual fun timerSettime(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerSettime(unixNtoNeutrinoNapiAddon, id.toInt(), flags.toInt(), itime.rawAddress.toString(), oitime.rawAddress.toString()).toCInt()

public actual fun timerSettimeR(id: TimerT, flags: CInt, itime: ConstPtr, oitime: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerSettimeR(unixNtoNeutrinoNapiAddon, id.toInt(), flags.toInt(), itime.rawAddress.toString(), oitime.rawAddress.toString()).toCInt()

public actual fun timerInfo(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerInfo(unixNtoNeutrinoNapiAddon, pid, id.toInt(), flags.toInt(), info.rawAddress.toString()).toCInt()

public actual fun timerInfoR(pid: PidT, id: TimerT, flags: CInt, info: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerInfoR(unixNtoNeutrinoNapiAddon, pid, id.toInt(), flags.toInt(), info.rawAddress.toString()).toCInt()

public actual fun timerAlarm(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerAlarm(unixNtoNeutrinoNapiAddon, id.toInt(), itime.rawAddress.toString(), otime.rawAddress.toString()).toCInt()

public actual fun timerAlarmR(id: ClockidT, itime: ConstPtr, otime: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerAlarmR(unixNtoNeutrinoNapiAddon, id.toInt(), itime.rawAddress.toString(), otime.rawAddress.toString()).toCInt()

public actual fun timerTimeout(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerTimeout(unixNtoNeutrinoNapiAddon, id.toInt(), flags.toInt(), notify.rawAddress.toString(), ntime.rawAddress.toString(), otime.rawAddress.toString()).toCInt()

public actual fun timerTimeoutR(id: ClockidT, flags: CInt, notify: ConstPtr, ntime: ConstPtr, otime: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoTimerTimeoutR(unixNtoNeutrinoNapiAddon, id.toInt(), flags.toInt(), notify.rawAddress.toString(), ntime.rawAddress.toString(), otime.rawAddress.toString()).toCInt()

public actual fun syncTypeCreate(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncTypeCreate(unixNtoNeutrinoNapiAddon, type.toInt(), sync.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun syncTypeCreateR(type: CUint, sync: MutPtr, attr: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncTypeCreateR(unixNtoNeutrinoNapiAddon, type.toInt(), sync.rawAddress.toString(), attr.rawAddress.toString()).toCInt()

public actual fun syncDestroy(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncDestroy(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncDestroyR(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncDestroyR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncCtl(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncCtl(unixNtoNeutrinoNapiAddon, cmd.toInt(), sync.rawAddress.toString(), data.rawAddress.toString()).toCInt()

public actual fun syncCtlR(cmd: CInt, sync: MutPtr, data: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncCtlR(unixNtoNeutrinoNapiAddon, cmd.toInt(), sync.rawAddress.toString(), data.rawAddress.toString()).toCInt()

public actual fun syncMutexEvent(sync: MutPtr, event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexEvent(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), event.rawAddress.toString()).toCInt()

public actual fun syncMutexEventR(sync: MutPtr, event: ConstPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexEventR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), event.rawAddress.toString()).toCInt()

public actual fun syncMutexLock(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexLock(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncMutexLockR(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexLockR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncMutexUnlock(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexUnlock(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncMutexUnlockR(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexUnlockR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncMutexRevive(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexRevive(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncMutexReviveR(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncMutexReviveR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncCondvarWait(sync: MutPtr, mutex: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncCondvarWait(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), mutex.rawAddress.toString()).toCInt()

public actual fun syncCondvarWaitR(sync: MutPtr, mutex: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncCondvarWaitR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), mutex.rawAddress.toString()).toCInt()

public actual fun syncCondvarSignal(sync: MutPtr, all: CInt): CInt =
    wasmLibcUnixNtoNeutrinoSyncCondvarSignal(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), all.toInt()).toCInt()

public actual fun syncCondvarSignalR(sync: MutPtr, all: CInt): CInt =
    wasmLibcUnixNtoNeutrinoSyncCondvarSignalR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), all.toInt()).toCInt()

public actual fun syncSemPost(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncSemPost(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncSemPostR(sync: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoSyncSemPostR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString()).toCInt()

public actual fun syncSemWait(sync: MutPtr, tryto: CInt): CInt =
    wasmLibcUnixNtoNeutrinoSyncSemWait(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), tryto.toInt()).toCInt()

public actual fun syncSemWaitR(sync: MutPtr, tryto: CInt): CInt =
    wasmLibcUnixNtoNeutrinoSyncSemWaitR(unixNtoNeutrinoNapiAddon, sync.rawAddress.toString(), tryto.toInt()).toCInt()

public actual fun clockTime(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoClockTime(unixNtoNeutrinoNapiAddon, id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun clockTimeR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoClockTimeR(unixNtoNeutrinoNapiAddon, id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun clockAdjust(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoClockAdjust(unixNtoNeutrinoNapiAddon, id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun clockAdjustR(id: ClockidT, new: ConstPtr, old: MutPtr): CInt =
    wasmLibcUnixNtoNeutrinoClockAdjustR(unixNtoNeutrinoNapiAddon, id.toInt(), new.rawAddress.toString(), old.rawAddress.toString()).toCInt()

public actual fun clockPeriod(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    wasmLibcUnixNtoNeutrinoClockPeriod(unixNtoNeutrinoNapiAddon, id.toInt(), new.rawAddress.toString(), old.rawAddress.toString(), reserved.toInt()).toCInt()

public actual fun clockPeriodR(id: ClockidT, new: ConstPtr, old: MutPtr, reserved: CInt): CInt =
    wasmLibcUnixNtoNeutrinoClockPeriodR(unixNtoNeutrinoNapiAddon, id.toInt(), new.rawAddress.toString(), old.rawAddress.toString(), reserved.toInt()).toCInt()

public actual fun clockId(pid: PidT, tid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoClockId(unixNtoNeutrinoNapiAddon, pid, tid.toInt()).toCInt()

public actual fun clockIdR(pid: PidT, tid: CInt): CInt =
    wasmLibcUnixNtoNeutrinoClockIdR(unixNtoNeutrinoNapiAddon, pid, tid.toInt()).toCInt()

public actual fun interruptMask(intr: CInt, id: CInt): CInt =
    wasmLibcUnixNtoNeutrinoInterruptMask(unixNtoNeutrinoNapiAddon, intr.toInt(), id.toInt()).toCInt()

public actual fun interruptUnmask(intr: CInt, id: CInt): CInt =
    wasmLibcUnixNtoNeutrinoInterruptUnmask(unixNtoNeutrinoNapiAddon, intr.toInt(), id.toInt()).toCInt()
