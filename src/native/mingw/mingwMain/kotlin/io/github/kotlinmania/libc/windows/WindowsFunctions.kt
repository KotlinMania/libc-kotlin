package io.github.kotlinmania.libc.windows

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface QsortComparCallback {
    public operator fun invoke(arg0: ConstPtr, arg1: ConstPtr): CInt
}

public fun interface QsortSComparCallback {
    public operator fun invoke(arg0: MutPtr, arg1: ConstPtr, arg2: ConstPtr): CInt
}

public fun interface AtexitCbCallback {
    public operator fun invoke()
}

// Special handling for all print and scan type functions because of https://github.com/rust-lang/libc/issues/2860
public fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt = externPrintf(format, *variadicArgs)

public fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt = externFprintf(stream, format, *variadicArgs)

public fun isalnum(c: CInt): CInt = externIsalnum(c)

public fun isalpha(c: CInt): CInt = externIsalpha(c)

public fun iscntrl(c: CInt): CInt = externIscntrl(c)

public fun isdigit(c: CInt): CInt = externIsdigit(c)

public fun isgraph(c: CInt): CInt = externIsgraph(c)

public fun islower(c: CInt): CInt = externIslower(c)

public fun isprint(c: CInt): CInt = externIsprint(c)

public fun ispunct(c: CInt): CInt = externIspunct(c)

public fun isspace(c: CInt): CInt = externIsspace(c)

public fun isupper(c: CInt): CInt = externIsupper(c)

public fun isxdigit(c: CInt): CInt = externIsxdigit(c)

public fun isblank(c: CInt): CInt = externIsblank(c)

public fun tolower(c: CInt): CInt = externTolower(c)

public fun toupper(c: CInt): CInt = externToupper(c)

public fun qsort(base: MutPtr, num: SizeT, size: SizeT, compar: QsortComparCallback?) = externQsort(base, num, size, compar)

public fun qsortS(base: MutPtr, num: SizeT, size: SizeT, compar: QsortSComparCallback?, arg: MutPtr) = externQsortS(base, num, size, compar, arg)

public fun fopen(filename: ConstPtr, mode: ConstPtr): MutPtr = externFopen(filename, mode)

public fun freopen(filename: ConstPtr, mode: ConstPtr, file: MutPtr): MutPtr = externFreopen(filename, mode, file)

public fun fflush(file: MutPtr): CInt = externFflush(file)

public fun fclose(file: MutPtr): CInt = externFclose(file)

public fun remove(filename: ConstPtr): CInt = externRemove(filename)

public fun rename(oldname: ConstPtr, newname: ConstPtr): CInt = externRename(oldname, newname)

public fun tmpfile(): MutPtr = externTmpfile()

public fun setvbuf(stream: MutPtr, buffer: MutPtr, mode: CInt, size: SizeT): CInt = externSetvbuf(stream, buffer, mode, size)

public fun setbuf(stream: MutPtr, buf: MutPtr) = externSetbuf(stream, buf)

public fun getchar(): CInt = externGetchar()

public fun putchar(c: CInt): CInt = externPutchar(c)

public fun fgetc(stream: MutPtr): CInt = externFgetc(stream)

public fun fgets(buf: MutPtr, n: CInt, stream: MutPtr): MutPtr = externFgets(buf, n, stream)

public fun fputc(c: CInt, stream: MutPtr): CInt = externFputc(c, stream)

public fun fputs(s: ConstPtr, stream: MutPtr): CInt = externFputs(s, stream)

public fun puts(s: ConstPtr): CInt = externPuts(s)

public fun ungetc(c: CInt, stream: MutPtr): CInt = externUngetc(c, stream)

public fun fread(ptr: MutPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT = externFread(ptr, size, nobj, stream)

public fun fwrite(ptr: ConstPtr, size: SizeT, nobj: SizeT, stream: MutPtr): SizeT = externFwrite(ptr, size, nobj, stream)

public fun fseek(stream: MutPtr, offset: CLong, whence: CInt): CInt = externFseek(stream, offset, whence)

public fun ftell(stream: MutPtr): CLong = externFtell(stream)

public fun rewind(stream: MutPtr) = externRewind(stream)

public fun fgetpos(stream: MutPtr, ptr: MutPtr): CInt = externFgetpos(stream, ptr)

public fun fsetpos(stream: MutPtr, ptr: ConstPtr): CInt = externFsetpos(stream, ptr)

public fun feof(stream: MutPtr): CInt = externFeof(stream)

public fun ferror(stream: MutPtr): CInt = externFerror(stream)

public fun perror(s: ConstPtr) = externPerror(s)

public fun atof(s: ConstPtr): CDouble = externAtof(s)

public fun atoi(s: ConstPtr): CInt = externAtoi(s)

public fun atol(s: ConstPtr): CLong = externAtol(s)

public fun atoll(s: ConstPtr): CLonglong = externAtoll(s)

public fun strtod(s: ConstPtr, endp: MutPtr): CDouble = externStrtod(s, endp)

public fun strtof(s: ConstPtr, endp: MutPtr): CFloat = externStrtof(s, endp)

public fun strtol(s: ConstPtr, endp: MutPtr, base: CInt): CLong = externStrtol(s, endp, base)

public fun strtoll(s: ConstPtr, endp: MutPtr, base: CInt): CLonglong = externStrtoll(s, endp, base)

public fun strtoul(s: ConstPtr, endp: MutPtr, base: CInt): CUlong = externStrtoul(s, endp, base)

public fun strtoull(s: ConstPtr, endp: MutPtr, base: CInt): CUlonglong = externStrtoull(s, endp, base)

public fun calloc(nobj: SizeT, size: SizeT): MutPtr = externCalloc(nobj, size)

public fun malloc(size: SizeT): MutPtr = externMalloc(size)

public fun msize(p: MutPtr): SizeT = externMsize(p)

public fun realloc(p: MutPtr, size: SizeT): MutPtr = externRealloc(p, size)

public fun free(p: MutPtr) = externFree(p)

public fun abort(): Nothing = externAbort()

public fun exit(status: CInt): Nothing = externExit(status)

public fun atexit(cb: AtexitCbCallback): CInt = externAtexit(cb)

public fun system(s: ConstPtr): CInt = externSystem(s)

public fun getenv(s: ConstPtr): MutPtr = externGetenv(s)

public fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr = externStrcpy(dst, src)

public fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externStrncpy(dst, src, n)

public fun strcat(s: MutPtr, ct: ConstPtr): MutPtr = externStrcat(s, ct)

public fun strncat(s: MutPtr, ct: ConstPtr, n: SizeT): MutPtr = externStrncat(s, ct, n)

public fun strcmp(cs: ConstPtr, ct: ConstPtr): CInt = externStrcmp(cs, ct)

public fun strncmp(cs: ConstPtr, ct: ConstPtr, n: SizeT): CInt = externStrncmp(cs, ct, n)

public fun strcoll(cs: ConstPtr, ct: ConstPtr): CInt = externStrcoll(cs, ct)

public fun strchr(cs: ConstPtr, c: CInt): MutPtr = externStrchr(cs, c)

public fun strrchr(cs: ConstPtr, c: CInt): MutPtr = externStrrchr(cs, c)

public fun strspn(cs: ConstPtr, ct: ConstPtr): SizeT = externStrspn(cs, ct)

public fun strcspn(cs: ConstPtr, ct: ConstPtr): SizeT = externStrcspn(cs, ct)

public fun strdup(cs: ConstPtr): MutPtr = externStrdup(cs)

public fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr = externStrpbrk(cs, ct)

public fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr = externStrstr(cs, ct)

public fun strlen(cs: ConstPtr): SizeT = externStrlen(cs)

public fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT = externStrnlen(cs, maxlen)

public fun strerror(n: CInt): MutPtr = externStrerror(n)

public fun strtok(s: MutPtr, t: ConstPtr): MutPtr = externStrtok(s, t)

public fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT = externStrxfrm(s, ct, n)

public fun wcslen(buf: ConstPtr): SizeT = externWcslen(buf)

public fun wcsnlen(str: ConstPtr, numberOfElements: SizeT): SizeT = externWcsnlen(str, numberOfElements)

public fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT = externWcstombs(dest, src, n)

public fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr = externMemchr(cx, c, n)

public fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt = externMemcmp(cx, ct, n)

public fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externMemcpy(dest, src, n)

public fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externMemmove(dest, src, n)

public fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr = externMemset(dest, c, n)

public fun abs(i: CInt): CInt = externAbs(i)

public fun labs(i: CLong): CLong = externLabs(i)

public fun rand(): CInt = externRand()

public fun srand(seed: CUint) = externSrand(seed)

public fun signal(signum: CInt, handler: SighandlerT): SighandlerT = externSignal(signum, handler)

public fun raise(signum: CInt): CInt = externRaise(signum)

public fun clock(): ClockT = externClock()

public fun ctime(sourceTime: ConstPtr): MutPtr = externCtime(sourceTime)

public fun difftime(timeEnd: TimeT, timeStart: TimeT): CDouble = externDifftime(timeEnd, timeStart)

public fun gmtimeS(destTime: MutPtr, srcTime: ConstPtr): CInt = externGmtimeS(destTime, srcTime)

public fun getDaylight(hours: MutPtr): ErrnoT = externGetDaylight(hours)

public fun getDstbias(seconds: MutPtr): ErrnoT = externGetDstbias(seconds)

public fun getTimezone(seconds: MutPtr): ErrnoT = externGetTimezone(seconds)

public fun getTzname(pReturnValue: MutPtr, timeZoneName: MutPtr, sizeInBytes: SizeT, index: CInt): ErrnoT = externGetTzname(pReturnValue, timeZoneName, sizeInBytes, index)

public fun localtimeS(tmDest: MutPtr, sourceTime: ConstPtr): ErrnoT = externLocaltimeS(tmDest, sourceTime)

public fun time(destTime: MutPtr): TimeT = externTime(destTime)

public fun tzset() = externTzset()

public fun chmod(path: ConstPtr, mode: CInt): CInt = externChmod(path, mode)

public fun wchmod(path: ConstPtr, mode: CInt): CInt = externWchmod(path, mode)

public fun mkdir(path: ConstPtr): CInt = externMkdir(path)

public fun wrmdir(path: ConstPtr): CInt = externWrmdir(path)

public fun fstat(fildes: CInt, buf: MutPtr): CInt = externFstat(fildes, buf)

public fun stat(path: ConstPtr, buf: MutPtr): CInt = externStat(path, buf)

public fun wstat(path: ConstPtr, buf: MutPtr): CInt = externWstat(path, buf)

public fun wutime(file: ConstPtr, buf: MutPtr): CInt = externWutime(file, buf)

public fun popen(command: ConstPtr, mode: ConstPtr): MutPtr = externPopen(command, mode)

public fun pclose(stream: MutPtr): CInt = externPclose(stream)

public fun fdopen(fd: CInt, mode: ConstPtr): MutPtr = externFdopen(fd, mode)

public fun fileno(stream: MutPtr): CInt = externFileno(stream)

public fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt = externOpen(path, oflag, *variadicArgs)

public fun wopen(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt = externWopen(path, oflag, *variadicArgs)

public fun creat(path: ConstPtr, mode: CInt): CInt = externCreat(path, mode)

public fun access(path: ConstPtr, amode: CInt): CInt = externAccess(path, amode)

public fun chdir(dir: ConstPtr): CInt = externChdir(dir)

public fun close(fd: CInt): CInt = externClose(fd)

public fun dup(fd: CInt): CInt = externDup(fd)

public fun dup2(src: CInt, dst: CInt): CInt = externDup2(src, dst)

public fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externExecl(path, arg0, *variadicArgs)

public fun wexecl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externWexecl(path, arg0, *variadicArgs)

public fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externExecle(path, arg0, *variadicArgs)

public fun wexecle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externWexecle(path, arg0, *variadicArgs)

public fun execlp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externExeclp(path, arg0, *variadicArgs)

public fun wexeclp(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externWexeclp(path, arg0, *variadicArgs)

public fun execlpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externExeclpe(path, arg0, *variadicArgs)

public fun wexeclpe(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): IntptrT = externWexeclpe(path, arg0, *variadicArgs)

// DIFF(main): changed to `intptrT` in e77f551de9
public fun execv(prog: ConstPtr, argv: ConstPtr): IntptrT = externExecv(prog, argv)

public fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externExecve(prog, argv, envp)

public fun execvp(c: ConstPtr, argv: ConstPtr): CInt = externExecvp(c, argv)

public fun execvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externExecvpe(c, argv, envp)

public fun wexecv(prog: ConstPtr, argv: ConstPtr): IntptrT = externWexecv(prog, argv)

public fun wexecve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT = externWexecve(prog, argv, envp)

public fun wexecvp(c: ConstPtr, argv: ConstPtr): IntptrT = externWexecvp(c, argv)

public fun wexecvpe(c: ConstPtr, argv: ConstPtr, envp: ConstPtr): IntptrT = externWexecvpe(c, argv, envp)

public fun getcwd(buf: MutPtr, size: CInt): MutPtr = externGetcwd(buf, size)

public fun getpid(): CInt = externGetpid()

public fun isatty(fd: CInt): CInt = externIsatty(fd)

public fun lseek(fd: CInt, offset: CLong, origin: CInt): CLong = externLseek(fd, offset, origin)

public fun lseek64(fd: CInt, offset: CLonglong, origin: CInt): CLonglong = externLseek64(fd, offset, origin)

public fun pipe(fds: MutPtr, psize: CUint, textmode: CInt): CInt = externPipe(fds, psize, textmode)

public fun read(fd: CInt, buf: MutPtr, count: CUint): CInt = externRead(fd, buf, count)

public fun rmdir(path: ConstPtr): CInt = externRmdir(path)

public fun unlink(c: ConstPtr): CInt = externUnlink(c)

public fun write(fd: CInt, buf: ConstPtr, count: CUint): CInt = externWrite(fd, buf, count)

public fun commit(fd: CInt): CInt = externCommit(fd)

public fun getOsfhandle(fd: CInt): IntptrT = externGetOsfhandle(fd)

public fun openOsfhandle(osfhandle: IntptrT, flags: CInt): CInt = externOpenOsfhandle(osfhandle, flags)

public fun setlocale(category: CInt, locale: ConstPtr): MutPtr = externSetlocale(category, locale)

public fun wsetlocale(category: CInt, locale: ConstPtr): MutPtr = externWsetlocale(category, locale)

public fun alignedMalloc(size: SizeT, alignment: SizeT): MutPtr = externAlignedMalloc(size, alignment)

public fun alignedFree(ptr: MutPtr) = externAlignedFree(ptr)

public fun alignedRealloc(memblock: MutPtr, size: SizeT, alignment: SizeT): MutPtr = externAlignedRealloc(memblock, size, alignment)

public fun putenv(envstring: ConstPtr): CInt = externPutenv(envstring)

public fun wputenv(envstring: ConstPtr): CInt = externWputenv(envstring)

public fun putenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT = externPutenvS(envstring, valueString)

public fun wputenvS(envstring: ConstPtr, valueString: ConstPtr): ErrnoT = externWputenvS(envstring, valueString)

public fun listen(s: Socket, backlog: CInt): CInt = externListen(s, backlog)

public fun accept(s: Socket, addr: MutPtr, addrlen: MutPtr): Socket = externAccept(s, addr, addrlen)

public fun bind(s: Socket, name: ConstPtr, namelen: CInt): CInt = externBind(s, name, namelen)

public fun connect(s: Socket, name: ConstPtr, namelen: CInt): CInt = externConnect(s, name, namelen)

public fun getpeername(s: Socket, name: MutPtr, nameln: MutPtr): CInt = externGetpeername(s, name, nameln)

public fun getsockname(s: Socket, name: MutPtr, nameln: MutPtr): CInt = externGetsockname(s, name, nameln)

public fun getsockopt(s: Socket, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt = externGetsockopt(s, level, optname, optval, optlen)

public fun recvfrom(s: Socket, buf: MutPtr, len: CInt, flags: CInt, from: MutPtr, fromlen: MutPtr): CInt = externRecvfrom(s, buf, len, flags, from, fromlen)

public fun sendto(s: Socket, buf: ConstPtr, len: CInt, flags: CInt, to: ConstPtr, tolen: CInt): CInt = externSendto(s, buf, len, flags, to, tolen)

public fun setsockopt(s: Socket, level: CInt, optname: CInt, optval: ConstPtr, optlen: CInt): CInt = externSetsockopt(s, level, optname, optval, optlen)

public fun socket(af: CInt, socketType: CInt, protocol: CInt): Socket = externSocket(af, socketType, protocol)
