@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.stdio

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.VaList
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

private val newQurtStdioNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr((newQurtStdioNapiAddon.libcNewQurtStdioFopen(filename.rawAddress.toString(), mode.rawAddress.toString()) as String).toLong())

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, stream: MutPtr): MutPtr =
    MutPtr((newQurtStdioNapiAddon.libcNewQurtStdioFreopen(filename.rawAddress.toString(), mode.rawAddress.toString(), stream.rawAddress.toString()) as String).toLong())

public actual fun fclose(stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFclose(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fflush(stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFflush(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    (newQurtStdioNapiAddon.libcNewQurtStdioFread(ptr.rawAddress.toString(), size.toLong().toString(), nmemb.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    (newQurtStdioNapiAddon.libcNewQurtStdioFwrite(ptr.rawAddress.toString(), size.toLong().toString(), nmemb.toLong().toString(), stream.rawAddress.toString()) as String).toULong().toUsize()

public actual fun fgetc(stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFgetc(stream.rawAddress.toString()) as Int).toCInt()

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFputc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun getchar(): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioGetchar() as Int).toCInt()

public actual fun putchar(c: CInt): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioPutchar(c.toInt()) as Int).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioUngetc(c.toInt(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun fgets(s: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr((newQurtStdioNapiAddon.libcNewQurtStdioFgets(s.rawAddress.toString(), size.toInt(), stream.rawAddress.toString()) as String).toLong())

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFputs(s.rawAddress.toString(), stream.rawAddress.toString()) as Int).toCInt()

public actual fun gets(s: MutPtr): MutPtr =
    MutPtr((newQurtStdioNapiAddon.libcNewQurtStdioGets(s.rawAddress.toString()) as String).toLong())

public actual fun puts(s: ConstPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioPuts(s.rawAddress.toString()) as Int).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioPrintf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFprintf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioSprintf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioSnprintf(s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun vprintf(format: ConstPtr, ap: VaList): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioVprintf(format.rawAddress.toString(), ap.rawAddress.toString()) as Int).toCInt()

public actual fun vfprintf(stream: MutPtr, format: ConstPtr, ap: VaList): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioVfprintf(stream.rawAddress.toString(), format.rawAddress.toString(), ap.rawAddress.toString()) as Int).toCInt()

public actual fun vsprintf(s: MutPtr, format: ConstPtr, ap: VaList): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioVsprintf(s.rawAddress.toString(), format.rawAddress.toString(), ap.rawAddress.toString()) as Int).toCInt()

public actual fun vsnprintf(s: MutPtr, n: SizeT, format: ConstPtr, ap: VaList): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioVsnprintf(s.rawAddress.toString(), n.toLong().toString(), format.rawAddress.toString(), ap.rawAddress.toString()) as Int).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioScanf(format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFscanf(stream.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioSscanf(s.rawAddress.toString(), format.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFseek(stream.rawAddress.toString(), offset.toLong().toString(), whence.toInt()) as Int).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    (newQurtStdioNapiAddon.libcNewQurtStdioFtell(stream.rawAddress.toString()) as String).toLong().toCLong()

public actual fun rewind(stream: MutPtr) {
    newQurtStdioNapiAddon.libcNewQurtStdioRewind(stream.rawAddress.toString())
}

public actual fun fgetpos(stream: MutPtr, pos: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFgetpos(stream.rawAddress.toString(), pos.rawAddress.toString()) as Int).toCInt()

public actual fun fsetpos(stream: MutPtr, pos: ConstPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFsetpos(stream.rawAddress.toString(), pos.rawAddress.toString()) as Int).toCInt()

public actual fun clearerr(stream: MutPtr) {
    newQurtStdioNapiAddon.libcNewQurtStdioClearerr(stream.rawAddress.toString())
}

public actual fun feof(stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFeof(stream.rawAddress.toString()) as Int).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioFerror(stream.rawAddress.toString()) as Int).toCInt()

public actual fun perror(s: ConstPtr) {
    newQurtStdioNapiAddon.libcNewQurtStdioPerror(s.rawAddress.toString())
}

public actual fun remove(filename: ConstPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioRemove(filename.rawAddress.toString()) as Int).toCInt()

public actual fun rename(old: ConstPtr, new: ConstPtr): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioRename(old.rawAddress.toString(), new.rawAddress.toString()) as Int).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr((newQurtStdioNapiAddon.libcNewQurtStdioTmpfile() as String).toLong())

public actual fun tmpnam(s: MutPtr): MutPtr =
    MutPtr((newQurtStdioNapiAddon.libcNewQurtStdioTmpnam(s.rawAddress.toString()) as String).toLong())

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    (newQurtStdioNapiAddon.libcNewQurtStdioSetvbuf(stream.rawAddress.toString(), buffer.rawAddress.toString(), mode.toInt(), size.toLong().toString()) as Int).toCInt()

public actual fun setbuf(stream: MutPtr, buffer: MutPtr) {
    newQurtStdioNapiAddon.libcNewQurtStdioSetbuf(stream.rawAddress.toString(), buffer.rawAddress.toString())
}
