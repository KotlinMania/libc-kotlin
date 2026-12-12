#ifndef LIBC_WASI_P2_WASI_P2_WRAPPER_H
#define LIBC_WASI_P2_WASI_P2_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_InAddr {
    uint32_t sAddr;
} km_c_InAddr_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_InAddr_t) == 4, "km_c_InAddr_t size mismatch");
_Static_assert(offsetof(km_c_InAddr_t, sAddr) == 0, "km_c_InAddr_t.sAddr offset mismatch");
#endif

typedef struct km_c_Addrinfo {
    int32_t aiFlags;
    int32_t aiFamily;
    int32_t aiSocktype;
    int32_t aiProtocol;
    uint32_t aiAddrlen;
    void* aiAddr;
    void* aiCanonname;
    void* aiNext;
} km_c_Addrinfo_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Addrinfo_t) == 48, "km_c_Addrinfo_t size mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFlags) == 0, "km_c_Addrinfo_t.aiFlags offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiFamily) == 4, "km_c_Addrinfo_t.aiFamily offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiSocktype) == 8, "km_c_Addrinfo_t.aiSocktype offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiProtocol) == 12, "km_c_Addrinfo_t.aiProtocol offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddrlen) == 16, "km_c_Addrinfo_t.aiAddrlen offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiAddr) == 24, "km_c_Addrinfo_t.aiAddr offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiCanonname) == 32, "km_c_Addrinfo_t.aiCanonname offset mismatch");
_Static_assert(offsetof(km_c_Addrinfo_t, aiNext) == 40, "km_c_Addrinfo_t.aiNext offset mismatch");
#endif

typedef struct km_c_Linger {
    int32_t lOnoff;
    int32_t lLinger;
} km_c_Linger_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Linger_t) == 8, "km_c_Linger_t size mismatch");
_Static_assert(offsetof(km_c_Linger_t, lOnoff) == 0, "km_c_Linger_t.lOnoff offset mismatch");
_Static_assert(offsetof(km_c_Linger_t, lLinger) == 4, "km_c_Linger_t.lLinger offset mismatch");
#endif

int32_t libcWasiP2Socket(int32_t domain, int32_t type, int32_t protocol);
int32_t libcWasiP2Connect(int32_t fd, void* name, uint32_t addrlen);
int32_t libcWasiP2Bind(int32_t arg0Socket, void* addr, uint32_t addrlen);
int32_t libcWasiP2Listen(int32_t arg0Socket, int32_t backlog);
int32_t libcWasiP2Accept(int32_t arg0Socket, void* addr, void* addrlen);
int32_t libcWasiP2Accept4(int32_t arg0Socket, void* addr, void* addrlen, int32_t flags);
int32_t libcWasiP2Getsockname(int32_t arg0Socket, void* addr, void* addrlen);
int32_t libcWasiP2Getpeername(int32_t arg0Socket, void* addr, void* addrlen);
int64_t libcWasiP2Sendto(int32_t arg0Socket, void* buffer, uint64_t length, int32_t flags, void* addr, uint32_t addrlen);
int64_t libcWasiP2Recvfrom(int32_t arg0Socket, void* buffer, uint64_t length, int32_t flags, void* addr, void* addrlen);
int32_t libcWasiP2Getsockopt(int32_t sockfd, int32_t level, int32_t optname, void* optval, void* optlen);
int32_t libcWasiP2Setsockopt(int32_t sockfd, int32_t level, int32_t optname, void* optval, uint32_t optlen);
int32_t libcWasiP2Getaddrinfo(const char* host, const char* serv, void* hint, void* res);
void libcWasiP2Freeaddrinfo(void* p);
const char* libcWasiP2GaiStrerror(int32_t ecode);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_WASI_P2_WASI_P2_WRAPPER_H */
