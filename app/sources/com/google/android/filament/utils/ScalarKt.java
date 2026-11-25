package com.google.android.filament.utils;

import defpackage.t610;
import defpackage.u610;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a!\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0086\b\u001a(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\b\u001a\u0018\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0086\b\u001a(\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0086\b¢\u0006\u0004\b\u001b\u0010\u0014\u001a\u0011\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0086\b\u001a\u0011\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0086\b\u001a\u0011\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0086\b\u001a\u0011\u0010 \u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0086\b\u001a\u0018\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0086\b¢\u0006\u0004\b!\u0010\u0017\u001a\u0019\u0010\"\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u0001H\u0086\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\"\u0013\u0010\r\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000b¨\u0006$"}, d2 = {"FPI", "", "HALF_PI", "TWO_PI", "FOUR_PI", "INV_PI", "INV_TWO_PI", "INV_FOUR_PI", "HALF_ONE", "Lcom/google/android/filament/utils/Half;", "getHALF_ONE", "()S", "S", "HALF_TWO", "getHALF_TWO", "clamp", "x", "min", "max", "clamp-rDq7ZDw", "(SSS)S", "saturate", "saturate-FqSqZzs", "(S)S", "mix", "a", "b", "mix-rDq7ZDw", "degrees", "v", "radians", "fract", "sqr", "sqr-FqSqZzs", "pow", "y", "filament-utils-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ScalarKt {
    public static final float FOUR_PI = 12.566371f;
    public static final float FPI = 3.1415927f;
    private static final short HALF_ONE;
    public static final float HALF_PI = 1.5707964f;
    private static final short HALF_TWO;
    public static final float INV_FOUR_PI = 0.07957747f;
    public static final float INV_PI = 0.31830987f;
    public static final float INV_TWO_PI = 0.15915494f;
    public static final float TWO_PI = 6.2831855f;

    static {
        t610 t610Var = u610.c;
        HALF_ONE = Half.m91constructorimpl((short) 15360);
        HALF_TWO = Half.m91constructorimpl((short) 16384);
    }

    public static final float clamp(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    /* JADX INFO: renamed from: clamp-rDq7ZDw, reason: not valid java name */
    public static final short m261clamprDq7ZDw(short s, short s2, short s3) {
        if (Half.m90compareToFqSqZzs(s, s2) < 0) {
            return s2;
        }
        return Half.m90compareToFqSqZzs(s, s3) > 0 ? s3 : s;
    }

    public static final float degrees(float f) {
        return f * 57.295776f;
    }

    public static final float fract(float f) {
        return f % 1.0f;
    }

    public static final short getHALF_ONE() {
        return HALF_ONE;
    }

    public static final short getHALF_TWO() {
        return HALF_TWO;
    }

    public static final float mix(float f, float f2, float f3) {
        return (f2 * f3) + ((1.0f - f3) * f);
    }

    /* JADX INFO: renamed from: mix-rDq7ZDw, reason: not valid java name */
    public static final short m262mixrDq7ZDw(short s, short s2, short s3) {
        return Half.m112plus5SPjhV8(Half.m115times5SPjhV8(s, Half.m108minus5SPjhV8(getHALF_ONE(), s3)), Half.m115times5SPjhV8(s2, s3));
    }

    public static final float pow(float f, float f2) {
        return (float) Math.pow(f, f2);
    }

    public static final float radians(float f) {
        return f * 0.017453292f;
    }

    public static final float saturate(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    /* JADX INFO: renamed from: saturate-FqSqZzs, reason: not valid java name */
    public static final short m263saturateFqSqZzs(short s) {
        short sM140getPOSITIVE_ZEROSjiOe_E = Half.INSTANCE.m140getPOSITIVE_ZEROSjiOe_E();
        short half_one = getHALF_ONE();
        if (Half.m90compareToFqSqZzs(s, sM140getPOSITIVE_ZEROSjiOe_E) < 0) {
            return sM140getPOSITIVE_ZEROSjiOe_E;
        }
        return Half.m90compareToFqSqZzs(s, half_one) > 0 ? half_one : s;
    }

    public static final float sqr(float f) {
        return f * f;
    }

    /* JADX INFO: renamed from: sqr-FqSqZzs, reason: not valid java name */
    public static final short m264sqrFqSqZzs(short s) {
        return Half.m115times5SPjhV8(s, s);
    }
}
