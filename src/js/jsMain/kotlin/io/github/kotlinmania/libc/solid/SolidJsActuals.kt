@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.solid

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.solid.aarch64.WcharT
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLonglong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUint
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlong
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUlonglong
import io.github.kotlinmania.rustlang.core.intrinsics.kmAbort
import io.github.kotlinmania.rustlang.core.intrinsics.kmAllocZeroed
import io.github.kotlinmania.rustlang.core.intrinsics.kmDealloc
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

private val solidNapiAddon: dynamic =
    js("(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_libc !== 'undefined') return globalThis.__km_napi_libc; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/libc-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = pkg; return pkg; } catch (_) {} try { var nested = req('@kotlinmania/libc-native-bindings/node-libc/index.js'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = nested; return nested; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-libc/index.js', 'kotlin/node-libc/index.js', 'src/js/node-libc/dist/index.js', 'libc_native.node', 'build/node-ffi/libc_native.node', 'build/node-ffi/release/libc_native.node', 'build/node-ffi/debug/libc_native.node', 'src/js/node-libc/build/Release/libc_native.node', 'src/js/node-libc/build/Debug/libc_native.node', 'src/js/node-libc/dist/build/Release/libc_native.node', 'src/js/node-libc/dist/build/Debug/libc_native.node', 'c_native.node', 'build/node-ffi/c_native.node', 'build/node-ffi/release/c_native.node', 'build/node-ffi/debug/c_native.node', 'src/js/node-libc/build/Release/c_native.node', 'src/js/node-libc/build/Debug/c_native.node', 'src/js/node-libc/dist/build/Release/c_native.node', 'src/js/node-libc/dist/build/Debug/c_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_libc = null; return null; })()")

public actual var OPTARG: MutPtr
    get() = MutPtr((solidNapiAddon.libcSolidGetOPTARG() as String).toLong())
    set(value) {
        solidNapiAddon.libcSolidSetOPTARG(value.rawAddress.toString())
    }

public actual var OPTERR: CInt
    get() = (solidNapiAddon.libcSolidGetOPTERR() as Int).toCInt()
    set(value) {
        solidNapiAddon.libcSolidSetOPTERR(value.toInt())
    }

public actual var OPTIND: CInt
    get() = (solidNapiAddon.libcSolidGetOPTIND() as Int).toCInt()
    set(value) {
        solidNapiAddon.libcSolidSetOPTIND(value.toInt())
    }

public actual var OPTOPT: CInt
    get() = (solidNapiAddon.libcSolidGetOPTOPT() as Int).toCInt()
    set(value) {
        solidNapiAddon.libcSolidSetOPTOPT(value.toInt())
    }

public actual var OPTRESET: CInt
    get() = (solidNapiAddon.libcSolidGetOPTRESET() as Int).toCInt()
    set(value) {
        solidNapiAddon.libcSolidSetOPTRESET(value.toInt())
    }

public actual var SUBOPTARG: MutPtr
    get() = MutPtr((solidNapiAddon.libcSolidGetSUBOPTARG() as String).toLong())
    set(value) {
        solidNapiAddon.libcSolidSetSUBOPTARG(value.rawAddress.toString())
    }

public actual fun isalnum(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsalnum(c.toInt()) as Int).toCInt()

public actual fun isalpha(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsalpha(c.toInt()) as Int).toCInt()

public actual fun iscntrl(c: CInt): CInt =
    (solidNapiAddon.libcSolidIscntrl(c.toInt()) as Int).toCInt()

public actual fun isdigit(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsdigit(c.toInt()) as Int).toCInt()

public actual fun isgraph(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsgraph(c.toInt()) as Int).toCInt()

public actual fun islower(c: CInt): CInt =
    (solidNapiAddon.libcSolidIslower(c.toInt()) as Int).toCInt()

public actual fun isprint(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsprint(c.toInt()) as Int).toCInt()

public actual fun ispunct(c: CInt): CInt =
    (solidNapiAddon.libcSolidIspunct(c.toInt()) as Int).toCInt()

public actual fun isspace(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsspace(c.toInt()) as Int).toCInt()

public actual fun isupper(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsupper(c.toInt()) as Int).toCInt()

public actual fun isxdigit(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsxdigit(c.toInt()) as Int).toCInt()

public actual fun isblank(c: CInt): CInt =
    (solidNapiAddon.libcSolidIsblank(c.toInt()) as Int).toCInt()

public actual fun tolower(c: CInt): CInt =
    (solidNapiAddon.libcSolidTolower(c.toInt()) as Int).toCInt()

public actual fun toupper(c: CInt): CInt =
    (solidNapiAddon.libcSolidToupper(c.toInt()) as Int).toCInt()

public actual fun getStdioFile(fileno: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGetStdioFile(fileno.toInt()) as String).toLong())

public actual fun clearerr(arg1: MutPtr) {
    solidNapiAddon.libcSolidClearerr(arg1.rawAddress.toString())
}

public actual fun fclose(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFclose(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun feof(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFeof(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun ferror(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFerror(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun fflush(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFflush(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun fgetc(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFgetc(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun fgets(arg1: MutPtr, arg2: CInt, arg3: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidFgets(arg1.rawAddress.toString(), arg2.toInt(), arg3.rawAddress.toString()) as String).toLong())

public actual fun fopen(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidFopen(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun fprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidFprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fputc(arg1: CInt, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidFputc(arg1.toInt(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun fputs(arg1: ConstPtr, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidFputs(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun fread(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: MutPtr): SizeT =
    (solidNapiAddon.libcSolidFread(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), arg4.rawAddress.toString()) as String).toULong().toUsize()

public actual fun freopen(arg1: ConstPtr, arg2: ConstPtr, arg3: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidFreopen(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as String).toLong())

public actual fun fscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidFscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fseek(arg1: MutPtr, arg2: CLong, arg3: CInt): CInt =
    (solidNapiAddon.libcSolidFseek(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toInt()) as Int).toCInt()

public actual fun ftell(arg1: MutPtr): CLong =
    (solidNapiAddon.libcSolidFtell(arg1.rawAddress.toString()) as String).toLong().toCLong()

public actual fun fwrite(arg1: ConstPtr, arg2: SizeT, arg3: SizeT, arg4: MutPtr): SizeT =
    (solidNapiAddon.libcSolidFwrite(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), arg4.rawAddress.toString()) as String).toULong().toUsize()

public actual fun getc(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidGetc(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun getchar(): CInt =
    (solidNapiAddon.libcSolidGetchar() as Int).toCInt()

public actual fun perror(arg1: ConstPtr) {
    solidNapiAddon.libcSolidPerror(arg1.rawAddress.toString())
}

public actual fun printf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidPrintf(arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun putc(arg1: CInt, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidPutc(arg1.toInt(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun putchar(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidPutchar(arg1.toInt()) as Int).toCInt()

public actual fun puts(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidPuts(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun remove(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidRemove(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun rewind(arg1: MutPtr) {
    solidNapiAddon.libcSolidRewind(arg1.rawAddress.toString())
}

public actual fun scanf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidScanf(arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun setbuf(arg1: MutPtr, arg2: MutPtr) {
    solidNapiAddon.libcSolidSetbuf(arg1.rawAddress.toString(), arg2.rawAddress.toString())
}

public actual fun setvbuf(arg1: MutPtr, arg2: MutPtr, arg3: CInt, arg4: SizeT): CInt =
    (solidNapiAddon.libcSolidSetvbuf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as Int).toCInt()

public actual fun sscanf(arg1: ConstPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidSscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr((solidNapiAddon.libcSolidTmpfile() as String).toLong())

public actual fun ungetc(arg1: CInt, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidUngetc(arg1.toInt(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun vfprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVfprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun vprintf(arg1: ConstPtr, arg2: VaList): CInt =
    (solidNapiAddon.libcSolidVprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun gets(arg1: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGets(arg1.rawAddress.toString()) as String).toLong())

public actual fun sprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidSprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun tmpnam(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidTmpnam(arg1.rawAddress.toString()) as String).toLong())

public actual fun vsprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVsprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun rename(arg1: ConstPtr, arg2: ConstPtr): CInt =
    (solidNapiAddon.libcSolidRename(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun asiprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidAsiprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fiprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidFiprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fiscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidFiscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun iprintf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidIprintf(arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun iscanf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidIscanf(arg1.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun siprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidSiprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun siscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidSiscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun sniprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidSniprintf(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun vasiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVasiprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun vfiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVfiprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun vfiscanf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVfiscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun viprintf(arg1: ConstPtr, arg2: VaList): CInt =
    (solidNapiAddon.libcSolidViprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun viscanf(arg1: ConstPtr, arg2: VaList): CInt =
    (solidNapiAddon.libcSolidViscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun vsiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVsiprintf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun vsiscanf(arg1: ConstPtr, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVsiscanf(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun vsniprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: VaList): CInt =
    (solidNapiAddon.libcSolidVsniprintf(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()) as Int).toCInt()

public actual fun vdiprintf(arg1: CInt, arg2: ConstPtr, arg3: VaList): CInt =
    (solidNapiAddon.libcSolidVdiprintf(arg1.toInt(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun diprintf(arg1: CInt, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidDiprintf(arg1.toInt(), arg2.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun fgetpos(arg1: MutPtr, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidFgetpos(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun fsetpos(arg1: MutPtr, arg2: ConstPtr): CInt =
    (solidNapiAddon.libcSolidFsetpos(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun fdopen(arg1: CInt, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidFdopen(arg1.toInt(), arg2.rawAddress.toString()) as String).toLong())

public actual fun fileno(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFileno(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun flockfile(arg1: MutPtr) {
    solidNapiAddon.libcSolidFlockfile(arg1.rawAddress.toString())
}

public actual fun ftrylockfile(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidFtrylockfile(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun funlockfile(arg1: MutPtr) {
    solidNapiAddon.libcSolidFunlockfile(arg1.rawAddress.toString())
}

public actual fun getcUnlocked(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidGetcUnlocked(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun getcharUnlocked(): CInt =
    (solidNapiAddon.libcSolidGetcharUnlocked() as Int).toCInt()

public actual fun putcUnlocked(arg1: CInt, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidPutcUnlocked(arg1.toInt(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun putcharUnlocked(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidPutcharUnlocked(arg1.toInt()) as Int).toCInt()

public actual fun snprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidSnprintf(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun vsnprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: VaList): CInt =
    (solidNapiAddon.libcSolidVsnprintf(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()) as Int).toCInt()

public actual fun getw(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidGetw(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun putw(arg1: CInt, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidPutw(arg1.toInt(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun tempnam(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidTempnam(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    (solidNapiAddon.libcSolidFseeko(stream.rawAddress.toString(), offset.toString(), whence.toInt()) as Int).toCInt()

public actual fun ftello(stream: MutPtr): OffT =
    (solidNapiAddon.libcSolidFtello(stream.rawAddress.toString()) as String).toLong()

public actual fun atof(arg1: ConstPtr): Double =
    (solidNapiAddon.libcSolidAtof(arg1.rawAddress.toString()) as Double)

public actual fun strtod(arg1: ConstPtr, arg2: MutPtr): Double =
    (solidNapiAddon.libcSolidStrtod(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Double)

public actual fun drand48(): Double =
    (solidNapiAddon.libcSolidDrand48() as Double)

public actual fun erand48(arg1: MutPtr): Double =
    (solidNapiAddon.libcSolidErand48(arg1.rawAddress.toString()) as Double)

public actual fun strtof(arg1: ConstPtr, arg2: MutPtr): Float =
    (solidNapiAddon.libcSolidStrtof(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Double).toFloat()

public actual fun strtold(arg1: ConstPtr, arg2: MutPtr): Double =
    (solidNapiAddon.libcSolidStrtold(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Double)

public actual fun strtodL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Double =
    (solidNapiAddon.libcSolidStrtodL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Double)

public actual fun strtofL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Float =
    (solidNapiAddon.libcSolidStrtofL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Double).toFloat()

public actual fun strtoldL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Double =
    (solidNapiAddon.libcSolidStrtoldL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Double)

public actual fun exit(arg1: CInt): Nothing {
    solidNapiAddon.libcSolidExit(arg1.toInt())
    kmAbort()
}

public actual fun abort(): Nothing {
    solidNapiAddon.libcSolidAbort()
    kmAbort()
}

public actual fun abs(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidAbs(arg1.toInt()) as Int).toCInt()

public actual fun atexit(arg1: CFnPtr?): CInt =
    (solidNapiAddon.libcSolidAtexit((arg1?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun atoi(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidAtoi(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun atol(arg1: ConstPtr): CLong =
    (solidNapiAddon.libcSolidAtol(arg1.rawAddress.toString()) as String).toLong().toCLong()

public actual fun itoa(arg1: CInt, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidItoa(arg1.toInt(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong())

public actual fun ltoa(arg1: CLong, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidLtoa(arg1.toLong().toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong())

public actual fun ultoa(arg1: CUlong, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidUltoa(arg1.toLong().toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong())

public actual fun bsearch(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT, arg4: SizeT, arg5: CFnPtr?): MutPtr =
    MutPtr((solidNapiAddon.libcSolidBsearch(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString(), (arg5?.rawAddress ?: 0L).toString()) as String).toLong())

public actual fun calloc(arg1: SizeT, arg2: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidCalloc(arg1.toLong().toString(), arg2.toLong().toString()) as String).toLong())

public actual fun div(arg1: CInt, arg2: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        solidNapiAddon.libcSolidDiv(arg1.toInt(), arg2.toInt(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun free(arg1: MutPtr) {
    solidNapiAddon.libcSolidFree(arg1.rawAddress.toString())
}

public actual fun getenv(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGetenv(arg1.rawAddress.toString()) as String).toLong())

public actual fun labs(arg1: CLong): CLong =
    (solidNapiAddon.libcSolidLabs(arg1.toLong().toString()) as String).toLong().toCLong()

public actual fun ldiv(arg1: CLong, arg2: CLong): LdivT {
    val kmRetLayout = LdivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        solidNapiAddon.libcSolidLdiv(arg1.toLong().toString(), arg2.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun malloc(arg1: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMalloc(arg1.toLong().toString()) as String).toLong())

public actual fun qsort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?) {
    solidNapiAddon.libcSolidQsort(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), (arg4?.rawAddress ?: 0L).toString())
}

public actual fun rand(): CInt =
    (solidNapiAddon.libcSolidRand() as Int).toCInt()

public actual fun realloc(arg1: MutPtr, arg2: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidRealloc(arg1.rawAddress.toString(), arg2.toLong().toString()) as String).toLong())

public actual fun srand(arg1: CUint) {
    solidNapiAddon.libcSolidSrand(arg1.toInt())
}

public actual fun strtol(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CLong =
    (solidNapiAddon.libcSolidStrtol(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong().toCLong()

public actual fun strtoul(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CUlong =
    (solidNapiAddon.libcSolidStrtoul(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toULong().toCUlong()

public actual fun mblen(arg1: ConstPtr, arg2: SizeT): CInt =
    (solidNapiAddon.libcSolidMblen(arg1.rawAddress.toString(), arg2.toLong().toString()) as Int).toCInt()

public actual fun mbstowcs(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    (solidNapiAddon.libcSolidMbstowcs(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toULong().toUsize()

public actual fun wctomb(arg1: MutPtr, arg2: WcharT): CInt =
    (solidNapiAddon.libcSolidWctomb(arg1.rawAddress.toString(), arg2.toInt()) as Int).toCInt()

public actual fun mbtowc(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidMbtowc(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun wcstombs(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    (solidNapiAddon.libcSolidWcstombs(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toULong().toUsize()

public actual fun randR(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidRandR(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun jrand48(arg1: MutPtr): CLong =
    (solidNapiAddon.libcSolidJrand48(arg1.rawAddress.toString()) as String).toLong().toCLong()

public actual fun lcong48(arg1: MutPtr) {
    solidNapiAddon.libcSolidLcong48(arg1.rawAddress.toString())
}

public actual fun lrand48(): CLong =
    (solidNapiAddon.libcSolidLrand48() as String).toLong().toCLong()

public actual fun mrand48(): CLong =
    (solidNapiAddon.libcSolidMrand48() as String).toLong().toCLong()

public actual fun nrand48(arg1: MutPtr): CLong =
    (solidNapiAddon.libcSolidNrand48(arg1.rawAddress.toString()) as String).toLong().toCLong()

public actual fun seed48(arg1: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidSeed48(arg1.rawAddress.toString()) as String).toLong())

public actual fun srand48(arg1: CLong) {
    solidNapiAddon.libcSolidSrand48(arg1.toLong().toString())
}

public actual fun putenv(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidPutenv(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun a64l(arg1: ConstPtr): CLong =
    (solidNapiAddon.libcSolidA64l(arg1.rawAddress.toString()) as String).toLong().toCLong()

public actual fun l64a(arg1: CLong): MutPtr =
    MutPtr((solidNapiAddon.libcSolidL64a(arg1.toLong().toString()) as String).toLong())

public actual fun random(): CLong =
    (solidNapiAddon.libcSolidRandom() as String).toLong().toCLong()

public actual fun setstate(arg1: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidSetstate(arg1.rawAddress.toString()) as String).toLong())

public actual fun initstate(arg1: CUint, arg2: MutPtr, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidInitstate(arg1.toInt(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toLong())

public actual fun srandom(arg1: CUint) {
    solidNapiAddon.libcSolidSrandom(arg1.toInt())
}

public actual fun mkostemp(arg1: MutPtr, arg2: CInt): CInt =
    (solidNapiAddon.libcSolidMkostemp(arg1.rawAddress.toString(), arg2.toInt()) as Int).toCInt()

public actual fun mkostemps(arg1: MutPtr, arg2: CInt, arg3: CInt): CInt =
    (solidNapiAddon.libcSolidMkostemps(arg1.rawAddress.toString(), arg2.toInt(), arg3.toInt()) as Int).toCInt()

public actual fun mkdtemp(arg1: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMkdtemp(arg1.rawAddress.toString()) as String).toLong())

public actual fun mkstemp(arg1: MutPtr): CInt =
    (solidNapiAddon.libcSolidMkstemp(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun mktemp(arg1: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMktemp(arg1.rawAddress.toString()) as String).toLong())

public actual fun atoll(arg1: ConstPtr): CLonglong =
    (solidNapiAddon.libcSolidAtoll(arg1.rawAddress.toString()) as String).toLong().toCLonglong()

public actual fun llabs(arg1: CLonglong): CLonglong =
    (solidNapiAddon.libcSolidLlabs(arg1.toLong().toString()) as String).toLong().toCLonglong()

public actual fun lldiv(arg1: CLonglong, arg2: CLonglong): LldivT {
    val kmRetLayout = LldivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        solidNapiAddon.libcSolidLldiv(arg1.toLong().toString(), arg2.toLong().toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun strtoll(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CLonglong =
    (solidNapiAddon.libcSolidStrtoll(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong().toCLonglong()

public actual fun strtoull(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CUlonglong =
    (solidNapiAddon.libcSolidStrtoull(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toULong().toCUlonglong()

public actual fun alignedAlloc(arg1: SizeT, arg2: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidAlignedAlloc(arg1.toLong().toString(), arg2.toLong().toString()) as String).toLong())

public actual fun atQuickExit(arg1: CFnPtr?): CInt =
    (solidNapiAddon.libcSolidAtQuickExit((arg1?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun quickExit(arg1: CInt) {
    solidNapiAddon.libcSolidQuickExit(arg1.toInt())
}

public actual fun setenv(arg1: ConstPtr, arg2: ConstPtr, arg3: CInt): CInt =
    (solidNapiAddon.libcSolidSetenv(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as Int).toCInt()

public actual fun unsetenv(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidUnsetenv(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun humanizeNumber(arg1: MutPtr, arg2: SizeT, arg3: Long, arg4: ConstPtr, arg5: CInt, arg6: CInt): CInt =
    (solidNapiAddon.libcSolidHumanizeNumber(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toString(), arg4.rawAddress.toString(), arg5.toInt(), arg6.toInt()) as Int).toCInt()

public actual fun dehumanizeNumber(arg1: ConstPtr, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidDehumanizeNumber(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun getenvR(arg1: ConstPtr, arg2: MutPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidGetenvR(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun heapsort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?): CInt =
    (solidNapiAddon.libcSolidHeapsort(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), (arg4?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun mergesort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?): CInt =
    (solidNapiAddon.libcSolidMergesort(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString(), (arg4?.rawAddress ?: 0L).toString()) as Int).toCInt()

public actual fun radixsort(arg1: MutPtr, arg2: CInt, arg3: ConstPtr, arg4: CUint): CInt =
    (solidNapiAddon.libcSolidRadixsort(arg1.rawAddress.toString(), arg2.toInt(), arg3.rawAddress.toString(), arg4.toInt()) as Int).toCInt()

public actual fun sradixsort(arg1: MutPtr, arg2: CInt, arg3: ConstPtr, arg4: CUint): CInt =
    (solidNapiAddon.libcSolidSradixsort(arg1.rawAddress.toString(), arg2.toInt(), arg3.rawAddress.toString(), arg4.toInt()) as Int).toCInt()

public actual fun getprogname(): ConstPtr =
    ConstPtr((solidNapiAddon.libcSolidGetprogname() as String).toLong())

public actual fun setprogname(arg1: ConstPtr) {
    solidNapiAddon.libcSolidSetprogname(arg1.rawAddress.toString())
}

public actual fun qabs(arg1: QuadT): QuadT =
    (solidNapiAddon.libcSolidQabs(arg1.toString()) as String).toLong()

public actual fun strtoq(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): QuadT =
    (solidNapiAddon.libcSolidStrtoq(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong()

public actual fun strtouq(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): UQuadT =
    (solidNapiAddon.libcSolidStrtouq(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toULong()

public actual fun strsuftoll(arg1: ConstPtr, arg2: ConstPtr, arg3: CLonglong, arg4: CLonglong): CLonglong =
    (solidNapiAddon.libcSolidStrsuftoll(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()) as String).toLong().toCLonglong()

public actual fun strsuftollx(arg1: ConstPtr, arg2: ConstPtr, arg3: CLonglong, arg4: CLonglong, arg5: MutPtr, arg6: SizeT): CLonglong =
    (solidNapiAddon.libcSolidStrsuftollx(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString(), arg5.rawAddress.toString(), arg6.toLong().toString()) as String).toLong().toCLonglong()

public actual fun l64aR(arg1: CLong, arg2: MutPtr, arg3: CInt): CInt =
    (solidNapiAddon.libcSolidL64aR(arg1.toLong().toString(), arg2.rawAddress.toString(), arg3.toInt()) as Int).toCInt()

public actual fun qdiv(arg1: QuadT, arg2: QuadT): QdivT {
    val kmRetLayout = QdivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        solidNapiAddon.libcSolidQdiv(arg1.toString(), arg2.toString(), kmRetAddr.toString())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

public actual fun strtolL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CLong =
    (solidNapiAddon.libcSolidStrtolL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toLong().toCLong()

public actual fun strtoulL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CUlong =
    (solidNapiAddon.libcSolidStrtoulL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toULong().toCUlong()

public actual fun strtollL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CLonglong =
    (solidNapiAddon.libcSolidStrtollL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toLong().toCLonglong()

public actual fun strtoullL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CUlonglong =
    (solidNapiAddon.libcSolidStrtoullL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toULong().toCUlonglong()

public actual fun strtoqL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): QuadT =
    (solidNapiAddon.libcSolidStrtoqL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toLong()

public actual fun strtouqL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): UQuadT =
    (solidNapiAddon.libcSolidStrtouqL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toULong()

public actual fun mbCurMaxL(arg1: LocaleT): SizeT =
    (solidNapiAddon.libcSolidMbCurMaxL(arg1.toLong().toString()) as String).toULong().toUsize()

public actual fun mblenL(arg1: ConstPtr, arg2: SizeT, arg3: LocaleT): CInt =
    (solidNapiAddon.libcSolidMblenL(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun mbstowcsL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    (solidNapiAddon.libcSolidMbstowcsL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()) as String).toULong().toUsize()

public actual fun wctombL(arg1: MutPtr, arg2: WcharT, arg3: LocaleT): CInt =
    (solidNapiAddon.libcSolidWctombL(arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()) as Int).toCInt()

public actual fun mbtowcL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): CInt =
    (solidNapiAddon.libcSolidMbtowcL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()) as Int).toCInt()

public actual fun wcstombsL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    (solidNapiAddon.libcSolidWcstombsL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()) as String).toULong().toUsize()

public actual fun memchr(arg1: ConstPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemchr(arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()) as String).toLong())

public actual fun memcmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidMemcmp(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun memcpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemcpy(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toLong())

public actual fun memmove(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemmove(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toLong())

public actual fun memset(arg1: MutPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemset(arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()) as String).toLong())

public actual fun strcat(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrcat(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun strchr(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrchr(arg1.rawAddress.toString(), arg2.toInt()) as String).toLong())

public actual fun strcmp(arg1: ConstPtr, arg2: ConstPtr): CInt =
    (solidNapiAddon.libcSolidStrcmp(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun strcoll(arg1: ConstPtr, arg2: ConstPtr): CInt =
    (solidNapiAddon.libcSolidStrcoll(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun strcpy(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrcpy(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun strcspn(arg1: ConstPtr, arg2: ConstPtr): SizeT =
    (solidNapiAddon.libcSolidStrcspn(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strerror(arg1: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrerror(arg1.toInt()) as String).toLong())

public actual fun strlen(arg1: ConstPtr): SizeT =
    (solidNapiAddon.libcSolidStrlen(arg1.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strncat(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrncat(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toLong())

public actual fun strncmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidStrncmp(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun strncpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrncpy(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toLong())

public actual fun strpbrk(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrpbrk(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun strrchr(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrrchr(arg1.rawAddress.toString(), arg2.toInt()) as String).toLong())

public actual fun strspn(arg1: ConstPtr, arg2: ConstPtr): SizeT =
    (solidNapiAddon.libcSolidStrspn(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toULong().toUsize()

public actual fun strstr(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrstr(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun strtok(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrtok(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun strtokR(arg1: MutPtr, arg2: ConstPtr, arg3: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrtokR(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as String).toLong())

public actual fun strerrorR(arg1: CInt, arg2: MutPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidStrerrorR(arg1.toInt(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun strxfrm(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    (solidNapiAddon.libcSolidStrxfrm(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toULong().toUsize()

public actual fun memccpy(arg1: MutPtr, arg2: ConstPtr, arg3: CInt, arg4: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemccpy(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt(), arg4.toLong().toString()) as String).toLong())

public actual fun strdup(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrdup(arg1.rawAddress.toString()) as String).toLong())

public actual fun stpcpy(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStpcpy(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun stpncpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStpncpy(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toLong())

public actual fun strnlen(arg1: ConstPtr, arg2: SizeT): SizeT =
    (solidNapiAddon.libcSolidStrnlen(arg1.rawAddress.toString(), arg2.toLong().toString()) as String).toULong().toUsize()

public actual fun memmem(arg1: ConstPtr, arg2: SizeT, arg3: ConstPtr, arg4: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemmem(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.toLong().toString()) as String).toLong())

public actual fun strcasestr(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrcasestr(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun strlcat(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    (solidNapiAddon.libcSolidStrlcat(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toULong().toUsize()

public actual fun strlcpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    (solidNapiAddon.libcSolidStrlcpy(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toULong().toUsize()

public actual fun strsep(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrsep(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun stresep(arg1: MutPtr, arg2: ConstPtr, arg3: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStresep(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toInt()) as String).toLong())

public actual fun strndup(arg1: ConstPtr, arg2: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrndup(arg1.rawAddress.toString(), arg2.toLong().toString()) as String).toLong())

public actual fun memrchr(arg1: ConstPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemrchr(arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()) as String).toLong())

public actual fun explicitMemset(arg1: MutPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidExplicitMemset(arg1.rawAddress.toString(), arg2.toInt(), arg3.toLong().toString()) as String).toLong())

public actual fun consttimeMemequal(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidConsttimeMemequal(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun strcollL(arg1: ConstPtr, arg2: ConstPtr, arg3: LocaleT): CInt =
    (solidNapiAddon.libcSolidStrcollL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun strxfrmL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    (solidNapiAddon.libcSolidStrxfrmL(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString(), arg4.toLong().toString()) as String).toULong().toUsize()

public actual fun strerrorL(arg1: CInt, arg2: LocaleT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidStrerrorL(arg1.toInt(), arg2.toLong().toString()) as String).toLong())

public actual fun bcmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidBcmp(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun bcopy(arg1: ConstPtr, arg2: MutPtr, arg3: SizeT) {
    solidNapiAddon.libcSolidBcopy(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString())
}

public actual fun bzero(arg1: MutPtr, arg2: SizeT) {
    solidNapiAddon.libcSolidBzero(arg1.rawAddress.toString(), arg2.toLong().toString())
}

public actual fun ffs(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidFfs(arg1.toInt()) as Int).toCInt()

public actual fun popcount(arg1: CUint): CUint =
    (solidNapiAddon.libcSolidPopcount(arg1.toInt()) as Int).toCUint()

public actual fun popcountl(arg1: CUlong): CUint =
    (solidNapiAddon.libcSolidPopcountl(arg1.toLong().toString()) as Int).toCUint()

public actual fun popcountll(arg1: CUlonglong): CUint =
    (solidNapiAddon.libcSolidPopcountll(arg1.toLong().toString()) as Int).toCUint()

public actual fun popcount32(arg1: kotlin.UInt): CUint =
    (solidNapiAddon.libcSolidPopcount32(arg1.toInt()) as Int).toCUint()

public actual fun popcount64(arg1: kotlin.ULong): CUint =
    (solidNapiAddon.libcSolidPopcount64(arg1.toLong().toString()) as Int).toCUint()

public actual fun rindex(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr((solidNapiAddon.libcSolidRindex(arg1.rawAddress.toString(), arg2.toInt()) as String).toLong())

public actual fun strcasecmp(arg1: ConstPtr, arg2: ConstPtr): CInt =
    (solidNapiAddon.libcSolidStrcasecmp(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun strncasecmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    (solidNapiAddon.libcSolidStrncasecmp(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.toLong().toString()) as Int).toCInt()

public actual fun signal(arg1: CInt, arg2: SighandlerT): SighandlerT =
    (solidNapiAddon.libcSolidSignal(arg1.toInt(), arg2.toLong().toString()) as String).toULong().toUsize()

public actual fun raise(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidRaise(arg1.toInt()) as Int).toCInt()

public actual fun asctime(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidAsctime(arg1.rawAddress.toString()) as String).toLong())

public actual fun clock(): ClockT =
    (solidNapiAddon.libcSolidClock() as Int).toCUint()

public actual fun ctime(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidCtime(arg1.rawAddress.toString()) as String).toLong())

public actual fun difftime(arg1: TimeT, arg2: TimeT): Double =
    (solidNapiAddon.libcSolidDifftime(arg1.toString(), arg2.toString()) as Double)

public actual fun gmtime(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGmtime(arg1.rawAddress.toString()) as String).toLong())

public actual fun localtime(arg1: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidLocaltime(arg1.rawAddress.toString()) as String).toLong())

public actual fun time(arg1: MutPtr): TimeT =
    (solidNapiAddon.libcSolidTime(arg1.rawAddress.toString()) as String).toLong()

public actual fun mktime(arg1: MutPtr): TimeT =
    (solidNapiAddon.libcSolidMktime(arg1.rawAddress.toString()) as String).toLong()

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    (solidNapiAddon.libcSolidStrftime(arg1.rawAddress.toString(), arg2.toLong().toString(), arg3.rawAddress.toString(), arg4.rawAddress.toString()) as String).toULong().toUsize()

public actual fun utime(arg1: ConstPtr, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidUtime(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun asctimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidAsctimeR(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun ctimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidCtimeR(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun gmtimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGmtimeR(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun localtimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidLocaltimeR(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as String).toLong())

public actual fun stat(arg1: ConstPtr, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidStat(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun lstat(arg1: ConstPtr, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidLstat(arg1.rawAddress.toString(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun fstat(arg1: CInt, arg2: MutPtr): CInt =
    (solidNapiAddon.libcSolidFstat(arg1.toInt(), arg2.rawAddress.toString()) as Int).toCInt()

public actual fun chmod(arg1: ConstPtr, arg2: ModeT): CInt =
    (solidNapiAddon.libcSolidChmod(arg1.rawAddress.toString(), arg2.toInt()) as Int).toCInt()

public actual fun mkdir(arg1: ConstPtr, arg2: ModeT): CInt =
    (solidNapiAddon.libcSolidMkdir(arg1.rawAddress.toString(), arg2.toInt()) as Int).toCInt()

public actual fun open(arg1: ConstPtr, arg2: CInt, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidOpen(arg1.rawAddress.toString(), arg2.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun creat(arg1: ConstPtr, arg2: CInt): CInt =
    (solidNapiAddon.libcSolidCreat(arg1.rawAddress.toString(), arg2.toInt()) as Int).toCInt()

public actual fun close(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidClose(arg1.toInt()) as Int).toCInt()

public actual fun read(arg1: CInt, arg2: MutPtr, arg3: CInt): CInt =
    (solidNapiAddon.libcSolidRead(arg1.toInt(), arg2.rawAddress.toString(), arg3.toInt()) as Int).toCInt()

public actual fun write(arg1: CInt, arg2: ConstPtr, arg3: CInt): CInt =
    (solidNapiAddon.libcSolidWrite(arg1.toInt(), arg2.rawAddress.toString(), arg3.toInt()) as Int).toCInt()

public actual fun unlink(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidUnlink(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun tell(arg1: CInt): CLong =
    (solidNapiAddon.libcSolidTell(arg1.toInt()) as String).toLong().toCLong()

public actual fun dup(arg1: CInt): CInt =
    (solidNapiAddon.libcSolidDup(arg1.toInt()) as Int).toCInt()

public actual fun dup2(arg1: CInt, arg2: CInt): CInt =
    (solidNapiAddon.libcSolidDup2(arg1.toInt(), arg2.toInt()) as Int).toCInt()

public actual fun access(arg1: ConstPtr, arg2: CInt): CInt =
    (solidNapiAddon.libcSolidAccess(arg1.rawAddress.toString(), arg2.toInt()) as Int).toCInt()

public actual fun rmdir(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidRmdir(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun chdir(arg1: ConstPtr): CInt =
    (solidNapiAddon.libcSolidChdir(arg1.rawAddress.toString()) as Int).toCInt()

public actual fun getwd(arg1: MutPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGetwd(arg1.rawAddress.toString()) as String).toLong())

public actual fun getcwd(arg1: MutPtr, arg2: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidGetcwd(arg1.rawAddress.toString(), arg2.toLong().toString()) as String).toLong())

public actual fun getopt(arg1: CInt, arg2: MutPtr, arg3: ConstPtr): CInt =
    (solidNapiAddon.libcSolidGetopt(arg1.toInt(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun getsubopt(arg1: MutPtr, arg2: ConstPtr, arg3: MutPtr): CInt =
    (solidNapiAddon.libcSolidGetsubopt(arg1.rawAddress.toString(), arg2.rawAddress.toString(), arg3.rawAddress.toString()) as Int).toCInt()

public actual fun fcntl(arg1: CInt, arg2: CInt, vararg variadicArgs: Long): CInt =
    (solidNapiAddon.libcSolidFcntl(arg1.toInt(), arg2.toInt(), variadicArgs.size.coerceAtMost(4), (if (variadicArgs.size > 0) variadicArgs[0] else 0L).toString(), (if (variadicArgs.size > 1) variadicArgs[1] else 0L).toString(), (if (variadicArgs.size > 2) variadicArgs[2] else 0L).toString(), (if (variadicArgs.size > 3) variadicArgs[3] else 0L).toString()) as Int).toCInt()

public actual fun getpid(): PidT =
    (solidNapiAddon.libcSolidGetpid() as Int)

public actual fun sleep(arg1: CUint): CUint =
    (solidNapiAddon.libcSolidSleep(arg1.toInt()) as Int).toCUint()

public actual fun usleep(arg1: UsecondsT): CInt =
    (solidNapiAddon.libcSolidUsleep(arg1.toInt()) as Int).toCInt()

public actual fun localeconv(): MutPtr =
    MutPtr((solidNapiAddon.libcSolidLocaleconv() as String).toLong())

public actual fun setlocale(arg1: CInt, arg2: ConstPtr): MutPtr =
    MutPtr((solidNapiAddon.libcSolidSetlocale(arg1.toInt(), arg2.rawAddress.toString()) as String).toLong())

public actual fun duplocale(arg1: LocaleT): LocaleT =
    (solidNapiAddon.libcSolidDuplocale(arg1.toLong().toString()) as String).toULong().toUsize()

public actual fun freelocale(arg1: LocaleT) {
    solidNapiAddon.libcSolidFreelocale(arg1.toLong().toString())
}

public actual fun localeconvL(arg1: LocaleT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidLocaleconvL(arg1.toLong().toString()) as String).toLong())

public actual fun newlocale(arg1: CInt, arg2: ConstPtr, arg3: LocaleT): LocaleT =
    (solidNapiAddon.libcSolidNewlocale(arg1.toInt(), arg2.rawAddress.toString(), arg3.toLong().toString()) as String).toULong().toUsize()

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr((solidNapiAddon.libcSolidNlLanginfo(item.toLong().toString()) as String).toLong())

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidNlLanginfoL(item.toLong().toString(), locale.toLong().toString()) as String).toLong())

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr((solidNapiAddon.libcSolidMemalign(align.toLong().toString(), size.toLong().toString()) as String).toLong())

public actual fun lseek(arg1: CInt, arg2: OffT, arg3: CInt): OffT =
    (solidNapiAddon.libcSolidLseek(arg1.toInt(), arg2.toString(), arg3.toInt()) as String).toLong()
