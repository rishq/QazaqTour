package com.google.android.filament.utils;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.e610;
import defpackage.f610;
import defpackage.t610;
import defpackage.u610;
import io.ktor.utils.io.ByteChannelKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\u0006¢\u0006\u0004\b\u0005\u0010\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\t\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\b¢\u0006\u0004\b\u0005\u0010\t\u001a\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u001d\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0015\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u0015\u0010\u0017\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\f\u001a\u0015\u0010\u0019\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\f\u001a\u0015\u0010\u001b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\f\u001a\u0015\u0010\u001d\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\f\u001a\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0007\u001a\u0017\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0018\u0010&\u001a\u00020%2\u0006\u0010\n\u001a\u00020%H\u0082\b¢\u0006\u0004\b&\u0010'\u001a \u0010&\u001a\u00020%2\u0006\u0010\n\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%H\u0082\b¢\u0006\u0004\b&\u0010(\u001a7\u00101\u001a\u00020\u00022\u0006\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020%H\u0002¢\u0006\u0004\b/\u00100\"\u0014\u00102\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00104\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00103\"\u0014\u00105\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00103\"\u0014\u00106\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00103\"\u0014\u00107\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00103\"\u0014\u00108\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00103\"\u0014\u00109\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00103\"\u0014\u0010:\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u00103\"\u0014\u0010;\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u00103\"\u0014\u0010<\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u00103\"\u0014\u0010=\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u00103\"\u0014\u0010>\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u00103\"\u0014\u0010?\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u00103\"\u0014\u0010@\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u00103\"\u0014\u0010A\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\bA\u00103\"\u0014\u0010B\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u00103\"\u0014\u0010C\u001a\u00020%8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u00103\"\u0014\u0010D\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E\"\u0015\u0010!\u001a\u00020\u0002*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bF\u0010\u0004\"\u0015\u0010!\u001a\u00020\u0002*\u00020\u00068F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007¨\u0006G"}, d2 = {"", "value", "Lcom/google/android/filament/utils/Half;", "Half", "(D)S", "toHalf", "", "(F)S", "", "(Ljava/lang/String;)S", "x", "sqrt-FqSqZzs", "(S)S", "sqrt", "abs-FqSqZzs", "abs", "y", "min-IX2I5L0", "(SS)S", "min", "max-IX2I5L0", "max", "round-FqSqZzs", "round", "floor-FqSqZzs", "floor", "ceil-FqSqZzs", "ceil", "truncate-FqSqZzs", "truncate", "f", "Lu610;", "floatToHalf", "h", "halfToShort-xj2QHRw", "(S)F", "halfToShort", "", "quiet", "(I)I", "(II)I", "sign", "e", "Lf610;", "m", "s", "fraction", "fixedToHalf-yOCu0fQ", "(IIIII)S", "fixedToHalf", "FP16_SIGN_SHIFT", "I", "FP16_SIGN_MASK", "FP16_EXPONENT_SHIFT", "FP16_EXPONENT_MASK", "FP16_SIGNIFICAND_MASK", "FP16_EXPONENT_BIAS", "FP16_ABS", "FP16_EXPONENT_MAX", "FP16_NAN", "FP16_QUIET_NAN", "FP32_SIGN_SHIFT", "FP32_EXPONENT_SHIFT", "FP32_EXPONENT_MASK", "FP32_SIGNIFICAND_MASK", "FP32_EXPONENT_BIAS", "FP32_QNAN_MASK", "FP32_DENORMAL_MAGIC", "FP32_DENORMAL_FLOAT", "F", "getH", "filament-utils-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class HalfKt {
    private static final int FP16_ABS = 32767;
    private static final int FP16_EXPONENT_BIAS = 15;
    private static final int FP16_EXPONENT_MASK = 31;
    private static final int FP16_EXPONENT_MAX = 31744;
    private static final int FP16_EXPONENT_SHIFT = 10;
    private static final int FP16_NAN = 32256;
    private static final int FP16_QUIET_NAN = 32767;
    private static final int FP16_SIGNIFICAND_MASK = 1023;
    private static final int FP16_SIGN_MASK = 32768;
    private static final int FP16_SIGN_SHIFT = 15;
    private static final int FP32_EXPONENT_BIAS = 127;
    private static final int FP32_EXPONENT_MASK = 255;
    private static final int FP32_EXPONENT_SHIFT = 23;
    private static final int FP32_QNAN_MASK = 4194304;
    private static final int FP32_SIGNIFICAND_MASK = 8388607;
    private static final int FP32_SIGN_SHIFT = 31;
    private static final int FP32_DENORMAL_MAGIC = 1056964608;
    private static final float FP32_DENORMAL_FLOAT = Float.intBitsToFloat(FP32_DENORMAL_MAGIC);

    public static final short Half(String str) {
        str.getClass();
        return Half.m91constructorimpl(floatToHalf(Float.parseFloat(str)));
    }

    /* JADX INFO: renamed from: abs-FqSqZzs, reason: not valid java name */
    public static final short m249absFqSqZzs(short s) {
        return Half.m96getAbsoluteValueSjiOe_E(s);
    }

    /* JADX INFO: renamed from: ceil-FqSqZzs, reason: not valid java name */
    public static final short m252ceilFqSqZzs(short s) {
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i = iM116toBitsimpl & 32767;
        if (i < 15360) {
            iM116toBitsimpl = ((-((~(iM116toBitsimpl >> 15)) & (i == 0 ? 0 : 1))) & 15360) | (FP16_SIGN_MASK & iM116toBitsimpl);
        } else if (i < 25600) {
            int i2 = (1 << (25 - (i >> 10))) - 1;
            iM116toBitsimpl = (iM116toBitsimpl + (i2 & ((iM116toBitsimpl >> 15) - 1))) & (~i2);
        } else if (i > FP16_EXPONENT_MAX) {
            iM116toBitsimpl |= 512;
        }
        t610 t610Var = u610.c;
        return Half.m91constructorimpl((short) iM116toBitsimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x0018 A[PHI: r3 r4
  0x0018: PHI (r3v7 int) = (r3v2 int), (r3v8 int) binds: [B:9:0x002f, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
  0x0018: PHI (r4v9 int) = (r4v5 int), (r4v11 int) binds: [B:9:0x002f, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: fixedToHalf-yOCu0fQ, reason: not valid java name */
    public static final short m253fixedToHalfyOCu0fQ(int i, int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8 = 0;
        if (i2 < 0) {
            e610 e610Var = f610.c;
            i6 = i + (i3 >>> ((i5 - 10) - i2));
            int i9 = (i5 - 11) - i2;
            i7 = (i3 >>> i9) & 1;
            if ((i3 & ((1 << i9) - 1)) != 0) {
                i8 = 1;
            }
        } else {
            e610 e610Var2 = f610.c;
            i6 = i + (i2 << 10) + (i3 >>> (i5 - 10));
            int i10 = i5 - 11;
            i7 = (i3 >>> i10) & 1;
            if ((i3 & ((1 << i10) - 1)) != 0) {
                i8 = 1;
            }
        }
        short s = (short) (i6 + (i7 & (i4 | i8 | i6)));
        t610 t610Var = u610.c;
        return Half.m91constructorimpl(s);
    }

    private static final short floatToHalf(float f) {
        int iFloatToIntBits = Float.floatToIntBits(f);
        int i = iFloatToIntBits >>> 31;
        int i2 = (iFloatToIntBits >>> 23) & FP32_EXPONENT_MASK;
        int i3 = FP32_SIGNIFICAND_MASK & iFloatToIntBits;
        int i4 = 31;
        int i5 = 0;
        if (i2 != FP32_EXPONENT_MASK) {
            int i6 = i2 - 112;
            if (i6 >= 31) {
                i4 = 49;
            } else if (i6 > 0) {
                i5 = i3 >> 13;
                if ((iFloatToIntBits & 4096) != 0) {
                    short s = (short) ((((i6 << 10) | i5) + 1) | (i << 15));
                    t610 t610Var = u610.c;
                    return s;
                }
                i4 = i6;
            } else if (i6 >= -10) {
                int i7 = (8388608 | i3) >> (1 - i6);
                if ((i7 & 4096) != 0) {
                    i7 += 8192;
                }
                i4 = 0;
                i5 = i7 >> 13;
            } else {
                i4 = 0;
            }
        } else if (i3 != 0) {
            i5 = 512;
        }
        short s2 = (short) ((i << 15) | (i4 << 10) | i5);
        t610 t610Var2 = u610.c;
        return s2;
    }

    /* JADX INFO: renamed from: floor-FqSqZzs, reason: not valid java name */
    public static final short m254floorFqSqZzs(short s) {
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i = iM116toBitsimpl & 32767;
        if (i < 15360) {
            iM116toBitsimpl = ((iM116toBitsimpl > FP16_SIGN_MASK ? 65535 : 0) & 15360) | (iM116toBitsimpl & FP16_SIGN_MASK);
        } else if (i < 25600) {
            int i2 = (1 << (25 - (i >> 10))) - 1;
            iM116toBitsimpl = (iM116toBitsimpl + ((-(iM116toBitsimpl >> 15)) & i2)) & (~i2);
        } else if (i > FP16_EXPONENT_MAX) {
            iM116toBitsimpl |= 512;
        }
        t610 t610Var = u610.c;
        return Half.m91constructorimpl((short) iM116toBitsimpl);
    }

    public static final short getH(double d) {
        return Half.m91constructorimpl(floatToHalf((float) d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: halfToShort-xj2QHRw, reason: not valid java name */
    public static final float m255halfToShortxj2QHRw(short s) {
        int i;
        int i2;
        int i3;
        int i4 = FP16_SIGN_MASK & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = FP32_EXPONENT_MASK;
                if (i7 != 0) {
                    i7 |= FP32_QNAN_MASK;
                }
            } else {
                i = i5 + SyslogConstants.LOG_ALERT;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + FP32_DENORMAL_MAGIC) - FP32_DENORMAL_FLOAT;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[RETURN] */
    /* JADX INFO: renamed from: max-IX2I5L0, reason: not valid java name */
    public static final short m256maxIX2I5L0(short s, short s2) {
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i = iM116toBitsimpl & 32767;
        if (i > FP16_EXPONENT_MAX) {
            return Half.Companion.m138getNaNSjiOe_E();
        }
        int iM116toBitsimpl2 = Half.m116toBitsimpl(s2);
        int i2 = iM116toBitsimpl2 & 32767;
        if (i2 > FP16_EXPONENT_MAX) {
            return Half.Companion.m138getNaNSjiOe_E();
        }
        if (i == 0 && i2 == 0) {
            if ((iM116toBitsimpl & FP16_SIGN_MASK) != 0) {
                return s2;
            }
            return s;
        }
        int i3 = iM116toBitsimpl & FP16_SIGN_MASK;
        int i4 = iM116toBitsimpl & 65535;
        if (i3 != 0) {
            i4 = FP16_SIGN_MASK - i4;
        }
        if (i4 > ((iM116toBitsimpl2 & FP16_SIGN_MASK) != 0 ? FP16_SIGN_MASK - (iM116toBitsimpl2 & 65535) : iM116toBitsimpl2 & 65535)) {
            return s;
        }
        return s2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[RETURN] */
    /* JADX INFO: renamed from: min-IX2I5L0, reason: not valid java name */
    public static final short m257minIX2I5L0(short s, short s2) {
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i = iM116toBitsimpl & 32767;
        if (i > FP16_EXPONENT_MAX) {
            return Half.Companion.m138getNaNSjiOe_E();
        }
        int iM116toBitsimpl2 = Half.m116toBitsimpl(s2);
        int i2 = iM116toBitsimpl2 & 32767;
        if (i2 > FP16_EXPONENT_MAX) {
            return Half.Companion.m138getNaNSjiOe_E();
        }
        if (i == 0 && i2 == 0) {
            if ((iM116toBitsimpl & FP16_SIGN_MASK) != 0) {
                return s;
            }
            return s2;
        }
        int i3 = iM116toBitsimpl & FP16_SIGN_MASK;
        int i4 = iM116toBitsimpl & 65535;
        if (i3 != 0) {
            i4 = FP16_SIGN_MASK - i4;
        }
        if (i4 < ((iM116toBitsimpl2 & FP16_SIGN_MASK) != 0 ? FP16_SIGN_MASK - (iM116toBitsimpl2 & 65535) : iM116toBitsimpl2 & 65535)) {
            return s;
        }
        return s2;
    }

    private static final int quiet(int i, int i2) {
        if ((i & 32767) <= FP16_EXPONENT_MAX) {
            i = i2;
        }
        return i | 512;
    }

    /* JADX INFO: renamed from: round-FqSqZzs, reason: not valid java name */
    public static final short m258roundFqSqZzs(short s) {
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i = iM116toBitsimpl & 32767;
        if (i < 15360) {
            iM116toBitsimpl = (iM116toBitsimpl & FP16_SIGN_MASK) | ((i >= 14336 ? 65535 : 0) & 15360);
        } else if (i < 25600) {
            int i2 = i >> 10;
            iM116toBitsimpl = (iM116toBitsimpl + (1 << (24 - i2))) & (~((1 << (25 - i2)) - 1));
        } else if (i > FP16_EXPONENT_MAX) {
            iM116toBitsimpl |= 512;
        }
        t610 t610Var = u610.c;
        return Half.m91constructorimpl((short) iM116toBitsimpl);
    }

    /* JADX INFO: renamed from: sqrt-FqSqZzs, reason: not valid java name */
    public static final short m259sqrtFqSqZzs(short s) {
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i = iM116toBitsimpl & 32767;
        if (i == 0 || i >= FP16_EXPONENT_MAX) {
            if (i > FP16_EXPONENT_MAX) {
                iM116toBitsimpl |= 512;
            } else if (iM116toBitsimpl > FP16_SIGN_MASK) {
                iM116toBitsimpl = 32767;
            }
            t610 t610Var = u610.c;
            return Half.m91constructorimpl((short) iM116toBitsimpl);
        }
        int i2 = 15;
        while (i < 1024) {
            i <<= 1;
            i2--;
        }
        int i3 = 1024 | (i & FP16_SIGNIFICAND_MASK);
        e610 e610Var = f610.c;
        int i4 = i2 + (i >> 10);
        int i5 = i4 & 1;
        int i6 = (i3 << 10) << i5;
        int i7 = (i4 - i5) / 2;
        int i8 = 0;
        for (int i9 = ByteChannelKt.CHANNEL_MAX_SIZE; i9 != 0; i9 >>>= 2) {
            int i10 = i8 + i9;
            if (Integer.compareUnsigned(i6, i10) < 0) {
                i8 >>>= 1;
            } else {
                i6 -= i10;
                i8 = (i8 >>> 1) + i9;
            }
        }
        int i11 = (i7 << 10) + (i8 & FP16_SIGNIFICAND_MASK);
        short s2 = (short) (i11 + (((i6 != 0 ? 1 : 0) | i11) & (Integer.compareUnsigned(i6, i8) > 0 ? 1 : 0)));
        t610 t610Var2 = u610.c;
        return Half.m91constructorimpl(s2);
    }

    public static final short toHalf(String str) {
        str.getClass();
        return Half.m91constructorimpl(floatToHalf(Float.parseFloat(str)));
    }

    /* JADX INFO: renamed from: truncate-FqSqZzs, reason: not valid java name */
    public static final short m260truncateFqSqZzs(short s) {
        int i;
        int iM116toBitsimpl = Half.m116toBitsimpl(s);
        int i2 = iM116toBitsimpl & 32767;
        if (i2 >= 15360) {
            if (i2 < 25600) {
                i = ~((1 << (25 - (i2 >> 10))) - 1);
            } else if (i2 > FP16_EXPONENT_MAX) {
                iM116toBitsimpl |= 512;
            }
            t610 t610Var = u610.c;
            return Half.m91constructorimpl((short) iM116toBitsimpl);
        }
        i = FP16_SIGN_MASK;
        iM116toBitsimpl &= i;
        t610 t610Var2 = u610.c;
        return Half.m91constructorimpl((short) iM116toBitsimpl);
    }

    public static final short getH(float f) {
        return Half.m91constructorimpl(floatToHalf(f));
    }

    private static final int quiet(int i) {
        return i | 512;
    }

    public static final short Half(float f) {
        return Half.m91constructorimpl(floatToHalf(f));
    }

    public static final short toHalf(float f) {
        return Half.m91constructorimpl(floatToHalf(f));
    }

    public static final short Half(double d) {
        return Half.m91constructorimpl(floatToHalf((float) d));
    }

    public static final short toHalf(double d) {
        return Half.m91constructorimpl(floatToHalf((float) d));
    }
}
