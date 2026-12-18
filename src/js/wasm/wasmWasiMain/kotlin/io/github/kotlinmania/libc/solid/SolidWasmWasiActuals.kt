@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcSolidGetOPTARG")
private external fun wasiLibcSolidGetOPTARG(): Int

@kotlin.wasm.WasmImport("libc", "libcSolidSetOPTARG")
private external fun wasiLibcSolidSetOPTARG(p0: Int)

public actual var OPTARG: MutPtr
    get() = MutPtr(wasiLibcSolidGetOPTARG().toUInt().toLong())
    set(value) {
        wasiLibcSolidSetOPTARG(value.rawAddress.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcSolidGetOPTERR")
private external fun wasiLibcSolidGetOPTERR(): Int

@kotlin.wasm.WasmImport("libc", "libcSolidSetOPTERR")
private external fun wasiLibcSolidSetOPTERR(p0: Int)

public actual var OPTERR: CInt
    get() = wasiLibcSolidGetOPTERR().toCInt()
    set(value) {
        wasiLibcSolidSetOPTERR(value.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcSolidGetOPTIND")
private external fun wasiLibcSolidGetOPTIND(): Int

@kotlin.wasm.WasmImport("libc", "libcSolidSetOPTIND")
private external fun wasiLibcSolidSetOPTIND(p0: Int)

public actual var OPTIND: CInt
    get() = wasiLibcSolidGetOPTIND().toCInt()
    set(value) {
        wasiLibcSolidSetOPTIND(value.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcSolidGetOPTOPT")
private external fun wasiLibcSolidGetOPTOPT(): Int

@kotlin.wasm.WasmImport("libc", "libcSolidSetOPTOPT")
private external fun wasiLibcSolidSetOPTOPT(p0: Int)

public actual var OPTOPT: CInt
    get() = wasiLibcSolidGetOPTOPT().toCInt()
    set(value) {
        wasiLibcSolidSetOPTOPT(value.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcSolidGetOPTRESET")
private external fun wasiLibcSolidGetOPTRESET(): Int

@kotlin.wasm.WasmImport("libc", "libcSolidSetOPTRESET")
private external fun wasiLibcSolidSetOPTRESET(p0: Int)

public actual var OPTRESET: CInt
    get() = wasiLibcSolidGetOPTRESET().toCInt()
    set(value) {
        wasiLibcSolidSetOPTRESET(value.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcSolidGetSUBOPTARG")
private external fun wasiLibcSolidGetSUBOPTARG(): Int

@kotlin.wasm.WasmImport("libc", "libcSolidSetSUBOPTARG")
private external fun wasiLibcSolidSetSUBOPTARG(p0: Int)

public actual var SUBOPTARG: MutPtr
    get() = MutPtr(wasiLibcSolidGetSUBOPTARG().toUInt().toLong())
    set(value) {
        wasiLibcSolidSetSUBOPTARG(value.rawAddress.toInt())
    }

@kotlin.wasm.WasmImport("libc", "libcSolidIsalnum")
private external fun wasiLibcSolidIsalnum(p0: Int): Int

public actual fun isalnum(c: CInt): CInt =
    wasiLibcSolidIsalnum(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsalpha")
private external fun wasiLibcSolidIsalpha(p0: Int): Int

public actual fun isalpha(c: CInt): CInt =
    wasiLibcSolidIsalpha(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIscntrl")
private external fun wasiLibcSolidIscntrl(p0: Int): Int

public actual fun iscntrl(c: CInt): CInt =
    wasiLibcSolidIscntrl(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsdigit")
private external fun wasiLibcSolidIsdigit(p0: Int): Int

public actual fun isdigit(c: CInt): CInt =
    wasiLibcSolidIsdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsgraph")
private external fun wasiLibcSolidIsgraph(p0: Int): Int

public actual fun isgraph(c: CInt): CInt =
    wasiLibcSolidIsgraph(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIslower")
private external fun wasiLibcSolidIslower(p0: Int): Int

public actual fun islower(c: CInt): CInt =
    wasiLibcSolidIslower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsprint")
private external fun wasiLibcSolidIsprint(p0: Int): Int

public actual fun isprint(c: CInt): CInt =
    wasiLibcSolidIsprint(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIspunct")
private external fun wasiLibcSolidIspunct(p0: Int): Int

public actual fun ispunct(c: CInt): CInt =
    wasiLibcSolidIspunct(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsspace")
private external fun wasiLibcSolidIsspace(p0: Int): Int

public actual fun isspace(c: CInt): CInt =
    wasiLibcSolidIsspace(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsupper")
private external fun wasiLibcSolidIsupper(p0: Int): Int

public actual fun isupper(c: CInt): CInt =
    wasiLibcSolidIsupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsxdigit")
private external fun wasiLibcSolidIsxdigit(p0: Int): Int

public actual fun isxdigit(c: CInt): CInt =
    wasiLibcSolidIsxdigit(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIsblank")
private external fun wasiLibcSolidIsblank(p0: Int): Int

public actual fun isblank(c: CInt): CInt =
    wasiLibcSolidIsblank(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidTolower")
private external fun wasiLibcSolidTolower(p0: Int): Int

public actual fun tolower(c: CInt): CInt =
    wasiLibcSolidTolower(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidToupper")
private external fun wasiLibcSolidToupper(p0: Int): Int

public actual fun toupper(c: CInt): CInt =
    wasiLibcSolidToupper(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetStdioFile")
private external fun wasiLibcSolidGetStdioFile(p0: Int): Int

public actual fun getStdioFile(fileno: CInt): MutPtr =
    MutPtr(wasiLibcSolidGetStdioFile(fileno.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidClearerr")
private external fun wasiLibcSolidClearerr(p0: Int)

public actual fun clearerr(arg1: MutPtr) {
    wasiLibcSolidClearerr(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidFclose")
private external fun wasiLibcSolidFclose(p0: Int): Int

public actual fun fclose(arg1: MutPtr): CInt =
    wasiLibcSolidFclose(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFeof")
private external fun wasiLibcSolidFeof(p0: Int): Int

public actual fun feof(arg1: MutPtr): CInt =
    wasiLibcSolidFeof(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFerror")
private external fun wasiLibcSolidFerror(p0: Int): Int

public actual fun ferror(arg1: MutPtr): CInt =
    wasiLibcSolidFerror(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFflush")
private external fun wasiLibcSolidFflush(p0: Int): Int

public actual fun fflush(arg1: MutPtr): CInt =
    wasiLibcSolidFflush(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFgetc")
private external fun wasiLibcSolidFgetc(p0: Int): Int

public actual fun fgetc(arg1: MutPtr): CInt =
    wasiLibcSolidFgetc(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFgets")
private external fun wasiLibcSolidFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(arg1: MutPtr, arg2: CInt, arg3: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidFgets(arg1.rawAddress.toInt(), arg2.toInt(), arg3.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidFopen")
private external fun wasiLibcSolidFopen(p0: Int, p1: Int): Int

public actual fun fopen(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidFopen(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidFprintf")
private external fun wasiLibcSolidFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidFprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFputc")
private external fun wasiLibcSolidFputc(p0: Int, p1: Int): Int

public actual fun fputc(arg1: CInt, arg2: MutPtr): CInt =
    wasiLibcSolidFputc(arg1.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFputs")
private external fun wasiLibcSolidFputs(p0: Int, p1: Int): Int

public actual fun fputs(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasiLibcSolidFputs(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFread")
private external fun wasiLibcSolidFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: MutPtr): SizeT =
    wasiLibcSolidFread(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toLong(), arg4.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidFreopen")
private external fun wasiLibcSolidFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(arg1: ConstPtr, arg2: ConstPtr, arg3: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidFreopen(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidFscanf")
private external fun wasiLibcSolidFscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidFscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFseek")
private external fun wasiLibcSolidFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(arg1: MutPtr, arg2: CLong, arg3: CInt): CInt =
    wasiLibcSolidFseek(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFtell")
private external fun wasiLibcSolidFtell(p0: Int): Long

public actual fun ftell(arg1: MutPtr): CLong =
    wasiLibcSolidFtell(arg1.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidFwrite")
private external fun wasiLibcSolidFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(arg1: ConstPtr, arg2: SizeT, arg3: SizeT, arg4: MutPtr): SizeT =
    wasiLibcSolidFwrite(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toLong(), arg4.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidGetc")
private external fun wasiLibcSolidGetc(p0: Int): Int

public actual fun getc(arg1: MutPtr): CInt =
    wasiLibcSolidGetc(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetchar")
private external fun wasiLibcSolidGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcSolidGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPerror")
private external fun wasiLibcSolidPerror(p0: Int)

public actual fun perror(arg1: ConstPtr) {
    wasiLibcSolidPerror(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidPrintf")
private external fun wasiLibcSolidPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidPrintf(arg1.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPutc")
private external fun wasiLibcSolidPutc(p0: Int, p1: Int): Int

public actual fun putc(arg1: CInt, arg2: MutPtr): CInt =
    wasiLibcSolidPutc(arg1.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPutchar")
private external fun wasiLibcSolidPutchar(p0: Int): Int

public actual fun putchar(arg1: CInt): CInt =
    wasiLibcSolidPutchar(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPuts")
private external fun wasiLibcSolidPuts(p0: Int): Int

public actual fun puts(arg1: ConstPtr): CInt =
    wasiLibcSolidPuts(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRemove")
private external fun wasiLibcSolidRemove(p0: Int): Int

public actual fun remove(arg1: ConstPtr): CInt =
    wasiLibcSolidRemove(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRewind")
private external fun wasiLibcSolidRewind(p0: Int)

public actual fun rewind(arg1: MutPtr) {
    wasiLibcSolidRewind(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidScanf")
private external fun wasiLibcSolidScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidScanf(arg1.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSetbuf")
private external fun wasiLibcSolidSetbuf(p0: Int, p1: Int)

public actual fun setbuf(arg1: MutPtr, arg2: MutPtr) {
    wasiLibcSolidSetbuf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidSetvbuf")
private external fun wasiLibcSolidSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(arg1: MutPtr, arg2: MutPtr, arg3: CInt, arg4: SizeT): CInt =
    wasiLibcSolidSetvbuf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSscanf")
private external fun wasiLibcSolidSscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sscanf(arg1: ConstPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidSscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidTmpfile")
private external fun wasiLibcSolidTmpfile(): Int

public actual fun tmpfile(): MutPtr =
    MutPtr(wasiLibcSolidTmpfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidUngetc")
private external fun wasiLibcSolidUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(arg1: CInt, arg2: MutPtr): CInt =
    wasiLibcSolidUngetc(arg1.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVfprintf")
private external fun wasiLibcSolidVfprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vfprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVfprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVprintf")
private external fun wasiLibcSolidVprintf(p0: Int, p1: Int): Int

public actual fun vprintf(arg1: ConstPtr, arg2: VaList): CInt =
    wasiLibcSolidVprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGets")
private external fun wasiLibcSolidGets(p0: Int): Int

public actual fun gets(arg1: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidGets(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidSprintf")
private external fun wasiLibcSolidSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidSprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidTmpnam")
private external fun wasiLibcSolidTmpnam(p0: Int): Int

public actual fun tmpnam(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidTmpnam(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidVsprintf")
private external fun wasiLibcSolidVsprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vsprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVsprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRename")
private external fun wasiLibcSolidRename(p0: Int, p1: Int): Int

public actual fun rename(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasiLibcSolidRename(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAsiprintf")
private external fun wasiLibcSolidAsiprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun asiprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidAsiprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFiprintf")
private external fun wasiLibcSolidFiprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fiprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidFiprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFiscanf")
private external fun wasiLibcSolidFiscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fiscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidFiscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIprintf")
private external fun wasiLibcSolidIprintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun iprintf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidIprintf(arg1.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidIscanf")
private external fun wasiLibcSolidIscanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun iscanf(arg1: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidIscanf(arg1.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSiprintf")
private external fun wasiLibcSolidSiprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun siprintf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidSiprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSiscanf")
private external fun wasiLibcSolidSiscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun siscanf(arg1: MutPtr, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidSiscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSniprintf")
private external fun wasiLibcSolidSniprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun sniprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidSniprintf(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVasiprintf")
private external fun wasiLibcSolidVasiprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vasiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVasiprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVfiprintf")
private external fun wasiLibcSolidVfiprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vfiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVfiprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVfiscanf")
private external fun wasiLibcSolidVfiscanf(p0: Int, p1: Int, p2: Int): Int

public actual fun vfiscanf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVfiscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidViprintf")
private external fun wasiLibcSolidViprintf(p0: Int, p1: Int): Int

public actual fun viprintf(arg1: ConstPtr, arg2: VaList): CInt =
    wasiLibcSolidViprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidViscanf")
private external fun wasiLibcSolidViscanf(p0: Int, p1: Int): Int

public actual fun viscanf(arg1: ConstPtr, arg2: VaList): CInt =
    wasiLibcSolidViscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVsiprintf")
private external fun wasiLibcSolidVsiprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vsiprintf(arg1: MutPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVsiprintf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVsiscanf")
private external fun wasiLibcSolidVsiscanf(p0: Int, p1: Int, p2: Int): Int

public actual fun vsiscanf(arg1: ConstPtr, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVsiscanf(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVsniprintf")
private external fun wasiLibcSolidVsniprintf(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun vsniprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: VaList): CInt =
    wasiLibcSolidVsniprintf(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), arg4.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVdiprintf")
private external fun wasiLibcSolidVdiprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vdiprintf(arg1: CInt, arg2: ConstPtr, arg3: VaList): CInt =
    wasiLibcSolidVdiprintf(arg1.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidDiprintf")
private external fun wasiLibcSolidDiprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun diprintf(arg1: CInt, arg2: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidDiprintf(arg1.toInt(), arg2.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFgetpos")
private external fun wasiLibcSolidFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(arg1: MutPtr, arg2: MutPtr): CInt =
    wasiLibcSolidFgetpos(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFsetpos")
private external fun wasiLibcSolidFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(arg1: MutPtr, arg2: ConstPtr): CInt =
    wasiLibcSolidFsetpos(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFdopen")
private external fun wasiLibcSolidFdopen(p0: Int, p1: Int): Int

public actual fun fdopen(arg1: CInt, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidFdopen(arg1.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidFileno")
private external fun wasiLibcSolidFileno(p0: Int): Int

public actual fun fileno(arg1: MutPtr): CInt =
    wasiLibcSolidFileno(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFlockfile")
private external fun wasiLibcSolidFlockfile(p0: Int)

public actual fun flockfile(arg1: MutPtr) {
    wasiLibcSolidFlockfile(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidFtrylockfile")
private external fun wasiLibcSolidFtrylockfile(p0: Int): Int

public actual fun ftrylockfile(arg1: MutPtr): CInt =
    wasiLibcSolidFtrylockfile(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFunlockfile")
private external fun wasiLibcSolidFunlockfile(p0: Int)

public actual fun funlockfile(arg1: MutPtr) {
    wasiLibcSolidFunlockfile(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidGetcUnlocked")
private external fun wasiLibcSolidGetcUnlocked(p0: Int): Int

public actual fun getcUnlocked(arg1: MutPtr): CInt =
    wasiLibcSolidGetcUnlocked(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetcharUnlocked")
private external fun wasiLibcSolidGetcharUnlocked(): Int

public actual fun getcharUnlocked(): CInt =
    wasiLibcSolidGetcharUnlocked().toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPutcUnlocked")
private external fun wasiLibcSolidPutcUnlocked(p0: Int, p1: Int): Int

public actual fun putcUnlocked(arg1: CInt, arg2: MutPtr): CInt =
    wasiLibcSolidPutcUnlocked(arg1.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPutcharUnlocked")
private external fun wasiLibcSolidPutcharUnlocked(p0: Int): Int

public actual fun putcharUnlocked(arg1: CInt): CInt =
    wasiLibcSolidPutcharUnlocked(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSnprintf")
private external fun wasiLibcSolidSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcSolidSnprintf(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidVsnprintf")
private external fun wasiLibcSolidVsnprintf(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun vsnprintf(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: VaList): CInt =
    wasiLibcSolidVsnprintf(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), arg4.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetw")
private external fun wasiLibcSolidGetw(p0: Int): Int

public actual fun getw(arg1: MutPtr): CInt =
    wasiLibcSolidGetw(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPutw")
private external fun wasiLibcSolidPutw(p0: Int, p1: Int): Int

public actual fun putw(arg1: CInt, arg2: MutPtr): CInt =
    wasiLibcSolidPutw(arg1.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidTempnam")
private external fun wasiLibcSolidTempnam(p0: Int, p1: Int): Int

public actual fun tempnam(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidTempnam(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidFseeko")
private external fun wasiLibcSolidFseeko(p0: Int, p1: Long, p2: Int): Int

public actual fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt =
    wasiLibcSolidFseeko(stream.rawAddress.toInt(), offset, whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFtello")
private external fun wasiLibcSolidFtello(p0: Int): Long

public actual fun ftello(stream: MutPtr): OffT =
    wasiLibcSolidFtello(stream.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidAtof")
private external fun wasiLibcSolidAtof(p0: Int): Double

public actual fun atof(arg1: ConstPtr): Double =
    wasiLibcSolidAtof(arg1.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtod")
private external fun wasiLibcSolidStrtod(p0: Int, p1: Int): Double

public actual fun strtod(arg1: ConstPtr, arg2: MutPtr): Double =
    wasiLibcSolidStrtod(arg1.rawAddress.toInt(), arg2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidDrand48")
private external fun wasiLibcSolidDrand48(): Double

public actual fun drand48(): Double =
    wasiLibcSolidDrand48()

@kotlin.wasm.WasmImport("libc", "libcSolidErand48")
private external fun wasiLibcSolidErand48(p0: Int): Double

public actual fun erand48(arg1: MutPtr): Double =
    wasiLibcSolidErand48(arg1.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtof")
private external fun wasiLibcSolidStrtof(p0: Int, p1: Int): Float

public actual fun strtof(arg1: ConstPtr, arg2: MutPtr): Float =
    wasiLibcSolidStrtof(arg1.rawAddress.toInt(), arg2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtold")
private external fun wasiLibcSolidStrtold(p0: Int, p1: Int): Double

public actual fun strtold(arg1: ConstPtr, arg2: MutPtr): Double =
    wasiLibcSolidStrtold(arg1.rawAddress.toInt(), arg2.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtodL")
private external fun wasiLibcSolidStrtodL(p0: Int, p1: Int, p2: Long): Double

public actual fun strtodL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Double =
    wasiLibcSolidStrtodL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtofL")
private external fun wasiLibcSolidStrtofL(p0: Int, p1: Int, p2: Long): Float

public actual fun strtofL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Float =
    wasiLibcSolidStrtofL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoldL")
private external fun wasiLibcSolidStrtoldL(p0: Int, p1: Int, p2: Long): Double

public actual fun strtoldL(arg1: ConstPtr, arg2: MutPtr, arg3: LocaleT): Double =
    wasiLibcSolidStrtoldL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidExit")
private external fun wasiLibcSolidExit(p0: Int)

public actual fun exit(arg1: CInt): Nothing {
    wasiLibcSolidExit(arg1.toInt())
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcSolidAbort")
private external fun wasiLibcSolidAbort()

public actual fun abort(): Nothing {
    wasiLibcSolidAbort()
    kmAbort()
}

@kotlin.wasm.WasmImport("libc", "libcSolidAbs")
private external fun wasiLibcSolidAbs(p0: Int): Int

public actual fun abs(arg1: CInt): CInt =
    wasiLibcSolidAbs(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAtexit")
private external fun wasiLibcSolidAtexit(p0: Int): Int

public actual fun atexit(arg1: CFnPtr?): CInt =
    wasiLibcSolidAtexit((arg1?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAtoi")
private external fun wasiLibcSolidAtoi(p0: Int): Int

public actual fun atoi(arg1: ConstPtr): CInt =
    wasiLibcSolidAtoi(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAtol")
private external fun wasiLibcSolidAtol(p0: Int): Long

public actual fun atol(arg1: ConstPtr): CLong =
    wasiLibcSolidAtol(arg1.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidItoa")
private external fun wasiLibcSolidItoa(p0: Int, p1: Int, p2: Int): Int

public actual fun itoa(arg1: CInt, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr(wasiLibcSolidItoa(arg1.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidLtoa")
private external fun wasiLibcSolidLtoa(p0: Long, p1: Int, p2: Int): Int

public actual fun ltoa(arg1: CLong, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr(wasiLibcSolidLtoa(arg1.toLong(), arg2.rawAddress.toInt(), arg3.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidUltoa")
private external fun wasiLibcSolidUltoa(p0: Long, p1: Int, p2: Int): Int

public actual fun ultoa(arg1: CUlong, arg2: MutPtr, arg3: CInt): MutPtr =
    MutPtr(wasiLibcSolidUltoa(arg1.toLong(), arg2.rawAddress.toInt(), arg3.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidBsearch")
private external fun wasiLibcSolidBsearch(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int): Int

public actual fun bsearch(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT, arg4: SizeT, arg5: CFnPtr?): MutPtr =
    MutPtr(wasiLibcSolidBsearch(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong(), (arg5?.rawAddress ?: 0L).toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidCalloc")
private external fun wasiLibcSolidCalloc(p0: Long, p1: Long): Int

public actual fun calloc(arg1: SizeT, arg2: SizeT): MutPtr =
    MutPtr(wasiLibcSolidCalloc(arg1.toLong(), arg2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidDiv")
private external fun wasiLibcSolidDiv(p0: Int, p1: Int, p2: Int)

public actual fun div(arg1: CInt, arg2: CInt): DivT {
    val kmRetLayout = DivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcSolidDiv(arg1.toInt(), arg2.toInt(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcSolidFree")
private external fun wasiLibcSolidFree(p0: Int)

public actual fun free(arg1: MutPtr) {
    wasiLibcSolidFree(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidGetenv")
private external fun wasiLibcSolidGetenv(p0: Int): Int

public actual fun getenv(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidGetenv(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidLabs")
private external fun wasiLibcSolidLabs(p0: Long): Long

public actual fun labs(arg1: CLong): CLong =
    wasiLibcSolidLabs(arg1.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidLdiv")
private external fun wasiLibcSolidLdiv(p0: Long, p1: Long, p2: Int)

public actual fun ldiv(arg1: CLong, arg2: CLong): LdivT {
    val kmRetLayout = LdivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcSolidLdiv(arg1.toLong(), arg2.toLong(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcSolidMalloc")
private external fun wasiLibcSolidMalloc(p0: Long): Int

public actual fun malloc(arg1: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMalloc(arg1.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidQsort")
private external fun wasiLibcSolidQsort(p0: Int, p1: Long, p2: Long, p3: Int)

public actual fun qsort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?) {
    wasiLibcSolidQsort(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toLong(), (arg4?.rawAddress ?: 0L).toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidRand")
private external fun wasiLibcSolidRand(): Int

public actual fun rand(): CInt =
    wasiLibcSolidRand().toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRealloc")
private external fun wasiLibcSolidRealloc(p0: Int, p1: Long): Int

public actual fun realloc(arg1: MutPtr, arg2: SizeT): MutPtr =
    MutPtr(wasiLibcSolidRealloc(arg1.rawAddress.toInt(), arg2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidSrand")
private external fun wasiLibcSolidSrand(p0: Int)

public actual fun srand(arg1: CUint) {
    wasiLibcSolidSrand(arg1.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidStrtol")
private external fun wasiLibcSolidStrtol(p0: Int, p1: Int, p2: Int): Long

public actual fun strtol(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CLong =
    wasiLibcSolidStrtol(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoul")
private external fun wasiLibcSolidStrtoul(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoul(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CUlong =
    wasiLibcSolidStrtoul(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcSolidMblen")
private external fun wasiLibcSolidMblen(p0: Int, p1: Long): Int

public actual fun mblen(arg1: ConstPtr, arg2: SizeT): CInt =
    wasiLibcSolidMblen(arg1.rawAddress.toInt(), arg2.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMbstowcs")
private external fun wasiLibcSolidMbstowcs(p0: Int, p1: Int, p2: Long): Long

public actual fun mbstowcs(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasiLibcSolidMbstowcs(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidWctomb")
private external fun wasiLibcSolidWctomb(p0: Int, p1: Int): Int

public actual fun wctomb(arg1: MutPtr, arg2: WcharT): CInt =
    wasiLibcSolidWctomb(arg1.rawAddress.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMbtowc")
private external fun wasiLibcSolidMbtowc(p0: Int, p1: Int, p2: Long): Int

public actual fun mbtowc(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasiLibcSolidMbtowc(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidWcstombs")
private external fun wasiLibcSolidWcstombs(p0: Int, p1: Int, p2: Long): Long

public actual fun wcstombs(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasiLibcSolidWcstombs(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidRandR")
private external fun wasiLibcSolidRandR(p0: Int): Int

public actual fun randR(arg1: MutPtr): CInt =
    wasiLibcSolidRandR(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidJrand48")
private external fun wasiLibcSolidJrand48(p0: Int): Long

public actual fun jrand48(arg1: MutPtr): CLong =
    wasiLibcSolidJrand48(arg1.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidLcong48")
private external fun wasiLibcSolidLcong48(p0: Int)

public actual fun lcong48(arg1: MutPtr) {
    wasiLibcSolidLcong48(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidLrand48")
private external fun wasiLibcSolidLrand48(): Long

public actual fun lrand48(): CLong =
    wasiLibcSolidLrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidMrand48")
private external fun wasiLibcSolidMrand48(): Long

public actual fun mrand48(): CLong =
    wasiLibcSolidMrand48().toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidNrand48")
private external fun wasiLibcSolidNrand48(p0: Int): Long

public actual fun nrand48(arg1: MutPtr): CLong =
    wasiLibcSolidNrand48(arg1.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidSeed48")
private external fun wasiLibcSolidSeed48(p0: Int): Int

public actual fun seed48(arg1: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidSeed48(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidSrand48")
private external fun wasiLibcSolidSrand48(p0: Long)

public actual fun srand48(arg1: CLong) {
    wasiLibcSolidSrand48(arg1.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcSolidPutenv")
private external fun wasiLibcSolidPutenv(p0: Int): Int

public actual fun putenv(arg1: MutPtr): CInt =
    wasiLibcSolidPutenv(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidA64l")
private external fun wasiLibcSolidA64l(p0: Int): Long

public actual fun a64l(arg1: ConstPtr): CLong =
    wasiLibcSolidA64l(arg1.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidL64a")
private external fun wasiLibcSolidL64a(p0: Long): Int

public actual fun l64a(arg1: CLong): MutPtr =
    MutPtr(wasiLibcSolidL64a(arg1.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidRandom")
private external fun wasiLibcSolidRandom(): Long

public actual fun random(): CLong =
    wasiLibcSolidRandom().toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidSetstate")
private external fun wasiLibcSolidSetstate(p0: Int): Int

public actual fun setstate(arg1: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidSetstate(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidInitstate")
private external fun wasiLibcSolidInitstate(p0: Int, p1: Int, p2: Long): Int

public actual fun initstate(arg1: CUint, arg2: MutPtr, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidInitstate(arg1.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidSrandom")
private external fun wasiLibcSolidSrandom(p0: Int)

public actual fun srandom(arg1: CUint) {
    wasiLibcSolidSrandom(arg1.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidMkostemp")
private external fun wasiLibcSolidMkostemp(p0: Int, p1: Int): Int

public actual fun mkostemp(arg1: MutPtr, arg2: CInt): CInt =
    wasiLibcSolidMkostemp(arg1.rawAddress.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMkostemps")
private external fun wasiLibcSolidMkostemps(p0: Int, p1: Int, p2: Int): Int

public actual fun mkostemps(arg1: MutPtr, arg2: CInt, arg3: CInt): CInt =
    wasiLibcSolidMkostemps(arg1.rawAddress.toInt(), arg2.toInt(), arg3.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMkdtemp")
private external fun wasiLibcSolidMkdtemp(p0: Int): Int

public actual fun mkdtemp(arg1: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidMkdtemp(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidMkstemp")
private external fun wasiLibcSolidMkstemp(p0: Int): Int

public actual fun mkstemp(arg1: MutPtr): CInt =
    wasiLibcSolidMkstemp(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMktemp")
private external fun wasiLibcSolidMktemp(p0: Int): Int

public actual fun mktemp(arg1: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidMktemp(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidAtoll")
private external fun wasiLibcSolidAtoll(p0: Int): Long

public actual fun atoll(arg1: ConstPtr): CLonglong =
    wasiLibcSolidAtoll(arg1.rawAddress.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidLlabs")
private external fun wasiLibcSolidLlabs(p0: Long): Long

public actual fun llabs(arg1: CLonglong): CLonglong =
    wasiLibcSolidLlabs(arg1.toLong()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidLldiv")
private external fun wasiLibcSolidLldiv(p0: Long, p1: Long, p2: Int)

public actual fun lldiv(arg1: CLonglong, arg2: CLonglong): LldivT {
    val kmRetLayout = LldivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcSolidLldiv(arg1.toLong(), arg2.toLong(), kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoll")
private external fun wasiLibcSolidStrtoll(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoll(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CLonglong =
    wasiLibcSolidStrtoll(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoull")
private external fun wasiLibcSolidStrtoull(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoull(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): CUlonglong =
    wasiLibcSolidStrtoull(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidAlignedAlloc")
private external fun wasiLibcSolidAlignedAlloc(p0: Long, p1: Long): Int

public actual fun alignedAlloc(arg1: SizeT, arg2: SizeT): MutPtr =
    MutPtr(wasiLibcSolidAlignedAlloc(arg1.toLong(), arg2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidAtQuickExit")
private external fun wasiLibcSolidAtQuickExit(p0: Int): Int

public actual fun atQuickExit(arg1: CFnPtr?): CInt =
    wasiLibcSolidAtQuickExit((arg1?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidQuickExit")
private external fun wasiLibcSolidQuickExit(p0: Int)

public actual fun quickExit(arg1: CInt) {
    wasiLibcSolidQuickExit(arg1.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidSetenv")
private external fun wasiLibcSolidSetenv(p0: Int, p1: Int, p2: Int): Int

public actual fun setenv(arg1: ConstPtr, arg2: ConstPtr, arg3: CInt): CInt =
    wasiLibcSolidSetenv(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidUnsetenv")
private external fun wasiLibcSolidUnsetenv(p0: Int): Int

public actual fun unsetenv(arg1: ConstPtr): CInt =
    wasiLibcSolidUnsetenv(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidHumanizeNumber")
private external fun wasiLibcSolidHumanizeNumber(p0: Int, p1: Long, p2: Long, p3: Int, p4: Int, p5: Int): Int

public actual fun humanizeNumber(arg1: MutPtr, arg2: SizeT, arg3: Long, arg4: ConstPtr, arg5: CInt, arg6: CInt): CInt =
    wasiLibcSolidHumanizeNumber(arg1.rawAddress.toInt(), arg2.toLong(), arg3, arg4.rawAddress.toInt(), arg5.toInt(), arg6.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidDehumanizeNumber")
private external fun wasiLibcSolidDehumanizeNumber(p0: Int, p1: Int): Int

public actual fun dehumanizeNumber(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasiLibcSolidDehumanizeNumber(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetenvR")
private external fun wasiLibcSolidGetenvR(p0: Int, p1: Int, p2: Long): Int

public actual fun getenvR(arg1: ConstPtr, arg2: MutPtr, arg3: SizeT): CInt =
    wasiLibcSolidGetenvR(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidHeapsort")
private external fun wasiLibcSolidHeapsort(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun heapsort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?): CInt =
    wasiLibcSolidHeapsort(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toLong(), (arg4?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMergesort")
private external fun wasiLibcSolidMergesort(p0: Int, p1: Long, p2: Long, p3: Int): Int

public actual fun mergesort(arg1: MutPtr, arg2: SizeT, arg3: SizeT, arg4: CFnPtr?): CInt =
    wasiLibcSolidMergesort(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toLong(), (arg4?.rawAddress ?: 0L).toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRadixsort")
private external fun wasiLibcSolidRadixsort(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun radixsort(arg1: MutPtr, arg2: CInt, arg3: ConstPtr, arg4: CUint): CInt =
    wasiLibcSolidRadixsort(arg1.rawAddress.toInt(), arg2.toInt(), arg3.rawAddress.toInt(), arg4.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSradixsort")
private external fun wasiLibcSolidSradixsort(p0: Int, p1: Int, p2: Int, p3: Int): Int

public actual fun sradixsort(arg1: MutPtr, arg2: CInt, arg3: ConstPtr, arg4: CUint): CInt =
    wasiLibcSolidSradixsort(arg1.rawAddress.toInt(), arg2.toInt(), arg3.rawAddress.toInt(), arg4.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetprogname")
private external fun wasiLibcSolidGetprogname(): Int

public actual fun getprogname(): ConstPtr =
    ConstPtr(wasiLibcSolidGetprogname().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidSetprogname")
private external fun wasiLibcSolidSetprogname(p0: Int)

public actual fun setprogname(arg1: ConstPtr) {
    wasiLibcSolidSetprogname(arg1.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcSolidQabs")
private external fun wasiLibcSolidQabs(p0: Long): Long

public actual fun qabs(arg1: QuadT): QuadT =
    wasiLibcSolidQabs(arg1)

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoq")
private external fun wasiLibcSolidStrtoq(p0: Int, p1: Int, p2: Int): Long

public actual fun strtoq(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): QuadT =
    wasiLibcSolidStrtoq(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtouq")
private external fun wasiLibcSolidStrtouq(p0: Int, p1: Int, p2: Int): Long

public actual fun strtouq(arg1: ConstPtr, arg2: MutPtr, arg3: CInt): UQuadT =
    wasiLibcSolidStrtouq(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toULong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrsuftoll")
private external fun wasiLibcSolidStrsuftoll(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun strsuftoll(arg1: ConstPtr, arg2: ConstPtr, arg3: CLonglong, arg4: CLonglong): CLonglong =
    wasiLibcSolidStrsuftoll(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrsuftollx")
private external fun wasiLibcSolidStrsuftollx(p0: Int, p1: Int, p2: Long, p3: Long, p4: Int, p5: Long): Long

public actual fun strsuftollx(arg1: ConstPtr, arg2: ConstPtr, arg3: CLonglong, arg4: CLonglong, arg5: MutPtr, arg6: SizeT): CLonglong =
    wasiLibcSolidStrsuftollx(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong(), arg5.rawAddress.toInt(), arg6.toLong()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidL64aR")
private external fun wasiLibcSolidL64aR(p0: Long, p1: Int, p2: Int): Int

public actual fun l64aR(arg1: CLong, arg2: MutPtr, arg3: CInt): CInt =
    wasiLibcSolidL64aR(arg1.toLong(), arg2.rawAddress.toInt(), arg3.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidQdiv")
private external fun wasiLibcSolidQdiv(p0: Long, p1: Long, p2: Int)

public actual fun qdiv(arg1: QuadT, arg2: QuadT): QdivT {
    val kmRetLayout = QdivT.TYPE_LAYOUT
    val kmRetSize = maxOf(1L, kmRetLayout.sizeBytes)
    val kmRetAlign = maxOf(1L, kmRetLayout.alignBytes)
    var kmRetAddr = 0L
    try {
        kmRetAddr = kmAllocZeroed(kmRetSize, kmRetAlign)
        wasiLibcSolidQdiv(arg1, arg2, kmRetAddr.toInt())
        return kmRetLayout.readNative(kmRetAddr)
    } finally {
        if (kmRetAddr != 0L) kmDealloc(kmRetAddr, kmRetSize, kmRetAlign)
    }
}

@kotlin.wasm.WasmImport("libc", "libcSolidStrtolL")
private external fun wasiLibcSolidStrtolL(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun strtolL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CLong =
    wasiLibcSolidStrtolL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoulL")
private external fun wasiLibcSolidStrtoulL(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun strtoulL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CUlong =
    wasiLibcSolidStrtoulL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toULong().toCUlong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrtollL")
private external fun wasiLibcSolidStrtollL(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun strtollL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CLonglong =
    wasiLibcSolidStrtollL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toCLonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoullL")
private external fun wasiLibcSolidStrtoullL(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun strtoullL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): CUlonglong =
    wasiLibcSolidStrtoullL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toULong().toCUlonglong()

@kotlin.wasm.WasmImport("libc", "libcSolidStrtoqL")
private external fun wasiLibcSolidStrtoqL(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun strtoqL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): QuadT =
    wasiLibcSolidStrtoqL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtouqL")
private external fun wasiLibcSolidStrtouqL(p0: Int, p1: Int, p2: Int, p3: Long): Long

public actual fun strtouqL(arg1: ConstPtr, arg2: MutPtr, arg3: CInt, arg4: LocaleT): UQuadT =
    wasiLibcSolidStrtouqL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toULong()

@kotlin.wasm.WasmImport("libc", "libcSolidMbCurMaxL")
private external fun wasiLibcSolidMbCurMaxL(p0: Long): Long

public actual fun mbCurMaxL(arg1: LocaleT): SizeT =
    wasiLibcSolidMbCurMaxL(arg1.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidMblenL")
private external fun wasiLibcSolidMblenL(p0: Int, p1: Long, p2: Long): Int

public actual fun mblenL(arg1: ConstPtr, arg2: SizeT, arg3: LocaleT): CInt =
    wasiLibcSolidMblenL(arg1.rawAddress.toInt(), arg2.toLong(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMbstowcsL")
private external fun wasiLibcSolidMbstowcsL(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun mbstowcsL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    wasiLibcSolidMbstowcsL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidWctombL")
private external fun wasiLibcSolidWctombL(p0: Int, p1: Int, p2: Long): Int

public actual fun wctombL(arg1: MutPtr, arg2: WcharT, arg3: LocaleT): CInt =
    wasiLibcSolidWctombL(arg1.rawAddress.toInt(), arg2.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMbtowcL")
private external fun wasiLibcSolidMbtowcL(p0: Int, p1: Int, p2: Long, p3: Long): Int

public actual fun mbtowcL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): CInt =
    wasiLibcSolidMbtowcL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidWcstombsL")
private external fun wasiLibcSolidWcstombsL(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun wcstombsL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    wasiLibcSolidWcstombsL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidMemchr")
private external fun wasiLibcSolidMemchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memchr(arg1: ConstPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemchr(arg1.rawAddress.toInt(), arg2.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidMemcmp")
private external fun wasiLibcSolidMemcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun memcmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasiLibcSolidMemcmp(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMemcpy")
private external fun wasiLibcSolidMemcpy(p0: Int, p1: Int, p2: Long): Int

public actual fun memcpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemcpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidMemmove")
private external fun wasiLibcSolidMemmove(p0: Int, p1: Int, p2: Long): Int

public actual fun memmove(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemmove(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidMemset")
private external fun wasiLibcSolidMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun memset(arg1: MutPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemset(arg1.rawAddress.toInt(), arg2.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrcat")
private external fun wasiLibcSolidStrcat(p0: Int, p1: Int): Int

public actual fun strcat(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrcat(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrchr")
private external fun wasiLibcSolidStrchr(p0: Int, p1: Int): Int

public actual fun strchr(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr(wasiLibcSolidStrchr(arg1.rawAddress.toInt(), arg2.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrcmp")
private external fun wasiLibcSolidStrcmp(p0: Int, p1: Int): Int

public actual fun strcmp(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasiLibcSolidStrcmp(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrcoll")
private external fun wasiLibcSolidStrcoll(p0: Int, p1: Int): Int

public actual fun strcoll(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasiLibcSolidStrcoll(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrcpy")
private external fun wasiLibcSolidStrcpy(p0: Int, p1: Int): Int

public actual fun strcpy(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrcpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrcspn")
private external fun wasiLibcSolidStrcspn(p0: Int, p1: Int): Long

public actual fun strcspn(arg1: ConstPtr, arg2: ConstPtr): SizeT =
    wasiLibcSolidStrcspn(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidStrerror")
private external fun wasiLibcSolidStrerror(p0: Int): Int

public actual fun strerror(arg1: CInt): MutPtr =
    MutPtr(wasiLibcSolidStrerror(arg1.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrlen")
private external fun wasiLibcSolidStrlen(p0: Int): Long

public actual fun strlen(arg1: ConstPtr): SizeT =
    wasiLibcSolidStrlen(arg1.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidStrncat")
private external fun wasiLibcSolidStrncat(p0: Int, p1: Int, p2: Long): Int

public actual fun strncat(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidStrncat(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrncmp")
private external fun wasiLibcSolidStrncmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasiLibcSolidStrncmp(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrncpy")
private external fun wasiLibcSolidStrncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun strncpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidStrncpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrpbrk")
private external fun wasiLibcSolidStrpbrk(p0: Int, p1: Int): Int

public actual fun strpbrk(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrpbrk(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrrchr")
private external fun wasiLibcSolidStrrchr(p0: Int, p1: Int): Int

public actual fun strrchr(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr(wasiLibcSolidStrrchr(arg1.rawAddress.toInt(), arg2.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrspn")
private external fun wasiLibcSolidStrspn(p0: Int, p1: Int): Long

public actual fun strspn(arg1: ConstPtr, arg2: ConstPtr): SizeT =
    wasiLibcSolidStrspn(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidStrstr")
private external fun wasiLibcSolidStrstr(p0: Int, p1: Int): Int

public actual fun strstr(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrstr(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtok")
private external fun wasiLibcSolidStrtok(p0: Int, p1: Int): Int

public actual fun strtok(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrtok(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrtokR")
private external fun wasiLibcSolidStrtokR(p0: Int, p1: Int, p2: Int): Int

public actual fun strtokR(arg1: MutPtr, arg2: ConstPtr, arg3: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidStrtokR(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrerrorR")
private external fun wasiLibcSolidStrerrorR(p0: Int, p1: Int, p2: Long): Int

public actual fun strerrorR(arg1: CInt, arg2: MutPtr, arg3: SizeT): CInt =
    wasiLibcSolidStrerrorR(arg1.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrxfrm")
private external fun wasiLibcSolidStrxfrm(p0: Int, p1: Int, p2: Long): Long

public actual fun strxfrm(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasiLibcSolidStrxfrm(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidMemccpy")
private external fun wasiLibcSolidMemccpy(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun memccpy(arg1: MutPtr, arg2: ConstPtr, arg3: CInt, arg4: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemccpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt(), arg4.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrdup")
private external fun wasiLibcSolidStrdup(p0: Int): Int

public actual fun strdup(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrdup(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStpcpy")
private external fun wasiLibcSolidStpcpy(p0: Int, p1: Int): Int

public actual fun stpcpy(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStpcpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStpncpy")
private external fun wasiLibcSolidStpncpy(p0: Int, p1: Int, p2: Long): Int

public actual fun stpncpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidStpncpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrnlen")
private external fun wasiLibcSolidStrnlen(p0: Int, p1: Long): Long

public actual fun strnlen(arg1: ConstPtr, arg2: SizeT): SizeT =
    wasiLibcSolidStrnlen(arg1.rawAddress.toInt(), arg2.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidMemmem")
private external fun wasiLibcSolidMemmem(p0: Int, p1: Long, p2: Int, p3: Long): Int

public actual fun memmem(arg1: ConstPtr, arg2: SizeT, arg3: ConstPtr, arg4: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemmem(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), arg4.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrcasestr")
private external fun wasiLibcSolidStrcasestr(p0: Int, p1: Int): Int

public actual fun strcasestr(arg1: ConstPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrcasestr(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrlcat")
private external fun wasiLibcSolidStrlcat(p0: Int, p1: Int, p2: Long): Long

public actual fun strlcat(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasiLibcSolidStrlcat(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidStrlcpy")
private external fun wasiLibcSolidStrlcpy(p0: Int, p1: Int, p2: Long): Long

public actual fun strlcpy(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT): SizeT =
    wasiLibcSolidStrlcpy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidStrsep")
private external fun wasiLibcSolidStrsep(p0: Int, p1: Int): Int

public actual fun strsep(arg1: MutPtr, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidStrsep(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStresep")
private external fun wasiLibcSolidStresep(p0: Int, p1: Int, p2: Int): Int

public actual fun stresep(arg1: MutPtr, arg2: ConstPtr, arg3: CInt): MutPtr =
    MutPtr(wasiLibcSolidStresep(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrndup")
private external fun wasiLibcSolidStrndup(p0: Int, p1: Long): Int

public actual fun strndup(arg1: ConstPtr, arg2: SizeT): MutPtr =
    MutPtr(wasiLibcSolidStrndup(arg1.rawAddress.toInt(), arg2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidMemrchr")
private external fun wasiLibcSolidMemrchr(p0: Int, p1: Int, p2: Long): Int

public actual fun memrchr(arg1: ConstPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemrchr(arg1.rawAddress.toInt(), arg2.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidExplicitMemset")
private external fun wasiLibcSolidExplicitMemset(p0: Int, p1: Int, p2: Long): Int

public actual fun explicitMemset(arg1: MutPtr, arg2: CInt, arg3: SizeT): MutPtr =
    MutPtr(wasiLibcSolidExplicitMemset(arg1.rawAddress.toInt(), arg2.toInt(), arg3.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidConsttimeMemequal")
private external fun wasiLibcSolidConsttimeMemequal(p0: Int, p1: Int, p2: Long): Int

public actual fun consttimeMemequal(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasiLibcSolidConsttimeMemequal(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrcollL")
private external fun wasiLibcSolidStrcollL(p0: Int, p1: Int, p2: Long): Int

public actual fun strcollL(arg1: ConstPtr, arg2: ConstPtr, arg3: LocaleT): CInt =
    wasiLibcSolidStrcollL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrxfrmL")
private external fun wasiLibcSolidStrxfrmL(p0: Int, p1: Int, p2: Long, p3: Long): Long

public actual fun strxfrmL(arg1: MutPtr, arg2: ConstPtr, arg3: SizeT, arg4: LocaleT): SizeT =
    wasiLibcSolidStrxfrmL(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong(), arg4.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidStrerrorL")
private external fun wasiLibcSolidStrerrorL(p0: Int, p1: Long): Int

public actual fun strerrorL(arg1: CInt, arg2: LocaleT): MutPtr =
    MutPtr(wasiLibcSolidStrerrorL(arg1.toInt(), arg2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidBcmp")
private external fun wasiLibcSolidBcmp(p0: Int, p1: Int, p2: Long): Int

public actual fun bcmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasiLibcSolidBcmp(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidBcopy")
private external fun wasiLibcSolidBcopy(p0: Int, p1: Int, p2: Long)

public actual fun bcopy(arg1: ConstPtr, arg2: MutPtr, arg3: SizeT) {
    wasiLibcSolidBcopy(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcSolidBzero")
private external fun wasiLibcSolidBzero(p0: Int, p1: Long)

public actual fun bzero(arg1: MutPtr, arg2: SizeT) {
    wasiLibcSolidBzero(arg1.rawAddress.toInt(), arg2.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcSolidFfs")
private external fun wasiLibcSolidFfs(p0: Int): Int

public actual fun ffs(arg1: CInt): CInt =
    wasiLibcSolidFfs(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidPopcount")
private external fun wasiLibcSolidPopcount(p0: Int): Int

public actual fun popcount(arg1: CUint): CUint =
    wasiLibcSolidPopcount(arg1.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidPopcountl")
private external fun wasiLibcSolidPopcountl(p0: Long): Int

public actual fun popcountl(arg1: CUlong): CUint =
    wasiLibcSolidPopcountl(arg1.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidPopcountll")
private external fun wasiLibcSolidPopcountll(p0: Long): Int

public actual fun popcountll(arg1: CUlonglong): CUint =
    wasiLibcSolidPopcountll(arg1.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidPopcount32")
private external fun wasiLibcSolidPopcount32(p0: Int): Int

public actual fun popcount32(arg1: kotlin.UInt): CUint =
    wasiLibcSolidPopcount32(arg1.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidPopcount64")
private external fun wasiLibcSolidPopcount64(p0: Long): Int

public actual fun popcount64(arg1: kotlin.ULong): CUint =
    wasiLibcSolidPopcount64(arg1.toLong()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidRindex")
private external fun wasiLibcSolidRindex(p0: Int, p1: Int): Int

public actual fun rindex(arg1: ConstPtr, arg2: CInt): MutPtr =
    MutPtr(wasiLibcSolidRindex(arg1.rawAddress.toInt(), arg2.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStrcasecmp")
private external fun wasiLibcSolidStrcasecmp(p0: Int, p1: Int): Int

public actual fun strcasecmp(arg1: ConstPtr, arg2: ConstPtr): CInt =
    wasiLibcSolidStrcasecmp(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidStrncasecmp")
private external fun wasiLibcSolidStrncasecmp(p0: Int, p1: Int, p2: Long): Int

public actual fun strncasecmp(arg1: ConstPtr, arg2: ConstPtr, arg3: SizeT): CInt =
    wasiLibcSolidStrncasecmp(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidSignal")
private external fun wasiLibcSolidSignal(p0: Int, p1: Long): Long

public actual fun signal(arg1: CInt, arg2: SighandlerT): SighandlerT =
    wasiLibcSolidSignal(arg1.toInt(), arg2.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidRaise")
private external fun wasiLibcSolidRaise(p0: Int): Int

public actual fun raise(arg1: CInt): CInt =
    wasiLibcSolidRaise(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAsctime")
private external fun wasiLibcSolidAsctime(p0: Int): Int

public actual fun asctime(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidAsctime(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidClock")
private external fun wasiLibcSolidClock(): Int

public actual fun clock(): ClockT =
    wasiLibcSolidClock().toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidCtime")
private external fun wasiLibcSolidCtime(p0: Int): Int

public actual fun ctime(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidCtime(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidDifftime")
private external fun wasiLibcSolidDifftime(p0: Long, p1: Long): Double

public actual fun difftime(arg1: TimeT, arg2: TimeT): Double =
    wasiLibcSolidDifftime(arg1, arg2)

@kotlin.wasm.WasmImport("libc", "libcSolidGmtime")
private external fun wasiLibcSolidGmtime(p0: Int): Int

public actual fun gmtime(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidGmtime(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidLocaltime")
private external fun wasiLibcSolidLocaltime(p0: Int): Int

public actual fun localtime(arg1: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidLocaltime(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidTime")
private external fun wasiLibcSolidTime(p0: Int): Long

public actual fun time(arg1: MutPtr): TimeT =
    wasiLibcSolidTime(arg1.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidMktime")
private external fun wasiLibcSolidMktime(p0: Int): Long

public actual fun mktime(arg1: MutPtr): TimeT =
    wasiLibcSolidMktime(arg1.rawAddress.toInt())

@kotlin.wasm.WasmImport("libc", "libcSolidStrftime")
private external fun wasiLibcSolidStrftime(p0: Int, p1: Long, p2: Int, p3: Int): Long

public actual fun strftime(arg1: MutPtr, arg2: SizeT, arg3: ConstPtr, arg4: ConstPtr): SizeT =
    wasiLibcSolidStrftime(arg1.rawAddress.toInt(), arg2.toLong(), arg3.rawAddress.toInt(), arg4.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidUtime")
private external fun wasiLibcSolidUtime(p0: Int, p1: Int): Int

public actual fun utime(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasiLibcSolidUtime(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAsctimeR")
private external fun wasiLibcSolidAsctimeR(p0: Int, p1: Int): Int

public actual fun asctimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidAsctimeR(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidCtimeR")
private external fun wasiLibcSolidCtimeR(p0: Int, p1: Int): Int

public actual fun ctimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidCtimeR(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidGmtimeR")
private external fun wasiLibcSolidGmtimeR(p0: Int, p1: Int): Int

public actual fun gmtimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidGmtimeR(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidLocaltimeR")
private external fun wasiLibcSolidLocaltimeR(p0: Int, p1: Int): Int

public actual fun localtimeR(arg1: ConstPtr, arg2: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidLocaltimeR(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidStat")
private external fun wasiLibcSolidStat(p0: Int, p1: Int): Int

public actual fun stat(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasiLibcSolidStat(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidLstat")
private external fun wasiLibcSolidLstat(p0: Int, p1: Int): Int

public actual fun lstat(arg1: ConstPtr, arg2: MutPtr): CInt =
    wasiLibcSolidLstat(arg1.rawAddress.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFstat")
private external fun wasiLibcSolidFstat(p0: Int, p1: Int): Int

public actual fun fstat(arg1: CInt, arg2: MutPtr): CInt =
    wasiLibcSolidFstat(arg1.toInt(), arg2.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidChmod")
private external fun wasiLibcSolidChmod(p0: Int, p1: Int): Int

public actual fun chmod(arg1: ConstPtr, arg2: ModeT): CInt =
    wasiLibcSolidChmod(arg1.rawAddress.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidMkdir")
private external fun wasiLibcSolidMkdir(p0: Int, p1: Int): Int

public actual fun mkdir(arg1: ConstPtr, arg2: ModeT): CInt =
    wasiLibcSolidMkdir(arg1.rawAddress.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidOpen")
private external fun wasiLibcSolidOpen(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun open(arg1: ConstPtr, arg2: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcSolidOpen(arg1.rawAddress.toInt(), arg2.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidCreat")
private external fun wasiLibcSolidCreat(p0: Int, p1: Int): Int

public actual fun creat(arg1: ConstPtr, arg2: CInt): CInt =
    wasiLibcSolidCreat(arg1.rawAddress.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidClose")
private external fun wasiLibcSolidClose(p0: Int): Int

public actual fun close(arg1: CInt): CInt =
    wasiLibcSolidClose(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRead")
private external fun wasiLibcSolidRead(p0: Int, p1: Int, p2: Int): Int

public actual fun read(arg1: CInt, arg2: MutPtr, arg3: CInt): CInt =
    wasiLibcSolidRead(arg1.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidWrite")
private external fun wasiLibcSolidWrite(p0: Int, p1: Int, p2: Int): Int

public actual fun write(arg1: CInt, arg2: ConstPtr, arg3: CInt): CInt =
    wasiLibcSolidWrite(arg1.toInt(), arg2.rawAddress.toInt(), arg3.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidUnlink")
private external fun wasiLibcSolidUnlink(p0: Int): Int

public actual fun unlink(arg1: ConstPtr): CInt =
    wasiLibcSolidUnlink(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidTell")
private external fun wasiLibcSolidTell(p0: Int): Long

public actual fun tell(arg1: CInt): CLong =
    wasiLibcSolidTell(arg1.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcSolidDup")
private external fun wasiLibcSolidDup(p0: Int): Int

public actual fun dup(arg1: CInt): CInt =
    wasiLibcSolidDup(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidDup2")
private external fun wasiLibcSolidDup2(p0: Int, p1: Int): Int

public actual fun dup2(arg1: CInt, arg2: CInt): CInt =
    wasiLibcSolidDup2(arg1.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidAccess")
private external fun wasiLibcSolidAccess(p0: Int, p1: Int): Int

public actual fun access(arg1: ConstPtr, arg2: CInt): CInt =
    wasiLibcSolidAccess(arg1.rawAddress.toInt(), arg2.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidRmdir")
private external fun wasiLibcSolidRmdir(p0: Int): Int

public actual fun rmdir(arg1: ConstPtr): CInt =
    wasiLibcSolidRmdir(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidChdir")
private external fun wasiLibcSolidChdir(p0: Int): Int

public actual fun chdir(arg1: ConstPtr): CInt =
    wasiLibcSolidChdir(arg1.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetwd")
private external fun wasiLibcSolidGetwd(p0: Int): Int

public actual fun getwd(arg1: MutPtr): MutPtr =
    MutPtr(wasiLibcSolidGetwd(arg1.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidGetcwd")
private external fun wasiLibcSolidGetcwd(p0: Int, p1: Long): Int

public actual fun getcwd(arg1: MutPtr, arg2: SizeT): MutPtr =
    MutPtr(wasiLibcSolidGetcwd(arg1.rawAddress.toInt(), arg2.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidGetopt")
private external fun wasiLibcSolidGetopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getopt(arg1: CInt, arg2: MutPtr, arg3: ConstPtr): CInt =
    wasiLibcSolidGetopt(arg1.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetsubopt")
private external fun wasiLibcSolidGetsubopt(p0: Int, p1: Int, p2: Int): Int

public actual fun getsubopt(arg1: MutPtr, arg2: ConstPtr, arg3: MutPtr): CInt =
    wasiLibcSolidGetsubopt(arg1.rawAddress.toInt(), arg2.rawAddress.toInt(), arg3.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidFcntl")
private external fun wasiLibcSolidFcntl(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fcntl(arg1: CInt, arg2: CInt, vararg variadicArgs: Long): CInt =
    wasiLibcSolidFcntl(arg1.toInt(), arg2.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidGetpid")
private external fun wasiLibcSolidGetpid(): Int

public actual fun getpid(): PidT =
    wasiLibcSolidGetpid()

@kotlin.wasm.WasmImport("libc", "libcSolidSleep")
private external fun wasiLibcSolidSleep(p0: Int): Int

public actual fun sleep(arg1: CUint): CUint =
    wasiLibcSolidSleep(arg1.toInt()).toCUint()

@kotlin.wasm.WasmImport("libc", "libcSolidUsleep")
private external fun wasiLibcSolidUsleep(p0: Int): Int

public actual fun usleep(arg1: UsecondsT): CInt =
    wasiLibcSolidUsleep(arg1.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcSolidLocaleconv")
private external fun wasiLibcSolidLocaleconv(): Int

public actual fun localeconv(): MutPtr =
    MutPtr(wasiLibcSolidLocaleconv().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidSetlocale")
private external fun wasiLibcSolidSetlocale(p0: Int, p1: Int): Int

public actual fun setlocale(arg1: CInt, arg2: ConstPtr): MutPtr =
    MutPtr(wasiLibcSolidSetlocale(arg1.toInt(), arg2.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidDuplocale")
private external fun wasiLibcSolidDuplocale(p0: Long): Long

public actual fun duplocale(arg1: LocaleT): LocaleT =
    wasiLibcSolidDuplocale(arg1.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidFreelocale")
private external fun wasiLibcSolidFreelocale(p0: Long)

public actual fun freelocale(arg1: LocaleT) {
    wasiLibcSolidFreelocale(arg1.toLong())
}

@kotlin.wasm.WasmImport("libc", "libcSolidLocaleconvL")
private external fun wasiLibcSolidLocaleconvL(p0: Long): Int

public actual fun localeconvL(arg1: LocaleT): MutPtr =
    MutPtr(wasiLibcSolidLocaleconvL(arg1.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidNewlocale")
private external fun wasiLibcSolidNewlocale(p0: Int, p1: Int, p2: Long): Long

public actual fun newlocale(arg1: CInt, arg2: ConstPtr, arg3: LocaleT): LocaleT =
    wasiLibcSolidNewlocale(arg1.toInt(), arg2.rawAddress.toInt(), arg3.toLong()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcSolidNlLanginfo")
private external fun wasiLibcSolidNlLanginfo(p0: Long): Int

public actual fun nlLanginfo(item: NlItem): MutPtr =
    MutPtr(wasiLibcSolidNlLanginfo(item.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidNlLanginfoL")
private external fun wasiLibcSolidNlLanginfoL(p0: Long, p1: Long): Int

public actual fun nlLanginfoL(item: NlItem, locale: LocaleT): MutPtr =
    MutPtr(wasiLibcSolidNlLanginfoL(item.toLong(), locale.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidMemalign")
private external fun wasiLibcSolidMemalign(p0: Long, p1: Long): Int

public actual fun memalign(align: SizeT, size: SizeT): MutPtr =
    MutPtr(wasiLibcSolidMemalign(align.toLong(), size.toLong()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcSolidLseek")
private external fun wasiLibcSolidLseek(p0: Int, p1: Long, p2: Int): Long

public actual fun lseek(arg1: CInt, arg2: OffT, arg3: CInt): OffT =
    wasiLibcSolidLseek(arg1.toInt(), arg2, arg3.toInt())
