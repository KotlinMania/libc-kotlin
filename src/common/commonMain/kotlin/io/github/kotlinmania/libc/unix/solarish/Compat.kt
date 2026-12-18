// port-lint: source unix/solarish/compat.rs
package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.cfsetispeed
import io.github.kotlinmania.libc.unix.cfsetospeed
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCInt
import io.github.kotlinmania.rustlang.core.ffi.primitives.toCUchar
import io.github.kotlinmania.rustlang.core.mem.NativeHandleTypeLayout
import io.github.kotlinmania.rustlang.core.mem.PrimitiveLayouts
import io.github.kotlinmania.rustlang.core.ptr.MutPtr
import io.github.kotlinmania.rustlang.core.ptr.mutptr.isNull

public fun cfmakeraw(termios: MutPtr) {
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cIflag = currentValue.cIflag and ((IMAXBEL or IGNBRK or BRKINT or PARMRK or ISTRIP or INLCR or IGNCR or ICRNL or IXON).inv())
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cOflag = currentValue.cOflag and (OPOST.inv())
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cLflag = currentValue.cLflag and ((ECHO or ECHONL or ICANON or ISIG or IEXTEN).inv())
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cCflag = currentValue.cCflag and ((CSIZE or PARENB).inv())
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cCflag = currentValue.cCflag or (CS8)
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    // By default, most software expects a pending read to block until at
    // least one byte becomes available.  As per termio(7I), this requires
    // setting the MIN and TIME parameters appropriately.
    //
    // As a somewhat unfortunate artefact of history, the MIN and TIME slots
    // in the control character array overlap with the EOF and EOL slots used
    // for canonical mode processing.  Because the EOF character needs to be
    // the ASCII EOT value (aka Control-D), it has the byte value 4.  When
    // switching to raw mode, this is interpreted as a MIN value of 4; i.e.,
    // reads will block until at least four bytes have been input.
    //
    // Other platforms with a distinct MIN slot like Linux and FreeBSD appear
    // to default to a MIN value of 1, so we'll force that value here:
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cCc[VMIN.toIndex()] = 1u.toCUchar()
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cCc[VTIME.toIndex()] = 0u.toCUchar()
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
}

public fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt {
    // Neither of these functions on illumos or Solaris actually ever
    // return an error
    cfsetispeed(termios, speed.toCUlong())
    cfsetospeed(termios, speed.toCUlong())
    return 0.toCInt()
}

public fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt {
    val result1 = result
    val oldErrno = (PrimitiveLayouts.C_INT).readNative((errno()).rawAddress)
    (PrimitiveLayouts.C_INT).writeNative((errno()).rawAddress, 0.toCInt())
    (PrimitiveLayouts.MUT_PTR).writeNative((result1).rawAddress, nativeGetpwentR(pwd, buf, minOf(buflen, CInt.MAX_VALUE.toUsize()).toCInt()))
    val ret =
        if ((PrimitiveLayouts.MUT_PTR).readNative((result1).rawAddress).isNull()) {
            (PrimitiveLayouts.C_INT).readNative((errno()).rawAddress)
        } else {
            0.toCInt()
        }
    (PrimitiveLayouts.C_INT).writeNative((errno()).rawAddress, oldErrno)
    return ret
}

public fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt {
    val result1 = result
    val oldErrno = (PrimitiveLayouts.C_INT).readNative((errno()).rawAddress)
    (PrimitiveLayouts.C_INT).writeNative((errno()).rawAddress, 0.toCInt())
    (PrimitiveLayouts.MUT_PTR).writeNative((result1).rawAddress, nativeGetgrentR(grp, buf, minOf(buflen, CInt.MAX_VALUE.toUsize()).toCInt()))
    val ret =
        if ((PrimitiveLayouts.MUT_PTR).readNative((result1).rawAddress).isNull()) {
            (PrimitiveLayouts.C_INT).readNative((errno()).rawAddress)
        } else {
            0.toCInt()
        }
    (PrimitiveLayouts.C_INT).writeNative((errno()).rawAddress, oldErrno)
    return ret
}
