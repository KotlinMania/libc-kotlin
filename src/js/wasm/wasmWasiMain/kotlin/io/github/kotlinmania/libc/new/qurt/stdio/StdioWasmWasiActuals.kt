@file:OptIn(ExperimentalUnsignedTypes::class, ExperimentalWasmInterop::class)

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

// The C wrapper is import module libc, over this module's linear memory.
@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFopen")
private external fun wasiLibcNewQurtStdioFopen(p0: Int, p1: Int): Int

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdioFopen(filename.rawAddress.toInt(), mode.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFreopen")
private external fun wasiLibcNewQurtStdioFreopen(p0: Int, p1: Int, p2: Int): Int

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdioFreopen(filename.rawAddress.toInt(), mode.rawAddress.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFclose")
private external fun wasiLibcNewQurtStdioFclose(p0: Int): Int

public actual fun fclose(stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFclose(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFflush")
private external fun wasiLibcNewQurtStdioFflush(p0: Int): Int

public actual fun fflush(stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFflush(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFread")
private external fun wasiLibcNewQurtStdioFread(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fread(ptr: MutPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    wasiLibcNewQurtStdioFread(ptr.rawAddress.toInt(), size.toLong(), nmemb.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFwrite")
private external fun wasiLibcNewQurtStdioFwrite(p0: Int, p1: Long, p2: Long, p3: Int): Long

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    wasiLibcNewQurtStdioFwrite(ptr.rawAddress.toInt(), size.toLong(), nmemb.toLong(), stream.rawAddress.toInt()).toULong().toUsize()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFgetc")
private external fun wasiLibcNewQurtStdioFgetc(p0: Int): Int

public actual fun fgetc(stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFgetc(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFputc")
private external fun wasiLibcNewQurtStdioFputc(p0: Int, p1: Int): Int

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFputc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioGetchar")
private external fun wasiLibcNewQurtStdioGetchar(): Int

public actual fun getchar(): CInt =
    wasiLibcNewQurtStdioGetchar().toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioPutchar")
private external fun wasiLibcNewQurtStdioPutchar(p0: Int): Int

public actual fun putchar(c: CInt): CInt =
    wasiLibcNewQurtStdioPutchar(c.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioUngetc")
private external fun wasiLibcNewQurtStdioUngetc(p0: Int, p1: Int): Int

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    wasiLibcNewQurtStdioUngetc(c.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFgets")
private external fun wasiLibcNewQurtStdioFgets(p0: Int, p1: Int, p2: Int): Int

public actual fun fgets(s: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdioFgets(s.rawAddress.toInt(), size.toInt(), stream.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFputs")
private external fun wasiLibcNewQurtStdioFputs(p0: Int, p1: Int): Int

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFputs(s.rawAddress.toInt(), stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioGets")
private external fun wasiLibcNewQurtStdioGets(p0: Int): Int

public actual fun gets(s: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdioGets(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioPuts")
private external fun wasiLibcNewQurtStdioPuts(p0: Int): Int

public actual fun puts(s: ConstPtr): CInt =
    wasiLibcNewQurtStdioPuts(s.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioPrintf")
private external fun wasiLibcNewQurtStdioPrintf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioPrintf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFprintf")
private external fun wasiLibcNewQurtStdioFprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioFprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioSprintf")
private external fun wasiLibcNewQurtStdioSprintf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioSprintf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioSnprintf")
private external fun wasiLibcNewQurtStdioSnprintf(p0: Int, p1: Long, p2: Int, p3: Int, p4: Long, p5: Long, p6: Long, p7: Long): Int

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioSnprintf(s.rawAddress.toInt(), n.toLong(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioVprintf")
private external fun wasiLibcNewQurtStdioVprintf(p0: Int, p1: Int): Int

public actual fun vprintf(format: ConstPtr, ap: VaList): CInt =
    wasiLibcNewQurtStdioVprintf(format.rawAddress.toInt(), ap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioVfprintf")
private external fun wasiLibcNewQurtStdioVfprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vfprintf(stream: MutPtr, format: ConstPtr, ap: VaList): CInt =
    wasiLibcNewQurtStdioVfprintf(stream.rawAddress.toInt(), format.rawAddress.toInt(), ap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioVsprintf")
private external fun wasiLibcNewQurtStdioVsprintf(p0: Int, p1: Int, p2: Int): Int

public actual fun vsprintf(s: MutPtr, format: ConstPtr, ap: VaList): CInt =
    wasiLibcNewQurtStdioVsprintf(s.rawAddress.toInt(), format.rawAddress.toInt(), ap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioVsnprintf")
private external fun wasiLibcNewQurtStdioVsnprintf(p0: Int, p1: Long, p2: Int, p3: Int): Int

public actual fun vsnprintf(s: MutPtr, n: SizeT, format: ConstPtr, ap: VaList): CInt =
    wasiLibcNewQurtStdioVsnprintf(s.rawAddress.toInt(), n.toLong(), format.rawAddress.toInt(), ap.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioScanf")
private external fun wasiLibcNewQurtStdioScanf(p0: Int, p1: Int, p2: Long, p3: Long, p4: Long, p5: Long): Int

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioScanf(format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFscanf")
private external fun wasiLibcNewQurtStdioFscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioFscanf(stream.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioSscanf")
private external fun wasiLibcNewQurtStdioSscanf(p0: Int, p1: Int, p2: Int, p3: Long, p4: Long, p5: Long, p6: Long): Int

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    wasiLibcNewQurtStdioSscanf(s.rawAddress.toInt(), format.rawAddress.toInt(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFseek")
private external fun wasiLibcNewQurtStdioFseek(p0: Int, p1: Long, p2: Int): Int

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    wasiLibcNewQurtStdioFseek(stream.rawAddress.toInt(), offset.toLong(), whence.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFtell")
private external fun wasiLibcNewQurtStdioFtell(p0: Int): Long

public actual fun ftell(stream: MutPtr): CLong =
    wasiLibcNewQurtStdioFtell(stream.rawAddress.toInt()).toCLong()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioRewind")
private external fun wasiLibcNewQurtStdioRewind(p0: Int)

public actual fun rewind(stream: MutPtr) {
    wasiLibcNewQurtStdioRewind(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFgetpos")
private external fun wasiLibcNewQurtStdioFgetpos(p0: Int, p1: Int): Int

public actual fun fgetpos(stream: MutPtr, pos: MutPtr): CInt =
    wasiLibcNewQurtStdioFgetpos(stream.rawAddress.toInt(), pos.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFsetpos")
private external fun wasiLibcNewQurtStdioFsetpos(p0: Int, p1: Int): Int

public actual fun fsetpos(stream: MutPtr, pos: ConstPtr): CInt =
    wasiLibcNewQurtStdioFsetpos(stream.rawAddress.toInt(), pos.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioClearerr")
private external fun wasiLibcNewQurtStdioClearerr(p0: Int)

public actual fun clearerr(stream: MutPtr) {
    wasiLibcNewQurtStdioClearerr(stream.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFeof")
private external fun wasiLibcNewQurtStdioFeof(p0: Int): Int

public actual fun feof(stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFeof(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioFerror")
private external fun wasiLibcNewQurtStdioFerror(p0: Int): Int

public actual fun ferror(stream: MutPtr): CInt =
    wasiLibcNewQurtStdioFerror(stream.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioPerror")
private external fun wasiLibcNewQurtStdioPerror(p0: Int)

public actual fun perror(s: ConstPtr) {
    wasiLibcNewQurtStdioPerror(s.rawAddress.toInt())
}

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioRemove")
private external fun wasiLibcNewQurtStdioRemove(p0: Int): Int

public actual fun remove(filename: ConstPtr): CInt =
    wasiLibcNewQurtStdioRemove(filename.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioRename")
private external fun wasiLibcNewQurtStdioRename(p0: Int, p1: Int): Int

public actual fun rename(old: ConstPtr, new: ConstPtr): CInt =
    wasiLibcNewQurtStdioRename(old.rawAddress.toInt(), new.rawAddress.toInt()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioTmpfile")
private external fun wasiLibcNewQurtStdioTmpfile(): Int

public actual fun tmpfile(): MutPtr =
    MutPtr(wasiLibcNewQurtStdioTmpfile().toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioTmpnam")
private external fun wasiLibcNewQurtStdioTmpnam(p0: Int): Int

public actual fun tmpnam(s: MutPtr): MutPtr =
    MutPtr(wasiLibcNewQurtStdioTmpnam(s.rawAddress.toInt()).toUInt().toLong())

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioSetvbuf")
private external fun wasiLibcNewQurtStdioSetvbuf(p0: Int, p1: Int, p2: Int, p3: Long): Int

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    wasiLibcNewQurtStdioSetvbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt(), mode.toInt(), size.toLong()).toCInt()

@kotlin.wasm.WasmImport("libc", "libcNewQurtStdioSetbuf")
private external fun wasiLibcNewQurtStdioSetbuf(p0: Int, p1: Int)

public actual fun setbuf(stream: MutPtr, buffer: MutPtr) {
    wasiLibcNewQurtStdioSetbuf(stream.rawAddress.toInt(), buffer.rawAddress.toInt())
}
