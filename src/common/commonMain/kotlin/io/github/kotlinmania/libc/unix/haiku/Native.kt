// port-lint: source unix/haiku/native.rs
@file:OptIn(ExperimentalUnsignedTypes::class)

package io.github.kotlinmania.libc.unix.haiku

import io.github.kotlinmania.libc.*
import io.github.kotlinmania.libc.CChar
import io.github.kotlinmania.libc.CDouble
import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.CUint
import io.github.kotlinmania.libc.CUlong
import io.github.kotlinmania.libc.types.CEnumRepr
import io.github.kotlinmania.libc.unix.GidT
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.SsizeT
import io.github.kotlinmania.libc.unix.UidT
import io.github.kotlinmania.libc.unix.haiku.b64.TimeT
import io.github.kotlinmania.rustlang.core.Usize
import io.github.kotlinmania.rustlang.core.ffi.CFnPtr
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.mem.FieldSpec
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveArrayLayouts
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.mem.ReprKind
import io.github.kotlinmania.rustlang.core.mem.StructLayout
import io.github.kotlinmania.rustlang.core.mem.StructTypeLayout
import io.github.kotlinmania.rustlang.core.mem.TypeLayout
import io.github.kotlinmania.rustlang.core.mem.alignUpBytes
import io.github.kotlinmania.rustlang.core.mem.fixedListTypeLayout
import io.github.kotlinmania.rustlang.core.mem.sizeOf
import io.github.kotlinmania.rustlang.core.ptr.ConstPtr
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.toUsize

public fun interface NativeFnCallback {
    public operator fun invoke(arg0: MutPtr): StatusT
}

public fun interface NativeFnCallback1 {
    public operator fun invoke()
}

// support/SupportDefs.h
public typealias StatusT = Int

public typealias BigtimeT = Long

public typealias NanotimeT = Long

public typealias TypeCode = UInt

public typealias PerformCode = UInt

// kernel/OS.h
public typealias AreaId = Int

public typealias PortId = Int

public typealias SemId = Int

public typealias TeamId = Int

public typealias ThreadId = Int

public fun interface ThreadFunc {
    public operator fun invoke(arg0: MutPtr): StatusT
}

// kernel/image.h
public typealias ImageId = Int

public typealias ThreadState = CEnumRepr

public val B_THREAD_RUNNING: ThreadState = 1.toCInt()

public val B_THREAD_READY: ThreadState = B_THREAD_RUNNING + 1.toCInt()

public val B_THREAD_RECEIVING: ThreadState = B_THREAD_READY + 1.toCInt()

public val B_THREAD_ASLEEP: ThreadState = B_THREAD_RECEIVING + 1.toCInt()

public val B_THREAD_SUSPENDED: ThreadState = B_THREAD_ASLEEP + 1.toCInt()

public val B_THREAD_WAITING: ThreadState = B_THREAD_SUSPENDED + 1.toCInt()

public typealias ImageType = CEnumRepr

public val B_APP_IMAGE: ImageType = 1.toCInt()

public val B_LIBRARY_IMAGE: ImageType = B_APP_IMAGE + 1.toCInt()

public val B_ADD_ON_IMAGE: ImageType = B_LIBRARY_IMAGE + 1.toCInt()

public val B_SYSTEM_IMAGE: ImageType = B_ADD_ON_IMAGE + 1.toCInt()

public typealias BeTaskFlags = CEnumRepr

public val B_DEFAULT_MEDIA_PRIORITY: BeTaskFlags = 0x000.toCInt()

public val B_OFFLINE_PROCESSING: BeTaskFlags = 0x001.toCInt()

public val B_STATUS_RENDERING: BeTaskFlags = 0x002.toCInt()

public val B_USER_INPUT_HANDLING: BeTaskFlags = 0x004.toCInt()

public val B_LIVE_VIDEO_MANIPULATION: BeTaskFlags = 0x008.toCInt()

public val B_VIDEO_PLAYBACK: BeTaskFlags = 0x010.toCInt()

public val B_VIDEO_RECORDING: BeTaskFlags = 0x020.toCInt()

public val B_LIVE_AUDIO_MANIPULATION: BeTaskFlags = 0x040.toCInt()

public val B_AUDIO_PLAYBACK: BeTaskFlags = 0x080.toCInt()

public val B_AUDIO_RECORDING: BeTaskFlags = 0x100.toCInt()

public val B_LIVE_3D_RENDERING: BeTaskFlags = 0x200.toCInt()

public val B_NUMBER_CRUNCHING: BeTaskFlags = 0x400.toCInt()

public val B_MIDI_PROCESSING: BeTaskFlags = 0x800.toCInt()

public typealias SchdulerMode = CEnumRepr

public val SCHEDULER_MODE_LOW_LATENCY: SchdulerMode = 0.toCInt()

public val SCHEDULER_MODE_POWER_SAVING: SchdulerMode = SCHEDULER_MODE_LOW_LATENCY + 1.toCInt()

public typealias PathBaseDirectory = CEnumRepr

public val B_FIND_PATH_INSTALLATION_LOCATION_DIRECTORY: PathBaseDirectory = 0.toCInt()

public val B_FIND_PATH_ADD_ONS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_INSTALLATION_LOCATION_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_APPS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_ADD_ONS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_BIN_DIRECTORY: PathBaseDirectory = B_FIND_PATH_APPS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_BOOT_DIRECTORY: PathBaseDirectory = B_FIND_PATH_BIN_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_CACHE_DIRECTORY: PathBaseDirectory = B_FIND_PATH_BOOT_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_DATA_DIRECTORY: PathBaseDirectory = B_FIND_PATH_CACHE_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_DEVELOP_DIRECTORY: PathBaseDirectory = B_FIND_PATH_DATA_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_DEVELOP_LIB_DIRECTORY: PathBaseDirectory = B_FIND_PATH_DEVELOP_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_DOCUMENTATION_DIRECTORY: PathBaseDirectory = B_FIND_PATH_DEVELOP_LIB_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_ETC_DIRECTORY: PathBaseDirectory = B_FIND_PATH_DOCUMENTATION_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_FONTS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_ETC_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_HEADERS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_FONTS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_LIB_DIRECTORY: PathBaseDirectory = B_FIND_PATH_HEADERS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_LOG_DIRECTORY: PathBaseDirectory = B_FIND_PATH_LIB_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_MEDIA_NODES_DIRECTORY: PathBaseDirectory = B_FIND_PATH_LOG_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_PACKAGES_DIRECTORY: PathBaseDirectory = B_FIND_PATH_MEDIA_NODES_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_PREFERENCES_DIRECTORY: PathBaseDirectory = B_FIND_PATH_PACKAGES_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_SERVERS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_PREFERENCES_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_SETTINGS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_SERVERS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_SOUNDS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_SETTINGS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_SPOOL_DIRECTORY: PathBaseDirectory = B_FIND_PATH_SOUNDS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_TRANSLATORS_DIRECTORY: PathBaseDirectory = B_FIND_PATH_SPOOL_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_VAR_DIRECTORY: PathBaseDirectory = B_FIND_PATH_TRANSLATORS_DIRECTORY + 1.toCInt()

public val B_FIND_PATH_IMAGE_PATH: PathBaseDirectory = 1000.toCInt()

public val B_FIND_PATH_PACKAGE_PATH: PathBaseDirectory = B_FIND_PATH_IMAGE_PATH + 1.toCInt()

public typealias DirectoryWhich = CEnumRepr

public val B_DESKTOP_DIRECTORY: DirectoryWhich = 0.toCInt()

public val B_TRASH_DIRECTORY: DirectoryWhich = B_DESKTOP_DIRECTORY + 1.toCInt()

public val B_SYSTEM_DIRECTORY: DirectoryWhich = 1000.toCInt()

public val B_SYSTEM_ADDONS_DIRECTORY: DirectoryWhich = 1002.toCInt()

public val B_SYSTEM_BOOT_DIRECTORY: DirectoryWhich = B_SYSTEM_ADDONS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_FONTS_DIRECTORY: DirectoryWhich = B_SYSTEM_BOOT_DIRECTORY + 1.toCInt()

public val B_SYSTEM_LIB_DIRECTORY: DirectoryWhich = B_SYSTEM_FONTS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_SERVERS_DIRECTORY: DirectoryWhich = B_SYSTEM_LIB_DIRECTORY + 1.toCInt()

public val B_SYSTEM_APPS_DIRECTORY: DirectoryWhich = B_SYSTEM_SERVERS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_BIN_DIRECTORY: DirectoryWhich = B_SYSTEM_APPS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_DOCUMENTATION_DIRECTORY: DirectoryWhich = 1010.toCInt()

public val B_SYSTEM_PREFERENCES_DIRECTORY: DirectoryWhich = B_SYSTEM_DOCUMENTATION_DIRECTORY + 1.toCInt()

public val B_SYSTEM_TRANSLATORS_DIRECTORY: DirectoryWhich = B_SYSTEM_PREFERENCES_DIRECTORY + 1.toCInt()

public val B_SYSTEM_MEDIA_NODES_DIRECTORY: DirectoryWhich = B_SYSTEM_TRANSLATORS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_SOUNDS_DIRECTORY: DirectoryWhich = B_SYSTEM_MEDIA_NODES_DIRECTORY + 1.toCInt()

public val B_SYSTEM_DATA_DIRECTORY: DirectoryWhich = B_SYSTEM_SOUNDS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_DEVELOP_DIRECTORY: DirectoryWhich = B_SYSTEM_DATA_DIRECTORY + 1.toCInt()

public val B_SYSTEM_PACKAGES_DIRECTORY: DirectoryWhich = B_SYSTEM_DEVELOP_DIRECTORY + 1.toCInt()

public val B_SYSTEM_HEADERS_DIRECTORY: DirectoryWhich = B_SYSTEM_PACKAGES_DIRECTORY + 1.toCInt()

public val B_SYSTEM_ETC_DIRECTORY: DirectoryWhich = 2008.toCInt()

public val B_SYSTEM_SETTINGS_DIRECTORY: DirectoryWhich = 2010.toCInt()

public val B_SYSTEM_LOG_DIRECTORY: DirectoryWhich = 2012.toCInt()

public val B_SYSTEM_SPOOL_DIRECTORY: DirectoryWhich = B_SYSTEM_LOG_DIRECTORY + 1.toCInt()

public val B_SYSTEM_TEMP_DIRECTORY: DirectoryWhich = B_SYSTEM_SPOOL_DIRECTORY + 1.toCInt()

public val B_SYSTEM_VAR_DIRECTORY: DirectoryWhich = B_SYSTEM_TEMP_DIRECTORY + 1.toCInt()

public val B_SYSTEM_CACHE_DIRECTORY: DirectoryWhich = 2020.toCInt()

public val B_SYSTEM_NONPACKAGED_DIRECTORY: DirectoryWhich = 2023.toCInt()

public val B_SYSTEM_NONPACKAGED_ADDONS_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_TRANSLATORS_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_ADDONS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_MEDIA_NODES_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_TRANSLATORS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_BIN_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_MEDIA_NODES_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_DATA_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_BIN_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_FONTS_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_DATA_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_SOUNDS_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_FONTS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_DOCUMENTATION_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_SOUNDS_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_LIB_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_DOCUMENTATION_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_HEADERS_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_LIB_DIRECTORY + 1.toCInt()

public val B_SYSTEM_NONPACKAGED_DEVELOP_DIRECTORY: DirectoryWhich = B_SYSTEM_NONPACKAGED_HEADERS_DIRECTORY + 1.toCInt()

public val B_USER_DIRECTORY: DirectoryWhich = 3000.toCInt()

public val B_USER_CONFIG_DIRECTORY: DirectoryWhich = B_USER_DIRECTORY + 1.toCInt()

public val B_USER_ADDONS_DIRECTORY: DirectoryWhich = B_USER_CONFIG_DIRECTORY + 1.toCInt()

public val B_USER_BOOT_DIRECTORY: DirectoryWhich = B_USER_ADDONS_DIRECTORY + 1.toCInt()

public val B_USER_FONTS_DIRECTORY: DirectoryWhich = B_USER_BOOT_DIRECTORY + 1.toCInt()

public val B_USER_LIB_DIRECTORY: DirectoryWhich = B_USER_FONTS_DIRECTORY + 1.toCInt()

public val B_USER_SETTINGS_DIRECTORY: DirectoryWhich = B_USER_LIB_DIRECTORY + 1.toCInt()

public val B_USER_DESKBAR_DIRECTORY: DirectoryWhich = B_USER_SETTINGS_DIRECTORY + 1.toCInt()

public val B_USER_PRINTERS_DIRECTORY: DirectoryWhich = B_USER_DESKBAR_DIRECTORY + 1.toCInt()

public val B_USER_TRANSLATORS_DIRECTORY: DirectoryWhich = B_USER_PRINTERS_DIRECTORY + 1.toCInt()

public val B_USER_MEDIA_NODES_DIRECTORY: DirectoryWhich = B_USER_TRANSLATORS_DIRECTORY + 1.toCInt()

public val B_USER_SOUNDS_DIRECTORY: DirectoryWhich = B_USER_MEDIA_NODES_DIRECTORY + 1.toCInt()

public val B_USER_DATA_DIRECTORY: DirectoryWhich = B_USER_SOUNDS_DIRECTORY + 1.toCInt()

public val B_USER_CACHE_DIRECTORY: DirectoryWhich = B_USER_DATA_DIRECTORY + 1.toCInt()

public val B_USER_PACKAGES_DIRECTORY: DirectoryWhich = B_USER_CACHE_DIRECTORY + 1.toCInt()

public val B_USER_HEADERS_DIRECTORY: DirectoryWhich = B_USER_PACKAGES_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_DIRECTORY: DirectoryWhich = B_USER_HEADERS_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_ADDONS_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_TRANSLATORS_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_ADDONS_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_MEDIA_NODES_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_TRANSLATORS_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_BIN_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_MEDIA_NODES_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_DATA_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_BIN_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_FONTS_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_DATA_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_SOUNDS_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_FONTS_DIRECTORY + 1.toCInt()

public val B_USER_NONPACKAGED_DOCUMENTATION_DIRECTORY: DirectoryWhich = B_USER_NONPACKAGED_SOUNDS_DIRECTORY + 1.toCInt()

public typealias TopologyLevelType = CEnumRepr

public val B_TOPOLOGY_UNKNOWN: TopologyLevelType = 0.toCInt()

public val B_TOPOLOGY_ROOT: TopologyLevelType = B_TOPOLOGY_UNKNOWN + 1.toCInt()

public val B_TOPOLOGY_SMT: TopologyLevelType = B_TOPOLOGY_ROOT + 1.toCInt()

public val B_TOPOLOGY_CORE: TopologyLevelType = B_TOPOLOGY_SMT + 1.toCInt()

public val B_TOPOLOGY_PACKAGE: TopologyLevelType = B_TOPOLOGY_CORE + 1.toCInt()

public typealias CpuPlatform = CEnumRepr

public val B_CPU_UNKNOWN: CpuPlatform = 0.toCInt()

public val B_CPU_X86: CpuPlatform = B_CPU_UNKNOWN + 1.toCInt()

public val B_CPU_X86_64: CpuPlatform = B_CPU_X86 + 1.toCInt()

public val B_CPU_PPC: CpuPlatform = B_CPU_X86_64 + 1.toCInt()

public val B_CPU_PPC_64: CpuPlatform = B_CPU_PPC + 1.toCInt()

public val B_CPU_M68K: CpuPlatform = B_CPU_PPC_64 + 1.toCInt()

public val B_CPU_ARM: CpuPlatform = B_CPU_M68K + 1.toCInt()

public val B_CPU_ARM_64: CpuPlatform = B_CPU_ARM + 1.toCInt()

public val B_CPU_ALPHA: CpuPlatform = B_CPU_ARM_64 + 1.toCInt()

public val B_CPU_MIPS: CpuPlatform = B_CPU_ALPHA + 1.toCInt()

public val B_CPU_SH: CpuPlatform = B_CPU_MIPS + 1.toCInt()

public val B_CPU_SPARC: CpuPlatform = B_CPU_SH + 1.toCInt()

public val B_CPU_RISC_V: CpuPlatform = B_CPU_SPARC + 1.toCInt()

public typealias CpuVendor = CEnumRepr

public val B_CPU_VENDOR_UNKNOWN: CpuVendor = 0.toCInt()

public val B_CPU_VENDOR_AMD: CpuVendor = B_CPU_VENDOR_UNKNOWN + 1.toCInt()

public val B_CPU_VENDOR_CYRIX: CpuVendor = B_CPU_VENDOR_AMD + 1.toCInt()

public val B_CPU_VENDOR_IDT: CpuVendor = B_CPU_VENDOR_CYRIX + 1.toCInt()

public val B_CPU_VENDOR_INTEL: CpuVendor = B_CPU_VENDOR_IDT + 1.toCInt()

public val B_CPU_VENDOR_NATIONAL_SEMICONDUCTOR: CpuVendor = B_CPU_VENDOR_INTEL + 1.toCInt()

public val B_CPU_VENDOR_RISE: CpuVendor = B_CPU_VENDOR_NATIONAL_SEMICONDUCTOR + 1.toCInt()

public val B_CPU_VENDOR_TRANSMETA: CpuVendor = B_CPU_VENDOR_RISE + 1.toCInt()

public val B_CPU_VENDOR_VIA: CpuVendor = B_CPU_VENDOR_TRANSMETA + 1.toCInt()

public val B_CPU_VENDOR_IBM: CpuVendor = B_CPU_VENDOR_VIA + 1.toCInt()

public val B_CPU_VENDOR_MOTOROLA: CpuVendor = B_CPU_VENDOR_IBM + 1.toCInt()

public val B_CPU_VENDOR_NEC: CpuVendor = B_CPU_VENDOR_MOTOROLA + 1.toCInt()

public val B_CPU_VENDOR_HYGON: CpuVendor = B_CPU_VENDOR_NEC + 1.toCInt()

public val B_CPU_VENDOR_SUN: CpuVendor = B_CPU_VENDOR_HYGON + 1.toCInt()

public val B_CPU_VENDOR_FUJITSU: CpuVendor = B_CPU_VENDOR_SUN + 1.toCInt()

// kernel/OS.h
public open class AreaInfo internal constructor(
    public var area: AreaId,
    public var name: MutableList<CChar>,
    public var size: Usize,
    public var lock: UInt,
    public var protection: UInt,
    public var team: TeamId,
    public var ramSize: UInt,
    public var copyCount: UInt,
    public var inCount: UInt,
    public var outCount: UInt,
    addressCtorArg: MutPtr,
) {
    public var address: MutPtr = addressCtorArg
        internal set

    public open fun clone(): AreaInfo = AreaInfo(area, name.toMutableList(), size, lock, protection, team, ramSize, copyCount, inCount, outCount, address)

    override fun toString(): String = "area_info { area: $area, name: $name, size: $size, lock: $lock, protection: $protection, team: $team, ram_size: $ramSize, copy_count: $copyCount, in_count: $inCount, out_count: $outCount, address: $address }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AreaInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AreaInfo",
                    fields =
                        listOf(
                            FieldSpec("area", 4L, 4L),
                            FieldSpec("name", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("lock", 4L, 4L),
                            FieldSpec("protection", 4L, 4L),
                            FieldSpec("team", 4L, 4L),
                            FieldSpec("ramSize", 4L, 4L),
                            FieldSpec("copyCount", 4L, 4L),
                            FieldSpec("inCount", 4L, 4L),
                            FieldSpec("outCount", 4L, 4L),
                            FieldSpec("address", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AreaInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + 4L).toMutableList(),
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lock")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("protection")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("team")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ramSize")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("copyCount")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("inCount")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("outCount")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("address")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.area)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + 4L, value.name)
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("lock"), value.lock)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("protection"), value.protection)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("team"), value.team)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("ramSize"), value.ramSize)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("copyCount"), value.copyCount)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("inCount"), value.inCount)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("outCount"), value.outCount)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("address"), value.address)
                },
            )

        public fun typeLayout(): StructTypeLayout<AreaInfo> = TYPE_LAYOUT

        public operator fun invoke(
            area: AreaId,
            name: MutableList<CChar>,
            size: Usize,
            lock: UInt,
            protection: UInt,
            team: TeamId,
            ramSize: UInt,
            copyCount: UInt,
            inCount: UInt,
            outCount: UInt,
            address: MutPtr,
        ): AreaInfo =
            AreaInfo(
                area = area,
                name = name,
                size = size,
                lock = lock,
                protection = protection,
                team = team,
                ramSize = ramSize,
                copyCount = copyCount,
                inCount = inCount,
                outCount = outCount,
                addressCtorArg = address,
            )
    }
}

public open class PortInfo(
    public var port: PortId,
    public var team: TeamId,
    public var name: MutableList<CChar>,
    public var capacity: Int,
    public var queueCount: Int,
    public var totalCount: Int,
) {
    public open fun clone(): PortInfo = PortInfo(port, team, name.toMutableList(), capacity, queueCount, totalCount)

    override fun toString(): String = "port_info { port: $port, team: $team, name: $name, capacity: $capacity, queue_count: $queueCount, total_count: $totalCount }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PortInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PortInfo",
                    fields =
                        listOf(
                            FieldSpec("port", 4L, 4L),
                            FieldSpec("team", 4L, 4L),
                            FieldSpec("name", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("capacity", 4L, 4L),
                            FieldSpec("queueCount", 4L, 4L),
                            FieldSpec("totalCount", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PortInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("capacity")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("queueCount")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalCount")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.port)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.team)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + 8L, value.name)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("capacity"), value.capacity)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("queueCount"), value.queueCount)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("totalCount"), value.totalCount)
                },
            )

        public fun typeLayout(): StructTypeLayout<PortInfo> = TYPE_LAYOUT
    }
}

public open class PortMessageInfo(
    public var size: SizeT,
    public var sender: UidT,
    public var senderGroup: GidT,
    public var senderTeam: TeamId,
) {
    public open fun clone(): PortMessageInfo = PortMessageInfo(size, sender, senderGroup, senderTeam)

    override fun toString(): String = "port_message_info { size: $size, sender: $sender, sender_group: $senderGroup, sender_team: $senderTeam }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<PortMessageInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "PortMessageInfo",
                    fields =
                        listOf(
                            FieldSpec("size", PrimitiveLayouts.USIZE.sizeBytes, PrimitiveLayouts.USIZE.alignBytes),
                            FieldSpec("sender", 4L, 4L),
                            FieldSpec("senderGroup", 4L, 4L),
                            FieldSpec("senderTeam", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    PortMessageInfo(
                        (PrimitiveLayouts.USIZE).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sender")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("senderGroup")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("senderTeam")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.USIZE).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("size"), value.size)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sender"), value.sender)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("senderGroup"), value.senderGroup)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("senderTeam"), value.senderTeam)
                },
            )

        public fun typeLayout(): StructTypeLayout<PortMessageInfo> = TYPE_LAYOUT
    }
}

public open class TeamInfo(
    public var team: TeamId,
    public var threadCount: Int,
    public var imageCount: Int,
    public var areaCount: Int,
    public var debuggerNubThread: ThreadId,
    public var debuggerNubPort: PortId,
    public var argc: Int,
    public var args: MutableList<CChar>,
    public var uid: UidT,
    public var gid: GidT,
) {
    public open fun clone(): TeamInfo = TeamInfo(team, threadCount, imageCount, areaCount, debuggerNubThread, debuggerNubPort, argc, args.toMutableList(), uid, gid)

    override fun toString(): String = "team_info { team: $team, thread_count: $threadCount, image_count: $imageCount, area_count: $areaCount, debugger_nub_thread: $debuggerNubThread, debugger_nub_port: $debuggerNubPort, argc: $argc, args: $args, uid: $uid, gid: $gid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TeamInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TeamInfo",
                    fields =
                        listOf(
                            FieldSpec("team", 4L, 4L),
                            FieldSpec("threadCount", 4L, 4L),
                            FieldSpec("imageCount", 4L, 4L),
                            FieldSpec("areaCount", 4L, 4L),
                            FieldSpec("debuggerNubThread", 4L, 4L),
                            FieldSpec("debuggerNubPort", 4L, 4L),
                            FieldSpec("argc", 4L, 4L),
                            FieldSpec("args", 64L, 1L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TeamInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (PrimitiveLayouts.I32).readNative(addr + 8L),
                        (PrimitiveLayouts.I32).readNative(addr + 12L),
                        (PrimitiveLayouts.I32).readNative(addr + 16L),
                        (PrimitiveLayouts.I32).readNative(addr + 20L),
                        (PrimitiveLayouts.I32).readNative(addr + 24L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 64)).readNative(addr + 28L).toMutableList(),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.team)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.threadCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 8L, value.imageCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 12L, value.areaCount)
                    (PrimitiveLayouts.I32).writeNative(addr + 16L, value.debuggerNubThread)
                    (PrimitiveLayouts.I32).writeNative(addr + 20L, value.debuggerNubPort)
                    (PrimitiveLayouts.I32).writeNative(addr + 24L, value.argc)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 64)).writeNative(addr + 28L, value.args)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.gid)
                },
            )

        public fun typeLayout(): StructTypeLayout<TeamInfo> = TYPE_LAYOUT
    }
}

public open class SemInfo(
    public var sem: SemId,
    public var team: TeamId,
    public var name: MutableList<CChar>,
    public var count: Int,
    public var latestHolder: ThreadId,
) {
    public open fun clone(): SemInfo = SemInfo(sem, team, name.toMutableList(), count, latestHolder)

    override fun toString(): String = "sem_info { sem: $sem, team: $team, name: $name, count: $count, latest_holder: $latestHolder }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SemInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SemInfo",
                    fields =
                        listOf(
                            FieldSpec("sem", 4L, 4L),
                            FieldSpec("team", 4L, 4L),
                            FieldSpec("name", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("count", 4L, 4L),
                            FieldSpec("latestHolder", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SemInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("count")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("latestHolder")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.sem)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.team)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + 8L, value.name)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("count"), value.count)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("latestHolder"), value.latestHolder)
                },
            )

        public fun typeLayout(): StructTypeLayout<SemInfo> = TYPE_LAYOUT
    }
}

public open class TeamUsageInfo(
    public var userTime: BigtimeT,
    public var kernelTime: BigtimeT,
) {
    public open fun clone(): TeamUsageInfo = TeamUsageInfo(userTime, kernelTime)

    override fun toString(): String = "team_usage_info { user_time: $userTime, kernel_time: $kernelTime }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<TeamUsageInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "TeamUsageInfo",
                    fields =
                        listOf(
                            FieldSpec("userTime", 8L, 8L),
                            FieldSpec("kernelTime", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    TeamUsageInfo(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.userTime)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.kernelTime)
                },
            )

        public fun typeLayout(): StructTypeLayout<TeamUsageInfo> = TYPE_LAYOUT
    }
}

public open class ThreadInfo internal constructor(
    public var thread: ThreadId,
    public var team: TeamId,
    public var name: MutableList<CChar>,
    public var state: ThreadState,
    public var priority: Int,
    public var sem: SemId,
    public var userTime: BigtimeT,
    public var kernelTime: BigtimeT,
    stackBaseCtorArg: MutPtr,
    stackEndCtorArg: MutPtr,
) {
    public var stackBase: MutPtr = stackBaseCtorArg
        internal set

    public var stackEnd: MutPtr = stackEndCtorArg
        internal set

    public open fun clone(): ThreadInfo = ThreadInfo(thread, team, name.toMutableList(), state, priority, sem, userTime, kernelTime, stackBase, stackEnd)

    override fun toString(): String = "thread_info { thread: $thread, team: $team, name: $name, state: $state, priority: $priority, sem: $sem, user_time: $userTime, kernel_time: $kernelTime, stack_base: $stackBase, stack_end: $stackEnd }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ThreadInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ThreadInfo",
                    fields =
                        listOf(
                            FieldSpec("thread", 4L, 4L),
                            FieldSpec("team", 4L, 4L),
                            FieldSpec("name", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("state", 4L, 4L),
                            FieldSpec("priority", 4L, 4L),
                            FieldSpec("sem", 4L, 4L),
                            FieldSpec("userTime", 8L, 8L),
                            FieldSpec("kernelTime", 8L, 8L),
                            FieldSpec("stackBase", 8L, 8L),
                            FieldSpec("stackEnd", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ThreadInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I32).readNative(addr + 4L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + 8L).toMutableList(),
                        (PrimitiveLayouts.C_INT).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("state")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priority")),
                        (PrimitiveLayouts.I32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sem")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("userTime")),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelTime")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackBase")),
                        (PrimitiveLayouts.mutPtrLayout(64)).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackEnd")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.thread)
                    (PrimitiveLayouts.I32).writeNative(addr + 4L, value.team)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + 8L, value.name)
                    (PrimitiveLayouts.C_INT).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("state"), value.state)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("priority"), value.priority)
                    (PrimitiveLayouts.I32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("sem"), value.sem)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("userTime"), value.userTime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelTime"), value.kernelTime)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackBase"), value.stackBase)
                    (PrimitiveLayouts.mutPtrLayout(64)).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("stackEnd"), value.stackEnd)
                },
            )

        public fun typeLayout(): StructTypeLayout<ThreadInfo> = TYPE_LAYOUT

        public operator fun invoke(
            thread: ThreadId,
            team: TeamId,
            name: MutableList<CChar>,
            state: ThreadState,
            priority: Int,
            sem: SemId,
            userTime: BigtimeT,
            kernelTime: BigtimeT,
            stackBase: MutPtr,
            stackEnd: MutPtr,
        ): ThreadInfo =
            ThreadInfo(
                thread = thread,
                team = team,
                name = name,
                state = state,
                priority = priority,
                sem = sem,
                userTime = userTime,
                kernelTime = kernelTime,
                stackBaseCtorArg = stackBase,
                stackEndCtorArg = stackEnd,
            )
    }
}

public open class CpuInfo(
    public var activeTime: BigtimeT,
    public var enabled: Boolean,
    public var currentFrequency: ULong,
) {
    public open fun clone(): CpuInfo = CpuInfo(activeTime, enabled, currentFrequency)

    override fun toString(): String = "cpu_info { active_time: $activeTime, enabled: $enabled, current_frequency: $currentFrequency }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuInfo",
                    fields =
                        listOf(
                            FieldSpec("activeTime", 8L, 8L),
                            FieldSpec("enabled", 1L, 1L),
                            FieldSpec("currentFrequency", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuInfo(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.BOOL).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.activeTime)
                    (PrimitiveLayouts.BOOL).writeNative(addr + 8L, value.enabled)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.currentFrequency)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuInfo> = TYPE_LAYOUT
    }
}

public open class SystemInfo(
    public var bootTime: BigtimeT,
    public var cpuCount: UInt,
    public var maxPages: ULong,
    public var usedPages: ULong,
    public var cachedPages: ULong,
    public var blockCachePages: ULong,
    public var ignoredPages: ULong,
    public var neededMemory: ULong,
    public var freeMemory: ULong,
    public var maxSwapPages: ULong,
    public var freeSwapPages: ULong,
    public var pageFaults: UInt,
    public var maxSems: UInt,
    public var usedSems: UInt,
    public var maxPorts: UInt,
    public var usedPorts: UInt,
    public var maxThreads: UInt,
    public var usedThreads: UInt,
    public var maxTeams: UInt,
    public var usedTeams: UInt,
    public var kernelName: MutableList<CChar>,
    public var kernelBuildDate: MutableList<CChar>,
    public var kernelBuildTime: MutableList<CChar>,
    public var kernelVersion: Long,
    public var abi: UInt,
) {
    public open fun clone(): SystemInfo = SystemInfo(bootTime, cpuCount, maxPages, usedPages, cachedPages, blockCachePages, ignoredPages, neededMemory, freeMemory, maxSwapPages, freeSwapPages, pageFaults, maxSems, usedSems, maxPorts, usedPorts, maxThreads, usedThreads, maxTeams, usedTeams, kernelName.toMutableList(), kernelBuildDate.toMutableList(), kernelBuildTime.toMutableList(), kernelVersion, abi)

    override fun toString(): String = "system_info { boot_time: $bootTime, cpu_count: $cpuCount, max_pages: $maxPages, used_pages: $usedPages, cached_pages: $cachedPages, block_cache_pages: $blockCachePages, ignored_pages: $ignoredPages, needed_memory: $neededMemory, free_memory: $freeMemory, max_swap_pages: $maxSwapPages, free_swap_pages: $freeSwapPages, page_faults: $pageFaults, max_sems: $maxSems, used_sems: $usedSems, max_ports: $maxPorts, used_ports: $usedPorts, max_threads: $maxThreads, used_threads: $usedThreads, max_teams: $maxTeams, used_teams: $usedTeams, kernel_name: $kernelName, kernel_build_date: $kernelBuildDate, kernel_build_time: $kernelBuildTime, kernel_version: $kernelVersion, abi: $abi }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<SystemInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "SystemInfo",
                    fields =
                        listOf(
                            FieldSpec("bootTime", 8L, 8L),
                            FieldSpec("cpuCount", 4L, 4L),
                            FieldSpec("maxPages", 8L, 8L),
                            FieldSpec("usedPages", 8L, 8L),
                            FieldSpec("cachedPages", 8L, 8L),
                            FieldSpec("blockCachePages", 8L, 8L),
                            FieldSpec("ignoredPages", 8L, 8L),
                            FieldSpec("neededMemory", 8L, 8L),
                            FieldSpec("freeMemory", 8L, 8L),
                            FieldSpec("maxSwapPages", 8L, 8L),
                            FieldSpec("freeSwapPages", 8L, 8L),
                            FieldSpec("pageFaults", 4L, 4L),
                            FieldSpec("maxSems", 4L, 4L),
                            FieldSpec("usedSems", 4L, 4L),
                            FieldSpec("maxPorts", 4L, 4L),
                            FieldSpec("usedPorts", 4L, 4L),
                            FieldSpec("maxThreads", 4L, 4L),
                            FieldSpec("usedThreads", 4L, 4L),
                            FieldSpec("maxTeams", 4L, 4L),
                            FieldSpec("usedTeams", 4L, 4L),
                            FieldSpec("kernelName", ((B_FILE_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kernelBuildDate", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kernelBuildTime", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("kernelVersion", 8L, 8L),
                            FieldSpec("abi", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    SystemInfo(
                        (PrimitiveLayouts.I64).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U64).readNative(addr + 16L),
                        (PrimitiveLayouts.U64).readNative(addr + 24L),
                        (PrimitiveLayouts.U64).readNative(addr + 32L),
                        (PrimitiveLayouts.U64).readNative(addr + 40L),
                        (PrimitiveLayouts.U64).readNative(addr + 48L),
                        (PrimitiveLayouts.U64).readNative(addr + 56L),
                        (PrimitiveLayouts.U64).readNative(addr + 64L),
                        (PrimitiveLayouts.U64).readNative(addr + 72L),
                        (PrimitiveLayouts.U64).readNative(addr + 80L),
                        (PrimitiveLayouts.U32).readNative(addr + 88L),
                        (PrimitiveLayouts.U32).readNative(addr + 92L),
                        (PrimitiveLayouts.U32).readNative(addr + 96L),
                        (PrimitiveLayouts.U32).readNative(addr + 100L),
                        (PrimitiveLayouts.U32).readNative(addr + 104L),
                        (PrimitiveLayouts.U32).readNative(addr + 108L),
                        (PrimitiveLayouts.U32).readNative(addr + 112L),
                        (PrimitiveLayouts.U32).readNative(addr + 116L),
                        (PrimitiveLayouts.U32).readNative(addr + 120L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_FILE_NAME_LENGTH.toIndex())).readNative(addr + 124L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelBuildDate")).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelBuildTime")).toMutableList(),
                        (PrimitiveLayouts.I64).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelVersion")),
                        (PrimitiveLayouts.U32).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("abi")),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I64).writeNative(addr, value.bootTime)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.cpuCount)
                    (PrimitiveLayouts.U64).writeNative(addr + 16L, value.maxPages)
                    (PrimitiveLayouts.U64).writeNative(addr + 24L, value.usedPages)
                    (PrimitiveLayouts.U64).writeNative(addr + 32L, value.cachedPages)
                    (PrimitiveLayouts.U64).writeNative(addr + 40L, value.blockCachePages)
                    (PrimitiveLayouts.U64).writeNative(addr + 48L, value.ignoredPages)
                    (PrimitiveLayouts.U64).writeNative(addr + 56L, value.neededMemory)
                    (PrimitiveLayouts.U64).writeNative(addr + 64L, value.freeMemory)
                    (PrimitiveLayouts.U64).writeNative(addr + 72L, value.maxSwapPages)
                    (PrimitiveLayouts.U64).writeNative(addr + 80L, value.freeSwapPages)
                    (PrimitiveLayouts.U32).writeNative(addr + 88L, value.pageFaults)
                    (PrimitiveLayouts.U32).writeNative(addr + 92L, value.maxSems)
                    (PrimitiveLayouts.U32).writeNative(addr + 96L, value.usedSems)
                    (PrimitiveLayouts.U32).writeNative(addr + 100L, value.maxPorts)
                    (PrimitiveLayouts.U32).writeNative(addr + 104L, value.usedPorts)
                    (PrimitiveLayouts.U32).writeNative(addr + 108L, value.maxThreads)
                    (PrimitiveLayouts.U32).writeNative(addr + 112L, value.usedThreads)
                    (PrimitiveLayouts.U32).writeNative(addr + 116L, value.maxTeams)
                    (PrimitiveLayouts.U32).writeNative(addr + 120L, value.usedTeams)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_FILE_NAME_LENGTH.toIndex())).writeNative(addr + 124L, value.kernelName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelBuildDate"), value.kernelBuildDate)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelBuildTime"), value.kernelBuildTime)
                    (PrimitiveLayouts.I64).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("kernelVersion"), value.kernelVersion)
                    (PrimitiveLayouts.U32).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("abi"), value.abi)
                },
            )

        public fun typeLayout(): StructTypeLayout<SystemInfo> = TYPE_LAYOUT
    }
}

public open class ObjectWaitInfo(
    public var obj: Int,
    public var type: UShort,
    public var events: UShort,
) {
    public open fun clone(): ObjectWaitInfo = ObjectWaitInfo(obj, type, events)

    override fun toString(): String = "object_wait_info { object: $obj, type_: $type, events: $events }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<ObjectWaitInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "ObjectWaitInfo",
                    fields =
                        listOf(
                            FieldSpec("obj", 4L, 4L),
                            FieldSpec("type", 2L, 2L),
                            FieldSpec("events", 2L, 2L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    ObjectWaitInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.U16).readNative(addr + 4L),
                        (PrimitiveLayouts.U16).readNative(addr + 6L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.obj)
                    (PrimitiveLayouts.U16).writeNative(addr + 4L, value.type)
                    (PrimitiveLayouts.U16).writeNative(addr + 6L, value.events)
                },
            )

        public fun typeLayout(): StructTypeLayout<ObjectWaitInfo> = TYPE_LAYOUT
    }
}

public open class CpuTopologyRootInfo(
    public var platform: CpuPlatform,
) {
    public open fun clone(): CpuTopologyRootInfo = CpuTopologyRootInfo(platform)

    override fun toString(): String = "cpu_topology_root_info { platform: $platform }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuTopologyRootInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuTopologyRootInfo",
                    fields =
                        listOf(
                            FieldSpec("platform", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuTopologyRootInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.platform)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuTopologyRootInfo> = TYPE_LAYOUT
    }
}

public open class CpuTopologyPackageInfo(
    public var vendor: CpuVendor,
    public var cacheLineSize: UInt,
) {
    public open fun clone(): CpuTopologyPackageInfo = CpuTopologyPackageInfo(vendor, cacheLineSize)

    override fun toString(): String = "cpu_topology_package_info { vendor: $vendor, cache_line_size: $cacheLineSize }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuTopologyPackageInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuTopologyPackageInfo",
                    fields =
                        listOf(
                            FieldSpec("vendor", 4L, 4L),
                            FieldSpec("cacheLineSize", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuTopologyPackageInfo(
                        (PrimitiveLayouts.C_INT).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.C_INT).writeNative(addr, value.vendor)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.cacheLineSize)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuTopologyPackageInfo> = TYPE_LAYOUT
    }
}

public open class CpuTopologyCoreInfo(
    public var model: UInt,
    public var defaultFrequency: ULong,
) {
    public open fun clone(): CpuTopologyCoreInfo = CpuTopologyCoreInfo(model, defaultFrequency)

    override fun toString(): String = "cpu_topology_core_info { model: $model, default_frequency: $defaultFrequency }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CpuTopologyCoreInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CpuTopologyCoreInfo",
                    fields =
                        listOf(
                            FieldSpec("model", 4L, 4L),
                            FieldSpec("defaultFrequency", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CpuTopologyCoreInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.model)
                    (PrimitiveLayouts.U64).writeNative(addr + 8L, value.defaultFrequency)
                },
            )

        public fun typeLayout(): StructTypeLayout<CpuTopologyCoreInfo> = TYPE_LAYOUT
    }
}

// kernel/fsAttr.h
public open class AttrInfo(
    public var type: UInt,
    public var size: OffT,
) {
    public open fun clone(): AttrInfo = AttrInfo(type, size)

    override fun toString(): String = "attr_info { type_: $type, size: $size }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<AttrInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "AttrInfo",
                    fields =
                        listOf(
                            FieldSpec("type", 4L, 4L),
                            FieldSpec("size", 8L, 8L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    AttrInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.type)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.size)
                },
            )

        public fun typeLayout(): StructTypeLayout<AttrInfo> = TYPE_LAYOUT
    }
}

// kernel/fsIndex.h
public open class IndexInfo(
    public var type: UInt,
    public var size: OffT,
    public var modificationTime: TimeT,
    public var creationTime: TimeT,
    public var uid: UidT,
    public var gid: GidT,
) {
    public open fun clone(): IndexInfo = IndexInfo(type, size, modificationTime, creationTime, uid, gid)

    override fun toString(): String = "index_info { type_: $type, size: $size, modification_time: $modificationTime, creation_time: $creationTime, uid: $uid, gid: $gid }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<IndexInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "IndexInfo",
                    fields =
                        listOf(
                            FieldSpec("type", 4L, 4L),
                            FieldSpec("size", 8L, 8L),
                            FieldSpec("modificationTime", 8L, 8L),
                            FieldSpec("creationTime", 8L, 8L),
                            FieldSpec("uid", 4L, 4L),
                            FieldSpec("gid", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    IndexInfo(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.I64).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.type)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.size)
                    (PrimitiveLayouts.I64).writeNative(addr + 16L, value.modificationTime)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.creationTime)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.uid)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.gid)
                },
            )

        public fun typeLayout(): StructTypeLayout<IndexInfo> = TYPE_LAYOUT
    }
}

// kernel/fsInfo.h
public open class FsInfo(
    public var dev: DevT,
    public var root: InoT,
    public var flags: UInt,
    public var blockSize: OffT,
    public var ioSize: OffT,
    public var totalBlocks: OffT,
    public var freeBlocks: OffT,
    public var totalNodes: OffT,
    public var freeNodes: OffT,
    public var deviceName: MutableList<CChar>,
    public var volumeName: MutableList<CChar>,
    public var fshName: MutableList<CChar>,
) {
    public open fun clone(): FsInfo = FsInfo(dev, root, flags, blockSize, ioSize, totalBlocks, freeBlocks, totalNodes, freeNodes, deviceName.toMutableList(), volumeName.toMutableList(), fshName.toMutableList())

    override fun toString(): String = "fs_info { dev: $dev, root: $root, flags: $flags, block_size: $blockSize, io_size: $ioSize, total_blocks: $totalBlocks, free_blocks: $freeBlocks, total_nodes: $totalNodes, free_nodes: $freeNodes, device_name: $deviceName, volume_name: $volumeName, fsh_name: $fshName }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<FsInfo> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "FsInfo",
                    fields =
                        listOf(
                            FieldSpec("dev", 4L, 4L),
                            FieldSpec("root", 8L, 8L),
                            FieldSpec("flags", 4L, 4L),
                            FieldSpec("blockSize", 8L, 8L),
                            FieldSpec("ioSize", 8L, 8L),
                            FieldSpec("totalBlocks", 8L, 8L),
                            FieldSpec("freeBlocks", 8L, 8L),
                            FieldSpec("totalNodes", 8L, 8L),
                            FieldSpec("freeNodes", 8L, 8L),
                            FieldSpec("deviceName", 128L, 1L),
                            FieldSpec("volumeName", ((B_FILE_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                            FieldSpec("fshName", ((B_OS_NAME_LENGTH).toLong() * (PrimitiveLayouts.C_CHAR).strideBytes), 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    FsInfo(
                        (PrimitiveLayouts.I32).readNative(addr),
                        (PrimitiveLayouts.I64).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.I64).readNative(addr + 24L),
                        (PrimitiveLayouts.I64).readNative(addr + 32L),
                        (PrimitiveLayouts.I64).readNative(addr + 40L),
                        (PrimitiveLayouts.I64).readNative(addr + 48L),
                        (PrimitiveLayouts.I64).readNative(addr + 56L),
                        (PrimitiveLayouts.I64).readNative(addr + 64L),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 128)).readNative(addr + 72L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_FILE_NAME_LENGTH.toIndex())).readNative(addr + 200L).toMutableList(),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).readNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fshName")).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.I32).writeNative(addr, value.dev)
                    (PrimitiveLayouts.I64).writeNative(addr + 8L, value.root)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.flags)
                    (PrimitiveLayouts.I64).writeNative(addr + 24L, value.blockSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 32L, value.ioSize)
                    (PrimitiveLayouts.I64).writeNative(addr + 40L, value.totalBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 48L, value.freeBlocks)
                    (PrimitiveLayouts.I64).writeNative(addr + 56L, value.totalNodes)
                    (PrimitiveLayouts.I64).writeNative(addr + 64L, value.freeNodes)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 128)).writeNative(addr + 72L, value.deviceName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_FILE_NAME_LENGTH.toIndex())).writeNative(addr + 200L, value.volumeName)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, B_OS_NAME_LENGTH.toIndex())).writeNative(addr + TYPE_LAYOUT.structLayout.offsetOf("fshName"), value.fshName)
                },
            )

        public fun typeLayout(): StructTypeLayout<FsInfo> = TYPE_LAYOUT
    }
}

public open class ImageInfo internal constructor(
    public var id: ImageId,
    public var imageType: CInt,
    public var sequence: Int,
    public var initOrder: Int,
    // Note(1.0): these should be made optional
    public var initRoutine: CFnPtr,
    public var termRoutine: CFnPtr,
    public var device: DevT,
    public var node: InoT,
    public var name: MutableList<CChar>,
    textCtorArg: MutPtr,
    dataCtorArg: MutPtr,
    public var textSize: Int,
    public var dataSize: Int,
    public var apiVersion: Int,
    public var abi: Int,
) {
    public var text: MutPtr = textCtorArg
        internal set

    public var data: MutPtr = dataCtorArg
        internal set

    public open fun clone(): ImageInfo = ImageInfo(id, imageType, sequence, initOrder, initRoutine, termRoutine, device, node, name.toMutableList(), text, data, textSize, dataSize, apiVersion, abi)

    override fun toString(): String = "image_info { id: $id, image_type: $imageType, sequence: $sequence, init_order: $initOrder, init_routine: $initRoutine, term_routine: $termRoutine, device: $device, node: $node, name: $name, text: $text, data: $data, text_size: $textSize, data_size: $dataSize, api_version: $apiVersion, abi: $abi }"

    public companion object {
        public operator fun invoke(
            id: ImageId,
            imageType: CInt,
            sequence: Int,
            initOrder: Int,
            initRoutine: CFnPtr,
            termRoutine: CFnPtr,
            device: DevT,
            node: InoT,
            name: MutableList<CChar>,
            text: MutPtr,
            data: MutPtr,
            textSize: Int,
            dataSize: Int,
            apiVersion: Int,
            abi: Int,
        ): ImageInfo =
            ImageInfo(
                id = id,
                imageType = imageType,
                sequence = sequence,
                initOrder = initOrder,
                initRoutine = initRoutine,
                termRoutine = termRoutine,
                device = device,
                node = node,
                name = name,
                textCtorArg = text,
                dataCtorArg = data,
                textSize = textSize,
                dataSize = dataSize,
                apiVersion = apiVersion,
                abi = abi,
            )
    }
}

public open class CAnonymousEax0(
    public var maxEax: UInt,
    public var vendorId: MutableList<CChar>,
) {
    public open fun clone(): CAnonymousEax0 = CAnonymousEax0(maxEax, vendorId.toMutableList())

    override fun toString(): String = "__c_anonymous_eax_0 { max_eax: $maxEax, vendor_id: $vendorId }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousEax0> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousEax0",
                    fields =
                        listOf(
                            FieldSpec("maxEax", 4L, 4L),
                            FieldSpec("vendorId", 12L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousEax0(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).readNative(addr + 4L).toMutableList(),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.maxEax)
                    (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 12)).writeNative(addr + 4L, value.vendorId)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousEax0> = TYPE_LAYOUT
    }
}

public open class CAnonymousEax1(
    public var stepping: UInt,
    public var model: UInt,
    public var family: UInt,
    public var tpe: UInt,
    public var reserved0: UInt,
    public var extendedModel: UInt,
    public var extendedFamily: UInt,
    public var reserved1: UInt,
    public var brandIndex: UInt,
    public var clflush: UInt,
    public var logicalCpus: UInt,
    public var apicId: UInt,
    public var features: UInt,
    public var extendedFeatures: UInt,
) {
    public open fun clone(): CAnonymousEax1 = CAnonymousEax1(stepping, model, family, tpe, reserved0, extendedModel, extendedFamily, reserved1, brandIndex, clflush, logicalCpus, apicId, features, extendedFeatures)

    override fun toString(): String = "__c_anonymous_eax_1 { stepping: $stepping, model: $model, family: $family, tpe: $tpe, __reserved_0: $reserved0, extended_model: $extendedModel, extended_family: $extendedFamily, __reserved_1: $reserved1, brand_index: $brandIndex, clflush: $clflush, logical_cpus: $logicalCpus, apic_id: $apicId, features: $features, extended_features: $extendedFeatures }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousEax1> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousEax1",
                    fields =
                        listOf(
                            FieldSpec("stepping", 4L, 4L),
                            FieldSpec("model", 4L, 4L),
                            FieldSpec("family", 4L, 4L),
                            FieldSpec("tpe", 4L, 4L),
                            FieldSpec("reserved0", 4L, 4L),
                            FieldSpec("extendedModel", 4L, 4L),
                            FieldSpec("extendedFamily", 4L, 4L),
                            FieldSpec("reserved1", 4L, 4L),
                            FieldSpec("brandIndex", 4L, 4L),
                            FieldSpec("clflush", 4L, 4L),
                            FieldSpec("logicalCpus", 4L, 4L),
                            FieldSpec("apicId", 4L, 4L),
                            FieldSpec("features", 4L, 4L),
                            FieldSpec("extendedFeatures", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousEax1(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                        (PrimitiveLayouts.U32).readNative(addr + 16L),
                        (PrimitiveLayouts.U32).readNative(addr + 20L),
                        (PrimitiveLayouts.U32).readNative(addr + 24L),
                        (PrimitiveLayouts.U32).readNative(addr + 28L),
                        (PrimitiveLayouts.U32).readNative(addr + 32L),
                        (PrimitiveLayouts.U32).readNative(addr + 36L),
                        (PrimitiveLayouts.U32).readNative(addr + 40L),
                        (PrimitiveLayouts.U32).readNative(addr + 44L),
                        (PrimitiveLayouts.U32).readNative(addr + 48L),
                        (PrimitiveLayouts.U32).readNative(addr + 52L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.stepping)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.model)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.family)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.tpe)
                    (PrimitiveLayouts.U32).writeNative(addr + 16L, value.reserved0)
                    (PrimitiveLayouts.U32).writeNative(addr + 20L, value.extendedModel)
                    (PrimitiveLayouts.U32).writeNative(addr + 24L, value.extendedFamily)
                    (PrimitiveLayouts.U32).writeNative(addr + 28L, value.reserved1)
                    (PrimitiveLayouts.U32).writeNative(addr + 32L, value.brandIndex)
                    (PrimitiveLayouts.U32).writeNative(addr + 36L, value.clflush)
                    (PrimitiveLayouts.U32).writeNative(addr + 40L, value.logicalCpus)
                    (PrimitiveLayouts.U32).writeNative(addr + 44L, value.apicId)
                    (PrimitiveLayouts.U32).writeNative(addr + 48L, value.features)
                    (PrimitiveLayouts.U32).writeNative(addr + 52L, value.extendedFeatures)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousEax1> = TYPE_LAYOUT
    }
}

public open class CAnonymousEax2(
    public var callNum: UByte,
    public var cacheDescriptors: UByteArray,
) {
    public open fun clone(): CAnonymousEax2 = CAnonymousEax2(callNum, cacheDescriptors.copyOf())

    override fun toString(): String = "__c_anonymous_eax_2 { call_num: $callNum, cache_descriptors: ${cacheDescriptors.asList()} }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousEax2> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousEax2",
                    fields =
                        listOf(
                            FieldSpec("callNum", 1L, 1L),
                            FieldSpec("cacheDescriptors", 15L, 1L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousEax2(
                        (PrimitiveLayouts.U8).readNative(addr),
                        (PrimitiveArrayLayouts.uByteArray(15)).readNative(addr + 1L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U8).writeNative(addr, value.callNum)
                    (PrimitiveArrayLayouts.uByteArray(15)).writeNative(addr + 1L, value.cacheDescriptors)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousEax2> = TYPE_LAYOUT
    }
}

public open class CAnonymousEax3(
    public var reserved: UIntArray,
    public var serialNumberHigh: UInt,
    public var serialNumberLow: UInt,
) {
    public open fun clone(): CAnonymousEax3 = CAnonymousEax3(reserved.copyOf(), serialNumberHigh, serialNumberLow)

    override fun toString(): String = "__c_anonymous_eax_3 { __reserved: ${reserved.asList()}, serial_number_high: $serialNumberHigh, serial_number_low: $serialNumberLow }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousEax3> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousEax3",
                    fields =
                        listOf(
                            FieldSpec("reserved", 8L, 4L),
                            FieldSpec("serialNumberHigh", 4L, 4L),
                            FieldSpec("serialNumberLow", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousEax3(
                        (PrimitiveArrayLayouts.uIntArray(2)).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveArrayLayouts.uIntArray(2)).writeNative(addr, value.reserved)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.serialNumberHigh)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.serialNumberLow)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousEax3> = TYPE_LAYOUT
    }
}

public open class CAnonymousRegs(
    public var eax: UInt,
    public var ebx: UInt,
    public var edx: UInt,
    public var ecx: UInt,
) {
    public open fun clone(): CAnonymousRegs = CAnonymousRegs(eax, ebx, edx, ecx)

    override fun toString(): String = "__c_anonymous_regs { eax: $eax, ebx: $ebx, edx: $edx, ecx: $ecx }"

    public companion object {
        public val TYPE_LAYOUT: StructTypeLayout<CAnonymousRegs> =
            StructTypeLayout(
                StructLayout.compute(
                    name = "CAnonymousRegs",
                    fields =
                        listOf(
                            FieldSpec("eax", 4L, 4L),
                            FieldSpec("ebx", 4L, 4L),
                            FieldSpec("edx", 4L, 4L),
                            FieldSpec("ecx", 4L, 4L),
                        ),
                    repr = ReprKind.C,
                ),
                { addr ->
                    CAnonymousRegs(
                        (PrimitiveLayouts.U32).readNative(addr),
                        (PrimitiveLayouts.U32).readNative(addr + 4L),
                        (PrimitiveLayouts.U32).readNative(addr + 8L),
                        (PrimitiveLayouts.U32).readNative(addr + 12L),
                    )
                },
                { addr, value ->
                    (PrimitiveLayouts.U32).writeNative(addr, value.eax)
                    (PrimitiveLayouts.U32).writeNative(addr + 4L, value.ebx)
                    (PrimitiveLayouts.U32).writeNative(addr + 8L, value.edx)
                    (PrimitiveLayouts.U32).writeNative(addr + 12L, value.ecx)
                },
            )

        public fun typeLayout(): StructTypeLayout<CAnonymousRegs> = TYPE_LAYOUT
    }
}

public open class CpuTopologyNodeInfo(
    public var id: UInt,
    public var type: TopologyLevelType,
    public var level: UInt,
    public var data: CAnonymousCpuTopologyInfoData,
) {
    public open fun clone(): CpuTopologyNodeInfo = CpuTopologyNodeInfo(id, type, level, data)

    override fun toString(): String = "cpu_topology_node_info { id: $id, type_: $type, level: $level, data: $data }"

    public companion object
}

public open class CpuidInfo(
    public var eax0: CAnonymousEax0? = null,
    public var eax1: CAnonymousEax1? = null,
    public var eax2: CAnonymousEax2? = null,
    public var eax3: CAnonymousEax3? = null,
    public var asChars: MutableList<CChar>? = null,
    public var regs: CAnonymousRegs? = null,
) {
    public open fun eq(other: CpuidInfo): Boolean = this.eax0 == other.eax0 || this.eax1 == other.eax1 || this.eax2 == other.eax2 || this.eax3 == other.eax3 || this.asChars == other.asChars || this.regs == other.regs

    public override fun hashCode(): Int {
        kotlin.error("traits")
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CpuidInfo -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CpuidInfo> =
            object : TypeLayout<CpuidInfo> {
                override val alignBytes: Long = listOf((CAnonymousEax0.typeLayout()).alignBytes, (CAnonymousEax1.typeLayout()).alignBytes, (CAnonymousEax2.typeLayout()).alignBytes, (CAnonymousEax3.typeLayout()).alignBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).alignBytes, (CAnonymousRegs.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CAnonymousEax0.typeLayout()).sizeBytes, (CAnonymousEax1.typeLayout()).sizeBytes, (CAnonymousEax2.typeLayout()).sizeBytes, (CAnonymousEax3.typeLayout()).sizeBytes, (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).sizeBytes, (CAnonymousRegs.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CpuidInfo =
                    CpuidInfo(eax0 = (CAnonymousEax0.typeLayout()).readNative(addr), eax1 = (CAnonymousEax1.typeLayout()).readNative(addr), eax2 = (CAnonymousEax2.typeLayout()).readNative(addr), eax3 = (CAnonymousEax3.typeLayout()).readNative(addr), asChars = (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).readNative(addr).toMutableList(), regs = (CAnonymousRegs.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CpuidInfo) {
                    value.eax0?.let { (CAnonymousEax0.typeLayout()).writeNative(addr, it) }
                    value.eax1?.let { (CAnonymousEax1.typeLayout()).writeNative(addr, it) }
                    value.eax2?.let { (CAnonymousEax2.typeLayout()).writeNative(addr, it) }
                    value.eax3?.let { (CAnonymousEax3.typeLayout()).writeNative(addr, it) }
                    value.asChars?.let { (fixedListTypeLayout(PrimitiveLayouts.C_CHAR, 16)).writeNative(addr, it) }
                    value.regs?.let { (CAnonymousRegs.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

public open class CAnonymousCpuTopologyInfoData(
    public var root: CpuTopologyRootInfo? = null,
    public var pkg: CpuTopologyPackageInfo? = null,
    public var core: CpuTopologyCoreInfo? = null,
) {
    public open fun eq(other: CAnonymousCpuTopologyInfoData): Boolean = this.root == other.root || this.pkg == other.pkg || this.core == other.core

    public override fun hashCode(): Int {
        kotlin.error("traits")
    }

    override fun equals(other: Any?): Boolean =
        when (other) {
            is CAnonymousCpuTopologyInfoData -> this.eq(other)
            else -> false
        }

    public companion object {
        public fun typeLayout(): TypeLayout<CAnonymousCpuTopologyInfoData> =
            object : TypeLayout<CAnonymousCpuTopologyInfoData> {
                override val alignBytes: Long = listOf((CpuTopologyRootInfo.typeLayout()).alignBytes, (CpuTopologyPackageInfo.typeLayout()).alignBytes, (CpuTopologyCoreInfo.typeLayout()).alignBytes).max()
                override val sizeBytes: Long = alignUpBytes(listOf((CpuTopologyRootInfo.typeLayout()).sizeBytes, (CpuTopologyPackageInfo.typeLayout()).sizeBytes, (CpuTopologyCoreInfo.typeLayout()).sizeBytes).max(), alignBytes)
                override fun readNative(addr: Long): CAnonymousCpuTopologyInfoData =
                    CAnonymousCpuTopologyInfoData(root = (CpuTopologyRootInfo.typeLayout()).readNative(addr), pkg = (CpuTopologyPackageInfo.typeLayout()).readNative(addr), core = (CpuTopologyCoreInfo.typeLayout()).readNative(addr))
                override fun writeNative(addr: Long, value: CAnonymousCpuTopologyInfoData) {
                    value.root?.let { (CpuTopologyRootInfo.typeLayout()).writeNative(addr, it) }
                    value.pkg?.let { (CpuTopologyPackageInfo.typeLayout()).writeNative(addr, it) }
                    value.core?.let { (CpuTopologyCoreInfo.typeLayout()).writeNative(addr, it) }
                }
            }
    }
}

// kernel/OS.h
public val B_OS_NAME_LENGTH: Usize = 32u.toUsize()

public val B_PAGE_SIZE: Usize = 4096u.toUsize()

public val B_INFINITE_TIMEOUT: Usize = 9223372036854775807uL.toUsize()

public val B_RELATIVE_TIMEOUT: UInt = 0x8u

public val B_ABSOLUTE_TIMEOUT: UInt = 0x10u

public val B_TIMEOUT_REAL_TIME_BASE: UInt = 0x40u

public val B_ABSOLUTE_REAL_TIME_TIMEOUT: UInt = B_ABSOLUTE_TIMEOUT or B_TIMEOUT_REAL_TIME_BASE

public val B_NO_LOCK: UInt = 0u

public val B_LAZY_LOCK: UInt = 1u

public val B_FULL_LOCK: UInt = 2u

public val B_CONTIGUOUS: UInt = 3u

public val B_LOMEM: UInt = 4u

public val B_32_BIT_FULL_LOCK: UInt = 5u

public val B_32_BIT_CONTIGUOUS: UInt = 6u

public val B_ANY_ADDRESS: UInt = 0u

public val B_EXACT_ADDRESS: UInt = 1u

public val B_BASE_ADDRESS: UInt = 2u

public val B_CLONE_ADDRESS: UInt = 3u

public val B_ANY_KERNEL_ADDRESS: UInt = 4u

public val B_RANDOMIZED_ANY_ADDRESS: UInt = 6u

public val B_RANDOMIZED_BASE_ADDRESS: UInt = 7u

public val B_READ_AREA: UInt = 1u shl 0

public val B_WRITE_AREA: UInt = 1u shl 1

public val B_EXECUTE_AREA: UInt = 1u shl 2

public val B_STACK_AREA: UInt = 1u shl 3

public val B_CLONEABLE_AREA: UInt = 1u shl 8

public val B_CAN_INTERRUPT: UInt = 0x01u

public val B_CHECK_PERMISSION: UInt = 0x04u

public val B_KILL_CAN_INTERRUPT: UInt = 0x20u

public val B_DO_NOT_RESCHEDULE: UInt = 0x02u

public val B_RELEASE_ALL: UInt = 0x08u

public val B_RELEASE_IF_WAITING_ONLY: UInt = 0x10u

public val B_CURRENT_TEAM: TeamId = 0

public val B_SYSTEM_TEAM: TeamId = 1

public val B_TEAM_USAGE_SELF: Int = 0

public val B_TEAM_USAGE_CHILDREN: Int = -1

public val B_IDLE_PRIORITY: Int = 0

public val B_LOWEST_ACTIVE_PRIORITY: Int = 1

public val B_LOW_PRIORITY: Int = 5

public val B_NORMAL_PRIORITY: Int = 10

public val B_DISPLAY_PRIORITY: Int = 15

public val B_URGENT_DISPLAY_PRIORITY: Int = 20

public val B_REAL_TIME_DISPLAY_PRIORITY: Int = 100

public val B_URGENT_PRIORITY: Int = 110

public val B_REAL_TIME_PRIORITY: Int = 120

public val B_SYSTEM_TIMEBASE: Int = 0

public val B_FIRST_REAL_TIME_PRIORITY: Int = B_REAL_TIME_DISPLAY_PRIORITY

public val B_ONE_SHOT_ABSOLUTE_ALARM: UInt = 1u

public val B_ONE_SHOT_RELATIVE_ALARM: UInt = 2u

public val B_PERIODIC_ALARM: UInt = 3u

public val B_OBJECT_TYPE_FD: UShort = 0u.toUShort()

public val B_OBJECT_TYPE_SEMAPHORE: UShort = 1u.toUShort()

public val B_OBJECT_TYPE_PORT: UShort = 2u.toUShort()

public val B_OBJECT_TYPE_THREAD: UShort = 3u.toUShort()

public val B_EVENT_READ: UShort = 0x0001u.toUShort()

public val B_EVENT_WRITE: UShort = 0x0002u.toUShort()

public val B_EVENT_ERROR: UShort = 0x0004u.toUShort()

public val B_EVENT_PRIORITY_READ: UShort = 0x0008u.toUShort()

public val B_EVENT_PRIORITY_WRITE: UShort = 0x0010u.toUShort()

public val B_EVENT_HIGH_PRIORITY_READ: UShort = 0x0020u.toUShort()

public val B_EVENT_HIGH_PRIORITY_WRITE: UShort = 0x0040u.toUShort()

public val B_EVENT_DISCONNECTED: UShort = 0x0080u.toUShort()

public val B_EVENT_ACQUIRE_SEMAPHORE: UShort = 0x0001u.toUShort()

public val B_EVENT_INVALID: UShort = 0x1000u.toUShort()

// kernel/fsInfo.h
public val B_FS_IS_READONLY: UInt = 0x00000001u

public val B_FS_IS_REMOVABLE: UInt = 0x00000002u

public val B_FS_IS_PERSISTENT: UInt = 0x00000004u

public val B_FS_IS_SHARED: UInt = 0x00000008u

public val B_FS_HAS_MIME: UInt = 0x00010000u

public val B_FS_HAS_ATTR: UInt = 0x00020000u

public val B_FS_HAS_QUERY: UInt = 0x00040000u

public val B_FS_HAS_SELF_HEALING_LINKS: UInt = 0x00080000u

public val B_FS_HAS_ALIASES: UInt = 0x00100000u

public val B_FS_SUPPORTS_NODE_MONITORING: UInt = 0x00200000u

public val B_FS_SUPPORTS_MONITOR_CHILDREN: UInt = 0x00400000u

// kernel/fsQuery.h
public val B_LIVE_QUERY: UInt = 0x00000001u

public val B_QUERY_NON_INDEXED: UInt = 0x00000002u

// kernel/fsVolume.h
public val B_MOUNT_READ_ONLY: UInt = 1u

public val B_MOUNT_VIRTUAL_DEVICE: UInt = 2u

public val B_FORCE_UNMOUNT: UInt = 1u

// kernel/image.h
public val B_FLUSH_DCACHE: UInt = 0x0001u

public val B_FLUSH_ICACHE: UInt = 0x0004u

public val B_INVALIDATE_DCACHE: UInt = 0x0002u

public val B_INVALIDATE_ICACHE: UInt = 0x0008u

public val B_SYMBOL_TYPE_DATA: Int = 0x1

public val B_SYMBOL_TYPE_TEXT: Int = 0x2

public val B_SYMBOL_TYPE_ANY: Int = 0x5

// storage/StorageDefs.h
public val B_DEV_NAME_LENGTH: Usize = 128u.toUsize()

public val B_FILE_NAME_LENGTH: Usize = FILENAME_MAX.toUsize()

public val B_PATH_NAME_LENGTH: Usize = PATH_MAX.toUsize()

public val B_ATTR_NAME_LENGTH: Usize = B_FILE_NAME_LENGTH - 1u

public val B_MIME_TYPE_LENGTH: Usize = B_ATTR_NAME_LENGTH - 15u

public val B_MAX_SYMLINKS: Usize = 16u.toUsize()

// Haiku open modes in BFile are passed as u32
public val B_READ_ONLY: UInt = O_RDONLY.toUInt()

public val B_WRITE_ONLY: UInt = O_WRONLY.toUInt()

public val B_READ_WRITE: UInt = O_RDWR.toUInt()

public val B_FAIL_IF_EXISTS: UInt = O_EXCL.toUInt()

public val B_CREATE_FILE: UInt = O_CREAT.toUInt()

public val B_ERASE_FILE: UInt = O_TRUNC.toUInt()

public val B_OPEN_AT_END: UInt = O_APPEND.toUInt()

public val B_FILE_NODE: UInt = 0x01u

public val B_SYMLINK_NODE: UInt = 0x02u

public val B_DIRECTORY_NODE: UInt = 0x04u

public val B_ANY_NODE: UInt = 0x07u

// support/Errors.h
public val B_GENERAL_ERROR_BASE: StatusT = Int.MIN_VALUE

public val B_OS_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x1000

public val B_APP_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x2000

public val B_INTERFACE_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x3000

public val B_MEDIA_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x4000

public val B_TRANSLATION_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x4800

public val B_MIDI_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x5000

public val B_STORAGE_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x6000

public val B_POSIX_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x7000

public val B_MAIL_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x8000

public val B_PRINT_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0x9000

public val B_DEVICE_ERROR_BASE: StatusT = B_GENERAL_ERROR_BASE + 0xa000

public val B_ERRORS_END: StatusT = B_GENERAL_ERROR_BASE + 0xffff

// General errors
public val B_NO_MEMORY: StatusT = B_GENERAL_ERROR_BASE + 0

public val B_IO_ERROR: StatusT = B_GENERAL_ERROR_BASE + 1

public val B_PERMISSION_DENIED: StatusT = B_GENERAL_ERROR_BASE + 2

public val B_BAD_INDEX: StatusT = B_GENERAL_ERROR_BASE + 3

public val B_BAD_TYPE: StatusT = B_GENERAL_ERROR_BASE + 4

public val B_BAD_VALUE: StatusT = B_GENERAL_ERROR_BASE + 5

public val B_MISMATCHED_VALUES: StatusT = B_GENERAL_ERROR_BASE + 6

public val B_NAME_NOT_FOUND: StatusT = B_GENERAL_ERROR_BASE + 7

public val B_NAME_IN_USE: StatusT = B_GENERAL_ERROR_BASE + 8

public val B_TIMED_OUT: StatusT = B_GENERAL_ERROR_BASE + 9

public val B_INTERRUPTED: StatusT = B_GENERAL_ERROR_BASE + 10

public val B_WOULD_BLOCK: StatusT = B_GENERAL_ERROR_BASE + 11

public val B_CANCELED: StatusT = B_GENERAL_ERROR_BASE + 12

public val B_NO_INIT: StatusT = B_GENERAL_ERROR_BASE + 13

public val B_NOT_INITIALIZED: StatusT = B_GENERAL_ERROR_BASE + 13

public val B_BUSY: StatusT = B_GENERAL_ERROR_BASE + 14

public val B_NOT_ALLOWED: StatusT = B_GENERAL_ERROR_BASE + 15

public val B_BAD_DATA: StatusT = B_GENERAL_ERROR_BASE + 16

public val B_DONT_DO_THAT: StatusT = B_GENERAL_ERROR_BASE + 17

public val B_ERROR: StatusT = -1

public val B_OK: StatusT = 0

public val B_NO_ERROR: StatusT = 0

// Kernel kit errors
public val B_BAD_SEM_ID: StatusT = B_OS_ERROR_BASE + 0

public val B_NO_MORE_SEMS: StatusT = B_OS_ERROR_BASE + 1

public val B_BAD_THREAD_ID: StatusT = B_OS_ERROR_BASE + 0x100

public val B_NO_MORE_THREADS: StatusT = B_OS_ERROR_BASE + 0x101

public val B_BAD_THREAD_STATE: StatusT = B_OS_ERROR_BASE + 0x102

public val B_BAD_TEAM_ID: StatusT = B_OS_ERROR_BASE + 0x103

public val B_NO_MORE_TEAMS: StatusT = B_OS_ERROR_BASE + 0x104

public val B_BAD_PORT_ID: StatusT = B_OS_ERROR_BASE + 0x200

public val B_NO_MORE_PORTS: StatusT = B_OS_ERROR_BASE + 0x201

public val B_BAD_IMAGE_ID: StatusT = B_OS_ERROR_BASE + 0x300

public val B_BAD_ADDRESS: StatusT = B_OS_ERROR_BASE + 0x301

public val B_NOT_AN_EXECUTABLE: StatusT = B_OS_ERROR_BASE + 0x302

public val B_MISSING_LIBRARY: StatusT = B_OS_ERROR_BASE + 0x303

public val B_MISSING_SYMBOL: StatusT = B_OS_ERROR_BASE + 0x304

public val B_UNKNOWN_EXECUTABLE: StatusT = B_OS_ERROR_BASE + 0x305

public val B_LEGACY_EXECUTABLE: StatusT = B_OS_ERROR_BASE + 0x306

public val B_DEBUGGER_ALREADY_INSTALLED: StatusT = B_OS_ERROR_BASE + 0x400

// Application kit errors
public val B_BAD_REPLY: StatusT = B_APP_ERROR_BASE + 0

public val B_DUPLICATE_REPLY: StatusT = B_APP_ERROR_BASE + 1

public val B_MESSAGE_TO_SELF: StatusT = B_APP_ERROR_BASE + 2

public val B_BAD_HANDLER: StatusT = B_APP_ERROR_BASE + 3

public val B_ALREADY_RUNNING: StatusT = B_APP_ERROR_BASE + 4

public val B_LAUNCH_FAILED: StatusT = B_APP_ERROR_BASE + 5

public val B_AMBIGUOUS_APP_LAUNCH: StatusT = B_APP_ERROR_BASE + 6

public val B_UNKNOWN_MIME_TYPE: StatusT = B_APP_ERROR_BASE + 7

public val B_BAD_SCRIPT_SYNTAX: StatusT = B_APP_ERROR_BASE + 8

public val B_LAUNCH_FAILED_NO_RESOLVE_LINK: StatusT = B_APP_ERROR_BASE + 9

public val B_LAUNCH_FAILED_EXECUTABLE: StatusT = B_APP_ERROR_BASE + 10

public val B_LAUNCH_FAILED_APP_NOT_FOUND: StatusT = B_APP_ERROR_BASE + 11

public val B_LAUNCH_FAILED_APP_IN_TRASH: StatusT = B_APP_ERROR_BASE + 12

public val B_LAUNCH_FAILED_NO_PREFERRED_APP: StatusT = B_APP_ERROR_BASE + 13

public val B_LAUNCH_FAILED_FILES_APP_NOT_FOUND: StatusT = B_APP_ERROR_BASE + 14

public val B_BAD_MIME_SNIFFER_RULE: StatusT = B_APP_ERROR_BASE + 15

public val B_NOT_A_MESSAGE: StatusT = B_APP_ERROR_BASE + 16

public val B_SHUTDOWN_CANCELLED: StatusT = B_APP_ERROR_BASE + 17

public val B_SHUTTING_DOWN: StatusT = B_APP_ERROR_BASE + 18

// Storage kit errors
public val B_FILE_ERROR: StatusT = B_STORAGE_ERROR_BASE + 0

public val B_FILE_EXISTS: StatusT = B_STORAGE_ERROR_BASE + 2

public val B_ENTRY_NOT_FOUND: StatusT = B_STORAGE_ERROR_BASE + 3

public val B_NAME_TOO_LONG: StatusT = B_STORAGE_ERROR_BASE + 4

public val B_NOT_A_DIRECTORY: StatusT = B_STORAGE_ERROR_BASE + 5

public val B_DIRECTORY_NOT_EMPTY: StatusT = B_STORAGE_ERROR_BASE + 6

public val B_DEVICE_FULL: StatusT = B_STORAGE_ERROR_BASE + 7

public val B_READ_ONLY_DEVICE: StatusT = B_STORAGE_ERROR_BASE + 8

public val B_IS_A_DIRECTORY: StatusT = B_STORAGE_ERROR_BASE + 9

public val B_NO_MORE_FDS: StatusT = B_STORAGE_ERROR_BASE + 10

public val B_CROSS_DEVICE_LINK: StatusT = B_STORAGE_ERROR_BASE + 11

public val B_LINK_LIMIT: StatusT = B_STORAGE_ERROR_BASE + 12

public val B_BUSTED_PIPE: StatusT = B_STORAGE_ERROR_BASE + 13

public val B_UNSUPPORTED: StatusT = B_STORAGE_ERROR_BASE + 14

public val B_PARTITION_TOO_SMALL: StatusT = B_STORAGE_ERROR_BASE + 15

public val B_PARTIAL_READ: StatusT = B_STORAGE_ERROR_BASE + 16

public val B_PARTIAL_WRITE: StatusT = B_STORAGE_ERROR_BASE + 17

// Mapped posix errors
public val B_BUFFER_OVERFLOW: StatusT = EOVERFLOW.toInt()

public val B_TOO_MANY_ARGS: StatusT = E2BIG.toInt()

public val B_FILE_TOO_LARGE: StatusT = EFBIG.toInt()

public val B_RESULT_NOT_REPRESENTABLE: StatusT = ERANGE.toInt()

public val B_DEVICE_NOT_FOUND: StatusT = ENODEV.toInt()

public val B_NOT_SUPPORTED: StatusT = EOPNOTSUPP.toInt()

// Media kit errors
public val B_STREAM_NOT_FOUND: StatusT = B_MEDIA_ERROR_BASE + 0

public val B_SERVER_NOT_FOUND: StatusT = B_MEDIA_ERROR_BASE + 1

public val B_RESOURCE_NOT_FOUND: StatusT = B_MEDIA_ERROR_BASE + 2

public val B_RESOURCE_UNAVAILABLE: StatusT = B_MEDIA_ERROR_BASE + 3

public val B_BAD_SUBSCRIBER: StatusT = B_MEDIA_ERROR_BASE + 4

public val B_SUBSCRIBER_NOT_ENTERED: StatusT = B_MEDIA_ERROR_BASE + 5

public val B_BUFFER_NOT_AVAILABLE: StatusT = B_MEDIA_ERROR_BASE + 6

public val B_LAST_BUFFER_ERROR: StatusT = B_MEDIA_ERROR_BASE + 7

public val B_MEDIA_SYSTEM_FAILURE: StatusT = B_MEDIA_ERROR_BASE + 100

public val B_MEDIA_BAD_NODE: StatusT = B_MEDIA_ERROR_BASE + 101

public val B_MEDIA_NODE_BUSY: StatusT = B_MEDIA_ERROR_BASE + 102

public val B_MEDIA_BAD_FORMAT: StatusT = B_MEDIA_ERROR_BASE + 103

public val B_MEDIA_BAD_BUFFER: StatusT = B_MEDIA_ERROR_BASE + 104

public val B_MEDIA_TOO_MANY_NODES: StatusT = B_MEDIA_ERROR_BASE + 105

public val B_MEDIA_TOO_MANY_BUFFERS: StatusT = B_MEDIA_ERROR_BASE + 106

public val B_MEDIA_NODE_ALREADY_EXISTS: StatusT = B_MEDIA_ERROR_BASE + 107

public val B_MEDIA_BUFFER_ALREADY_EXISTS: StatusT = B_MEDIA_ERROR_BASE + 108

public val B_MEDIA_CANNOT_SEEK: StatusT = B_MEDIA_ERROR_BASE + 109

public val B_MEDIA_CANNOT_CHANGE_RUN_MODE: StatusT = B_MEDIA_ERROR_BASE + 110

public val B_MEDIA_APP_ALREADY_REGISTERED: StatusT = B_MEDIA_ERROR_BASE + 111

public val B_MEDIA_APP_NOT_REGISTERED: StatusT = B_MEDIA_ERROR_BASE + 112

public val B_MEDIA_CANNOT_RECLAIM_BUFFERS: StatusT = B_MEDIA_ERROR_BASE + 113

public val B_MEDIA_BUFFERS_NOT_RECLAIMED: StatusT = B_MEDIA_ERROR_BASE + 114

public val B_MEDIA_TIME_SOURCE_STOPPED: StatusT = B_MEDIA_ERROR_BASE + 115

public val B_MEDIA_TIME_SOURCE_BUSY: StatusT = B_MEDIA_ERROR_BASE + 116

public val B_MEDIA_BAD_SOURCE: StatusT = B_MEDIA_ERROR_BASE + 117

public val B_MEDIA_BAD_DESTINATION: StatusT = B_MEDIA_ERROR_BASE + 118

public val B_MEDIA_ALREADY_CONNECTED: StatusT = B_MEDIA_ERROR_BASE + 119

public val B_MEDIA_NOT_CONNECTED: StatusT = B_MEDIA_ERROR_BASE + 120

public val B_MEDIA_BAD_CLIP_FORMAT: StatusT = B_MEDIA_ERROR_BASE + 121

public val B_MEDIA_ADDON_FAILED: StatusT = B_MEDIA_ERROR_BASE + 122

public val B_MEDIA_ADDON_DISABLED: StatusT = B_MEDIA_ERROR_BASE + 123

public val B_MEDIA_CHANGE_IN_PROGRESS: StatusT = B_MEDIA_ERROR_BASE + 124

public val B_MEDIA_STALE_CHANGE_COUNT: StatusT = B_MEDIA_ERROR_BASE + 125

public val B_MEDIA_ADDON_RESTRICTED: StatusT = B_MEDIA_ERROR_BASE + 126

public val B_MEDIA_NO_HANDLER: StatusT = B_MEDIA_ERROR_BASE + 127

public val B_MEDIA_DUPLICATE_FORMAT: StatusT = B_MEDIA_ERROR_BASE + 128

public val B_MEDIA_REALTIME_DISABLED: StatusT = B_MEDIA_ERROR_BASE + 129

public val B_MEDIA_REALTIME_UNAVAILABLE: StatusT = B_MEDIA_ERROR_BASE + 130

// Mail kit errors
public val B_MAIL_NO_DAEMON: StatusT = B_MAIL_ERROR_BASE + 0

public val B_MAIL_UNKNOWN_USER: StatusT = B_MAIL_ERROR_BASE + 1

public val B_MAIL_WRONG_PASSWORD: StatusT = B_MAIL_ERROR_BASE + 2

public val B_MAIL_UNKNOWN_HOST: StatusT = B_MAIL_ERROR_BASE + 3

public val B_MAIL_ACCESS_ERROR: StatusT = B_MAIL_ERROR_BASE + 4

public val B_MAIL_UNKNOWN_FIELD: StatusT = B_MAIL_ERROR_BASE + 5

public val B_MAIL_NO_RECIPIENT: StatusT = B_MAIL_ERROR_BASE + 6

public val B_MAIL_INVALID_MAIL: StatusT = B_MAIL_ERROR_BASE + 7

// Print kit errors
public val B_NO_PRINT_SERVER: StatusT = B_PRINT_ERROR_BASE + 0

// Device kit errors
public val B_DEV_INVALID_IOCTL: StatusT = B_DEVICE_ERROR_BASE + 0

public val B_DEV_NO_MEMORY: StatusT = B_DEVICE_ERROR_BASE + 1

public val B_DEV_BAD_DRIVE_NUM: StatusT = B_DEVICE_ERROR_BASE + 2

public val B_DEV_NO_MEDIA: StatusT = B_DEVICE_ERROR_BASE + 3

public val B_DEV_UNREADABLE: StatusT = B_DEVICE_ERROR_BASE + 4

public val B_DEV_FORMAT_ERROR: StatusT = B_DEVICE_ERROR_BASE + 5

public val B_DEV_TIMEOUT: StatusT = B_DEVICE_ERROR_BASE + 6

public val B_DEV_RECALIBRATE_ERROR: StatusT = B_DEVICE_ERROR_BASE + 7

public val B_DEV_SEEK_ERROR: StatusT = B_DEVICE_ERROR_BASE + 8

public val B_DEV_ID_ERROR: StatusT = B_DEVICE_ERROR_BASE + 9

public val B_DEV_READ_ERROR: StatusT = B_DEVICE_ERROR_BASE + 10

public val B_DEV_WRITE_ERROR: StatusT = B_DEVICE_ERROR_BASE + 11

public val B_DEV_NOT_READY: StatusT = B_DEVICE_ERROR_BASE + 12

public val B_DEV_MEDIA_CHANGED: StatusT = B_DEVICE_ERROR_BASE + 13

public val B_DEV_MEDIA_CHANGE_REQUESTED: StatusT = B_DEVICE_ERROR_BASE + 14

public val B_DEV_RESOURCE_CONFLICT: StatusT = B_DEVICE_ERROR_BASE + 15

public val B_DEV_CONFIGURATION_ERROR: StatusT = B_DEVICE_ERROR_BASE + 16

public val B_DEV_DISABLED_BY_USER: StatusT = B_DEVICE_ERROR_BASE + 17

public val B_DEV_DOOR_OPEN: StatusT = B_DEVICE_ERROR_BASE + 18

public val B_DEV_INVALID_PIPE: StatusT = B_DEVICE_ERROR_BASE + 19

public val B_DEV_CRC_ERROR: StatusT = B_DEVICE_ERROR_BASE + 20

public val B_DEV_STALLED: StatusT = B_DEVICE_ERROR_BASE + 21

public val B_DEV_BAD_PID: StatusT = B_DEVICE_ERROR_BASE + 22

public val B_DEV_UNEXPECTED_PID: StatusT = B_DEVICE_ERROR_BASE + 23

public val B_DEV_DATA_OVERRUN: StatusT = B_DEVICE_ERROR_BASE + 24

public val B_DEV_DATA_UNDERRUN: StatusT = B_DEVICE_ERROR_BASE + 25

public val B_DEV_FIFO_OVERRUN: StatusT = B_DEVICE_ERROR_BASE + 26

public val B_DEV_FIFO_UNDERRUN: StatusT = B_DEVICE_ERROR_BASE + 27

public val B_DEV_PENDING: StatusT = B_DEVICE_ERROR_BASE + 28

public val B_DEV_MULTIPLE_ERRORS: StatusT = B_DEVICE_ERROR_BASE + 29

public val B_DEV_TOO_LATE: StatusT = B_DEVICE_ERROR_BASE + 30

// translation kit errors
public val B_TRANSLATION_BASE_ERROR: StatusT = B_TRANSLATION_ERROR_BASE + 0

public val B_NO_TRANSLATOR: StatusT = B_TRANSLATION_ERROR_BASE + 1

public val B_ILLEGAL_DATA: StatusT = B_TRANSLATION_ERROR_BASE + 2

// support/TypeConstants.h
public val B_AFFINE_TRANSFORM_TYPE: UInt = (('A'.code.toUInt()) shl 24) + (('M'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('X'.code.toUInt())

public val B_ALIGNMENT_TYPE: UInt = (('A'.code.toUInt()) shl 24) + (('L'.code.toUInt()) shl 16) + (('G'.code.toUInt()) shl 8) + ('N'.code.toUInt())

public val B_ANY_TYPE: UInt = (('A'.code.toUInt()) shl 24) + (('N'.code.toUInt()) shl 16) + (('Y'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_ATOM_TYPE: UInt = (('A'.code.toUInt()) shl 24) + (('T'.code.toUInt()) shl 16) + (('O'.code.toUInt()) shl 8) + ('M'.code.toUInt())

public val B_ATOMREF_TYPE: UInt = (('A'.code.toUInt()) shl 24) + (('T'.code.toUInt()) shl 16) + (('M'.code.toUInt()) shl 8) + ('R'.code.toUInt())

public val B_BOOL_TYPE: UInt = (('B'.code.toUInt()) shl 24) + (('O'.code.toUInt()) shl 16) + (('O'.code.toUInt()) shl 8) + ('L'.code.toUInt())

public val B_CHAR_TYPE: UInt = (('C'.code.toUInt()) shl 24) + (('H'.code.toUInt()) shl 16) + (('A'.code.toUInt()) shl 8) + ('R'.code.toUInt())

public val B_COLOR_8_BIT_TYPE: UInt = (('C'.code.toUInt()) shl 24) + (('L'.code.toUInt()) shl 16) + (('R'.code.toUInt()) shl 8) + ('B'.code.toUInt())

public val B_DOUBLE_TYPE: UInt = (('D'.code.toUInt()) shl 24) + (('B'.code.toUInt()) shl 16) + (('L'.code.toUInt()) shl 8) + ('E'.code.toUInt())

public val B_FLOAT_TYPE: UInt = (('F'.code.toUInt()) shl 24) + (('L'.code.toUInt()) shl 16) + (('O'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_GRAYSCALE_8_BIT_TYPE: UInt = (('G'.code.toUInt()) shl 24) + (('R'.code.toUInt()) shl 16) + (('Y'.code.toUInt()) shl 8) + ('B'.code.toUInt())

public val B_INT16_TYPE: UInt = (('S'.code.toUInt()) shl 24) + (('H'.code.toUInt()) shl 16) + (('R'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_INT32_TYPE: UInt = (('L'.code.toUInt()) shl 24) + (('O'.code.toUInt()) shl 16) + (('N'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_INT64_TYPE: UInt = (('L'.code.toUInt()) shl 24) + (('L'.code.toUInt()) shl 16) + (('N'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_INT8_TYPE: UInt = (('B'.code.toUInt()) shl 24) + (('Y'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('E'.code.toUInt())

public val B_LARGE_ICON_TYPE: UInt = (('I'.code.toUInt()) shl 24) + (('C'.code.toUInt()) shl 16) + (('O'.code.toUInt()) shl 8) + ('N'.code.toUInt())

public val B_MEDIA_PARAMETER_GROUP_TYPE: UInt = (('B'.code.toUInt()) shl 24) + (('M'.code.toUInt()) shl 16) + (('C'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_MEDIA_PARAMETER_TYPE: UInt = (('B'.code.toUInt()) shl 24) + (('M'.code.toUInt()) shl 16) + (('C'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_MEDIA_PARAMETER_WEB_TYPE: UInt = (('B'.code.toUInt()) shl 24) + (('M'.code.toUInt()) shl 16) + (('C'.code.toUInt()) shl 8) + ('W'.code.toUInt())

public val B_MESSAGE_TYPE: UInt = (('M'.code.toUInt()) shl 24) + (('S'.code.toUInt()) shl 16) + (('G'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_MESSENGER_TYPE: UInt = (('M'.code.toUInt()) shl 24) + (('S'.code.toUInt()) shl 16) + (('N'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_MIME_TYPE: UInt = (('M'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('M'.code.toUInt()) shl 8) + ('E'.code.toUInt())

public val B_MINI_ICON_TYPE: UInt = (('M'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('C'.code.toUInt()) shl 8) + ('N'.code.toUInt())

public val B_MONOCHROME_1_BIT_TYPE: UInt = (('M'.code.toUInt()) shl 24) + (('N'.code.toUInt()) shl 16) + (('O'.code.toUInt()) shl 8) + ('B'.code.toUInt())

public val B_OBJECT_TYPE: UInt = (('O'.code.toUInt()) shl 24) + (('P'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('R'.code.toUInt())

public val B_OFF_T_TYPE: UInt = (('O'.code.toUInt()) shl 24) + (('F'.code.toUInt()) shl 16) + (('F'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_PATTERN_TYPE: UInt = (('P'.code.toUInt()) shl 24) + (('A'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('N'.code.toUInt())

public val B_POINTER_TYPE: UInt = (('P'.code.toUInt()) shl 24) + (('N'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('R'.code.toUInt())

public val B_POINT_TYPE: UInt = (('B'.code.toUInt()) shl 24) + (('P'.code.toUInt()) shl 16) + (('N'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_PROPERTY_INFO_TYPE: UInt = (('S'.code.toUInt()) shl 24) + (('C'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('D'.code.toUInt())

public val B_RAW_TYPE: UInt = (('R'.code.toUInt()) shl 24) + (('A'.code.toUInt()) shl 16) + (('W'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_RECT_TYPE: UInt = (('R'.code.toUInt()) shl 24) + (('E'.code.toUInt()) shl 16) + (('C'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_REF_TYPE: UInt = (('R'.code.toUInt()) shl 24) + (('R'.code.toUInt()) shl 16) + (('E'.code.toUInt()) shl 8) + ('F'.code.toUInt())

public val B_RGB_32_BIT_TYPE: UInt = (('R'.code.toUInt()) shl 24) + (('G'.code.toUInt()) shl 16) + (('B'.code.toUInt()) shl 8) + ('B'.code.toUInt())

public val B_RGB_COLOR_TYPE: UInt = (('R'.code.toUInt()) shl 24) + (('G'.code.toUInt()) shl 16) + (('B'.code.toUInt()) shl 8) + ('C'.code.toUInt())

public val B_SIZE_TYPE: UInt = (('S'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('Z'.code.toUInt()) shl 8) + ('E'.code.toUInt())

public val B_SIZE_T_TYPE: UInt = (('S'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('Z'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_SSIZE_T_TYPE: UInt = (('S'.code.toUInt()) shl 24) + (('S'.code.toUInt()) shl 16) + (('Z'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_STRING_TYPE: UInt = (('C'.code.toUInt()) shl 24) + (('S'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('R'.code.toUInt())

public val B_STRING_LIST_TYPE: UInt = (('S'.code.toUInt()) shl 24) + (('T'.code.toUInt()) shl 16) + (('R'.code.toUInt()) shl 8) + ('L'.code.toUInt())

public val B_TIME_TYPE: UInt = (('T'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('M'.code.toUInt()) shl 8) + ('E'.code.toUInt())

public val B_UINT16_TYPE: UInt = (('U'.code.toUInt()) shl 24) + (('S'.code.toUInt()) shl 16) + (('H'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_UINT32_TYPE: UInt = (('U'.code.toUInt()) shl 24) + (('L'.code.toUInt()) shl 16) + (('N'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_UINT64_TYPE: UInt = (('U'.code.toUInt()) shl 24) + (('L'.code.toUInt()) shl 16) + (('L'.code.toUInt()) shl 8) + ('G'.code.toUInt())

public val B_UINT8_TYPE: UInt = (('U'.code.toUInt()) shl 24) + (('B'.code.toUInt()) shl 16) + (('Y'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_VECTOR_ICON_TYPE: UInt = (('V'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('C'.code.toUInt()) shl 8) + ('N'.code.toUInt())

public val B_XATTR_TYPE: UInt = (('X'.code.toUInt()) shl 24) + (('A'.code.toUInt()) shl 16) + (('T'.code.toUInt()) shl 8) + ('R'.code.toUInt())

public val B_NETWORK_ADDRESS_TYPE: UInt = (('N'.code.toUInt()) shl 24) + (('W'.code.toUInt()) shl 16) + (('A'.code.toUInt()) shl 8) + ('D'.code.toUInt())

public val B_MIME_STRING_TYPE: UInt = (('M'.code.toUInt()) shl 24) + (('I'.code.toUInt()) shl 16) + (('M'.code.toUInt()) shl 8) + ('S'.code.toUInt())

public val B_ASCII_TYPE: UInt = (('T'.code.toUInt()) shl 24) + (('E'.code.toUInt()) shl 16) + (('X'.code.toUInt()) shl 8) + ('T'.code.toUInt())

public val B_APP_IMAGE_SYMBOL: ConstPtr = ConstPtr(0L)

// kernel/OS.h
public expect fun createArea(name: ConstPtr, startAddress: MutPtr, addressSpec: UInt, size: Usize, lock: UInt, protection: UInt): AreaId

public expect fun cloneArea(name: ConstPtr, destAddress: MutPtr, addressSpec: UInt, protection: UInt, source: AreaId): AreaId

public expect fun findArea(name: ConstPtr): AreaId

public expect fun areaFor(address: MutPtr): AreaId

public expect fun deleteArea(id: AreaId): StatusT

public expect fun resizeArea(id: AreaId, newSize: Usize): StatusT

public expect fun setAreaProtection(id: AreaId, newProtection: UInt): StatusT

public expect fun externGetAreaInfo(id: AreaId, areaInfo: MutPtr, size: Usize): StatusT

public expect fun externGetNextAreaInfo(team: TeamId, cookie: MutPtr, areaInfo: MutPtr, size: Usize): StatusT

public expect fun createPort(capacity: Int, name: ConstPtr): PortId

public expect fun findPort(name: ConstPtr): PortId

public expect fun readPort(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT): SsizeT

public expect fun readPortEtc(port: PortId, code: MutPtr, buffer: MutPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): SsizeT

public expect fun writePort(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT

public expect fun writePortEtc(port: PortId, code: Int, buffer: ConstPtr, bufferSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT

public expect fun closePort(port: PortId): StatusT

public expect fun deletePort(port: PortId): StatusT

public expect fun portBufferSize(port: PortId): SsizeT

public expect fun portBufferSizeEtc(port: PortId, flags: UInt, timeout: BigtimeT): SsizeT

public expect fun portCount(port: PortId): SsizeT

public expect fun setPortOwner(port: PortId, team: TeamId): StatusT

public expect fun externGetPortInfo(port: PortId, buf: MutPtr, portInfoSize: SizeT): StatusT

public expect fun externGetNextPortInfo(port: PortId, cookie: MutPtr, portInfo: MutPtr, portInfoSize: SizeT): StatusT

public expect fun externGetPortMessageInfoEtc(port: PortId, info: MutPtr, infoSize: SizeT, flags: UInt, timeout: BigtimeT): StatusT

public expect fun createSem(count: Int, name: ConstPtr): SemId

public expect fun deleteSem(id: SemId): StatusT

public expect fun acquireSem(id: SemId): StatusT

public expect fun acquireSemEtc(id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT

public expect fun releaseSem(id: SemId): StatusT

public expect fun releaseSemEtc(id: SemId, count: Int, flags: UInt): StatusT

public expect fun switchSem(semToBeReleased: SemId, id: SemId): StatusT

public expect fun switchSemEtc(semToBeReleased: SemId, id: SemId, count: Int, flags: UInt, timeout: BigtimeT): StatusT

public expect fun getSemCount(id: SemId, threadCount: MutPtr): StatusT

public expect fun setSemOwner(id: SemId, team: TeamId): StatusT

public expect fun externGetSemInfo(id: SemId, info: MutPtr, infoSize: SizeT): StatusT

public expect fun externGetNextSemInfo(team: TeamId, cookie: MutPtr, info: MutPtr, infoSize: SizeT): StatusT

public expect fun killTeam(team: TeamId): StatusT

public expect fun externGetTeamInfo(team: TeamId, info: MutPtr, size: SizeT): StatusT

public expect fun externGetNextTeamInfo(cookie: MutPtr, info: MutPtr, size: SizeT): StatusT

public expect fun spawnThread(func: CFnPtr, name: ConstPtr, priority: Int, data: MutPtr): ThreadId

public expect fun killThread(thread: ThreadId): StatusT

public expect fun resumeThread(thread: ThreadId): StatusT

public expect fun suspendThread(thread: ThreadId): StatusT

public expect fun renameThread(thread: ThreadId, newName: ConstPtr): StatusT

public expect fun setThreadPriority(thread: ThreadId, newPriority: Int): StatusT

public expect fun suggestThreadPriority(what: UInt, period: Int, jitter: BigtimeT, length: BigtimeT): Int

public expect fun estimateMaxSchedulingLatency(th: ThreadId): BigtimeT

public expect fun exitThread(status: StatusT)

public expect fun waitForThread(thread: ThreadId, returnValue: MutPtr): StatusT

public expect fun onExitThread(callback: CFnPtr, data: MutPtr): StatusT

public expect fun findThread(name: ConstPtr): ThreadId

public expect fun getSchedulerMode(): Int

public expect fun setSchedulerMode(mode: Int): StatusT

public expect fun sendData(thread: ThreadId, code: Int, buffer: ConstPtr, bufferSize: SizeT): StatusT

public expect fun receiveData(sender: MutPtr, buffer: MutPtr, bufferSize: SizeT): Int

public expect fun hasData(thread: ThreadId): Boolean

public expect fun snooze(amount: BigtimeT): StatusT

public expect fun snoozeEtc(amount: BigtimeT, timeBase: CInt, flags: UInt): StatusT

public expect fun snoozeUntil(time: BigtimeT, timeBase: CInt): StatusT

public expect fun externGetThreadInfo(id: ThreadId, info: MutPtr, size: SizeT): StatusT

public expect fun externGetNextThreadInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT

public expect fun getPthreadThreadId(thread: PthreadT): ThreadId

public expect fun externGetTeamUsageInfo(team: TeamId, who: Int, info: MutPtr, size: SizeT): StatusT

public expect fun realTimeClock(): CUlong

public expect fun setRealTimeClock(secsSinceJan1st1970: CUlong)

public expect fun realTimeClockUsecs(): BigtimeT

public expect fun systemTime(): BigtimeT

public expect fun systemTimeNsecs(): NanotimeT

// setTimezone() is deprecated and a no-op
public expect fun setAlarm(whenBranch: BigtimeT, flags: UInt): BigtimeT

public expect fun debugger(message: ConstPtr)

public expect fun disableDebugger(state: CInt): CInt

public expect fun getSystemInfo(info: MutPtr): StatusT

public expect fun getCpuInfoEtc(firstCPU: UInt, cpuCount: UInt, info: MutPtr, size: SizeT): StatusT

public expect fun getCpuTopologyInfo(topologyInfos: MutPtr, topologyInfoCount: MutPtr): StatusT

public expect fun isComputerOn(): Int

public expect fun isComputerOnFire(): CDouble

public expect fun sendSignal(threadID: ThreadId, signal: CUint): CInt

public expect fun setSignalStack(base: MutPtr, size: SizeT)

public expect fun waitForObjects(infos: MutPtr, numInfos: CInt): SsizeT

public expect fun waitForObjectsEtc(infos: MutPtr, numInfos: CInt, flags: UInt, timeout: BigtimeT): SsizeT

// kernel/fsAttr.h
public expect fun fsReadAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: MutPtr, readBytes: SizeT): SsizeT

public expect fun fsWriteAttr(fd: CInt, attribute: ConstPtr, type: UInt, pos: OffT, buffer: ConstPtr, writeBytes: SizeT): SsizeT

public expect fun fsRemoveAttr(fd: CInt, attribute: ConstPtr): CInt

public expect fun fsStatAttr(fd: CInt, attribute: ConstPtr, attrInfo: MutPtr): CInt

public expect fun fsOpenAttr(path: ConstPtr, attribute: ConstPtr, type: UInt, openMode: CInt): CInt

public expect fun fsFopenAttr(fd: CInt, attribute: ConstPtr, type: UInt, openMode: CInt): CInt

public expect fun fsCloseAttr(fd: CInt): CInt

public expect fun fsOpenAttrDir(path: ConstPtr): MutPtr

public expect fun fsLopenAttrDir(path: ConstPtr): MutPtr

public expect fun fsFopenAttrDir(fd: CInt): MutPtr

public expect fun fsCloseAttrDir(dir: MutPtr): CInt

public expect fun fsReadAttrDir(dir: MutPtr): MutPtr

public expect fun fsRewindAttrDir(dir: MutPtr)

// kernel/fsImage.h
public expect fun fsCreateIndex(device: DevT, name: ConstPtr, type: UInt, flags: UInt): CInt

public expect fun fsRemoveIndex(device: DevT, name: ConstPtr): CInt

public expect fun fsStatIndex(device: DevT, name: ConstPtr, indexInfo: MutPtr): CInt

public expect fun fsOpenIndexDir(device: DevT): MutPtr

public expect fun fsCloseIndexDir(indexDirectory: MutPtr): CInt

public expect fun fsReadIndexDir(indexDirectory: MutPtr): MutPtr

public expect fun fsRewindIndexDir(indexDirectory: MutPtr)

// kernel/fsInfo.h
public expect fun devForPath(path: ConstPtr): DevT

public expect fun nextDev(pos: MutPtr): DevT

public expect fun fsStatDev(dev: DevT, info: MutPtr): CInt

// kernel/fsQuery.h
public expect fun fsOpenQuery(device: DevT, query: ConstPtr, flags: UInt): MutPtr

public expect fun fsOpenLiveQuery(device: DevT, query: ConstPtr, flags: UInt, port: PortId, token: Int): MutPtr

public expect fun fsCloseQuery(d: MutPtr): CInt

public expect fun fsReadQuery(d: MutPtr): MutPtr

public expect fun getPathForDirent(dent: MutPtr, buf: MutPtr, len: SizeT): StatusT

// kernel/fsVolume.h
public expect fun fsMountVolume(where: ConstPtr, device: ConstPtr, filesystem: ConstPtr, flags: UInt, parameters: ConstPtr): DevT

public expect fun fsUnmountVolume(path: ConstPtr, flags: UInt): StatusT

// kernel/image.h
public expect fun loadImage(argc: Int, argv: MutPtr, environ: MutPtr): ThreadId

public expect fun loadAddOn(path: ConstPtr): ImageId

public expect fun unloadAddOn(image: ImageId): StatusT

public expect fun getImageSymbol(image: ImageId, name: ConstPtr, symbolType: Int, symbolLocation: MutPtr): StatusT

public expect fun getNthImageSymbol(image: ImageId, n: Int, nameBuffer: MutPtr, nameLength: MutPtr, symbolType: MutPtr, symbolLocation: MutPtr): StatusT

public expect fun clearCaches(address: MutPtr, length: SizeT, flags: UInt)

public expect fun externGetImageInfo(image: ImageId, info: MutPtr, size: SizeT): StatusT

public expect fun externGetNextImageInfo(team: TeamId, cookie: MutPtr, info: MutPtr, size: SizeT): StatusT

public expect fun findPath(codePointer: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: Usize): StatusT

public expect fun findPathEtc(codePointer: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT

public expect fun findPathForPath(path: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, pathBuffer: MutPtr, bufferSize: SizeT): StatusT

public expect fun findPathForPathEtc(path: ConstPtr, dependency: ConstPtr, architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, pathBuffer: MutPtr, bufferSize: SizeT): StatusT

public expect fun findPaths(baseDirectory: PathBaseDirectory, subPath: ConstPtr, paths: MutPtr, pathCount: MutPtr): StatusT

public expect fun findPathsEtc(architecture: ConstPtr, baseDirectory: PathBaseDirectory, subPath: ConstPtr, flags: UInt, paths: MutPtr, pathCount: MutPtr): StatusT

public expect fun findDirectory(which: DirectoryWhich, volume: DevT, createIt: Boolean, pathString: MutPtr, length: Int): StatusT

public expect fun getCpuid(info: MutPtr, eaxRegister: UInt, cpuNum: UInt): StatusT

// The following functions are defined as macros in C/C++
public fun getCpuInfo(firstCPU: UInt, cpuCount: UInt, info: MutPtr): StatusT = getCpuInfoEtc(firstCPU, cpuCount, info, sizeOf<CpuInfo>(typeLayoutT = CpuInfo.typeLayout()))

public fun getAreaInfo(id: AreaId, info: MutPtr): StatusT = externGetAreaInfo(id, info, sizeOf<AreaInfo>(typeLayoutT = AreaInfo.typeLayout()))

public fun getNextAreaInfo(team: TeamId, cookie: MutPtr, info: MutPtr): StatusT = externGetNextAreaInfo(team, cookie, info, sizeOf<AreaInfo>(typeLayoutT = AreaInfo.typeLayout()))

public fun getPortInfo(port: PortId, buf: MutPtr): StatusT = externGetPortInfo(port, buf, sizeOf<PortInfo>(typeLayoutT = PortInfo.typeLayout()))

public fun getNextPortInfo(port: PortId, cookie: MutPtr, portInfo: MutPtr): StatusT = externGetNextPortInfo(port, cookie, portInfo, sizeOf<PortInfo>(typeLayoutT = PortInfo.typeLayout()))

public fun getPortMessageInfoEtc(port: PortId, info: MutPtr, flags: UInt, timeout: BigtimeT): StatusT = externGetPortMessageInfoEtc(port, info, sizeOf<PortMessageInfo>(typeLayoutT = PortMessageInfo.typeLayout()), flags, timeout)

public fun getSemInfo(id: SemId, info: MutPtr): StatusT = externGetSemInfo(id, info, sizeOf<SemInfo>(typeLayoutT = SemInfo.typeLayout()))

public fun getNextSemInfo(team: TeamId, cookie: MutPtr, info: MutPtr): StatusT = externGetNextSemInfo(team, cookie, info, sizeOf<SemInfo>(typeLayoutT = SemInfo.typeLayout()))

public fun getTeamInfo(team: TeamId, info: MutPtr): StatusT = externGetTeamInfo(team, info, sizeOf<TeamInfo>(typeLayoutT = TeamInfo.typeLayout()))

public fun getNextTeamInfo(cookie: MutPtr, info: MutPtr): StatusT = externGetNextTeamInfo(cookie, info, sizeOf<TeamInfo>(typeLayoutT = TeamInfo.typeLayout()))

public fun getTeamUsageInfo(team: TeamId, who: Int, info: MutPtr): StatusT = externGetTeamUsageInfo(team, who, info, sizeOf<TeamUsageInfo>(typeLayoutT = TeamUsageInfo.typeLayout()))

public fun getThreadInfo(id: ThreadId, info: MutPtr): StatusT = externGetThreadInfo(id, info, sizeOf<ThreadInfo>(typeLayoutT = ThreadInfo.typeLayout()))

public fun getNextThreadInfo(team: TeamId, cookie: MutPtr, info: MutPtr): StatusT = externGetNextThreadInfo(team, cookie, info, sizeOf<ThreadInfo>(typeLayoutT = ThreadInfo.typeLayout()))

// kernel/image.h
public fun getImageInfo(image: ImageId, info: MutPtr): StatusT = externGetImageInfo(image, info, sizeOf<ImageInfo>(typeLayoutT = NativeHandleTypeLayout<ImageInfo>()))

public fun getNextImageInfo(team: TeamId, cookie: MutPtr, info: MutPtr): StatusT = externGetNextImageInfo(team, cookie, info, sizeOf<ImageInfo>(typeLayoutT = NativeHandleTypeLayout<ImageInfo>()))
