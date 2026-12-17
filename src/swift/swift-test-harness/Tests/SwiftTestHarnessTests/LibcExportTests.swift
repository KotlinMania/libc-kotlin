import Darwin
import Foundation
import Testing
import RustLang
import Libc

@Suite("Libc Export Smoke Tests")
struct LibcExportTests {
    @Test("Real allocation, descriptor IO and typed fcntl preserve bytes")
    func testRealDescriptorIo() throws {
        typealias Unix = ExportedKotlinPackages.io.github.kotlinmania.libc.unix
        typealias Bsd = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd
        typealias Apple = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd.apple
        typealias AllocFfiCstr = ExportedKotlinPackages.io.github.kotlinmania.rustlang.alloc.ffi.cstr
        typealias Core = ExportedKotlinPackages.io.github.kotlinmania.rustlang.core
        typealias FfiPrim = ExportedKotlinPackages.io.github.kotlinmania.rustlang.core.ffi.primitives
        let n64 = Core.toUsize(UInt32(64))
        let n1 = Core.toUsize(UInt32(1))
        let source = Unix.malloc(size: n64)
        let destination = Unix.calloc(nobj: n64, size: n1)
        #expect(source.rawAddress != 0)
        #expect(destination.rawAddress != 0)
        defer {
            Unix.free(p: source)
            Unix.free(p: destination)
        }
        #expect(Unix.memset(dest: source, c: FfiPrim.toCInt(Int32(171)), n: n64).rawAddress == source.rawAddress)
        #expect(Unix.memcmp(cx: source.asConstPtr(), ct: destination.asConstPtr(), n: n64).toInt() != 0)
        let outputDirectory = ProcessInfo.processInfo.environment["LIBC_SWIFT_TEST_OUTPUT_ROOT"] ?? "../../../build"
        let path = "\(outputDirectory)/swift-io-\(UUID().uuidString).bin"
        let pathCStr = AllocFfiCstr.CString.Companion.shared.fromVecUnchecked(v: Array(path.utf8))
        defer {
            pathCStr.drop()
        }
        let oflag = FfiPrim.toCInt(Bsd.O_RDWR.toInt() | Bsd.O_CREAT.toInt() | Bsd.O_TRUNC.toInt())
        let fd = Unix.open(path: pathCStr.asPtr(), oflag: oflag, variadicArgs: 0o600)
        #expect(fd.toInt() >= 0)
        guard fd.toInt() >= 0 else { return }
        defer {
            #expect(Unix.close(fd: fd).toInt() == 0)
            #expect(Unix.unlink(c: pathCStr.asPtr()).toInt() == 0)
        }
        #expect(Unix.write(fd: fd, buf: source.asConstPtr(), count: n64).toLong() == 64)
        #expect(Unix.lseek(fd: fd, offset: 0, whence: Apple.SEEK_SET) == 0)
        #expect(Unix.read(fd: fd, buf: destination, count: n64).toLong() == 64)
        #expect(Unix.memcmp(cx: source.asConstPtr(), ct: destination.asConstPtr(), n: n64).toInt() == 0)
        #expect(Unix.read(fd: fd, buf: destination, count: n1).toLong() == 0)
        let original = Unix.fcntl(fd: fd, cmd: Apple.F_GETFD)
        #expect(original.toInt() >= 0)
        #expect(Unix.fcntl(fd: fd, cmd: Apple.F_SETFD, variadicArgs: Int64(original.toInt() | Unix.FD_CLOEXEC.toInt())).toInt() == 0)
        #expect(Unix.fcntl(fd: fd, cmd: Apple.F_GETFD).toInt() & Unix.FD_CLOEXEC.toInt() != 0)
    }

    @Test("Swift module loads cleanly")
    func testSwiftModuleLoads() throws {
        #expect(ExportedKotlinPackages.io.github.kotlinmania.libc.hermit.AF_INET == 3)
        #expect(ExportedKotlinPackages.io.github.kotlinmania.libc.hermit.AF_INET6 == 1)
        #expect(ExportedKotlinPackages.io.github.kotlinmania.libc.hermit.CLOCK_REALTIME == 1)
        #expect(ExportedKotlinPackages.io.github.kotlinmania.libc.trusty.CLOCK_BOOTTIME.toInt() == 7)
    }

    @Test("Card enum values survive Swift export")
    func testParityEnums() {
        typealias Apple = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd.apple
        typealias FreeBSD = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd.freebsdlike.freebsd
        #expect(Apple.SysdirSearchPathDirectoryT.SysdirDirectoryAllApplications.shared.value == 100)
        #expect(Apple.SysdirSearchPathDomainMaskT.SysdirDomainMaskAll.shared.value == 0xffff)
        #expect(FreeBSD.DevstatTypeFlags.DevstatTypeIfScsi.shared.value == 0x10)
        #expect(FreeBSD.DevstatPriority.DevstatPriorityMax.shared.value == 0xfff)
    }

    @Test("Card ioctl encoding survives Swift export")
    func testParityIoctl() {
        typealias NetBSDLike = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd.netbsdlike
        typealias NetBSD = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd.netbsdlike.netbsd
        typealias FfiPrim = ExportedKotlinPackages.io.github.kotlinmania.rustlang.core.ffi.primitives
        let outIoc = NetBSD.ioc(
            `inout`: NetBSDLike.IOC_OUT,
            group: FfiPrim.toCUlong(UInt32(0x66)),
            num: FfiPrim.toCUlong(UInt32(1)),
            len: FfiPrim.toCUlong(UInt32(4))
        )
        let inOutIoc = NetBSD.ioc(
            `inout`: NetBSDLike.IOC_INOUT,
            group: FfiPrim.toCUlong(UInt32(0x66)),
            num: FfiPrim.toCUlong(UInt32(1)),
            len: FfiPrim.toCUlong(UInt32(16))
        )
        #expect(outIoc.toULong() == 0x40046601)
        #expect(inOutIoc.toULong() == 0xc0106601)
    }

    @Test("Card Mach port matches the kernel through Swift export")
    func testParityMachTask() {
        let port = ExportedKotlinPackages.io.github.kotlinmania.libc.unix.bsd.apple.machTaskSelf()
        #expect(port.toUInt() != 0)
        #expect(port.toUInt() == Darwin.mach_task_self_)
    }
}
