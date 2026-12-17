@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike.linux.musl.b64.wasm32.wali

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon(): JsAny?

private val unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon: JsAny? = loadUnixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon()

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRead(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRead(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWrite(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWrite(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysOpen(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysOpen(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClose(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClose(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStat(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStat(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstat(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstat(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLstat(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLstat(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPoll(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPoll(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLseek(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLseek(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMmap(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMmap(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMprotect(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMprotect(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMunmap(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMunmap(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysBrk(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysBrk(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigaction(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigaction(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigprocmask(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigprocmask(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigreturn(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigreturn(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysIoctl(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysIoctl(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPread64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPread64(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPwrite64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPwrite64(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadv(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadv(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWritev(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWritev(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccess(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccess(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPipe(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPipe(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSelect(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSelect(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSchedYield()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSchedYield(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMremap(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMremap(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMsync(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMsync(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMadvise(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMadvise(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup2(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup2(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysNanosleep(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysNanosleep(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAlarm(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAlarm(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetitimer(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpid(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSocket(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSocket(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysConnect(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysConnect(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccept(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccept(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSendto(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSendto(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRecvfrom(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRecvfrom(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSendmsg(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRecvmsg(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysShutdown(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysShutdown(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysBind(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysBind(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysListen(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysListen(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsockname(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsockname(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpeername(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpeername(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSocketpair(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSocketpair(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsockopt(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsockopt(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFork()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFork(addon: JsAny?): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExecve(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExecve(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExit(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExit(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWait4(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysKill(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysKill(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUname(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUname(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFcntl(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFcntl(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFlock(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFlock(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFsync(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFsync(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFdatasync(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFdatasync(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFtruncate(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFtruncate(addon: JsAny?, p0: Int, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetdents(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetdents(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetcwd(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetcwd(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChdir(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChdir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchdir(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchdir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRename(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRename(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMkdir(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMkdir(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRmdir(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRmdir(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLink(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLink(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUnlink(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUnlink(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSymlink(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSymlink(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadlink(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadlink(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChmod(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChmod(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchmod(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchmod(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChown(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChown(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchown(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchown(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUmask(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUmask(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrlimit(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrusage(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrusage(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSysinfo(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSysinfo(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetuid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetuid(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetgid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetgid(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetuid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetuid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetgid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetgid(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGeteuid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGeteuid(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetegid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetegid(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetpgid(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetpgid(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetppid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetppid(addon: JsAny?): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetsid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetsid(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetreuid(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetreuid(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetregid(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetregid(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetgroups(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetgroups(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetgroups(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetgroups(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetresuid(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetresgid(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpgid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpgid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsid(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsid(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigpending(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigpending(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigsuspend(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigsuspend(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSigaltstack(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSigaltstack(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUtime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUtime(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStatfs(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStatfs(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstatfs(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstatfs(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPrctl(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPrctl(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetrlimit(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetrlimit(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChroot(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChroot(addon: JsAny?, p0: Int): String

@JsFun("(addon) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGettid()")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGettid(addon: JsAny?): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysTkill(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysTkill(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFutex(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFutex(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSchedGetaffinity(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSchedGetaffinity(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetdents64(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetdents64(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetTidAddress(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetTidAddress(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockGettime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockGettime(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockGetres(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockGetres(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockNanosleep(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockNanosleep(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExitGroup(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExitGroup(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollCtl(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollCtl(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysOpenat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysOpenat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMkdirat(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMkdirat(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchownat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchownat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstatat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstatat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUnlinkat(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUnlinkat(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLinkat(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLinkat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSymlinkat(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSymlinkat(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadlinkat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadlinkat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchmodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchmodat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFaccessat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFaccessat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPselect6(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPselect6(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPpoll(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPpoll(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUtimensat(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollPwait(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollPwait(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int, p5: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEventfd(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEventfd(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccept4(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccept4(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEventfd2(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEventfd2(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollCreate1(p0)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollCreate1(addon: JsAny?, p0: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup3(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup3(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPipe2(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPipe2(addon: JsAny?, p0: Int, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPrlimit64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPrlimit64(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRenameat2(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRenameat2(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrandom(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrandom(addon: JsAny?, p0: Int, p1: Int, p2: Int): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStatx(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStatx(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int, p4: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFaccessat2(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFaccessat2(addon: JsAny?, p0: Int, p1: Int, p2: Int, p3: Int): String

public actual fun syscallSysRead(a1: Int, a2: Int, a3: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRead(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt()).toLong().toCLong()

public actual fun syscallSysWrite(a1: Int, a2: Int, a3: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWrite(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt()).toLong().toCLong()

public actual fun syscallSysOpen(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysOpen(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysClose(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClose(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysStat(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysFstat(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysLstat(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLstat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysPoll(a1: Int, a2: UInt, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPoll(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3).toLong().toCLong()

public actual fun syscallSysLseek(a1: Int, a2: Long, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLseek(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toString(), a3).toLong().toCLong()

public actual fun syscallSysMmap(a1: Int, a2: UInt, a3: Int, a4: Int, a5: Int, a6: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMmap(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3, a4, a5, a6.toString()).toLong().toCLong()

public actual fun syscallSysMprotect(a1: Int, a2: UInt, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMprotect(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3).toLong().toCLong()

public actual fun syscallSysMunmap(a1: Int, a2: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMunmap(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt()).toLong().toCLong()

public actual fun syscallSysBrk(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysBrk(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysRtSigaction(a1: Int, a2: Int, a3: Int, a4: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigaction(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4.toInt()).toLong().toCLong()

public actual fun syscallSysRtSigprocmask(a1: Int, a2: Int, a3: Int, a4: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigprocmask(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4.toInt()).toLong().toCLong()

public actual fun syscallSysRtSigreturn(a1: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigreturn(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1.toString()).toLong().toCLong()

public actual fun syscallSysIoctl(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysIoctl(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysPread64(a1: Int, a2: Int, a3: UInt, a4: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPread64(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt(), a4.toString()).toLong().toCLong()

public actual fun syscallSysPwrite64(a1: Int, a2: Int, a3: UInt, a4: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPwrite64(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt(), a4.toString()).toLong().toCLong()

public actual fun syscallSysReadv(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadv(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysWritev(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWritev(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysAccess(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccess(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysPipe(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPipe(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysSelect(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSelect(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5).toLong().toCLong()

public actual fun syscallSysSchedYield(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSchedYield(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysMremap(a1: Int, a2: UInt, a3: UInt, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMremap(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3.toInt(), a4, a5).toLong().toCLong()

public actual fun syscallSysMsync(a1: Int, a2: UInt, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMsync(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3).toLong().toCLong()

public actual fun syscallSysMadvise(a1: Int, a2: UInt, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMadvise(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3).toLong().toCLong()

public actual fun syscallSysDup(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysDup2(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup2(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysNanosleep(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysNanosleep(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysAlarm(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAlarm(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysSetitimer(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetitimer(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysGetpid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysSocket(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSocket(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysConnect(a1: Int, a2: Int, a3: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysConnect(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt()).toLong().toCLong()

public actual fun syscallSysAccept(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccept(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysSendto(a1: Int, a2: Int, a3: UInt, a4: Int, a5: Int, a6: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSendto(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt(), a4, a5, a6.toInt()).toLong().toCLong()

public actual fun syscallSysRecvfrom(a1: Int, a2: Int, a3: UInt, a4: Int, a5: Int, a6: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRecvfrom(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt(), a4, a5, a6).toLong().toCLong()

public actual fun syscallSysSendmsg(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSendmsg(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysRecvmsg(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRecvmsg(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysShutdown(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysShutdown(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysBind(a1: Int, a2: Int, a3: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysBind(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt()).toLong().toCLong()

public actual fun syscallSysListen(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysListen(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysGetsockname(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsockname(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysGetpeername(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpeername(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysSocketpair(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSocketpair(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysSetsockopt(a1: Int, a2: Int, a3: Int, a4: Int, a5: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetsockopt(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5.toInt()).toLong().toCLong()

public actual fun syscallSysGetsockopt(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsockopt(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5).toLong().toCLong()

public actual fun syscallSysFork(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFork(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysExecve(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExecve(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysExit(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExit(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysWait4(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysWait4(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysKill(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysKill(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysUname(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUname(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysFcntl(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFcntl(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysFlock(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFlock(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysFsync(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFsync(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysFdatasync(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFdatasync(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysFtruncate(a1: Int, a2: Long): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFtruncate(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toString()).toLong().toCLong()

public actual fun syscallSysGetdents(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetdents(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysGetcwd(a1: Int, a2: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetcwd(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt()).toLong().toCLong()

public actual fun syscallSysChdir(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChdir(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysFchdir(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchdir(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysRename(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRename(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysMkdir(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMkdir(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysRmdir(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRmdir(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysLink(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLink(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysUnlink(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUnlink(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysSymlink(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSymlink(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysReadlink(a1: Int, a2: Int, a3: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadlink(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3.toInt()).toLong().toCLong()

public actual fun syscallSysChmod(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChmod(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysFchmod(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchmod(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysChown(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChown(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysFchown(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchown(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysUmask(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUmask(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysGetrlimit(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrlimit(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysGetrusage(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrusage(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysSysinfo(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSysinfo(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysGetuid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetuid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysGetgid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetgid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysSetuid(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetuid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysSetgid(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetgid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysGeteuid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGeteuid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysGetegid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetegid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysSetpgid(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetpgid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysGetppid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetppid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysSetsid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetsid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysSetreuid(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetreuid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysSetregid(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetregid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysGetgroups(a1: UInt, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetgroups(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1.toInt(), a2).toLong().toCLong()

public actual fun syscallSysSetgroups(a1: UInt, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetgroups(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1.toInt(), a2).toLong().toCLong()

public actual fun syscallSysSetresuid(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetresuid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysSetresgid(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetresgid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysGetpgid(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetpgid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysGetsid(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetsid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysRtSigpending(a1: Int, a2: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigpending(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt()).toLong().toCLong()

public actual fun syscallSysRtSigsuspend(a1: Int, a2: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRtSigsuspend(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt()).toLong().toCLong()

public actual fun syscallSysSigaltstack(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSigaltstack(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysUtime(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUtime(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysStatfs(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStatfs(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysFstatfs(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstatfs(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysPrctl(a1: Int, a2: ULong, a3: ULong, a4: ULong, a5: ULong): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPrctl(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toLong().toString(), a3.toLong().toString(), a4.toLong().toString(), a5.toLong().toString()).toLong().toCLong()

public actual fun syscallSysSetrlimit(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetrlimit(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysChroot(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysChroot(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysGettid(): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGettid(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon).toLong().toCLong()

public actual fun syscallSysTkill(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysTkill(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysFutex(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFutex(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5, a6).toLong().toCLong()

public actual fun syscallSysSchedGetaffinity(a1: Int, a2: UInt, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSchedGetaffinity(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3).toLong().toCLong()

public actual fun syscallSysGetdents64(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetdents64(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysSetTidAddress(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSetTidAddress(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysFadvise(a1: Int, a2: Long, a3: Long, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFadvise(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toString(), a3.toString(), a4).toLong().toCLong()

public actual fun syscallSysClockGettime(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockGettime(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysClockGetres(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockGetres(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysClockNanosleep(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysClockNanosleep(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysExitGroup(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysExitGroup(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysEpollCtl(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollCtl(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysOpenat(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysOpenat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysMkdirat(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysMkdirat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysFchownat(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchownat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5).toLong().toCLong()

public actual fun syscallSysFstatat(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFstatat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysUnlinkat(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUnlinkat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysLinkat(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysLinkat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5).toLong().toCLong()

public actual fun syscallSysSymlinkat(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysSymlinkat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysReadlinkat(a1: Int, a2: Int, a3: Int, a4: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysReadlinkat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4.toInt()).toLong().toCLong()

public actual fun syscallSysFchmodat(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFchmodat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysFaccessat(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFaccessat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysPselect6(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPselect6(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5, a6).toLong().toCLong()

public actual fun syscallSysPpoll(a1: Int, a2: UInt, a3: Int, a4: Int, a5: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPpoll(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3, a4, a5.toInt()).toLong().toCLong()

public actual fun syscallSysUtimensat(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysUtimensat(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysEpollPwait(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: UInt): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollPwait(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5, a6.toInt()).toLong().toCLong()

public actual fun syscallSysEventfd(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEventfd(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysAccept4(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysAccept4(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysEventfd2(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEventfd2(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysEpollCreate1(a1: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysEpollCreate1(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1).toLong().toCLong()

public actual fun syscallSysDup3(a1: Int, a2: Int, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysDup3(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3).toLong().toCLong()

public actual fun syscallSysPipe2(a1: Int, a2: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPipe2(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2).toLong().toCLong()

public actual fun syscallSysPrlimit64(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysPrlimit64(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()

public actual fun syscallSysRenameat2(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysRenameat2(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5).toLong().toCLong()

public actual fun syscallSysGetrandom(a1: Int, a2: UInt, a3: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysGetrandom(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2.toInt(), a3).toLong().toCLong()

public actual fun syscallSysStatx(a1: Int, a2: Int, a3: Int, a4: Int, a5: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysStatx(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4, a5).toLong().toCLong()

public actual fun syscallSysFaccessat2(a1: Int, a2: Int, a3: Int, a4: Int): CLong =
    wasmLibcUnixLinuxlikeLinuxMuslB64Wasm32WaliSyscallSysFaccessat2(unixLinuxlikeLinuxMuslB64Wasm32WaliNapiAddon, a1, a2, a3, a4).toLong().toCLong()
