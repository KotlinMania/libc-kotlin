@file:OptIn(ExperimentalForeignApi::class, ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAbort
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAbs
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAccept
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAccess
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAlignedFree
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAlignedMalloc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAlignedRealloc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAtexit
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAtof
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAtoi
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAtol
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternAtoll
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternBind
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternCalloc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternChdir
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternChmod
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternClock
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternClose
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternCommit
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternConnect
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternCreat
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternCtime
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternDifftime
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternDup
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternDup2
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExecl
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExecle
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExeclp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExeclpe
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExecv
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExecve
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExecvp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExecvpe
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternExit
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFclose
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFdopen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFeof
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFerror
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFflush
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFgetc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFgetpos
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFgets
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFileno
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFopen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFprintf
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFputc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFputs
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFread
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFree
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFreopen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFseek
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFsetpos
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFstat
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFtell
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternFwrite
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetDaylight
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetDstbias
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetOsfhandle
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetTimezone
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetTzname
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetchar
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetcwd
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetenv
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetpeername
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetpid
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetsockname
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGetsockopt
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternGmtimeS
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsalnum
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsalpha
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsatty
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsblank
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIscntrl
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsdigit
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsgraph
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIslower
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsprint
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIspunct
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsspace
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsupper
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternIsxdigit
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternLabs
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternListen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternLocaltimeS
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternLseek
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternLseek64
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMalloc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMemchr
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMemcmp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMemcpy
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMemmove
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMemset
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMkdir
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternMsize
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternOpen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternOpenOsfhandle
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPclose
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPerror
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPipe
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPopen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPrintf
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPutchar
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPutenv
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPutenvS
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternPuts
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternQsort
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternQsortS
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRaise
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRand
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRead
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRealloc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRecvfrom
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRemove
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRename
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRewind
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternRmdir
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSendto
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSetbuf
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSetlocale
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSetsockopt
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSetvbuf
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSignal
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSocket
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSrand
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStat
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrcat
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrchr
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrcmp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrcoll
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrcpy
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrcspn
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrdup
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrerror
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrlen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrncat
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrncmp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrncpy
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrnlen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrpbrk
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrrchr
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrspn
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrstr
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtod
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtof
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtok
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtol
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtoll
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtoul
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrtoull
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternStrxfrm
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternSystem
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternTime
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternTmpfile
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternTolower
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternToupper
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternTzset
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternUngetc
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternUnlink
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWchmod
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWcslen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWcsnlen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWcstombs
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexecl
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexecle
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexeclp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexeclpe
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexecv
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexecve
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexecvp
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWexecvpe
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWopen
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWputenv
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWputenvS
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWrite
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWrmdir
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWsetlocale
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWstat
import io.github.kotlinmania.libc.windows.cinterop.libcWindowsMingwMainExternWutime
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toCPointer
import kotlinx.cinterop.toLong

internal fun externPrintf(format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcWindowsMingwMainExternPrintf(format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externFprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt =
    libcWindowsMingwMainExternFprintf(stream.rawAddress.toCPointer<ByteVar>(), format.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externIsalnum(c: CInt): CInt =
    libcWindowsMingwMainExternIsalnum(c)

internal fun externIsalpha(c: CInt): CInt =
    libcWindowsMingwMainExternIsalpha(c)

internal fun externIscntrl(c: CInt): CInt =
    libcWindowsMingwMainExternIscntrl(c)

internal fun externIsdigit(c: CInt): CInt =
    libcWindowsMingwMainExternIsdigit(c)

internal fun externIsgraph(c: CInt): CInt =
    libcWindowsMingwMainExternIsgraph(c)

internal fun externIslower(c: CInt): CInt =
    libcWindowsMingwMainExternIslower(c)

internal fun externIsprint(c: CInt): CInt =
    libcWindowsMingwMainExternIsprint(c)

internal fun externIspunct(c: CInt): CInt =
    libcWindowsMingwMainExternIspunct(c)

internal fun externIsspace(c: CInt): CInt =
    libcWindowsMingwMainExternIsspace(c)

internal fun externIsupper(c: CInt): CInt =
    libcWindowsMingwMainExternIsupper(c)

internal fun externIsxdigit(c: CInt): CInt =
    libcWindowsMingwMainExternIsxdigit(c)

internal fun externIsblank(c: CInt): CInt =
    libcWindowsMingwMainExternIsblank(c)

internal fun externTolower(c: CInt): CInt =
    libcWindowsMingwMainExternTolower(c)

internal fun externToupper(c: CInt): CInt =
    libcWindowsMingwMainExternToupper(c)

internal fun externQsort(base: MutPtr, num: SizeT, size: SizeT, compar: QsortComparCallback?) {
    libcWindowsMingwMainExternQsort(base.rawAddress.toCPointer<ByteVar>(), num, size, 0L.toCPointer<ByteVar>())
}

internal fun externQsortS(base: MutPtr, num: SizeT, size: SizeT, compar: QsortSComparCallback?, arg: MutPtr) {
    libcWindowsMingwMainExternQsortS(base.rawAddress.toCPointer<ByteVar>(), num, size, 0L.toCPointer<ByteVar>(), arg.rawAddress.toCPointer<ByteVar>())
}

internal fun externFopen(filename: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternFopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFreopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternFreopen(filename.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>(), file.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFflush(file: MutPtr): CInt =
    libcWindowsMingwMainExternFflush(file.rawAddress.toCPointer<ByteVar>())

internal fun externFclose(file: MutPtr): CInt =
    libcWindowsMingwMainExternFclose(file.rawAddress.toCPointer<ByteVar>())

internal fun externRemove(filename: ConstPtr): CInt =
    libcWindowsMingwMainExternRemove(filename.rawAddress.toCPointer<ByteVar>())

internal fun externRename(oldname: ConstPtr, newname: ConstPtr): CInt =
    libcWindowsMingwMainExternRename(oldname.rawAddress.toCPointer<ByteVar>(), newname.rawAddress.toCPointer<ByteVar>())

internal fun externTmpfile(): MutPtr =
    MutPtr(libcWindowsMingwMainExternTmpfile()?.toLong() ?: 0L)

internal fun externSetvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt =
    libcWindowsMingwMainExternSetvbuf(stream.rawAddress.toCPointer<ByteVar>(), buffer.rawAddress.toCPointer<ByteVar>(), mode, size)

internal fun externSetbuf(stream: MutPtr, buf: MutPtr) {
    libcWindowsMingwMainExternSetbuf(stream.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())
}

internal fun externGetchar(): CInt =
    libcWindowsMingwMainExternGetchar()

internal fun externPutchar(c: CInt): CInt =
    libcWindowsMingwMainExternPutchar(c)

internal fun externFgetc(stream: MutPtr): CInt =
    libcWindowsMingwMainExternFgetc(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternFgets(buf.rawAddress.toCPointer<ByteVar>(), n, stream.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFputc(c: CInt, stream: MutPtr): CInt =
    libcWindowsMingwMainExternFputc(c, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFputs(s: ConstPtr, stream: MutPtr): CInt =
    libcWindowsMingwMainExternFputs(s.rawAddress.toCPointer<ByteVar>(), stream.rawAddress.toCPointer<ByteVar>())

internal fun externPuts(s: ConstPtr): CInt =
    libcWindowsMingwMainExternPuts(s.rawAddress.toCPointer<ByteVar>())

internal fun externUngetc(c: CInt, stream: MutPtr): CInt =
    libcWindowsMingwMainExternUngetc(c, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcWindowsMingwMainExternFread(ptr.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT =
    libcWindowsMingwMainExternFwrite(ptr.rawAddress.toCPointer<ByteVar>(), size, nobj, stream.rawAddress.toCPointer<ByteVar>())

internal fun externFseek(stream: MutPtr, offset: CLong, whence: CInt): CInt =
    libcWindowsMingwMainExternFseek(stream.rawAddress.toCPointer<ByteVar>(), offset, whence)

internal fun externFtell(stream: MutPtr): CLong =
    libcWindowsMingwMainExternFtell(stream.rawAddress.toCPointer<ByteVar>())

internal fun externRewind(stream: MutPtr) {
    libcWindowsMingwMainExternRewind(stream.rawAddress.toCPointer<ByteVar>())
}

internal fun externFgetpos(stream: MutPtr, ptr: MutPtr): CInt =
    libcWindowsMingwMainExternFgetpos(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externFsetpos(stream: MutPtr, ptr: ConstPtr): CInt =
    libcWindowsMingwMainExternFsetpos(stream.rawAddress.toCPointer<ByteVar>(), ptr.rawAddress.toCPointer<ByteVar>())

internal fun externFeof(stream: MutPtr): CInt =
    libcWindowsMingwMainExternFeof(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFerror(stream: MutPtr): CInt =
    libcWindowsMingwMainExternFerror(stream.rawAddress.toCPointer<ByteVar>())

internal fun externPerror(s: ConstPtr) {
    libcWindowsMingwMainExternPerror(s.rawAddress.toCPointer<ByteVar>())
}

internal fun externAtof(s: ConstPtr): CDouble =
    libcWindowsMingwMainExternAtof(s.rawAddress.toCPointer<ByteVar>())

internal fun externAtoi(s: ConstPtr): CInt =
    libcWindowsMingwMainExternAtoi(s.rawAddress.toCPointer<ByteVar>())

internal fun externAtol(s: ConstPtr): CLong =
    libcWindowsMingwMainExternAtol(s.rawAddress.toCPointer<ByteVar>())

internal fun externAtoll(s: ConstPtr): CLonglong =
    libcWindowsMingwMainExternAtoll(s.rawAddress.toCPointer<ByteVar>())

internal fun externStrtod(s: ConstPtr, endp: MutPtr): CDouble =
    libcWindowsMingwMainExternStrtod(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>())

internal fun externStrtof(s: ConstPtr, endp: MutPtr): CFloat =
    libcWindowsMingwMainExternStrtof(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>())

internal fun externStrtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong =
    libcWindowsMingwMainExternStrtol(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externStrtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong =
    libcWindowsMingwMainExternStrtoll(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externStrtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong =
    libcWindowsMingwMainExternStrtoul(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externStrtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong =
    libcWindowsMingwMainExternStrtoull(s.rawAddress.toCPointer<ByteVar>(), endp.rawAddress.toCPointer<ByteVar>(), base)

internal fun externCalloc(nobj: SizeT, size: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternCalloc(nobj, size)?.toLong() ?: 0L)

internal fun externMalloc(size: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternMalloc(size)?.toLong() ?: 0L)

internal fun externMsize(p: MutPtr): SizeT =
    libcWindowsMingwMainExternMsize(p.rawAddress.toCPointer<ByteVar>())

internal fun externRealloc(p: MutPtr, size: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternRealloc(p.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externFree(p: MutPtr) {
    libcWindowsMingwMainExternFree(p.rawAddress.toCPointer<ByteVar>())
}

internal fun externAbort(): Nothing {
    libcWindowsMingwMainExternAbort()
    error("Unreachable noreturn C function externAbort")
}

internal fun externExit(status: CInt): Nothing {
    libcWindowsMingwMainExternExit(status)
    error("Unreachable noreturn C function externExit")
}

internal fun externAtexit(cb: AtexitCbCallback): CInt =
    libcWindowsMingwMainExternAtexit(0L.toCPointer<ByteVar>())

internal fun externSystem(s: ConstPtr): CInt =
    libcWindowsMingwMainExternSystem(s.rawAddress.toCPointer<ByteVar>())

internal fun externGetenv(s: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternGetenv(s.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrcpy(dst: MutPtr, src: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrcpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrncpy(dst.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externStrcat(s: MutPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrcat(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrncat(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externStrcmp(cs: ConstPtr, ct: ConstPtr): CInt =
    libcWindowsMingwMainExternStrcmp(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcWindowsMingwMainExternStrncmp(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)

internal fun externStrcoll(cs: ConstPtr, ct: ConstPtr): CInt =
    libcWindowsMingwMainExternStrcoll(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrchr(cs.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

internal fun externStrrchr(cs: ConstPtr, c: CInt): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrrchr(cs.rawAddress.toCPointer<ByteVar>(), c)?.toLong() ?: 0L)

internal fun externStrspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    libcWindowsMingwMainExternStrspn(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrcspn(cs: ConstPtr, ct: ConstPtr): SizeT =
    libcWindowsMingwMainExternStrcspn(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())

internal fun externStrdup(cs: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrdup(cs.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrpbrk(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrstr(cs: ConstPtr, ct: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrstr(cs.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrlen(cs: ConstPtr): SizeT =
    libcWindowsMingwMainExternStrlen(cs.rawAddress.toCPointer<ByteVar>())

internal fun externStrnlen(cs: ConstPtr, maxlen: SizeT): SizeT =
    libcWindowsMingwMainExternStrnlen(cs.rawAddress.toCPointer<ByteVar>(), maxlen)

internal fun externStrerror(n: CInt): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrerror(n)?.toLong() ?: 0L)

internal fun externStrtok(s: MutPtr, t: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternStrtok(s.rawAddress.toCPointer<ByteVar>(), t.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externStrxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT =
    libcWindowsMingwMainExternStrxfrm(s.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)

internal fun externWcslen(buf: ConstPtr): SizeT =
    libcWindowsMingwMainExternWcslen(buf.rawAddress.toCPointer<ByteVar>())

internal fun externWcsnlen(str: ConstPtr, numberOfElements: SizeT): SizeT =
    libcWindowsMingwMainExternWcsnlen(str.rawAddress.toCPointer<ByteVar>(), numberOfElements)

internal fun externWcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT =
    libcWindowsMingwMainExternWcstombs(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)

internal fun externMemchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternMemchr(cx.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externMemcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt =
    libcWindowsMingwMainExternMemcmp(cx.rawAddress.toCPointer<ByteVar>(), ct.rawAddress.toCPointer<ByteVar>(), n)

internal fun externMemcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternMemcpy(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externMemmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternMemmove(dest.rawAddress.toCPointer<ByteVar>(), src.rawAddress.toCPointer<ByteVar>(), n)?.toLong() ?: 0L)

internal fun externMemset(dest: MutPtr, c: CInt, n: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternMemset(dest.rawAddress.toCPointer<ByteVar>(), c, n)?.toLong() ?: 0L)

internal fun externAbs(i: CInt): CInt =
    libcWindowsMingwMainExternAbs(i)

internal fun externLabs(i: CLong): CLong =
    libcWindowsMingwMainExternLabs(i)

internal fun externRand(): CInt =
    libcWindowsMingwMainExternRand()

internal fun externSrand(seed: CUint) {
    libcWindowsMingwMainExternSrand(seed)
}

internal fun externSignal(signum: CInt, handler: SighandlerT): SighandlerT =
    libcWindowsMingwMainExternSignal(signum, handler)

internal fun externRaise(signum: CInt): CInt =
    libcWindowsMingwMainExternRaise(signum)

internal fun externClock(): ClockT =
    libcWindowsMingwMainExternClock()

internal fun externCtime(sourceTime: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternCtime(sourceTime.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externDifftime(timeEnd: TimeT, timeStart: TimeT): CDouble =
    libcWindowsMingwMainExternDifftime(timeEnd, timeStart)

internal fun externGmtimeS(destTime: MutPtr, srcTime: ConstPtr): CInt =
    libcWindowsMingwMainExternGmtimeS(destTime.rawAddress.toCPointer<ByteVar>(), srcTime.rawAddress.toCPointer<ByteVar>())

internal fun externGetDaylight(hours: MutPtr): ErrnoT =
    libcWindowsMingwMainExternGetDaylight(hours.rawAddress.toCPointer<ByteVar>())

internal fun externGetDstbias(seconds: MutPtr): ErrnoT =
    libcWindowsMingwMainExternGetDstbias(seconds.rawAddress.toCPointer<ByteVar>())

internal fun externGetTimezone(seconds: MutPtr): ErrnoT =
    libcWindowsMingwMainExternGetTimezone(seconds.rawAddress.toCPointer<ByteVar>())

internal fun externGetTzname(pReturnValue: MutPtr, timeZoneName: MutPtr, sizeInBytes: SizeT, index: CInt): ErrnoT =
    libcWindowsMingwMainExternGetTzname(pReturnValue.rawAddress.toCPointer<ByteVar>(), timeZoneName.rawAddress.toCPointer<ByteVar>(), sizeInBytes, index)

internal fun externLocaltimeS(tmDest: MutPtr, sourceTime: ConstPtr): ErrnoT =
    libcWindowsMingwMainExternLocaltimeS(tmDest.rawAddress.toCPointer<ByteVar>(), sourceTime.rawAddress.toCPointer<ByteVar>())

internal fun externTime(destTime: MutPtr): TimeT =
    libcWindowsMingwMainExternTime(destTime.rawAddress.toCPointer<ByteVar>())

internal fun externTzset() {
    libcWindowsMingwMainExternTzset()
}

internal fun externChmod(path: ConstPtr, mode: CInt): CInt =
    libcWindowsMingwMainExternChmod(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externWchmod(path: ConstPtr, mode: CInt): CInt =
    libcWindowsMingwMainExternWchmod(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externMkdir(path: ConstPtr): CInt =
    libcWindowsMingwMainExternMkdir(path.rawAddress.toCPointer<ByteVar>())

internal fun externWrmdir(path: ConstPtr): CInt =
    libcWindowsMingwMainExternWrmdir(path.rawAddress.toCPointer<ByteVar>())

internal fun externFstat(fildes: CInt, buf: MutPtr): CInt =
    libcWindowsMingwMainExternFstat(fildes, buf.rawAddress.toCPointer<ByteVar>())

internal fun externStat(path: ConstPtr, buf: MutPtr): CInt =
    libcWindowsMingwMainExternStat(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externWstat(path: ConstPtr, buf: MutPtr): CInt =
    libcWindowsMingwMainExternWstat(path.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externWutime(file: ConstPtr, buf: MutPtr): CInt =
    libcWindowsMingwMainExternWutime(file.rawAddress.toCPointer<ByteVar>(), buf.rawAddress.toCPointer<ByteVar>())

internal fun externPopen(command: ConstPtr, mode: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternPopen(command.rawAddress.toCPointer<ByteVar>(), mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externPclose(stream: MutPtr): CInt =
    libcWindowsMingwMainExternPclose(stream.rawAddress.toCPointer<ByteVar>())

internal fun externFdopen(fd: CInt, mode: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternFdopen(fd, mode.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externFileno(stream: MutPtr): CInt =
    libcWindowsMingwMainExternFileno(stream.rawAddress.toCPointer<ByteVar>())

internal fun externOpen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcWindowsMingwMainExternOpen(path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externWopen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt =
    libcWindowsMingwMainExternWopen(path.rawAddress.toCPointer<ByteVar>(), oflag, variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externCreat(path: ConstPtr, mode: CInt): CInt =
    libcWindowsMingwMainExternCreat(path.rawAddress.toCPointer<ByteVar>(), mode)

internal fun externAccess(path: ConstPtr, amode: CInt): CInt =
    libcWindowsMingwMainExternAccess(path.rawAddress.toCPointer<ByteVar>(), amode)

internal fun externChdir(dir: ConstPtr): CInt =
    libcWindowsMingwMainExternChdir(dir.rawAddress.toCPointer<ByteVar>())

internal fun externClose(fd: CInt): CInt =
    libcWindowsMingwMainExternClose(fd)

internal fun externDup(fd: CInt): CInt =
    libcWindowsMingwMainExternDup(fd)

internal fun externDup2(src: CInt, dst: CInt): CInt =
    libcWindowsMingwMainExternDup2(src, dst)

internal fun externExecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternExecl(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externWexecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternWexecl(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternExecle(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externWexecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternWexecle(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternExeclp(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externWexeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternWexeclp(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternExeclpe(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externWexeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT =
    libcWindowsMingwMainExternWexeclpe(path.rawAddress.toCPointer<ByteVar>(), arg0.rawAddress.toCPointer<ByteVar>(), variadicArgs.size.coerceAtMost(4), if (variadicArgs.size > 0) variadicArgs[0] else 0L, if (variadicArgs.size > 1) variadicArgs[1] else 0L, if (variadicArgs.size > 2) variadicArgs[2] else 0L, if (variadicArgs.size > 3) variadicArgs[3] else 0L)

internal fun externExecv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    libcWindowsMingwMainExternExecv(prog.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externExecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcWindowsMingwMainExternExecve(prog.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externExecvp(c: ConstPtr, argv: ConstPtr): CInt =
    libcWindowsMingwMainExternExecvp(c.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externExecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt =
    libcWindowsMingwMainExternExecvpe(c.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externWexecv(prog: ConstPtr, argv: ConstPtr): IntptrT =
    libcWindowsMingwMainExternWexecv(prog.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externWexecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    libcWindowsMingwMainExternWexecve(prog.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externWexecvp(c: ConstPtr, argv: ConstPtr): IntptrT =
    libcWindowsMingwMainExternWexecvp(c.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>())

internal fun externWexecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT =
    libcWindowsMingwMainExternWexecvpe(c.rawAddress.toCPointer<ByteVar>(), argv.rawAddress.toCPointer<ByteVar>(), envp.rawAddress.toCPointer<ByteVar>())

internal fun externGetcwd(buf: MutPtr, size: CInt): MutPtr =
    MutPtr(libcWindowsMingwMainExternGetcwd(buf.rawAddress.toCPointer<ByteVar>(), size)?.toLong() ?: 0L)

internal fun externGetpid(): CInt =
    libcWindowsMingwMainExternGetpid()

internal fun externIsatty(fd: CInt): CInt =
    libcWindowsMingwMainExternIsatty(fd)

internal fun externLseek(fd: CInt, offset: CLong, origin: CInt): CLong =
    libcWindowsMingwMainExternLseek(fd, offset, origin)

internal fun externLseek64(fd: CInt, offset: CLonglong, origin: CInt): CLonglong =
    libcWindowsMingwMainExternLseek64(fd, offset, origin)

internal fun externPipe(fds: MutPtr, psize: CUint, textmode: CInt): CInt =
    libcWindowsMingwMainExternPipe(fds.rawAddress.toCPointer<ByteVar>(), psize, textmode)

internal fun externRead(fd: CInt, buf: MutPtr, count: CUint): CInt =
    libcWindowsMingwMainExternRead(fd, buf.rawAddress.toCPointer<ByteVar>(), count)

internal fun externRmdir(path: ConstPtr): CInt =
    libcWindowsMingwMainExternRmdir(path.rawAddress.toCPointer<ByteVar>())

internal fun externUnlink(c: ConstPtr): CInt =
    libcWindowsMingwMainExternUnlink(c.rawAddress.toCPointer<ByteVar>())

internal fun externWrite(fd: CInt, buf: ConstPtr, count: CUint): CInt =
    libcWindowsMingwMainExternWrite(fd, buf.rawAddress.toCPointer<ByteVar>(), count)

internal fun externCommit(fd: CInt): CInt =
    libcWindowsMingwMainExternCommit(fd)

internal fun externGetOsfhandle(fd: CInt): IntptrT =
    libcWindowsMingwMainExternGetOsfhandle(fd)

internal fun externOpenOsfhandle(osfhandle: IntptrT, flags: CInt): CInt =
    libcWindowsMingwMainExternOpenOsfhandle(osfhandle, flags)

internal fun externSetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternSetlocale(category, locale.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externWsetlocale(category: CInt, locale: ConstPtr): MutPtr =
    MutPtr(libcWindowsMingwMainExternWsetlocale(category, locale.rawAddress.toCPointer<ByteVar>())?.toLong() ?: 0L)

internal fun externAlignedMalloc(size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternAlignedMalloc(size, alignment)?.toLong() ?: 0L)

internal fun externAlignedFree(ptr: MutPtr) {
    libcWindowsMingwMainExternAlignedFree(ptr.rawAddress.toCPointer<ByteVar>())
}

internal fun externAlignedRealloc(memblock: MutPtr, size: SizeT, alignment: SizeT): MutPtr =
    MutPtr(libcWindowsMingwMainExternAlignedRealloc(memblock.rawAddress.toCPointer<ByteVar>(), size, alignment)?.toLong() ?: 0L)

internal fun externPutenv(envstring: ConstPtr): CInt =
    libcWindowsMingwMainExternPutenv(envstring.rawAddress.toCPointer<ByteVar>())

internal fun externWputenv(envstring: ConstPtr): CInt =
    libcWindowsMingwMainExternWputenv(envstring.rawAddress.toCPointer<ByteVar>())

internal fun externPutenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    libcWindowsMingwMainExternPutenvS(envstring.rawAddress.toCPointer<ByteVar>(), valueString.rawAddress.toCPointer<ByteVar>())

internal fun externWputenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT =
    libcWindowsMingwMainExternWputenvS(envstring.rawAddress.toCPointer<ByteVar>(), valueString.rawAddress.toCPointer<ByteVar>())

internal fun externListen(s: Socket, backlog: CInt): CInt =
    libcWindowsMingwMainExternListen(s, backlog)

internal fun externAccept(s: Socket, addr: MutPtr, addrlen: MutPtr): Socket =
    libcWindowsMingwMainExternAccept(s, addr.rawAddress.toCPointer<ByteVar>(), addrlen.rawAddress.toCPointer<ByteVar>())

internal fun externBind(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    libcWindowsMingwMainExternBind(s, name.rawAddress.toCPointer<ByteVar>(), namelen)

internal fun externConnect(s: Socket, name: ConstPtr, namelen: CInt): CInt =
    libcWindowsMingwMainExternConnect(s, name.rawAddress.toCPointer<ByteVar>(), namelen)

internal fun externGetpeername(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    libcWindowsMingwMainExternGetpeername(s, name.rawAddress.toCPointer<ByteVar>(), nameln.rawAddress.toCPointer<ByteVar>())

internal fun externGetsockname(s: Socket, name: MutPtr, nameln: MutPtr): CInt =
    libcWindowsMingwMainExternGetsockname(s, name.rawAddress.toCPointer<ByteVar>(), nameln.rawAddress.toCPointer<ByteVar>())

internal fun externGetsockopt(s: Socket, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt =
    libcWindowsMingwMainExternGetsockopt(s, level, optname, optval.rawAddress.toCPointer<ByteVar>(), optlen.rawAddress.toCPointer<ByteVar>())

internal fun externRecvfrom(s: Socket, buf: MutPtr, len: CInt, flags: CInt, from: MutPtr, fromlen: MutPtr): CInt =
    libcWindowsMingwMainExternRecvfrom(s, buf.rawAddress.toCPointer<ByteVar>(), len, flags, from.rawAddress.toCPointer<ByteVar>(), fromlen.rawAddress.toCPointer<ByteVar>())

internal fun externSendto(s: Socket, buf: ConstPtr, len: CInt, flags: CInt, to: ConstPtr, tolen: CInt): CInt =
    libcWindowsMingwMainExternSendto(s, buf.rawAddress.toCPointer<ByteVar>(), len, flags, to.rawAddress.toCPointer<ByteVar>(), tolen)

internal fun externSetsockopt(s: Socket, level: CInt, optname: CInt, optval: ConstPtr, optlen: CInt): CInt =
    libcWindowsMingwMainExternSetsockopt(s, level, optname, optval.rawAddress.toCPointer<ByteVar>(), optlen)

internal fun externSocket(af: CInt, socketType: CInt, protocol: CInt): Socket =
    libcWindowsMingwMainExternSocket(af, socketType, protocol)
