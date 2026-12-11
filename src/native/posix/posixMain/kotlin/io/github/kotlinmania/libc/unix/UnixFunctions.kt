package io.github.kotlinmania.libc.unix

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CFloat
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CLong
import io.github.kotlinmania.libc.CLonglong
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.CUlonglong
import io.github.kotlinmania.libc.unix.bsd.apple.DevT
import io.github.kotlinmania.libc.unix.bsd.apple.SpeedT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.ModeT
import io.github.kotlinmania.libc.unix.linuxlike.android.b64.SocklenT
import io.github.kotlinmania.libc.unix.linuxlike.linux.NfdsT
import io.github.kotlinmania.libc.unix.linuxlike.linux.PthreadKeyT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.PthreadT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.ClockT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.OffT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.TimeT
import io.github.kotlinmania.libc.unix.linuxlike.linux.gnu.b64.aarch64.WcharT
import io.github.kotlinmania.rustlang.core.num.fromBeUInt
import io.github.kotlinmania.rustlang.core.num.fromBeUShort
import io.github.kotlinmania.rustlang.core.num.toBe
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr

public fun interface QsortComparCallback {
    public operator fun invoke(arg0: ConstPtr, arg1: ConstPtr): CInt
}

public fun interface PthreadKeyCreateDtorCallback {
    public operator fun invoke(arg0: MutPtr)
}

public fun interface AtexitCbCallback {
    public operator fun invoke()
}

public val IN6ADDR_LOOPBACK: In6Addr
    get() = externIN6ADDR_LOOPBACK

public val IN6ADDR_ANY: In6Addr
    get() = externIN6ADDR_ANY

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

public fun bsearch(key: ConstPtr, base: ConstPtr, num: SizeT, size: SizeT, compar: QsortComparCallback?): MutPtr = externBsearch(key, base, num, size, compar)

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

public fun clearerr(stream: MutPtr) = externClearerr(stream)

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

public fun realloc(p: MutPtr, size: SizeT): MutPtr = externRealloc(p, size)

public fun free(p: MutPtr) = externFree(p)

public fun abort(): Nothing = externAbort()

public fun exit(status: CInt): Nothing = externExit(status)

public fun system(s: ConstPtr): CInt = externSystem(s)

public fun getenv(s: ConstPtr): MutPtr = externGetenv(s)

public fun strcpy(dst: MutPtr, src: ConstPtr): MutPtr = externStrcpy(dst, src)

public fun strncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externStrncpy(dst, src, n)

public fun stpcpy(dst: MutPtr, src: ConstPtr): MutPtr = externStpcpy(dst, src)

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

public fun strndup(cs: ConstPtr, n: SizeT): MutPtr = externStrndup(cs, n)

public fun strpbrk(cs: ConstPtr, ct: ConstPtr): MutPtr = externStrpbrk(cs, ct)

public fun strstr(cs: ConstPtr, ct: ConstPtr): MutPtr = externStrstr(cs, ct)

public fun strcasecmp(s1: ConstPtr, s2: ConstPtr): CInt = externStrcasecmp(s1, s2)

public fun strncasecmp(s1: ConstPtr, s2: ConstPtr, n: SizeT): CInt = externStrncasecmp(s1, s2, n)

public fun strlen(cs: ConstPtr): SizeT = externStrlen(cs)

public fun strnlen(cs: ConstPtr, maxlen: SizeT): SizeT = externStrnlen(cs, maxlen)

public fun strerror(n: CInt): MutPtr = externStrerror(n)

public fun strtok(s: MutPtr, t: ConstPtr): MutPtr = externStrtok(s, t)

public fun strtokR(s: MutPtr, t: ConstPtr, p: MutPtr): MutPtr = externStrtokR(s, t, p)

public fun strxfrm(s: MutPtr, ct: ConstPtr, n: SizeT): SizeT = externStrxfrm(s, ct, n)

public fun strsignal(sig: CInt): MutPtr = externStrsignal(sig)

public fun wcslen(buf: ConstPtr): SizeT = externWcslen(buf)

public fun wcstombs(dest: MutPtr, src: ConstPtr, n: SizeT): SizeT = externWcstombs(dest, src, n)

public fun memchr(cx: ConstPtr, c: CInt, n: SizeT): MutPtr = externMemchr(cx, c, n)

public fun wmemchr(cx: ConstPtr, c: WcharT, n: SizeT): MutPtr = externWmemchr(cx, c, n)

public fun memcmp(cx: ConstPtr, ct: ConstPtr, n: SizeT): CInt = externMemcmp(cx, ct, n)

public fun memcpy(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externMemcpy(dest, src, n)

public fun memmove(dest: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externMemmove(dest, src, n)

public fun memset(dest: MutPtr, c: CInt, n: SizeT): MutPtr = externMemset(dest, c, n)

public fun memccpy(dest: MutPtr, src: ConstPtr, c: CInt, n: SizeT): MutPtr = externMemccpy(dest, src, c, n)

public fun getpwnam(name: ConstPtr): MutPtr = externGetpwnam(name)

public fun getpwuid(uid: UidT): MutPtr = externGetpwuid(uid)

public fun fprintf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt = externFprintf(stream, format, *variadicArgs)

public fun printf(format: ConstPtr, vararg variadicArgs: Long): CInt = externPrintf(format, *variadicArgs)

public fun snprintf(s: MutPtr, n: SizeT, format: ConstPtr, vararg variadicArgs: Long): CInt = externSnprintf(s, n, format, *variadicArgs)

public fun sprintf(s: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt = externSprintf(s, format, *variadicArgs)

public fun fscanf(stream: MutPtr, format: ConstPtr, vararg variadicArgs: Long): CInt = externFscanf(stream, format, *variadicArgs)

public fun scanf(format: ConstPtr, vararg variadicArgs: Long): CInt = externScanf(format, *variadicArgs)

public fun sscanf(s: ConstPtr, format: ConstPtr, vararg variadicArgs: Long): CInt = externSscanf(s, format, *variadicArgs)

public fun getcharUnlocked(): CInt = externGetcharUnlocked()

public fun putcharUnlocked(c: CInt): CInt = externPutcharUnlocked(c)

public fun socket(domain: CInt, ty: CInt, protocol: CInt): CInt = externSocket(domain, ty, protocol)

public fun connect(socket: CInt, address: ConstPtr, len: SocklenT): CInt = externConnect(socket, address, len)

public fun listen(socket: CInt, backlog: CInt): CInt = externListen(socket, backlog)

public fun accept(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt = externAccept(socket, address, addressLen)

public fun getpeername(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt = externGetpeername(socket, address, addressLen)

public fun getsockname(socket: CInt, address: MutPtr, addressLen: MutPtr): CInt = externGetsockname(socket, address, addressLen)

public fun setsockopt(socket: CInt, level: CInt, name: CInt, value: ConstPtr, optionLen: SocklenT): CInt = externSetsockopt(socket, level, name, value, optionLen)

public fun socketpair(domain: CInt, type: CInt, protocol: CInt, socketVector: MutPtr): CInt = externSocketpair(domain, type, protocol, socketVector)

public fun sendto(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt, addr: ConstPtr, addrlen: SocklenT): SsizeT = externSendto(socket, buf, len, flags, addr, addrlen)

public fun shutdown(socket: CInt, how: CInt): CInt = externShutdown(socket, how)

public fun chmod(path: ConstPtr, mode: ModeT): CInt = externChmod(path, mode)

public fun fchmod(fd: CInt, mode: ModeT): CInt = externFchmod(fd, mode)

public fun fstat(fildes: CInt, buf: MutPtr): CInt = externFstat(fildes, buf)

public fun mkdir(path: ConstPtr, mode: ModeT): CInt = externMkdir(path, mode)

public fun stat(path: ConstPtr, buf: MutPtr): CInt = externStat(path, buf)

public fun pclose(stream: MutPtr): CInt = externPclose(stream)

public fun fdopen(fd: CInt, mode: ConstPtr): MutPtr = externFdopen(fd, mode)

public fun fileno(stream: MutPtr): CInt = externFileno(stream)

public fun open(path: ConstPtr, oflag: CInt, vararg variadicArgs: Long): CInt = externOpen(path, oflag, *variadicArgs)

public fun creat(path: ConstPtr, mode: ModeT): CInt = externCreat(path, mode)

public fun fcntl(fd: CInt, cmd: CInt, vararg variadicArgs: Long): CInt = externFcntl(fd, cmd, *variadicArgs)

public fun opendir(dirname: ConstPtr): MutPtr = externOpendir(dirname)

public fun readdir(dirp: MutPtr): MutPtr = externReaddir(dirp)

public fun closedir(dirp: MutPtr): CInt = externClosedir(dirp)

public fun rewinddir(dirp: MutPtr) = externRewinddir(dirp)

public fun fchmodat(dirfd: CInt, pathname: ConstPtr, mode: ModeT, flags: CInt): CInt = externFchmodat(dirfd, pathname, mode, flags)

public fun fchown(fd: CInt, owner: UidT, group: GidT): CInt = externFchown(fd, owner, group)

public fun fchownat(dirfd: CInt, pathname: ConstPtr, owner: UidT, group: GidT, flags: CInt): CInt = externFchownat(dirfd, pathname, owner, group, flags)

public fun fstatat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, flags: CInt): CInt = externFstatat(dirfd, pathname, buf, flags)

public fun linkat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr, flags: CInt): CInt = externLinkat(olddirfd, oldpath, newdirfd, newpath, flags)

public fun renameat(olddirfd: CInt, oldpath: ConstPtr, newdirfd: CInt, newpath: ConstPtr): CInt = externRenameat(olddirfd, oldpath, newdirfd, newpath)

public fun symlinkat(target: ConstPtr, newdirfd: CInt, linkpath: ConstPtr): CInt = externSymlinkat(target, newdirfd, linkpath)

public fun unlinkat(dirfd: CInt, pathname: ConstPtr, flags: CInt): CInt = externUnlinkat(dirfd, pathname, flags)

public fun access(path: ConstPtr, amode: CInt): CInt = externAccess(path, amode)

public fun alarm(seconds: CUint): CUint = externAlarm(seconds)

public fun chdir(dir: ConstPtr): CInt = externChdir(dir)

public fun fchdir(dirfd: CInt): CInt = externFchdir(dirfd)

public fun chown(path: ConstPtr, uid: UidT, gid: GidT): CInt = externChown(path, uid, gid)

public fun lchown(path: ConstPtr, uid: UidT, gid: GidT): CInt = externLchown(path, uid, gid)

public fun close(fd: CInt): CInt = externClose(fd)

public fun dup(fd: CInt): CInt = externDup(fd)

public fun dup2(src: CInt, dst: CInt): CInt = externDup2(src, dst)

public fun execl(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt = externExecl(path, arg0, *variadicArgs)

public fun execle(path: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt = externExecle(path, arg0, *variadicArgs)

public fun execlp(file: ConstPtr, arg0: ConstPtr, vararg variadicArgs: Long): CInt = externExeclp(file, arg0, *variadicArgs)

// DIFF(main): changed to `* const *` in e77f551de9
public fun execv(prog: ConstPtr, argv: ConstPtr): CInt = externExecv(prog, argv)

public fun execve(prog: ConstPtr, argv: ConstPtr, envp: ConstPtr): CInt = externExecve(prog, argv, envp)

public fun execvp(c: ConstPtr, argv: ConstPtr): CInt = externExecvp(c, argv)

public fun fork(): PidT = externFork()

public fun fpathconf(filedes: CInt, name: CInt): CLong = externFpathconf(filedes, name)

public fun getcwd(buf: MutPtr, size: SizeT): MutPtr = externGetcwd(buf, size)

public fun getegid(): GidT = externGetegid()

public fun geteuid(): UidT = externGeteuid()

public fun getgid(): GidT = externGetgid()

public fun getgroups(ngroupsMax: CInt, groups: MutPtr): CInt = externGetgroups(ngroupsMax, groups)

public fun getlogin(): MutPtr = externGetlogin()

public fun getopt(argc: CInt, argv: ConstPtr, optstr: ConstPtr): CInt = externGetopt(argc, argv, optstr)

public fun getpgid(pid: PidT): PidT = externGetpgid(pid)

public fun getpgrp(): PidT = externGetpgrp()

public fun getpid(): PidT = externGetpid()

public fun getppid(): PidT = externGetppid()

public fun getuid(): UidT = externGetuid()

public fun isatty(fd: CInt): CInt = externIsatty(fd)

public fun link(src: ConstPtr, dst: ConstPtr): CInt = externLink(src, dst)

public fun lseek(fd: CInt, offset: OffT, whence: CInt): OffT = externLseek(fd, offset, whence)

public fun pathconf(path: ConstPtr, name: CInt): CLong = externPathconf(path, name)

public fun pipe(fds: MutPtr): CInt = externPipe(fds)

public fun posixMemalign(memptr: MutPtr, align: SizeT, size: SizeT): CInt = externPosixMemalign(memptr, align, size)

public fun alignedAlloc(alignment: SizeT, size: SizeT): MutPtr = externAlignedAlloc(alignment, size)

public fun read(fd: CInt, buf: MutPtr, count: SizeT): SsizeT = externRead(fd, buf, count)

public fun rmdir(path: ConstPtr): CInt = externRmdir(path)

public fun seteuid(uid: UidT): CInt = externSeteuid(uid)

public fun setegid(gid: GidT): CInt = externSetegid(gid)

public fun setgid(gid: GidT): CInt = externSetgid(gid)

public fun setpgid(pid: PidT, pgid: PidT): CInt = externSetpgid(pid, pgid)

public fun setsid(): PidT = externSetsid()

public fun setuid(uid: UidT): CInt = externSetuid(uid)

public fun setreuid(ruid: UidT, euid: UidT): CInt = externSetreuid(ruid, euid)

public fun setregid(rgid: GidT, egid: GidT): CInt = externSetregid(rgid, egid)

public fun sleep(secs: CUint): CUint = externSleep(secs)

public fun nanosleep(rqtp: ConstPtr, rmtp: MutPtr): CInt = externNanosleep(rqtp, rmtp)

public fun tcgetpgrp(fd: CInt): PidT = externTcgetpgrp(fd)

public fun tcsetpgrp(fd: CInt, pgrp: PidT): CInt = externTcsetpgrp(fd, pgrp)

public fun ttyname(fd: CInt): MutPtr = externTtyname(fd)

public fun ttynameR(fd: CInt, buf: MutPtr, buflen: SizeT): CInt = externTtynameR(fd, buf, buflen)

public fun unlink(c: ConstPtr): CInt = externUnlink(c)

public fun wait(status: MutPtr): PidT = externWait(status)

public fun waitpid(pid: PidT, status: MutPtr, options: CInt): PidT = externWaitpid(pid, status, options)

public fun write(fd: CInt, buf: ConstPtr, count: SizeT): SsizeT = externWrite(fd, buf, count)

public fun pread(fd: CInt, buf: MutPtr, count: SizeT, offset: OffT): SsizeT = externPread(fd, buf, count, offset)

public fun pwrite(fd: CInt, buf: ConstPtr, count: SizeT, offset: OffT): SsizeT = externPwrite(fd, buf, count, offset)

public fun umask(mask: ModeT): ModeT = externUmask(mask)

public fun utime(file: ConstPtr, buf: ConstPtr): CInt = externUtime(file, buf)

public fun kill(pid: PidT, sig: CInt): CInt = externKill(pid, sig)

public fun killpg(pgrp: PidT, sig: CInt): CInt = externKillpg(pgrp, sig)

public fun mlock(addr: ConstPtr, len: SizeT): CInt = externMlock(addr, len)

public fun munlock(addr: ConstPtr, len: SizeT): CInt = externMunlock(addr, len)

public fun mlockall(flags: CInt): CInt = externMlockall(flags)

public fun munlockall(): CInt = externMunlockall()

public fun mmap(addr: MutPtr, len: SizeT, prot: CInt, flags: CInt, fd: CInt, offset: OffT): MutPtr = externMmap(addr, len, prot, flags, fd, offset)

public fun munmap(addr: MutPtr, len: SizeT): CInt = externMunmap(addr, len)

public fun ifNametoindex(ifname: ConstPtr): CUint = externIfNametoindex(ifname)

public fun ifIndextoname(ifindex: CUint, ifname: MutPtr): MutPtr = externIfIndextoname(ifindex, ifname)

public fun lstat(path: ConstPtr, buf: MutPtr): CInt = externLstat(path, buf)

public fun fsync(fd: CInt): CInt = externFsync(fd)

public fun setenv(name: ConstPtr, value: ConstPtr, overwrite: CInt): CInt = externSetenv(name, value, overwrite)

public fun unsetenv(name: ConstPtr): CInt = externUnsetenv(name)

public fun symlink(path1: ConstPtr, path2: ConstPtr): CInt = externSymlink(path1, path2)

public fun truncate(path: ConstPtr, length: OffT): CInt = externTruncate(path, length)

public fun ftruncate(fd: CInt, length: OffT): CInt = externFtruncate(fd, length)

public fun signal(signum: CInt, handler: SighandlerT): SighandlerT = externSignal(signum, handler)

public fun getrusage(resource: CInt, usage: MutPtr): CInt = externGetrusage(resource, usage)

public fun realpath(pathname: ConstPtr, resolved: MutPtr): MutPtr = externRealpath(pathname, resolved)

public fun times(buf: MutPtr): ClockT = externTimes(buf)

public fun pthreadSelf(): PthreadT = externPthreadSelf()

public fun pthreadEqual(t1: PthreadT, t2: PthreadT): CInt = externPthreadEqual(t1, t2)

public fun pthreadJoin(native: PthreadT, value: MutPtr): CInt = externPthreadJoin(native, value)

public fun pthreadExit(value: MutPtr): Nothing = externPthreadExit(value)

public fun pthreadAttrInit(attr: MutPtr): CInt = externPthreadAttrInit(attr)

public fun pthreadAttrDestroy(attr: MutPtr): CInt = externPthreadAttrDestroy(attr)

public fun pthreadAttrGetstacksize(attr: ConstPtr, stacksize: MutPtr): CInt = externPthreadAttrGetstacksize(attr, stacksize)

public fun pthreadAttrSetstacksize(attr: MutPtr, stackSize: SizeT): CInt = externPthreadAttrSetstacksize(attr, stackSize)

public fun pthreadAttrSetdetachstate(attr: MutPtr, state: CInt): CInt = externPthreadAttrSetdetachstate(attr, state)

public fun pthreadDetach(thread: PthreadT): CInt = externPthreadDetach(thread)

public fun schedYield(): CInt = externSchedYield()

public fun pthreadKeyCreate(key: MutPtr, dtor: PthreadKeyCreateDtorCallback?): CInt = externPthreadKeyCreate(key, dtor)

public fun pthreadKeyDelete(key: PthreadKeyT): CInt = externPthreadKeyDelete(key)

public fun pthreadGetspecific(key: PthreadKeyT): MutPtr = externPthreadGetspecific(key)

public fun pthreadSetspecific(key: PthreadKeyT, value: ConstPtr): CInt = externPthreadSetspecific(key, value)

public fun pthreadMutexInit(lock: MutPtr, attr: ConstPtr): CInt = externPthreadMutexInit(lock, attr)

public fun pthreadMutexDestroy(lock: MutPtr): CInt = externPthreadMutexDestroy(lock)

public fun pthreadMutexLock(lock: MutPtr): CInt = externPthreadMutexLock(lock)

public fun pthreadMutexTrylock(lock: MutPtr): CInt = externPthreadMutexTrylock(lock)

public fun pthreadMutexUnlock(lock: MutPtr): CInt = externPthreadMutexUnlock(lock)

public fun pthreadMutexattrInit(attr: MutPtr): CInt = externPthreadMutexattrInit(attr)

public fun pthreadMutexattrDestroy(attr: MutPtr): CInt = externPthreadMutexattrDestroy(attr)

public fun pthreadMutexattrSettype(attr: MutPtr, type: CInt): CInt = externPthreadMutexattrSettype(attr, type)

public fun pthreadCondInit(cond: MutPtr, attr: ConstPtr): CInt = externPthreadCondInit(cond, attr)

public fun pthreadCondWait(cond: MutPtr, lock: MutPtr): CInt = externPthreadCondWait(cond, lock)

public fun pthreadCondTimedwait(cond: MutPtr, lock: MutPtr, abstime: ConstPtr): CInt = externPthreadCondTimedwait(cond, lock, abstime)

public fun pthreadCondSignal(cond: MutPtr): CInt = externPthreadCondSignal(cond)

public fun pthreadCondBroadcast(cond: MutPtr): CInt = externPthreadCondBroadcast(cond)

public fun pthreadCondDestroy(cond: MutPtr): CInt = externPthreadCondDestroy(cond)

public fun pthreadCondattrInit(attr: MutPtr): CInt = externPthreadCondattrInit(attr)

public fun pthreadCondattrDestroy(attr: MutPtr): CInt = externPthreadCondattrDestroy(attr)

public fun pthreadRwlockInit(lock: MutPtr, attr: ConstPtr): CInt = externPthreadRwlockInit(lock, attr)

public fun pthreadRwlockDestroy(lock: MutPtr): CInt = externPthreadRwlockDestroy(lock)

public fun pthreadRwlockRdlock(lock: MutPtr): CInt = externPthreadRwlockRdlock(lock)

public fun pthreadRwlockTryrdlock(lock: MutPtr): CInt = externPthreadRwlockTryrdlock(lock)

public fun pthreadRwlockWrlock(lock: MutPtr): CInt = externPthreadRwlockWrlock(lock)

public fun pthreadRwlockTrywrlock(lock: MutPtr): CInt = externPthreadRwlockTrywrlock(lock)

public fun pthreadRwlockUnlock(lock: MutPtr): CInt = externPthreadRwlockUnlock(lock)

public fun pthreadRwlockattrInit(attr: MutPtr): CInt = externPthreadRwlockattrInit(attr)

public fun pthreadRwlockattrDestroy(attr: MutPtr): CInt = externPthreadRwlockattrDestroy(attr)

public fun getsockopt(sockfd: CInt, level: CInt, optname: CInt, optval: MutPtr, optlen: MutPtr): CInt = externGetsockopt(sockfd, level, optname, optval, optlen)

public fun raise(signum: CInt): CInt = externRaise(signum)

public fun utimes(filename: ConstPtr, times: ConstPtr): CInt = externUtimes(filename, times)

public fun dlopen(filename: ConstPtr, flag: CInt): MutPtr = externDlopen(filename, flag)

public fun dlerror(): MutPtr = externDlerror()

public fun dlsym(handle: MutPtr, symbol: ConstPtr): MutPtr = externDlsym(handle, symbol)

public fun dlclose(handle: MutPtr): CInt = externDlclose(handle)

public fun getaddrinfo(node: ConstPtr, service: ConstPtr, hints: ConstPtr, res: MutPtr): CInt = externGetaddrinfo(node, service, hints, res)

public fun freeaddrinfo(res: MutPtr) = externFreeaddrinfo(res)

public fun hstrerror(errcode: CInt): ConstPtr = externHstrerror(errcode)

public fun gaiStrerror(errcode: CInt): ConstPtr = externGaiStrerror(errcode)

public fun resInit(): CInt = externResInit()

public fun gmtimeR(timeP: ConstPtr, result: MutPtr): MutPtr = externGmtimeR(timeP, result)

public fun localtimeR(timeP: ConstPtr, result: MutPtr): MutPtr = externLocaltimeR(timeP, result)

public fun mktime(tm: MutPtr): TimeT = externMktime(tm)

public fun time(time: MutPtr): TimeT = externTime(time)

public fun gmtime(timeP: ConstPtr): MutPtr = externGmtime(timeP)

public fun localtime(timeP: ConstPtr): MutPtr = externLocaltime(timeP)

public fun difftime(time1: TimeT, time0: TimeT): CDouble = externDifftime(time1, time0)

public fun timegm(tm: MutPtr): TimeT = externTimegm(tm)

public fun mknod(pathname: ConstPtr, mode: ModeT, dev: DevT): CInt = externMknod(pathname, mode, dev)

public fun gethostname(name: MutPtr, len: SizeT): CInt = externGethostname(name, len)

public fun endservent() = externEndservent()

public fun getservbyname(name: ConstPtr, proto: ConstPtr): MutPtr = externGetservbyname(name, proto)

public fun getservbyport(port: CInt, proto: ConstPtr): MutPtr = externGetservbyport(port, proto)

public fun getservent(): MutPtr = externGetservent()

public fun setservent(stayopen: CInt) = externSetservent(stayopen)

public fun getprotobyname(name: ConstPtr): MutPtr = externGetprotobyname(name)

public fun getprotobynumber(proto: CInt): MutPtr = externGetprotobynumber(proto)

public fun chroot(name: ConstPtr): CInt = externChroot(name)

public fun usleep(secs: CUint): CInt = externUsleep(secs)

public fun send(socket: CInt, buf: ConstPtr, len: SizeT, flags: CInt): SsizeT = externSend(socket, buf, len, flags)

public fun recv(socket: CInt, buf: MutPtr, len: SizeT, flags: CInt): SsizeT = externRecv(socket, buf, len, flags)

public fun putenv(string: MutPtr): CInt = externPutenv(string)

public fun poll(fds: MutPtr, nfds: NfdsT, timeout: CInt): CInt = externPoll(fds, nfds, timeout)

public fun select(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: MutPtr): CInt = externSelect(nfds, readfds, writefds, errorfds, timeout)

public fun setlocale(category: CInt, locale: ConstPtr): MutPtr = externSetlocale(category, locale)

public fun localeconv(): MutPtr = externLocaleconv()

public fun semWait(sem: MutPtr): CInt = externSemWait(sem)

public fun semTrywait(sem: MutPtr): CInt = externSemTrywait(sem)

public fun semPost(sem: MutPtr): CInt = externSemPost(sem)

public fun statvfs(path: ConstPtr, buf: MutPtr): CInt = externStatvfs(path, buf)

public fun fstatvfs(fd: CInt, buf: MutPtr): CInt = externFstatvfs(fd, buf)

public fun sigemptyset(set: MutPtr): CInt = externSigemptyset(set)

public fun sigaddset(set: MutPtr, signum: CInt): CInt = externSigaddset(set, signum)

public fun sigfillset(set: MutPtr): CInt = externSigfillset(set)

public fun sigdelset(set: MutPtr, signum: CInt): CInt = externSigdelset(set, signum)

public fun sigismember(set: ConstPtr, signum: CInt): CInt = externSigismember(set, signum)

public fun sigprocmask(how: CInt, set: ConstPtr, oldset: MutPtr): CInt = externSigprocmask(how, set, oldset)

public fun sigpending(set: MutPtr): CInt = externSigpending(set)

public fun sysconf(name: CInt): CLong = externSysconf(name)

public fun mkfifo(path: ConstPtr, mode: ModeT): CInt = externMkfifo(path, mode)

public fun fseeko(stream: MutPtr, offset: OffT, whence: CInt): CInt = externFseeko(stream, offset, whence)

public fun ftello(stream: MutPtr): OffT = externFtello(stream)

public fun tcdrain(fd: CInt): CInt = externTcdrain(fd)

public fun cfgetispeed(termios: ConstPtr): SpeedT = externCfgetispeed(termios)

public fun cfgetospeed(termios: ConstPtr): SpeedT = externCfgetospeed(termios)

public fun cfsetispeed(termios: MutPtr, speed: SpeedT): CInt = externCfsetispeed(termios, speed)

public fun cfsetospeed(termios: MutPtr, speed: SpeedT): CInt = externCfsetospeed(termios, speed)

public fun tcgetattr(fd: CInt, termios: MutPtr): CInt = externTcgetattr(fd, termios)

public fun tcsetattr(fd: CInt, optionalActions: CInt, termios: ConstPtr): CInt = externTcsetattr(fd, optionalActions, termios)

public fun tcflow(fd: CInt, action: CInt): CInt = externTcflow(fd, action)

public fun tcflush(fd: CInt, action: CInt): CInt = externTcflush(fd, action)

public fun tcgetsid(fd: CInt): PidT = externTcgetsid(fd)

public fun tcsendbreak(fd: CInt, duration: CInt): CInt = externTcsendbreak(fd, duration)

public fun mkstemp(template: MutPtr): CInt = externMkstemp(template)

public fun mkdtemp(template: MutPtr): MutPtr = externMkdtemp(template)

public fun tmpnam(ptr: MutPtr): MutPtr = externTmpnam(ptr)

public fun openlog(ident: ConstPtr, logopt: CInt, facility: CInt) = externOpenlog(ident, logopt, facility)

public fun closelog() = externCloselog()

public fun setlogmask(maskpri: CInt): CInt = externSetlogmask(maskpri)

public fun syslog(priority: CInt, message: ConstPtr, vararg variadicArgs: Long) = externSyslog(priority, message, *variadicArgs)

public fun nice(incr: CInt): CInt = externNice(incr)

public fun grantpt(fd: CInt): CInt = externGrantpt(fd)

public fun posixOpenpt(flags: CInt): CInt = externPosixOpenpt(flags)

public fun ptsname(fd: CInt): MutPtr = externPtsname(fd)

public fun unlockpt(fd: CInt): CInt = externUnlockpt(fd)

public fun strcasestr(cs: ConstPtr, ct: ConstPtr): MutPtr = externStrcasestr(cs, ct)

public fun getline(lineptr: MutPtr, n: MutPtr, stream: MutPtr): SsizeT = externGetline(lineptr, n, stream)

public fun lockf(fd: CInt, cmd: CInt, len: OffT): CInt = externLockf(fd, cmd, len)

public fun htonl(hostlong: UInt): UInt = hostlong.toBe()

public fun htons(hostshort: UShort): UShort = hostshort.toBe()

public fun ntohl(netlong: UInt): UInt = fromBeUInt(netlong)

public fun ntohs(netshort: UShort): UShort = fromBeUShort(netshort)

public fun adjtime(delta: ConstPtr, olddelta: MutPtr): CInt = externAdjtime(delta, olddelta)

public fun stpncpy(dst: MutPtr, src: ConstPtr, n: SizeT): MutPtr = externStpncpy(dst, src, n)

public fun sigqueue(pid: PidT, sig: CInt, value: Sigval): CInt = externSigqueue(pid, sig, value)

public fun confstr(name: CInt, buf: MutPtr, len: SizeT): SizeT = externConfstr(name, buf, len)

public fun dladdr(addr: ConstPtr, info: MutPtr): CInt = externDladdr(addr, info)

public fun flock(fd: CInt, operation: CInt): CInt = externFlock(fd, operation)

public fun openWmemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr = externOpenWmemstream(ptr, sizeloc)

public fun getsid(pid: PidT): PidT = externGetsid(pid)

public fun pause(): CInt = externPause()

public fun mkdirat(dirfd: CInt, pathname: ConstPtr, mode: ModeT): CInt = externMkdirat(dirfd, pathname, mode)

public fun openat(dirfd: CInt, pathname: ConstPtr, flags: CInt, vararg variadicArgs: Long): CInt = externOpenat(dirfd, pathname, flags, *variadicArgs)

public fun fdopendir(fd: CInt): MutPtr = externFdopendir(fd)

// Note(docs): `<>` breaks line length limit.

/**
 * The 64-bit libc on Solaris and illumos only has readdirR. If a
 * 32-bit Solaris or illumos target is ever created, it should use
 * __posix_readdir_r. See libc(3LIB) on Solaris or illumos:
 * https://illumos.org/man/3lib/libc
 * https://docs.oracle.com/cd/E36784_01/html/E36873/libc-3lib.html
 * https://www.unix.com/man-page/opensolaris/3LIB/libc/
 */
public fun readdirR(dirp: MutPtr, entry: MutPtr, result: MutPtr): CInt = externReaddirR(dirp, entry, result)

public fun readlinkat(dirfd: CInt, pathname: ConstPtr, buf: MutPtr, bufsiz: SizeT): SsizeT = externReadlinkat(dirfd, pathname, buf, bufsiz)

public fun fmemopen(buf: MutPtr, size: SizeT, mode: ConstPtr): MutPtr = externFmemopen(buf, size, mode)

public fun openMemstream(ptr: MutPtr, sizeloc: MutPtr): MutPtr = externOpenMemstream(ptr, sizeloc)

public fun atexit(cb: AtexitCbCallback): CInt = externAtexit(cb)

public fun sigaction(signum: CInt, act: ConstPtr, oldact: MutPtr): CInt = externSigaction(signum, act, oldact)

public fun readlink(path: ConstPtr, buf: MutPtr, bufsz: SizeT): SsizeT = externReadlink(path, buf, bufsz)

public fun pselect(nfds: CInt, readfds: MutPtr, writefds: MutPtr, errorfds: MutPtr, timeout: ConstPtr, sigmask: ConstPtr): CInt = externPselect(nfds, readfds, writefds, errorfds, timeout, sigmask)

public fun cfmakeraw(termios: MutPtr) = externCfmakeraw(termios)

public fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt = externCfsetspeed(termios, speed)

public fun fnmatch(pattern: ConstPtr, name: ConstPtr, flags: CInt): CInt = externFnmatch(pattern, name, flags)
