package io.github.kotlinmania.libc

import kotlin.test.Test
import kotlin.test.assertFails

// rust-kotlin 0152a5b emits unguarded N-API addon calls, so browser execution without a Node addon
// fails with JS TypeError / Wasm JsException rather than UnsupportedOperationException.
class CallerApiTest {
    @Test fun callerMemoryPreservesBytesAcrossCopyAndResize() {
        if (testIsBrowser()) assertFails { verifyCallerMemory() } else verifyCallerMemory()
    }

    @Test fun callerStringLengthMatches() {
        if (testIsBrowser()) assertFails { verifyCallerString() } else verifyCallerString()
    }

    @Test fun callerDescriptorIoRoundTripsAndExposesHostErrors() {
        if (testIsBrowser()) assertFails { verifyCallerDescriptorIo() } else verifyCallerDescriptorIo()
    }

    @Test fun callerProcessGetpidAndKillWork() {
        if (testIsBrowser()) assertFails { verifyCallerProcess() } else verifyCallerProcess()
    }

    @Test fun callerErrnoStrerrorReturnsMessage() {
        if (testIsBrowser()) assertFails { verifyCallerErrno() } else verifyCallerErrno()
    }

    @Test fun callerSysconfReportsPageSize() {
        if (testIsBrowser()) assertFails { verifyCallerSysconf() } else verifyCallerSysconf()
    }

    @Test fun callerSocketpairCreatesPair() {
        if (testIsBrowser()) assertFails { verifyCallerSockets() } else verifyCallerSockets()
    }

    @Test fun hostAppleDarwinNapiSyscallsWorkWhenOnDarwin() {
        if (testIsBrowser()) assertFails { verifyHostAppleDarwinIfPresent() } else verifyHostAppleDarwinIfPresent()
    }

    @Test fun callerCFnPtrQsortAndBsearchInvokeCallback() {
        if (testIsBrowser()) assertFails { verifyCallerCFnPtrQsort() } else verifyCallerCFnPtrQsort()
    }
}
