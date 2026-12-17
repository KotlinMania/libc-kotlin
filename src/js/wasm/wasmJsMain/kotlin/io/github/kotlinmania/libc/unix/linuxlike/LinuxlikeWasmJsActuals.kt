@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.unix.linuxlike

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.IntptrT
import io.github.kotlinmania.libc.unix.LocaleT
import io.github.kotlinmania.libc.unix.PidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.Off64T
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.DevT
import io.github.kotlinmania.libc.unix.linuxlike.linux.IdtypeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.Ioctl
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.constptr.offset
import io.github.kotlinmania.rustlang.core.toIsize
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadUnixLinuxlikeNapiAddon(): JsAny?

private val unixLinuxlikeNapiAddon: JsAny? = loadUnixLinuxlikeNapiAddon()

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeIoctl(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeIoctl(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLibcCurrentSigrtmax()")
private external fun wasmLibcUnixLinuxlikeLibcCurrentSigrtmax(addon: JsAny?): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeLibcCurrentSigrtmin()")
private external fun wasmLibcUnixLinuxlikeLibcCurrentSigrtmin(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeSemDestroy(p0)")
private external fun wasmLibcUnixLinuxlikeSemDestroy(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeSemInit(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeSemInit(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeFdatasync(p0)")
private external fun wasmLibcUnixLinuxlikeFdatasync(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeMincore(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeMincore(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeClockGetres(p0, p1)")
private external fun wasmLibcUnixLinuxlikeClockGetres(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeClockGettime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeClockGettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeClockSettime(p0, p1)")
private external fun wasmLibcUnixLinuxlikeClockSettime(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeClockGetcpuclockid(p0, p1)")
private external fun wasmLibcUnixLinuxlikeClockGetcpuclockid(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeGetitimer(p0, p1)")
private external fun wasmLibcUnixLinuxlikeGetitimer(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeSetitimer(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeSetitimer(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeDirfd(p0)")
private external fun wasmLibcUnixLinuxlikeDirfd(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeMemalign(p0, p1)")
private external fun wasmLibcUnixLinuxlikeMemalign(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeSetgroups(p0, p1)")
private external fun wasmLibcUnixLinuxlikeSetgroups(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikePipe2(p0, p1)")
private external fun wasmLibcUnixLinuxlikePipe2(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeStatfs(p0, p1)")
private external fun wasmLibcUnixLinuxlikeStatfs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeFstatfs(p0, p1)")
private external fun wasmLibcUnixLinuxlikeFstatfs(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeMemrchr(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeMemrchr(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikePosixFadvise(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikePosixFadvise(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeFutimens(p0, p1)")
private external fun wasmLibcUnixLinuxlikeFutimens(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeUtimensat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeUtimensat(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeDuplocale(p0)")
private external fun wasmLibcUnixLinuxlikeDuplocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeFreelocale(p0)")
private external fun wasmLibcUnixLinuxlikeFreelocale(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeNewlocale(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeNewlocale(addon: JsAny?, p0: Int, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeUselocale(p0)")
private external fun wasmLibcUnixLinuxlikeUselocale(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeMknodat(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeMknodat(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikePtsnameR(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikePtsnameR(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeClearenv()")
private external fun wasmLibcUnixLinuxlikeClearenv(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeWaitid(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeWaitid(addon: JsAny?, p0: Int, p1: Int, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeGetresuid(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeGetresuid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeGetresgid(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeGetresgid(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeAcct(p0)")
private external fun wasmLibcUnixLinuxlikeAcct(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeBrk(p0)")
private external fun wasmLibcUnixLinuxlikeBrk(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeSbrk(p0)")
private external fun wasmLibcUnixLinuxlikeSbrk(addon: JsAny?, p0: String): String

@JsFun("(addon) => addon.libcUnixLinuxlikeVfork()")
private external fun wasmLibcUnixLinuxlikeVfork(addon: JsAny?): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeSetresgid(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeSetresgid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeSetresuid(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeSetresuid(addon: JsAny?, p0: Int, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeWait4(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeWait4(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeLoginTty(p0)")
private external fun wasmLibcUnixLinuxlikeLoginTty(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeExecvpe(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeExecvpe(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeFexecve(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeFexecve(addon: JsAny?, p0: Int, p1: String, p2: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeGetifaddrs(p0)")
private external fun wasmLibcUnixLinuxlikeGetifaddrs(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeFreeifaddrs(p0)")
private external fun wasmLibcUnixLinuxlikeFreeifaddrs(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeBind(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeBind(addon: JsAny?, p0: Int, p1: String, p2: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeWritev(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeWritev(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeReadv(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeReadv(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeSendmsg(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeSendmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeRecvmsg(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeRecvmsg(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeUname(p0)")
private external fun wasmLibcUnixLinuxlikeUname(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeStrchrnul(p0, p1)")
private external fun wasmLibcUnixLinuxlikeStrchrnul(addon: JsAny?, p0: String, p1: Int): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeStrftime(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeStrftime(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeStrftimeL(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeStrftimeL(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeStrptime(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeStrptime(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeMkostemp(p0, p1)")
private external fun wasmLibcUnixLinuxlikeMkostemp(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeMkostemps(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeMkostemps(addon: JsAny?, p0: String, p1: Int, p2: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeGetdomainname(p0, p1)")
private external fun wasmLibcUnixLinuxlikeGetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeSetdomainname(p0, p1)")
private external fun wasmLibcUnixLinuxlikeSetdomainname(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcUnixLinuxlikeIfNameindex()")
private external fun wasmLibcUnixLinuxlikeIfNameindex(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeIfFreenameindex(p0)")
private external fun wasmLibcUnixLinuxlikeIfFreenameindex(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeGetpwnamR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeGetpwnamR(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeGetpwuidR(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeGetpwuidR(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeFstatfs64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeFstatfs64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeStatvfs64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeStatvfs64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeFstatvfs64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeFstatvfs64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeStatfs64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeStatfs64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeCreat64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeCreat64(addon: JsAny?, p0: String, p1: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeFstat64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeFstat64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeFstatat64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeFstatat64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeFtruncate64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeFtruncate64(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeLseek64(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeLseek64(addon: JsAny?, p0: Int, p1: String, p2: Int): String

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeLstat64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeLstat64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcUnixLinuxlikeMmap64(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcUnixLinuxlikeMmap64(addon: JsAny?, p0: String, p1: String, p2: Int, p3: Int, p4: Int, p5: String): String

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcUnixLinuxlikeOpen64(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcUnixLinuxlikeOpen64(addon: JsAny?, p0: String, p1: Int, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcUnixLinuxlikeOpenat64(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcUnixLinuxlikeOpenat64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikePosixFadvise64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikePosixFadvise64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: Int): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikePread64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikePread64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikePwrite64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikePwrite64(addon: JsAny?, p0: Int, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcUnixLinuxlikeReaddir64(p0)")
private external fun wasmLibcUnixLinuxlikeReaddir64(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcUnixLinuxlikeReaddir64R(p0, p1, p2)")
private external fun wasmLibcUnixLinuxlikeReaddir64R(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeStat64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeStat64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcUnixLinuxlikeTruncate64(p0, p1)")
private external fun wasmLibcUnixLinuxlikeTruncate64(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikePreadv64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikePreadv64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikePwritev64(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikePwritev64(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcUnixLinuxlikeForkpty(p0, p1, p2, p3)")
private external fun wasmLibcUnixLinuxlikeForkpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeOpenpty(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeOpenpty(addon: JsAny?, p0: String, p1: String, p2: String, p3: String, p4: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4) => addon.libcUnixLinuxlikeStatx(p0, p1, p2, p3, p4)")
private external fun wasmLibcUnixLinuxlikeStatx(addon: JsAny?, p0: Int, p1: String, p2: Int, p3: Int, p4: String): Int

public actual fun ioctl(fd: CInt, request: Ioctl, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeIoctl(unixLinuxlikeNapiAddon, fd.toInt(), request.toLong().toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun libcCurrentSigrtmax(): CInt =
    wasmLibcUnixLinuxlikeLibcCurrentSigrtmax(unixLinuxlikeNapiAddon).toCInt()

public actual fun libcCurrentSigrtmin(): CInt =
    wasmLibcUnixLinuxlikeLibcCurrentSigrtmin(unixLinuxlikeNapiAddon).toCInt()

public actual fun semDestroy(sem: MutPtr): CInt =
    wasmLibcUnixLinuxlikeSemDestroy(unixLinuxlikeNapiAddon, sem.rawAddress.toString()).toCInt()

public actual fun semInit(sem: MutPtr, pshared: CInt, value: CUint): CInt =
    wasmLibcUnixLinuxlikeSemInit(unixLinuxlikeNapiAddon, sem.rawAddress.toString(), pshared.toInt(), value.toInt()).toCInt()

public actual fun fdatasync(fd: CInt): CInt =
    wasmLibcUnixLinuxlikeFdatasync(unixLinuxlikeNapiAddon, fd.toInt()).toCInt()

public actual fun mincore(addr: MutPtr, len: SizeT, vec: MutPtr): CInt =
    wasmLibcUnixLinuxlikeMincore(unixLinuxlikeNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), vec.rawAddress.toString()).toCInt()

public actual fun clockGetres(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeClockGetres(unixLinuxlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGettime(clkId: ClockidT, tp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeClockGettime(unixLinuxlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockSettime(clkId: ClockidT, tp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeClockSettime(unixLinuxlikeNapiAddon, clkId.toInt(), tp.rawAddress.toString()).toCInt()

public actual fun clockGetcpuclockid(pid: PidT, clkId: MutPtr): CInt =
    wasmLibcUnixLinuxlikeClockGetcpuclockid(unixLinuxlikeNapiAddon, pid, clkId.rawAddress.toString()).toCInt()

public actual fun getitimer(which: CInt, currValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeGetitimer(unixLinuxlikeNapiAddon, which.toInt(), currValue.rawAddress.toString()).toCInt()

public actual fun setitimer(which: CInt, newValue: ConstPtr, oldValue: MutPtr): CInt =
    wasmLibcUnixLinuxlikeSetitimer(unixLinuxlikeNapiAddon, which.toInt(), newValue.rawAddress.toString(), oldValue.rawAddress.toString()).toCInt()

public actual fun dirfd(dirp: MutPtr): CInt =
    wasmLibcUnixLinuxlikeDirfd(unixLinuxlikeNapiAddon, dirp.rawAddress.toString()).toCInt()

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeMemalign(unixLinuxlikeNapiAddon, align.toLong().toString(), size.toLong().toString()).toLong())

public actual fun setgroups(ngroups: SizeT, ptr: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeSetgroups(unixLinuxlikeNapiAddon, ngroups.toLong().toString(), ptr.rawAddress.toString()).toCInt()

public actual fun pipe2(fds: MutPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikePipe2(unixLinuxlikeNapiAddon, fds.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun statfs(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeStatfs(unixLinuxlikeNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatfs(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeFstatfs(unixLinuxlikeNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun memrchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeMemrchr(unixLinuxlikeNapiAddon, cx.rawAddress.toString(), c.toInt(), n.toLong().toString()).toLong())

public actual fun posixFadvise(fd: CInt, offset: OffT, len: OffT, advise: CInt): CInt =
    wasmLibcUnixLinuxlikePosixFadvise(unixLinuxlikeNapiAddon, fd.toInt(), offset.toString(), len.toString(), advise.toInt()).toCInt()

public actual fun futimens(fd: CInt, times: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeFutimens(unixLinuxlikeNapiAddon, fd.toInt(), times.rawAddress.toString()).toCInt()

public actual fun utimensat(dirfd: CInt, path: ConstPtr, times: ConstPtr, flag: CInt): CInt =
    wasmLibcUnixLinuxlikeUtimensat(unixLinuxlikeNapiAddon, dirfd.toInt(), path.rawAddress.toString(), times.rawAddress.toString(), flag.toInt()).toCInt()

public actual fun duplocale(base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixLinuxlikeDuplocale(unixLinuxlikeNapiAddon, base.rawAddress.toString()).toLong())

public actual fun freelocale(loc: LocaleT) {
    wasmLibcUnixLinuxlikeFreelocale(unixLinuxlikeNapiAddon, loc.rawAddress.toString())
}

public actual fun newlocale(mask: CInt, locale: ConstPtr, base: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixLinuxlikeNewlocale(unixLinuxlikeNapiAddon, mask.toInt(), locale.rawAddress.toString(), base.rawAddress.toString()).toLong())

public actual fun uselocale(loc: LocaleT): LocaleT =
    MutPtr(wasmLibcUnixLinuxlikeUselocale(unixLinuxlikeNapiAddon, loc.rawAddress.toString()).toLong())

public actual fun mknodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, dev: DevT): CInt =
    wasmLibcUnixLinuxlikeMknodat(unixLinuxlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), mode.toInt(), dev.toLong().toString()).toCInt()

public actual fun ptsnameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt =
    wasmLibcUnixLinuxlikePtsnameR(unixLinuxlikeNapiAddon, fd.toInt(), buf.rawAddress.toString(), buflen.toLong().toString()).toCInt()

public actual fun clearenv(): CInt =
    wasmLibcUnixLinuxlikeClearenv(unixLinuxlikeNapiAddon).toCInt()

public actual fun waitid(idtype: IdtypeT, id: IdT, infop: MutPtr, options: CInt): CInt =
    wasmLibcUnixLinuxlikeWaitid(unixLinuxlikeNapiAddon, idtype.toInt(), id.toInt(), infop.rawAddress.toString(), options.toInt()).toCInt()

public actual fun getresuid(ruid: MutPtr, euid: MutPtr, suid: MutPtr): CInt =
    wasmLibcUnixLinuxlikeGetresuid(unixLinuxlikeNapiAddon, ruid.rawAddress.toString(), euid.rawAddress.toString(), suid.rawAddress.toString()).toCInt()

public actual fun getresgid(rgid: MutPtr, egid: MutPtr, sgid: MutPtr): CInt =
    wasmLibcUnixLinuxlikeGetresgid(unixLinuxlikeNapiAddon, rgid.rawAddress.toString(), egid.rawAddress.toString(), sgid.rawAddress.toString()).toCInt()

public actual fun acct(filename: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeAcct(unixLinuxlikeNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun brk(addr: MutPtr): CInt =
    wasmLibcUnixLinuxlikeBrk(unixLinuxlikeNapiAddon, addr.rawAddress.toString()).toCInt()

public actual fun sbrk(increment: IntptrT): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeSbrk(unixLinuxlikeNapiAddon, increment.toLong().toString()).toLong())

public actual fun vfork(): PidT =
    wasmLibcUnixLinuxlikeVfork(unixLinuxlikeNapiAddon)

public actual fun setresgid(rgid: GidT, egid: GidT, sgid: GidT): CInt =
    wasmLibcUnixLinuxlikeSetresgid(unixLinuxlikeNapiAddon, rgid.toInt(), egid.toInt(), sgid.toInt()).toCInt()

public actual fun setresuid(ruid: UidT, euid: UidT, suid: UidT): CInt =
    wasmLibcUnixLinuxlikeSetresuid(unixLinuxlikeNapiAddon, ruid.toInt(), euid.toInt(), suid.toInt()).toCInt()

public actual fun wait4(pid: PidT, status: MutPtr, options: CInt, rusage: MutPtr): PidT =
    wasmLibcUnixLinuxlikeWait4(unixLinuxlikeNapiAddon, pid, status.rawAddress.toString(), options.toInt(), rusage.rawAddress.toString())

public actual fun loginTty(fd: CInt): CInt =
    wasmLibcUnixLinuxlikeLoginTty(unixLinuxlikeNapiAddon, fd.toInt()).toCInt()

public actual fun execvpe(file: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeExecvpe(unixLinuxlikeNapiAddon, file.rawAddress.toString(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun fexecve(fd: CInt, argv: ConstPtr, envp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeFexecve(unixLinuxlikeNapiAddon, fd.toInt(), argv.rawAddress.toString(), envp.rawAddress.toString()).toCInt()

public actual fun getifaddrs(ifap: MutPtr): CInt =
    wasmLibcUnixLinuxlikeGetifaddrs(unixLinuxlikeNapiAddon, ifap.rawAddress.toString()).toCInt()

public actual fun freeifaddrs(ifa: MutPtr) {
    wasmLibcUnixLinuxlikeFreeifaddrs(unixLinuxlikeNapiAddon, ifa.rawAddress.toString())
}

public actual fun bind(socket: CInt, address: ConstPtr, addressLen: SocklenT): CInt =
    wasmLibcUnixLinuxlikeBind(unixLinuxlikeNapiAddon, socket.toInt(), address.rawAddress.toString(), addressLen.toInt()).toCInt()

public actual fun writev(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixLinuxlikeWritev(unixLinuxlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun readv(fd: CInt, iov: ConstPtr, iovcnt: CInt): SsizeT =
    wasmLibcUnixLinuxlikeReadv(unixLinuxlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt()).toLong().toIsize()

public actual fun sendmsg(fd: CInt, msg: ConstPtr, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeSendmsg(unixLinuxlikeNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun recvmsg(fd: CInt, msg: MutPtr, flags: CInt): SsizeT =
    wasmLibcUnixLinuxlikeRecvmsg(unixLinuxlikeNapiAddon, fd.toInt(), msg.rawAddress.toString(), flags.toInt()).toLong().toIsize()

public actual fun uname(buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeUname(unixLinuxlikeNapiAddon, buf.rawAddress.toString()).toCInt()

public actual fun strchrnul(s: ConstPtr, c: CInt): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeStrchrnul(unixLinuxlikeNapiAddon, s.rawAddress.toString(), c.toInt()).toLong())

public actual fun strftime(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr): SizeT =
    wasmLibcUnixLinuxlikeStrftime(unixLinuxlikeNapiAddon, s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toULong().toUsize()

public actual fun strftimeL(s: MutPtr, max: SizeT, format: ConstPtr, tm: ConstPtr, locale: LocaleT): SizeT =
    wasmLibcUnixLinuxlikeStrftimeL(unixLinuxlikeNapiAddon, s.rawAddress.toString(), max.toLong().toString(), format.rawAddress.toString(), tm.rawAddress.toString(), locale.rawAddress.toString()).toULong().toUsize()

public actual fun strptime(s: ConstPtr, format: ConstPtr, tm: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeStrptime(unixLinuxlikeNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), tm.rawAddress.toString()).toLong())

public actual fun mkostemp(template: MutPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeMkostemp(unixLinuxlikeNapiAddon, template.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun mkostemps(template: MutPtr, suffixlen: CInt, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeMkostemps(unixLinuxlikeNapiAddon, template.rawAddress.toString(), suffixlen.toInt(), flags.toInt()).toCInt()

public actual fun getdomainname(name: MutPtr, len: SizeT): CInt =
    wasmLibcUnixLinuxlikeGetdomainname(unixLinuxlikeNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun setdomainname(name: ConstPtr, len: SizeT): CInt =
    wasmLibcUnixLinuxlikeSetdomainname(unixLinuxlikeNapiAddon, name.rawAddress.toString(), len.toLong().toString()).toCInt()

public actual fun ifNameindex(): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeIfNameindex(unixLinuxlikeNapiAddon).toLong())

public actual fun ifFreenameindex(ptr: MutPtr) {
    wasmLibcUnixLinuxlikeIfFreenameindex(unixLinuxlikeNapiAddon, ptr.rawAddress.toString())
}

public actual fun getpwnamR(name: ConstPtr, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeGetpwnamR(unixLinuxlikeNapiAddon, name.rawAddress.toString(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun getpwuidR(uid: UidT, pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeGetpwuidR(unixLinuxlikeNapiAddon, uid.toInt(), pwd.rawAddress.toString(), buf.rawAddress.toString(), buflen.toLong().toString(), result.rawAddress.toString()).toCInt()

public actual fun fstatfs64(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeFstatfs64(unixLinuxlikeNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun statvfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeStatvfs64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun fstatvfs64(fd: CInt, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeFstatvfs64(unixLinuxlikeNapiAddon, fd.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun statfs64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeStatfs64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun creat64(path: ConstPtr, mode: ModeT): CInt =
    wasmLibcUnixLinuxlikeCreat64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), mode.toInt()).toCInt()

public actual fun fstat64(fildes: CInt, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeFstat64(unixLinuxlikeNapiAddon, fildes.toInt(), buf.rawAddress.toString()).toCInt()

public actual fun fstatat64(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt =
    wasmLibcUnixLinuxlikeFstatat64(unixLinuxlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), buf.rawAddress.toString(), flags.toInt()).toCInt()

public actual fun ftruncate64(fd: CInt, length: Off64T): CInt =
    wasmLibcUnixLinuxlikeFtruncate64(unixLinuxlikeNapiAddon, fd.toInt(), length.toString()).toCInt()

public actual fun lseek64(fd: CInt, offset: Off64T, whence: CInt): Off64T =
    wasmLibcUnixLinuxlikeLseek64(unixLinuxlikeNapiAddon, fd.toInt(), offset.toString(), whence.toInt()).toLong()

public actual fun lstat64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeLstat64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun mmap64(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: Off64T): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeMmap64(unixLinuxlikeNapiAddon, addr.rawAddress.toString(), len.toLong().toString(), prot.toInt(), flags.toInt(), fd.toInt(), offset.toString()).toLong())

public actual fun open64(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeOpen64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun openat64(fd: CInt, path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    wasmLibcUnixLinuxlikeOpenat64(unixLinuxlikeNapiAddon, fd.toInt(), path.rawAddress.toString(), oflag.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun posixFadvise64(fd: CInt, offset: Off64T, len: Off64T, advise: CInt): CInt =
    wasmLibcUnixLinuxlikePosixFadvise64(unixLinuxlikeNapiAddon, fd.toInt(), offset.toString(), len.toString(), advise.toInt()).toCInt()

public actual fun pread64(fd: CInt, buf: MutPtr, count: SizeT, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikePread64(unixLinuxlikeNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun pwrite64(fd: CInt, buf: ConstPtr, count: SizeT, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikePwrite64(unixLinuxlikeNapiAddon, fd.toInt(), buf.rawAddress.toString(), count.toLong().toString(), offset.toString()).toLong().toIsize()

public actual fun readdir64(dirp: MutPtr): MutPtr =
    MutPtr(wasmLibcUnixLinuxlikeReaddir64(unixLinuxlikeNapiAddon, dirp.rawAddress.toString()).toLong())

public actual fun readdir64R(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt =
    wasmLibcUnixLinuxlikeReaddir64R(unixLinuxlikeNapiAddon, dirp.rawAddress.toString(), entry.rawAddress.toString(), result.rawAddress.toString()).toCInt()

public actual fun stat64(path: ConstPtr, buf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeStat64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), buf.rawAddress.toString()).toCInt()

public actual fun truncate64(path: ConstPtr, length: Off64T): CInt =
    wasmLibcUnixLinuxlikeTruncate64(unixLinuxlikeNapiAddon, path.rawAddress.toString(), length.toString()).toCInt()

public actual fun preadv64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikePreadv64(unixLinuxlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun pwritev64(fd: CInt, iov: ConstPtr, iovcnt: CInt, offset: Off64T): SsizeT =
    wasmLibcUnixLinuxlikePwritev64(unixLinuxlikeNapiAddon, fd.toInt(), iov.rawAddress.toString(), iovcnt.toInt(), offset.toString()).toLong().toIsize()

public actual fun forkpty(amaster: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): PidT =
    wasmLibcUnixLinuxlikeForkpty(unixLinuxlikeNapiAddon, amaster.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString())

public actual fun openpty(amaster: MutPtr, aslave: MutPtr, name: MutPtr, termp: ConstPtr, winp: ConstPtr): CInt =
    wasmLibcUnixLinuxlikeOpenpty(unixLinuxlikeNapiAddon, amaster.rawAddress.toString(), aslave.rawAddress.toString(), name.rawAddress.toString(), termp.rawAddress.toString(), winp.rawAddress.toString()).toCInt()

public actual fun statx(dirfd: CInt, pathname: ConstPtr, flags: CInt, mask: CUint, statxbuf: MutPtr): CInt =
    wasmLibcUnixLinuxlikeStatx(unixLinuxlikeNapiAddon, dirfd.toInt(), pathname.rawAddress.toString(), flags.toInt(), mask.toInt(), statxbuf.rawAddress.toString()).toCInt()
