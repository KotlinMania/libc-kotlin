@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.libc.new.qurt.stdio

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.VaList
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

@JsFun("() => { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; }")
private external fun loadNewQurtStdioNapiAddon(): JsAny?

private val newQurtStdioNapiAddon: JsAny? = loadNewQurtStdioNapiAddon()

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioFopen(p0, p1)")
private external fun wasmLibcNewQurtStdioFopen(addon: JsAny?, p0: String, p1: String): String

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdioFreopen(p0, p1, p2)")
private external fun wasmLibcNewQurtStdioFreopen(addon: JsAny?, p0: String, p1: String, p2: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdioFclose(p0)")
private external fun wasmLibcNewQurtStdioFclose(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioFflush(p0)")
private external fun wasmLibcNewQurtStdioFflush(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtStdioFread(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtStdioFread(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtStdioFwrite(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtStdioFwrite(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdioFgetc(p0)")
private external fun wasmLibcNewQurtStdioFgetc(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioFputc(p0, p1)")
private external fun wasmLibcNewQurtStdioFputc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon) => addon.libcNewQurtStdioGetchar()")
private external fun wasmLibcNewQurtStdioGetchar(addon: JsAny?): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioPutchar(p0)")
private external fun wasmLibcNewQurtStdioPutchar(addon: JsAny?, p0: Int): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioUngetc(p0, p1)")
private external fun wasmLibcNewQurtStdioUngetc(addon: JsAny?, p0: Int, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdioFgets(p0, p1, p2)")
private external fun wasmLibcNewQurtStdioFgets(addon: JsAny?, p0: String, p1: Int, p2: String): String

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioFputs(p0, p1)")
private external fun wasmLibcNewQurtStdioFputs(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioGets(p0)")
private external fun wasmLibcNewQurtStdioGets(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdioPuts(p0)")
private external fun wasmLibcNewQurtStdioPuts(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcNewQurtStdioPrintf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcNewQurtStdioPrintf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcNewQurtStdioFprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcNewQurtStdioFprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcNewQurtStdioSprintf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcNewQurtStdioSprintf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6, p7) => addon.libcNewQurtStdioSnprintf(p0, p1, p2, p3, p4, p5, p6, p7)")
private external fun wasmLibcNewQurtStdioSnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: Int, p4: String, p5: String, p6: String, p7: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioVprintf(p0, p1)")
private external fun wasmLibcNewQurtStdioVprintf(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdioVfprintf(p0, p1, p2)")
private external fun wasmLibcNewQurtStdioVfprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdioVsprintf(p0, p1, p2)")
private external fun wasmLibcNewQurtStdioVsprintf(addon: JsAny?, p0: String, p1: String, p2: String): Int

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtStdioVsnprintf(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtStdioVsnprintf(addon: JsAny?, p0: String, p1: String, p2: String, p3: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5) => addon.libcNewQurtStdioScanf(p0, p1, p2, p3, p4, p5)")
private external fun wasmLibcNewQurtStdioScanf(addon: JsAny?, p0: String, p1: Int, p2: String, p3: String, p4: String, p5: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcNewQurtStdioFscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcNewQurtStdioFscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2, p3, p4, p5, p6) => addon.libcNewQurtStdioSscanf(p0, p1, p2, p3, p4, p5, p6)")
private external fun wasmLibcNewQurtStdioSscanf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String, p4: String, p5: String, p6: String): Int

@JsFun("(addon, p0, p1, p2) => addon.libcNewQurtStdioFseek(p0, p1, p2)")
private external fun wasmLibcNewQurtStdioFseek(addon: JsAny?, p0: String, p1: String, p2: Int): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioFtell(p0)")
private external fun wasmLibcNewQurtStdioFtell(addon: JsAny?, p0: String): String

@JsFun("(addon, p0) => addon.libcNewQurtStdioRewind(p0)")
private external fun wasmLibcNewQurtStdioRewind(addon: JsAny?, p0: String)

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioFgetpos(p0, p1)")
private external fun wasmLibcNewQurtStdioFgetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioFsetpos(p0, p1)")
private external fun wasmLibcNewQurtStdioFsetpos(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioClearerr(p0)")
private external fun wasmLibcNewQurtStdioClearerr(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcNewQurtStdioFeof(p0)")
private external fun wasmLibcNewQurtStdioFeof(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioFerror(p0)")
private external fun wasmLibcNewQurtStdioFerror(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0) => addon.libcNewQurtStdioPerror(p0)")
private external fun wasmLibcNewQurtStdioPerror(addon: JsAny?, p0: String)

@JsFun("(addon, p0) => addon.libcNewQurtStdioRemove(p0)")
private external fun wasmLibcNewQurtStdioRemove(addon: JsAny?, p0: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioRename(p0, p1)")
private external fun wasmLibcNewQurtStdioRename(addon: JsAny?, p0: String, p1: String): Int

@JsFun("(addon) => addon.libcNewQurtStdioTmpfile()")
private external fun wasmLibcNewQurtStdioTmpfile(addon: JsAny?): String

@JsFun("(addon, p0) => addon.libcNewQurtStdioTmpnam(p0)")
private external fun wasmLibcNewQurtStdioTmpnam(addon: JsAny?, p0: String): String

@JsFun("(addon, p0, p1, p2, p3) => addon.libcNewQurtStdioSetvbuf(p0, p1, p2, p3)")
private external fun wasmLibcNewQurtStdioSetvbuf(addon: JsAny?, p0: String, p1: String, p2: Int, p3: String): Int

@JsFun("(addon, p0, p1) => addon.libcNewQurtStdioSetbuf(p0, p1)")
private external fun wasmLibcNewQurtStdioSetbuf(addon: JsAny?, p0: String, p1: String)

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdioFopen(newQurtStdioNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString()).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdioFreopen(newQurtStdioNapiAddon, filename.rawAddress.toString(), mode.rawAddress.toString(), stream.rawAddress.toString()).toLong())

public actual fun fclose(stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFclose(newQurtStdioNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fflush(stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFflush(newQurtStdioNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    wasmLibcNewQurtStdioFread(newQurtStdioNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nmemb.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    wasmLibcNewQurtStdioFwrite(newQurtStdioNapiAddon, ptr.rawAddress.toString(), size.toLong().toString(), nmemb.toLong().toString(), stream.rawAddress.toString()).toULong().toUsize()

public actual fun fgetc(stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFgetc(newQurtStdioNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFputc(newQurtStdioNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun getchar(): CInt =
    wasmLibcNewQurtStdioGetchar(newQurtStdioNapiAddon).toCInt()

public actual fun putchar(c: CInt): CInt =
    wasmLibcNewQurtStdioPutchar(newQurtStdioNapiAddon, c.toInt()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasmLibcNewQurtStdioUngetc(newQurtStdioNapiAddon, c.toInt(), stream.rawAddress.toString()).toCInt()

public actual fun fgets(s: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdioFgets(newQurtStdioNapiAddon, s.rawAddress.toString(), size.toInt(), stream.rawAddress.toString()).toLong())

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFputs(newQurtStdioNapiAddon, s.rawAddress.toString(), stream.rawAddress.toString()).toCInt()

public actual fun gets(s: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdioGets(newQurtStdioNapiAddon, s.rawAddress.toString()).toLong())

public actual fun puts(s: ConstPtr): CInt =
    wasmLibcNewQurtStdioPuts(newQurtStdioNapiAddon, s.rawAddress.toString()).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioPrintf(newQurtStdioNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioFprintf(newQurtStdioNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioSprintf(newQurtStdioNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioSnprintf(newQurtStdioNapiAddon, s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun vprintf(format: ConstPtr, ap: VaList): CInt =
    wasmLibcNewQurtStdioVprintf(newQurtStdioNapiAddon, format.rawAddress.toString(), ap.rawAddress.toString()).toCInt()

public actual fun vfprintf(stream: MutPtr, format: ConstPtr, ap: VaList): CInt =
    wasmLibcNewQurtStdioVfprintf(newQurtStdioNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), ap.rawAddress.toString()).toCInt()

public actual fun vsprintf(s: MutPtr, format: ConstPtr, ap: VaList): CInt =
    wasmLibcNewQurtStdioVsprintf(newQurtStdioNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), ap.rawAddress.toString()).toCInt()

public actual fun vsnprintf(s: MutPtr, n: SizeT, format: ConstPtr, ap: VaList): CInt =
    wasmLibcNewQurtStdioVsnprintf(newQurtStdioNapiAddon, s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), ap.rawAddress.toString()).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioScanf(newQurtStdioNapiAddon, format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioFscanf(newQurtStdioNapiAddon, stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasmLibcNewQurtStdioSscanf(newQurtStdioNapiAddon, s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()).toCInt()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasmLibcNewQurtStdioFseek(newQurtStdioNapiAddon, stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    wasmLibcNewQurtStdioFtell(newQurtStdioNapiAddon, stream.rawAddress.toString()).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    wasmLibcNewQurtStdioRewind(newQurtStdioNapiAddon, stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, pos: MutPtr): CInt =
    wasmLibcNewQurtStdioFgetpos(newQurtStdioNapiAddon, stream.rawAddress.toString(), pos.rawAddress.toString()).toCInt()

public actual fun fsetpos(stream: MutPtr, pos: ConstPtr): CInt =
    wasmLibcNewQurtStdioFsetpos(newQurtStdioNapiAddon, stream.rawAddress.toString(), pos.rawAddress.toString()).toCInt()

public actual fun clearerr(stream: MutPtr) {
    wasmLibcNewQurtStdioClearerr(newQurtStdioNapiAddon, stream.rawAddress.toString())
}

public actual fun feof(stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFeof(newQurtStdioNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    wasmLibcNewQurtStdioFerror(newQurtStdioNapiAddon, stream.rawAddress.toString()).toCInt()

public actual fun perror(s: ConstPtr) {
    wasmLibcNewQurtStdioPerror(newQurtStdioNapiAddon, s.rawAddress.toString())
}

public actual fun remove(filename: ConstPtr): CInt =
    wasmLibcNewQurtStdioRemove(newQurtStdioNapiAddon, filename.rawAddress.toString()).toCInt()

public actual fun rename(old: ConstPtr, new: ConstPtr): CInt =
    wasmLibcNewQurtStdioRename(newQurtStdioNapiAddon, old.rawAddress.toString(), new.rawAddress.toString()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(wasmLibcNewQurtStdioTmpfile(newQurtStdioNapiAddon).toLong())

public actual fun tmpnam(s: MutPtr): MutPtr =
    MutPtr(wasmLibcNewQurtStdioTmpnam(newQurtStdioNapiAddon, s.rawAddress.toString()).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasmLibcNewQurtStdioSetvbuf(newQurtStdioNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()).toCInt()

public actual fun setbuf(stream: MutPtr, buffer: MutPtr) {
    wasmLibcNewQurtStdioSetbuf(newQurtStdioNapiAddon, stream.rawAddress.toString(), buffer.rawAddress.toString())
}
