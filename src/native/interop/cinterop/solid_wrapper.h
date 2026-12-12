#ifndef LIBC_SOLID_SOLID_WRAPPER_H
#define LIBC_SOLID_SOLID_WRAPPER_H

#include <stdbool.h>
#include <stddef.h>
#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

typedef struct km_c_Stat {
    uint64_t stDev;
    uint64_t stIno;
    int16_t stMode;
    int16_t stNlink;
    int16_t stUid;
    int16_t stGid;
    uint64_t stRdev;
    int64_t stSize;
    int64_t stAtime;
    int64_t stMtime;
    int64_t stCtime;
    int32_t stBlksize;
} km_c_Stat_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Stat_t) == 72, "km_c_Stat_t size mismatch");
_Static_assert(offsetof(km_c_Stat_t, stDev) == 0, "km_c_Stat_t.stDev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stIno) == 8, "km_c_Stat_t.stIno offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMode) == 16, "km_c_Stat_t.stMode offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stNlink) == 18, "km_c_Stat_t.stNlink offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stUid) == 20, "km_c_Stat_t.stUid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stGid) == 22, "km_c_Stat_t.stGid offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stRdev) == 24, "km_c_Stat_t.stRdev offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stSize) == 32, "km_c_Stat_t.stSize offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stAtime) == 40, "km_c_Stat_t.stAtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stMtime) == 48, "km_c_Stat_t.stMtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stCtime) == 56, "km_c_Stat_t.stCtime offset mismatch");
_Static_assert(offsetof(km_c_Stat_t, stBlksize) == 64, "km_c_Stat_t.stBlksize offset mismatch");
#endif

typedef struct km_c_Tm {
    int32_t tmSec;
    int32_t tmMin;
    int32_t tmHour;
    int32_t tmMday;
    int32_t tmMon;
    int32_t tmYear;
    int32_t tmWday;
    int32_t tmYday;
    int32_t tmIsdst;
    int64_t tmGmtoff;
    void* tmZone;
} km_c_Tm_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Tm_t) == 56, "km_c_Tm_t size mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmSec) == 0, "km_c_Tm_t.tmSec offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMin) == 4, "km_c_Tm_t.tmMin offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmHour) == 8, "km_c_Tm_t.tmHour offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMday) == 12, "km_c_Tm_t.tmMday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmMon) == 16, "km_c_Tm_t.tmMon offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYear) == 20, "km_c_Tm_t.tmYear offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmWday) == 24, "km_c_Tm_t.tmWday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmYday) == 28, "km_c_Tm_t.tmYday offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmIsdst) == 32, "km_c_Tm_t.tmIsdst offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmGmtoff) == 40, "km_c_Tm_t.tmGmtoff offset mismatch");
_Static_assert(offsetof(km_c_Tm_t, tmZone) == 48, "km_c_Tm_t.tmZone offset mismatch");
#endif

typedef struct km_c_QdivT {
    int64_t quot;
    int64_t rem;
} km_c_QdivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_QdivT_t) == 16, "km_c_QdivT_t size mismatch");
_Static_assert(offsetof(km_c_QdivT_t, quot) == 0, "km_c_QdivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_QdivT_t, rem) == 8, "km_c_QdivT_t.rem offset mismatch");
#endif

typedef struct km_c_LldivT {
    int64_t quot;
    int64_t rem;
} km_c_LldivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LldivT_t) == 16, "km_c_LldivT_t size mismatch");
_Static_assert(offsetof(km_c_LldivT_t, quot) == 0, "km_c_LldivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_LldivT_t, rem) == 8, "km_c_LldivT_t.rem offset mismatch");
#endif

typedef struct km_c_DivT {
    int32_t quot;
    int32_t rem;
} km_c_DivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_DivT_t) == 8, "km_c_DivT_t size mismatch");
_Static_assert(offsetof(km_c_DivT_t, quot) == 0, "km_c_DivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_DivT_t, rem) == 4, "km_c_DivT_t.rem offset mismatch");
#endif

typedef struct km_c_LdivT {
    int64_t quot;
    int64_t rem;
} km_c_LdivT_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_LdivT_t) == 16, "km_c_LdivT_t size mismatch");
_Static_assert(offsetof(km_c_LdivT_t, quot) == 0, "km_c_LdivT_t.quot offset mismatch");
_Static_assert(offsetof(km_c_LdivT_t, rem) == 8, "km_c_LdivT_t.rem offset mismatch");
#endif

typedef struct km_c_Lconv {
    void* decimalPoint;
    void* thousandsSep;
    void* grouping;
    void* intCurrSymbol;
    void* currencySymbol;
    void* monDecimalPoint;
    void* monThousandsSep;
    void* monGrouping;
    void* positiveSign;
    void* negativeSign;
    uint8_t intFracDigits;
    uint8_t fracDigits;
    uint8_t pCsPrecedes;
    uint8_t pSepBySpace;
    uint8_t nCsPrecedes;
    uint8_t nSepBySpace;
    uint8_t pSignPosn;
    uint8_t nSignPosn;
    uint8_t intPCsPrecedes;
    uint8_t intNCsPrecedes;
    uint8_t intPSepBySpace;
    uint8_t intNSepBySpace;
    uint8_t intPSignPosn;
    uint8_t intNSignPosn;
} km_c_Lconv_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Lconv_t) == 96, "km_c_Lconv_t size mismatch");
_Static_assert(offsetof(km_c_Lconv_t, decimalPoint) == 0, "km_c_Lconv_t.decimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, thousandsSep) == 8, "km_c_Lconv_t.thousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, grouping) == 16, "km_c_Lconv_t.grouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intCurrSymbol) == 24, "km_c_Lconv_t.intCurrSymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, currencySymbol) == 32, "km_c_Lconv_t.currencySymbol offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monDecimalPoint) == 40, "km_c_Lconv_t.monDecimalPoint offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monThousandsSep) == 48, "km_c_Lconv_t.monThousandsSep offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, monGrouping) == 56, "km_c_Lconv_t.monGrouping offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, positiveSign) == 64, "km_c_Lconv_t.positiveSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, negativeSign) == 72, "km_c_Lconv_t.negativeSign offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intFracDigits) == 80, "km_c_Lconv_t.intFracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, fracDigits) == 81, "km_c_Lconv_t.fracDigits offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pCsPrecedes) == 82, "km_c_Lconv_t.pCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSepBySpace) == 83, "km_c_Lconv_t.pSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nCsPrecedes) == 84, "km_c_Lconv_t.nCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSepBySpace) == 85, "km_c_Lconv_t.nSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, pSignPosn) == 86, "km_c_Lconv_t.pSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, nSignPosn) == 87, "km_c_Lconv_t.nSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPCsPrecedes) == 88, "km_c_Lconv_t.intPCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNCsPrecedes) == 89, "km_c_Lconv_t.intNCsPrecedes offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSepBySpace) == 90, "km_c_Lconv_t.intPSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSepBySpace) == 91, "km_c_Lconv_t.intNSepBySpace offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intPSignPosn) == 92, "km_c_Lconv_t.intPSignPosn offset mismatch");
_Static_assert(offsetof(km_c_Lconv_t, intNSignPosn) == 93, "km_c_Lconv_t.intNSignPosn offset mismatch");
#endif

typedef struct km_c_Iovec {
    void* iovBase;
    uint64_t iovLen;
} km_c_Iovec_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Iovec_t) == 16, "km_c_Iovec_t size mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovBase) == 0, "km_c_Iovec_t.iovBase offset mismatch");
_Static_assert(offsetof(km_c_Iovec_t, iovLen) == 8, "km_c_Iovec_t.iovLen offset mismatch");
#endif

typedef struct km_c_Timeval {
    int64_t tvSec;
    int64_t tvUsec;
} km_c_Timeval_t;
#if defined(__STDC_VERSION__) && __STDC_VERSION__ >= 201112L
_Static_assert(sizeof(km_c_Timeval_t) == 16, "km_c_Timeval_t size mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvSec) == 0, "km_c_Timeval_t.tvSec offset mismatch");
_Static_assert(offsetof(km_c_Timeval_t, tvUsec) == 8, "km_c_Timeval_t.tvUsec offset mismatch");
#endif

typedef struct km_v_DivT {
    int m0;
    int m1;
} km_v_DivT_t;

typedef struct km_v_LdivT {
    int64_t m0;
    int64_t m1;
} km_v_LdivT_t;

typedef struct km_v_LldivT {
    int64_t m0;
    int64_t m1;
} km_v_LldivT_t;

typedef struct km_v_QdivT {
    int64_t m0;
    int64_t m1;
} km_v_QdivT_t;

void* libcSolidGetOPTARG(void);
void libcSolidSetOPTARG(void* km_val);
int32_t libcSolidGetOPTERR(void);
void libcSolidSetOPTERR(int32_t km_val);
int32_t libcSolidGetOPTIND(void);
void libcSolidSetOPTIND(int32_t km_val);
int32_t libcSolidGetOPTOPT(void);
void libcSolidSetOPTOPT(int32_t km_val);
int32_t libcSolidGetOPTRESET(void);
void libcSolidSetOPTRESET(int32_t km_val);
void* libcSolidGetSUBOPTARG(void);
void libcSolidSetSUBOPTARG(void* km_val);
int32_t libcSolidIsalnum(int32_t c);
int32_t libcSolidIsalpha(int32_t c);
int32_t libcSolidIscntrl(int32_t c);
int32_t libcSolidIsdigit(int32_t c);
int32_t libcSolidIsgraph(int32_t c);
int32_t libcSolidIslower(int32_t c);
int32_t libcSolidIsprint(int32_t c);
int32_t libcSolidIspunct(int32_t c);
int32_t libcSolidIsspace(int32_t c);
int32_t libcSolidIsupper(int32_t c);
int32_t libcSolidIsxdigit(int32_t c);
int32_t libcSolidIsblank(int32_t c);
int32_t libcSolidTolower(int32_t c);
int32_t libcSolidToupper(int32_t c);
void* libcSolidGetStdioFile(int32_t fileno);
void libcSolidClearerr(void* arg1);
int32_t libcSolidFclose(void* arg1);
int32_t libcSolidFeof(void* arg1);
int32_t libcSolidFerror(void* arg1);
int32_t libcSolidFflush(void* arg1);
int32_t libcSolidFgetc(void* arg1);
char* libcSolidFgets(char* arg1, int32_t arg2, void* arg3);
void* libcSolidFopen(const char* arg1, const char* arg2);
int32_t libcSolidFprintf(void* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidFputc(int32_t arg1, void* arg2);
int32_t libcSolidFputs(const char* arg1, void* arg2);
uint64_t libcSolidFread(void* arg1, uint64_t arg2, uint64_t arg3, void* arg4);
void* libcSolidFreopen(const char* arg1, const char* arg2, void* arg3);
int32_t libcSolidFscanf(void* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidFseek(void* arg1, int64_t arg2, int32_t arg3);
int64_t libcSolidFtell(void* arg1);
uint64_t libcSolidFwrite(void* arg1, uint64_t arg2, uint64_t arg3, void* arg4);
int32_t libcSolidGetc(void* arg1);
int32_t libcSolidGetchar(void);
void libcSolidPerror(const char* arg1);
int32_t libcSolidPrintf(const char* arg1, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidPutc(int32_t arg1, void* arg2);
int32_t libcSolidPutchar(int32_t arg1);
int32_t libcSolidPuts(const char* arg1);
int32_t libcSolidRemove(const char* arg1);
void libcSolidRewind(void* arg1);
int32_t libcSolidScanf(const char* arg1, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void libcSolidSetbuf(void* arg1, char* arg2);
int32_t libcSolidSetvbuf(void* arg1, char* arg2, int32_t arg3, uint64_t arg4);
int32_t libcSolidSscanf(const char* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
void* libcSolidTmpfile(void);
int32_t libcSolidUngetc(int32_t arg1, void* arg2);
int32_t libcSolidVfprintf(void* arg1, const char* arg2, char* arg3);
int32_t libcSolidVprintf(const char* arg1, char* arg2);
char* libcSolidGets(char* arg1);
int32_t libcSolidSprintf(char* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
char* libcSolidTmpnam(const char* arg1);
int32_t libcSolidVsprintf(char* arg1, const char* arg2, char* arg3);
int32_t libcSolidRename(const char* arg1, const char* arg2);
int32_t libcSolidAsiprintf(void* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidFiprintf(void* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidFiscanf(void* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidIprintf(const char* arg1, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidIscanf(const char* arg1, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidSiprintf(char* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidSiscanf(char* arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidSniprintf(char* arg1, uint64_t arg2, const char* arg3, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidVasiprintf(void* arg1, const char* arg2, char* arg3);
int32_t libcSolidVfiprintf(void* arg1, const char* arg2, char* arg3);
int32_t libcSolidVfiscanf(void* arg1, const char* arg2, char* arg3);
int32_t libcSolidViprintf(const char* arg1, char* arg2);
int32_t libcSolidViscanf(const char* arg1, char* arg2);
int32_t libcSolidVsiprintf(char* arg1, const char* arg2, char* arg3);
int32_t libcSolidVsiscanf(const char* arg1, const char* arg2, char* arg3);
int32_t libcSolidVsniprintf(char* arg1, uint64_t arg2, const char* arg3, char* arg4);
int32_t libcSolidVdiprintf(int32_t arg1, const char* arg2, char* arg3);
int32_t libcSolidDiprintf(int32_t arg1, const char* arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidFgetpos(void* arg1, void* arg2);
int32_t libcSolidFsetpos(void* arg1, void* arg2);
void* libcSolidFdopen(int32_t arg1, const char* arg2);
int32_t libcSolidFileno(void* arg1);
void libcSolidFlockfile(void* arg1);
int32_t libcSolidFtrylockfile(void* arg1);
void libcSolidFunlockfile(void* arg1);
int32_t libcSolidGetcUnlocked(void* arg1);
int32_t libcSolidGetcharUnlocked(void);
int32_t libcSolidPutcUnlocked(int32_t arg1, void* arg2);
int32_t libcSolidPutcharUnlocked(int32_t arg1);
int32_t libcSolidSnprintf(char* arg1, uint64_t arg2, const char* arg3, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidVsnprintf(char* arg1, uint64_t arg2, const char* arg3, char* arg4);
int32_t libcSolidGetw(void* arg1);
int32_t libcSolidPutw(int32_t arg1, void* arg2);
char* libcSolidTempnam(const char* arg1, const char* arg2);
int32_t libcSolidFseeko(void* stream, int64_t offset, int32_t whence);
int64_t libcSolidFtello(void* stream);
double libcSolidAtof(const char* arg1);
double libcSolidStrtod(const char* arg1, void* arg2);
double libcSolidDrand48(void);
double libcSolidErand48(void* arg1);
float libcSolidStrtof(const char* arg1, void* arg2);
double libcSolidStrtold(const char* arg1, void* arg2);
double libcSolidStrtodL(const char* arg1, void* arg2, uint64_t arg3);
float libcSolidStrtofL(const char* arg1, void* arg2, uint64_t arg3);
double libcSolidStrtoldL(const char* arg1, void* arg2, uint64_t arg3);
void libcSolidExit(int32_t arg1);
void libcSolidAbort(void);
int32_t libcSolidAbs(int32_t arg1);
int32_t libcSolidAtexit(void* arg1);
int32_t libcSolidAtoi(const char* arg1);
int64_t libcSolidAtol(const char* arg1);
char* libcSolidItoa(int32_t arg1, char* arg2, int32_t arg3);
char* libcSolidLtoa(int64_t arg1, char* arg2, int32_t arg3);
char* libcSolidUltoa(uint64_t arg1, char* arg2, int32_t arg3);
void* libcSolidBsearch(void* arg1, void* arg2, uint64_t arg3, uint64_t arg4, void* arg5);
void* libcSolidCalloc(uint64_t arg1, uint64_t arg2);
void libcSolidDiv(int32_t arg1, int32_t arg2, void* km_ret);
void libcSolidFree(void* arg1);
char* libcSolidGetenv(const char* arg1);
int64_t libcSolidLabs(int64_t arg1);
void libcSolidLdiv(int64_t arg1, int64_t arg2, void* km_ret);
void* libcSolidMalloc(uint64_t arg1);
void libcSolidQsort(void* arg1, uint64_t arg2, uint64_t arg3, void* arg4);
int32_t libcSolidRand(void);
void* libcSolidRealloc(void* arg1, uint64_t arg2);
void libcSolidSrand(uint32_t arg1);
int64_t libcSolidStrtol(const char* arg1, void* arg2, int32_t arg3);
uint64_t libcSolidStrtoul(const char* arg1, void* arg2, int32_t arg3);
int32_t libcSolidMblen(const char* arg1, uint64_t arg2);
uint64_t libcSolidMbstowcs(void* arg1, const char* arg2, uint64_t arg3);
int32_t libcSolidWctomb(char* arg1, uint32_t arg2);
int32_t libcSolidMbtowc(void* arg1, const char* arg2, uint64_t arg3);
uint64_t libcSolidWcstombs(char* arg1, void* arg2, uint64_t arg3);
int32_t libcSolidRandR(void* arg1);
int64_t libcSolidJrand48(void* arg1);
void libcSolidLcong48(void* arg1);
int64_t libcSolidLrand48(void);
int64_t libcSolidMrand48(void);
int64_t libcSolidNrand48(void* arg1);
void* libcSolidSeed48(void* arg1);
void libcSolidSrand48(int64_t arg1);
int32_t libcSolidPutenv(char* arg1);
int64_t libcSolidA64l(const char* arg1);
char* libcSolidL64a(int64_t arg1);
int64_t libcSolidRandom(void);
char* libcSolidSetstate(char* arg1);
char* libcSolidInitstate(uint32_t arg1, char* arg2, uint64_t arg3);
void libcSolidSrandom(uint32_t arg1);
int32_t libcSolidMkostemp(char* arg1, int32_t arg2);
int32_t libcSolidMkostemps(char* arg1, int32_t arg2, int32_t arg3);
char* libcSolidMkdtemp(char* arg1);
int32_t libcSolidMkstemp(char* arg1);
char* libcSolidMktemp(char* arg1);
int64_t libcSolidAtoll(const char* arg1);
int64_t libcSolidLlabs(int64_t arg1);
void libcSolidLldiv(int64_t arg1, int64_t arg2, void* km_ret);
int64_t libcSolidStrtoll(const char* arg1, void* arg2, int32_t arg3);
uint64_t libcSolidStrtoull(const char* arg1, void* arg2, int32_t arg3);
void* libcSolidAlignedAlloc(uint64_t arg1, uint64_t arg2);
int32_t libcSolidAtQuickExit(void* arg1);
void libcSolidQuickExit(int32_t arg1);
int32_t libcSolidSetenv(const char* arg1, const char* arg2, int32_t arg3);
int32_t libcSolidUnsetenv(const char* arg1);
int32_t libcSolidHumanizeNumber(char* arg1, uint64_t arg2, int64_t arg3, const char* arg4, int32_t arg5, int32_t arg6);
int32_t libcSolidDehumanizeNumber(const char* arg1, void* arg2);
int32_t libcSolidGetenvR(const char* arg1, char* arg2, uint64_t arg3);
int32_t libcSolidHeapsort(void* arg1, uint64_t arg2, uint64_t arg3, void* arg4);
int32_t libcSolidMergesort(void* arg1, uint64_t arg2, uint64_t arg3, void* arg4);
int32_t libcSolidRadixsort(void* arg1, int32_t arg2, void* arg3, uint32_t arg4);
int32_t libcSolidSradixsort(void* arg1, int32_t arg2, void* arg3, uint32_t arg4);
const char* libcSolidGetprogname(void);
void libcSolidSetprogname(const char* arg1);
int64_t libcSolidQabs(int64_t arg1);
int64_t libcSolidStrtoq(const char* arg1, void* arg2, int32_t arg3);
uint64_t libcSolidStrtouq(const char* arg1, void* arg2, int32_t arg3);
int64_t libcSolidStrsuftoll(const char* arg1, const char* arg2, int64_t arg3, int64_t arg4);
int64_t libcSolidStrsuftollx(const char* arg1, const char* arg2, int64_t arg3, int64_t arg4, char* arg5, uint64_t arg6);
int32_t libcSolidL64aR(int64_t arg1, char* arg2, int32_t arg3);
void libcSolidQdiv(int64_t arg1, int64_t arg2, void* km_ret);
int64_t libcSolidStrtolL(const char* arg1, void* arg2, int32_t arg3, uint64_t arg4);
uint64_t libcSolidStrtoulL(const char* arg1, void* arg2, int32_t arg3, uint64_t arg4);
int64_t libcSolidStrtollL(const char* arg1, void* arg2, int32_t arg3, uint64_t arg4);
uint64_t libcSolidStrtoullL(const char* arg1, void* arg2, int32_t arg3, uint64_t arg4);
int64_t libcSolidStrtoqL(const char* arg1, void* arg2, int32_t arg3, uint64_t arg4);
uint64_t libcSolidStrtouqL(const char* arg1, void* arg2, int32_t arg3, uint64_t arg4);
uint64_t libcSolidMbCurMaxL(uint64_t arg1);
int32_t libcSolidMblenL(const char* arg1, uint64_t arg2, uint64_t arg3);
uint64_t libcSolidMbstowcsL(void* arg1, const char* arg2, uint64_t arg3, uint64_t arg4);
int32_t libcSolidWctombL(char* arg1, uint32_t arg2, uint64_t arg3);
int32_t libcSolidMbtowcL(void* arg1, const char* arg2, uint64_t arg3, uint64_t arg4);
uint64_t libcSolidWcstombsL(char* arg1, void* arg2, uint64_t arg3, uint64_t arg4);
void* libcSolidMemchr(void* arg1, int32_t arg2, uint64_t arg3);
int32_t libcSolidMemcmp(void* arg1, void* arg2, uint64_t arg3);
void* libcSolidMemcpy(void* arg1, void* arg2, uint64_t arg3);
void* libcSolidMemmove(void* arg1, void* arg2, uint64_t arg3);
void* libcSolidMemset(void* arg1, int32_t arg2, uint64_t arg3);
char* libcSolidStrcat(char* arg1, const char* arg2);
char* libcSolidStrchr(const char* arg1, int32_t arg2);
int32_t libcSolidStrcmp(const char* arg1, const char* arg2);
int32_t libcSolidStrcoll(const char* arg1, const char* arg2);
char* libcSolidStrcpy(char* arg1, const char* arg2);
uint64_t libcSolidStrcspn(const char* arg1, const char* arg2);
char* libcSolidStrerror(int32_t arg1);
uint64_t libcSolidStrlen(const char* arg1);
char* libcSolidStrncat(char* arg1, const char* arg2, uint64_t arg3);
int32_t libcSolidStrncmp(const char* arg1, const char* arg2, uint64_t arg3);
char* libcSolidStrncpy(char* arg1, const char* arg2, uint64_t arg3);
char* libcSolidStrpbrk(const char* arg1, const char* arg2);
char* libcSolidStrrchr(const char* arg1, int32_t arg2);
uint64_t libcSolidStrspn(const char* arg1, const char* arg2);
char* libcSolidStrstr(const char* arg1, const char* arg2);
char* libcSolidStrtok(char* arg1, const char* arg2);
char* libcSolidStrtokR(char* arg1, const char* arg2, void* arg3);
int32_t libcSolidStrerrorR(int32_t arg1, char* arg2, uint64_t arg3);
uint64_t libcSolidStrxfrm(char* arg1, const char* arg2, uint64_t arg3);
void* libcSolidMemccpy(void* arg1, void* arg2, int32_t arg3, uint64_t arg4);
char* libcSolidStrdup(const char* arg1);
char* libcSolidStpcpy(char* arg1, const char* arg2);
char* libcSolidStpncpy(char* arg1, const char* arg2, uint64_t arg3);
uint64_t libcSolidStrnlen(const char* arg1, uint64_t arg2);
void* libcSolidMemmem(void* arg1, uint64_t arg2, void* arg3, uint64_t arg4);
char* libcSolidStrcasestr(const char* arg1, const char* arg2);
uint64_t libcSolidStrlcat(char* arg1, const char* arg2, uint64_t arg3);
uint64_t libcSolidStrlcpy(char* arg1, const char* arg2, uint64_t arg3);
char* libcSolidStrsep(void* arg1, const char* arg2);
char* libcSolidStresep(void* arg1, const char* arg2, int32_t arg3);
char* libcSolidStrndup(const char* arg1, uint64_t arg2);
void* libcSolidMemrchr(void* arg1, int32_t arg2, uint64_t arg3);
void* libcSolidExplicitMemset(void* arg1, int32_t arg2, uint64_t arg3);
int32_t libcSolidConsttimeMemequal(void* arg1, void* arg2, uint64_t arg3);
int32_t libcSolidStrcollL(const char* arg1, const char* arg2, uint64_t arg3);
uint64_t libcSolidStrxfrmL(char* arg1, const char* arg2, uint64_t arg3, uint64_t arg4);
char* libcSolidStrerrorL(int32_t arg1, uint64_t arg2);
int32_t libcSolidBcmp(void* arg1, void* arg2, uint64_t arg3);
void libcSolidBcopy(void* arg1, void* arg2, uint64_t arg3);
void libcSolidBzero(void* arg1, uint64_t arg2);
int32_t libcSolidFfs(int32_t arg1);
uint32_t libcSolidPopcount(uint32_t arg1);
uint32_t libcSolidPopcountl(uint64_t arg1);
uint32_t libcSolidPopcountll(uint64_t arg1);
uint32_t libcSolidPopcount32(uint32_t arg1);
uint32_t libcSolidPopcount64(uint64_t arg1);
char* libcSolidRindex(const char* arg1, int32_t arg2);
int32_t libcSolidStrcasecmp(const char* arg1, const char* arg2);
int32_t libcSolidStrncasecmp(const char* arg1, const char* arg2, uint64_t arg3);
uint64_t libcSolidSignal(int32_t arg1, uint64_t arg2);
int32_t libcSolidRaise(int32_t arg1);
char* libcSolidAsctime(void* arg1);
uint32_t libcSolidClock(void);
char* libcSolidCtime(void* arg1);
double libcSolidDifftime(int64_t arg1, int64_t arg2);
void* libcSolidGmtime(void* arg1);
void* libcSolidLocaltime(void* arg1);
int64_t libcSolidTime(void* arg1);
int64_t libcSolidMktime(void* arg1);
uint64_t libcSolidStrftime(char* arg1, uint64_t arg2, const char* arg3, void* arg4);
int32_t libcSolidUtime(const char* arg1, void* arg2);
char* libcSolidAsctimeR(void* arg1, char* arg2);
char* libcSolidCtimeR(void* arg1, char* arg2);
void* libcSolidGmtimeR(void* arg1, void* arg2);
void* libcSolidLocaltimeR(void* arg1, void* arg2);
int32_t libcSolidStat(const char* arg1, void* arg2);
int32_t libcSolidLstat(const char* arg1, void* arg2);
int32_t libcSolidFstat(int32_t arg1, void* arg2);
int32_t libcSolidChmod(const char* arg1, uint32_t arg2);
int32_t libcSolidMkdir(const char* arg1, uint32_t arg2);
int32_t libcSolidOpen(const char* arg1, int32_t arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidCreat(const char* arg1, int32_t arg2);
int32_t libcSolidClose(int32_t arg1);
int32_t libcSolidRead(int32_t arg1, void* arg2, int32_t arg3);
int32_t libcSolidWrite(int32_t arg1, void* arg2, int32_t arg3);
int32_t libcSolidUnlink(const char* arg1);
int64_t libcSolidTell(int32_t arg1);
int32_t libcSolidDup(int32_t arg1);
int32_t libcSolidDup2(int32_t arg1, int32_t arg2);
int32_t libcSolidAccess(const char* arg1, int32_t arg2);
int32_t libcSolidRmdir(const char* arg1);
int32_t libcSolidChdir(const char* arg1);
char* libcSolidGetwd(char* arg1);
char* libcSolidGetcwd(char* arg1, uint64_t arg2);
int32_t libcSolidGetopt(int32_t arg1, void* arg2, const char* arg3);
int32_t libcSolidGetsubopt(void* arg1, void* arg2, void* arg3);
int32_t libcSolidFcntl(int32_t arg1, int32_t arg2, int32_t km_vac, int64_t km_va0, int64_t km_va1, int64_t km_va2, int64_t km_va3);
int32_t libcSolidGetpid(void);
uint32_t libcSolidSleep(uint32_t arg1);
int32_t libcSolidUsleep(uint32_t arg1);
void* libcSolidLocaleconv(void);
char* libcSolidSetlocale(int32_t arg1, const char* arg2);
uint64_t libcSolidDuplocale(uint64_t arg1);
void libcSolidFreelocale(uint64_t arg1);
void* libcSolidLocaleconvL(uint64_t arg1);
uint64_t libcSolidNewlocale(int32_t arg1, const char* arg2, uint64_t arg3);
char* libcSolidNlLanginfo(int64_t item);
char* libcSolidNlLanginfoL(int64_t item, uint64_t locale);
void* libcSolidMemalign(uint64_t align, uint64_t size);
int64_t libcSolidLseek(int32_t arg1, int64_t arg2, int32_t arg3);

#ifdef __cplusplus
}
#endif

#endif /* LIBC_SOLID_SOLID_WRAPPER_H */
