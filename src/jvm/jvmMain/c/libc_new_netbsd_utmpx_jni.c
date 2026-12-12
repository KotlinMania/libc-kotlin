#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif
#include <stdbool.h>
#include <stdint.h>
#if defined(__has_include)
#  if __has_include(<jni.h>)
#    include <jni.h>
#    define KM_HAS_JNI_H 1
#  endif
#endif
#ifndef KM_HAS_JNI_H
typedef uint8_t jboolean;
typedef int8_t jbyte;
typedef uint16_t jchar;
typedef int16_t jshort;
typedef int32_t jint;
typedef int64_t jlong;
typedef float jfloat;
typedef double jdouble;
typedef jint jsize;
typedef void* jobject;
typedef jobject jclass;
typedef jobject jstring;
typedef jobject jthrowable;
typedef jobject jarray;
typedef jarray jbyteArray;
struct JNINativeInterface_;
typedef const struct JNINativeInterface_* JNIEnv;
struct JNINativeInterface_ {
    const char* (*GetStringUTFChars)(JNIEnv*, jstring, jboolean*);
    void (*ReleaseStringUTFChars)(JNIEnv*, jstring, const char*);
};
#ifdef _WIN32
#  define JNIEXPORT __declspec(dllexport)
#  define JNICALL __stdcall
#else
#  define JNIEXPORT __attribute__((visibility("default")))
#  define JNICALL
#endif
#endif
#include <stddef.h>
#include <stdint.h>
#include <stdlib.h>
#include <errno.h>
#ifdef _WIN32
#ifndef WIN32_LEAN_AND_MEAN
#define WIN32_LEAN_AND_MEAN
#endif
#include <windows.h>
#else
#include <dlfcn.h>
#ifndef RTLD_DEFAULT
#define RTLD_DEFAULT ((void*)0)
#endif
#endif

JNIEXPORT void JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxSetutxent(JNIEnv* km_env, jclass km_clazz) {
    (void)km_env;
    (void)km_clazz;
    typedef void (*km_fn_t)(void);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "setutxent");
        if (km_fn_ptr == NULL && km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "_setutxent");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "setutxent");
            if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_setutxent");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "setutxent");
                if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_setutxent");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "setutxent");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "setutxent");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "setutxent");
        }
#endif
    }
#endif
    if (km_fn_ptr != NULL) {
        km_fn_ptr();
    } else {
        errno = ENOSYS;
    }
}

JNIEXPORT void JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxEndutxent(JNIEnv* km_env, jclass km_clazz) {
    (void)km_env;
    (void)km_clazz;
    typedef void (*km_fn_t)(void);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "endutxent");
        if (km_fn_ptr == NULL && km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "_endutxent");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "endutxent");
            if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_endutxent");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "endutxent");
                if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_endutxent");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "endutxent");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "endutxent");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "endutxent");
        }
#endif
    }
#endif
    if (km_fn_ptr != NULL) {
        km_fn_ptr();
    } else {
        errno = ENOSYS;
    }
}

JNIEXPORT jlong JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxGetutxent(JNIEnv* km_env, jclass km_clazz) {
    (void)km_env;
    (void)km_clazz;
    typedef void* (*km_fn_t)(void);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__getutxent50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__getutxent50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__getutxent50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__getutxent50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutxent50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutxent50");
        }
#endif
    }
#endif
    void* km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr();
    } else {
        errno = ENOSYS;
        km_res = NULL;
    }
    return (jlong)(uintptr_t)km_res;
}

JNIEXPORT jlong JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxGetutxid(JNIEnv* km_env, jclass km_clazz, jlong ut) {
    (void)km_env;
    (void)km_clazz;
    typedef void* (*km_fn_t)(void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__getutxid50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__getutxid50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__getutxid50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__getutxid50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutxid50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutxid50");
        }
#endif
    }
#endif
    void* km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((void*)(uintptr_t)ut);
    } else {
        errno = ENOSYS;
        km_res = NULL;
    }
    return (jlong)(uintptr_t)km_res;
}

JNIEXPORT jlong JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxGetutxline(JNIEnv* km_env, jclass km_clazz, jlong ut) {
    (void)km_env;
    (void)km_clazz;
    typedef void* (*km_fn_t)(void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__getutxline50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__getutxline50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__getutxline50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__getutxline50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutxline50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutxline50");
        }
#endif
    }
#endif
    void* km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((void*)(uintptr_t)ut);
    } else {
        errno = ENOSYS;
        km_res = NULL;
    }
    return (jlong)(uintptr_t)km_res;
}

JNIEXPORT jlong JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxPututxline(JNIEnv* km_env, jclass km_clazz, jlong ut) {
    (void)km_env;
    (void)km_clazz;
    typedef void* (*km_fn_t)(void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__pututxline50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__pututxline50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__pututxline50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__pututxline50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__pututxline50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__pututxline50");
        }
#endif
    }
#endif
    void* km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((void*)(uintptr_t)ut);
    } else {
        errno = ENOSYS;
        km_res = NULL;
    }
    return (jlong)(uintptr_t)km_res;
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxUpdwtmpx(JNIEnv* km_env, jclass km_clazz, jlong file, jlong ut) {
    (void)km_env;
    (void)km_clazz;
    typedef int32_t (*km_fn_t)(const char*, void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__updwtmpx50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__updwtmpx50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__updwtmpx50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__updwtmpx50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__updwtmpx50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__updwtmpx50");
        }
#endif
    }
#endif
    int32_t km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((const char*)(uintptr_t)file, (void*)(uintptr_t)ut);
    } else {
        errno = ENOSYS;
        km_res = -1;
    }
    return (jint)km_res;
}

JNIEXPORT jlong JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxGetlastlogx(JNIEnv* km_env, jclass km_clazz, jlong fname, jint uid, jlong ll) {
    (void)km_env;
    (void)km_clazz;
    typedef void* (*km_fn_t)(const char*, uint32_t, void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__getlastlogx50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__getlastlogx50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__getlastlogx50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__getlastlogx50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getlastlogx50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getlastlogx50");
        }
#endif
    }
#endif
    void* km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((const char*)(uintptr_t)fname, (uint32_t)uid, (void*)(uintptr_t)ll);
    } else {
        errno = ENOSYS;
        km_res = NULL;
    }
    return (jlong)(uintptr_t)km_res;
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxUpdlastlogx(JNIEnv* km_env, jclass km_clazz, jlong fname, jint uid, jlong ll) {
    (void)km_env;
    (void)km_clazz;
    typedef int32_t (*km_fn_t)(const char*, uint32_t, void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__updlastlogx50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__updlastlogx50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__updlastlogx50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__updlastlogx50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__updlastlogx50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__updlastlogx50");
        }
#endif
    }
#endif
    int32_t km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((const char*)(uintptr_t)fname, (uint32_t)uid, (void*)(uintptr_t)ll);
    } else {
        errno = ENOSYS;
        km_res = -1;
    }
    return (jint)km_res;
}

JNIEXPORT void JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxGetutmp(JNIEnv* km_env, jclass km_clazz, jlong ux, jlong u) {
    (void)km_env;
    (void)km_clazz;
    typedef void (*km_fn_t)(void*, void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__getutmp50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__getutmp50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__getutmp50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__getutmp50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutmp50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutmp50");
        }
#endif
    }
#endif
    if (km_fn_ptr != NULL) {
        km_fn_ptr((void*)(uintptr_t)ux, (void*)(uintptr_t)u);
    } else {
        errno = ENOSYS;
    }
}

JNIEXPORT void JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxGetutmpx(JNIEnv* km_env, jclass km_clazz, jlong u, jlong ux) {
    (void)km_env;
    (void)km_clazz;
    typedef void (*km_fn_t)(void*, void*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "__getutmpx50");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "__getutmpx50");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "__getutmpx50");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "__getutmpx50");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutmpx50");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "__getutmpx50");
        }
#endif
    }
#endif
    if (km_fn_ptr != NULL) {
        km_fn_ptr((void*)(uintptr_t)u, (void*)(uintptr_t)ux);
    } else {
        errno = ENOSYS;
    }
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_libc_new_netbsd_utmpx_NewNetbsdUtmpxJniBridge_libcNewNetbsdUtmpxUtmpxname(JNIEnv* km_env, jclass km_clazz, jlong file) {
    (void)km_env;
    (void)km_clazz;
    typedef int32_t (*km_fn_t)(const char*);
    static km_fn_t km_fn_ptr = NULL;
#ifdef _WIN32
    if (km_fn_ptr == NULL) {
        HMODULE km_h_util = GetModuleHandleA("util.dll");
        if (km_h_util == NULL) km_h_util = LoadLibraryA("util.dll");
        if (km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "utmpxname");
        if (km_fn_ptr == NULL && km_h_util != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_util, "_utmpxname");
        if (km_fn_ptr == NULL) {
            HMODULE km_h_ucrt = GetModuleHandleA("ucrtbase.dll");
            if (km_h_ucrt == NULL) km_h_ucrt = LoadLibraryA("ucrtbase.dll");
            if (km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "utmpxname");
            if (km_fn_ptr == NULL && km_h_ucrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_ucrt, "_utmpxname");
            if (km_fn_ptr == NULL) {
                HMODULE km_h_msvcrt = GetModuleHandleA("msvcrt.dll");
                if (km_h_msvcrt == NULL) km_h_msvcrt = LoadLibraryA("msvcrt.dll");
                if (km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "utmpxname");
                if (km_fn_ptr == NULL && km_h_msvcrt != NULL) km_fn_ptr = (km_fn_t)(void*)GetProcAddress(km_h_msvcrt, "_utmpxname");
            }
        }
    }
#else
    if (km_fn_ptr == NULL) {
        km_fn_ptr = (km_fn_t)dlsym(RTLD_DEFAULT, "utmpxname");
#ifdef __APPLE__
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("/usr/lib/libutil.dylib", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "utmpxname");
        }
#elif defined(__linux__) && !defined(__ANDROID__)
        if (km_fn_ptr == NULL) {
            static void* km_h_util = NULL;
            static bool km_h_util_init = false;
            if (!km_h_util_init) {
                km_h_util_init = true;
                km_h_util = dlopen("libutil.so", RTLD_LAZY | RTLD_LOCAL);
            }
            if (km_h_util != NULL) km_fn_ptr = (km_fn_t)dlsym(km_h_util, "utmpxname");
        }
#endif
    }
#endif
    int32_t km_res;
    if (km_fn_ptr != NULL) {
        km_res = km_fn_ptr((const char*)(uintptr_t)file);
    } else {
        errno = ENOSYS;
        km_res = -1;
    }
    return (jint)km_res;
}

