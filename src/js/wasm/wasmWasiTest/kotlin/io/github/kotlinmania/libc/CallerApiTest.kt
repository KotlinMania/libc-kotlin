package io.github.kotlinmania.libc

import kotlin.test.Test

// wasmWasiMain now emits @WasmImport("libc", ...) over 32-bit linear-memory offsets (rust-kotlin 0152a5b),
// while VerificationSupport.patchWasmWasiTestFfiImports binds host 64-bit N-API exports. Only scalar
// syscalls can execute safely without a Wasm32 linear-memory C wrapper module; pointer-taking C calls
// (malloc/calloc/strlen/open/strerror/socketpair/qsort) require a linear-memory C host module.
class CallerApiTest {
    @Test fun callerProcessGetpidAndKillWork() {
        verifyCallerProcess()
    }

    @Test fun callerSysconfReportsPageSize() {
        verifyCallerSysconf()
    }
}
