// port-lint: source unix/solarish/compat.rs
package io.github.kotlinmania.libc.unix.solarish

import io.github.kotlinmania.libc.CInt
import io.github.kotlinmania.libc.unix.SizeT
import io.github.kotlinmania.libc.unix.cfsetispeed
import io.github.kotlinmania.libc.unix.cfsetospeed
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
        currentValue.cCc[VMIN] = 1u.toUByte()
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
    (termios).let { targetPtr ->
        val targetLayout = NativeHandleTypeLayout<Termios>()
        val currentValue = targetLayout.readNative(targetPtr.rawAddress)
        currentValue.cCc[VTIME] = 0u.toUByte()
        targetLayout.writeNative(targetPtr.rawAddress, currentValue)
    }
}

public fun cfsetspeed(termios: MutPtr, speed: SpeedT): CInt {
    // Neither of these functions on illumos or Solaris actually ever
    // return an error
    cfsetispeed(termios, speed.toULong())
    cfsetospeed(termios, speed.toULong())
    return 0
}

public fun getpwentR(pwd: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt {
    val result1 = result
    val oldErrno = (PrimitiveLayouts.I32).readNative((errno()).rawAddress)
    (PrimitiveLayouts.I32).writeNative((errno()).rawAddress, 0)
    (PrimitiveLayouts.mutPtrLayout(64L)).writeNative((result1).rawAddress, nativeGetpwentR(pwd, buf, minOf(buflen, Int.MAX_VALUE.toULong()).toInt()))
    val ret =
        if (((PrimitiveLayouts.mutPtrLayout(64L)).readNative((result1).rawAddress)).isNull()) {
            (PrimitiveLayouts.I32).readNative((errno()).rawAddress)
        } else {
            0
        }
    (PrimitiveLayouts.I32).writeNative((errno()).rawAddress, oldErrno)
    return ret
}

public fun getgrentR(grp: MutPtr, buf: MutPtr, buflen: SizeT, result: MutPtr): CInt {
    val result1 = result
    val oldErrno = (PrimitiveLayouts.I32).readNative((errno()).rawAddress)
    (PrimitiveLayouts.I32).writeNative((errno()).rawAddress, 0)
    (PrimitiveLayouts.mutPtrLayout(64L)).writeNative((result1).rawAddress, nativeGetgrentR(grp, buf, minOf(buflen, Int.MAX_VALUE.toULong()).toInt()))
    val ret =
        if (((PrimitiveLayouts.mutPtrLayout(64L)).readNative((result1).rawAddress)).isNull()) {
            (PrimitiveLayouts.I32).readNative((errno()).rawAddress)
        } else {
            0
        }
    (PrimitiveLayouts.I32).writeNative((errno()).rawAddress, oldErrno)
    return ret
}
