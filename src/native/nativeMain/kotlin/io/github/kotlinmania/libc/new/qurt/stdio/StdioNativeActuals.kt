@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.new.qurt.stdio

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.new.qurt.SizeT
import io.github.kotlinmania.libc.new.qurt.VaList
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioClearerr
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFclose
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFeof
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFerror
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFflush
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFgetc
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFgetpos
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFgets
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFopen
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFprintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFputc
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFputs
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFread
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFreopen
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFscanf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFseek
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFsetpos
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFtell
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioFwrite
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioGetchar
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioGets
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioPerror
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioPrintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioPutchar
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioPuts
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioRemove
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioRename
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioRewind
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioScanf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioSetbuf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioSetvbuf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioSnprintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioSprintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioSscanf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioTmpfile
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioTmpnam
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioUngetc
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioVfprintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioVprintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioVsnprintf
import io.github.kotlinmania.libc.new.qurt.stdio.cinterop.libcNewQurtStdioVsprintf
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCLong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

public actual fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcNewQurtStdioFopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun freopen(filename: ConstPtr, mode: ConstPtr, stream: MutPtr): MutPtr =
    MutPtr(libcNewQurtStdioFreopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fclose(stream: MutPtr): CInt =
    libcNewQurtStdioFclose(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fflush(stream: MutPtr): CInt =
    libcNewQurtStdioFflush(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fread(ptr: MutPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    libcNewQurtStdioFread(ptr.rawAddress.toCPointer<ByteVar>(), size.toULong(), nmemb.toULong(), stream.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun fwrite(ptr: ConstPtr, size: SizeT, nmemb: SizeT, stream: MutPtr): SizeT =
    libcNewQurtStdioFwrite(ptr.rawAddress.toCPointer<ByteVar>(), size.toULong(), nmemb.toULong(), stream.rawAddress.toCPointer<ByteVar>()).toUsize()

public actual fun fgetc(stream: MutPtr): CInt =
    libcNewQurtStdioFgetc(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fputc(c: CInt, stream: MutPtr): CInt =
    libcNewQurtStdioFputc(c.toInt(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun getchar(): CInt =
    libcNewQurtStdioGetchar().toCInt()

public actual fun putchar(c: CInt): CInt =
    libcNewQurtStdioPutchar(c.toInt()).toCInt()

public actual fun ungetc(c: CInt, stream: MutPtr): CInt =
    libcNewQurtStdioUngetc(c.toInt(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fgets(s: MutPtr, size: CInt, stream: MutPtr): MutPtr =
    MutPtr(libcNewQurtStdioFgets(s.rawAddress.toCPointer<ByteVar>(), size.toInt(), stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun fputs(s: ConstPtr, stream: MutPtr): CInt =
    libcNewQurtStdioFputs(s.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun gets(s: MutPtr): MutPtr =
    MutPtr(libcNewQurtStdioGets(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun puts(s: ConstPtr): CInt =
    libcNewQurtStdioPuts(s.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioPrintf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioFprintf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioSprintf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioSnprintf(s.rawAddress.toCPointer<ByteVar>(), n.toULong(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun vprintf(format: ConstPtr, ap: VaList): CInt =
    libcNewQurtStdioVprintf(format.rawAddress.toCPointer<ByteVar>(), ap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun vfprintf(stream: MutPtr, format: ConstPtr, ap: VaList): CInt =
    libcNewQurtStdioVfprintf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), ap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun vsprintf(s: MutPtr, format: ConstPtr, ap: VaList): CInt =
    libcNewQurtStdioVsprintf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), ap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun vsnprintf(s: MutPtr, n: SizeT, format: ConstPtr, ap: VaList): CInt =
    libcNewQurtStdioVsnprintf(s.rawAddress.toCPointer<ByteVar>(), n.toULong(), format.rawAddress.toCPointer<ByteVar>(), ap.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioScanf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioFscanf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcNewQurtStdioSscanf(s.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L).toCInt()

public actual fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    libcNewQurtStdioFseek(stream.rawAddress.toCPointer<ByteVar>(), offset.toLong(), whence.toInt()).toCInt()

public actual fun ftell(stream: MutPtr): CLong =
    libcNewQurtStdioFtell(stream.rawAddress.toCPointer<ByteVar>()).toCLong()

public actual fun rewind(stream: MutPtr) {
    libcNewQurtStdioRewind(stream.rawAddress.toCPointer<ByteVar>())
}

public actual fun fgetpos(stream: MutPtr, pos: MutPtr): CInt =
    libcNewQurtStdioFgetpos(stream.rawAddress.toCPointer<ByteVar>(), pos.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun fsetpos(stream: MutPtr, pos: ConstPtr): CInt =
    libcNewQurtStdioFsetpos(stream.rawAddress.toCPointer<ByteVar>(), pos.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun clearerr(stream: MutPtr) {
    libcNewQurtStdioClearerr(stream.rawAddress.toCPointer<ByteVar>())
}

public actual fun feof(stream: MutPtr): CInt =
    libcNewQurtStdioFeof(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun ferror(stream: MutPtr): CInt =
    libcNewQurtStdioFerror(stream.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun perror(s: ConstPtr) {
    libcNewQurtStdioPerror(s.rawAddress.toCPointer<ByteVar>())
}

public actual fun remove(filename: ConstPtr): CInt =
    libcNewQurtStdioRemove(filename.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun rename(old: ConstPtr, new: ConstPtr): CInt =
    libcNewQurtStdioRename(old.rawAddress.toCPointer<ByteVar>(), new.rawAddress.toCPointer<ByteVar>()).toCInt()

public actual fun tmpfile(): MutPtr =
    MutPtr(libcNewQurtStdioTmpfile()?.toLong() ?: 0L)

public actual fun tmpnam(s: MutPtr): MutPtr =
    MutPtr(libcNewQurtStdioTmpnam(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

public actual fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    libcNewQurtStdioSetvbuf(stream.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), mode.toInt(), size.toULong()).toCInt()

public actual fun setbuf(stream: MutPtr, buffer: MutPtr) {
    libcNewQurtStdioSetbuf(stream.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>())
}
