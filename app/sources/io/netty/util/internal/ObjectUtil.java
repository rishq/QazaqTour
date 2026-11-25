package io.netty.util.internal;

import defpackage.bwm;
import defpackage.d6e;
import defpackage.hza;
import defpackage.k530;
import defpackage.yll;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ObjectUtil {
    private static final double DOUBLE_ZERO = 0.0d;
    private static final float FLOAT_ZERO = 0.0f;
    private static final int INT_ZERO = 0;
    private static final long LONG_ZERO = 0;

    private ObjectUtil() {
    }

    public static int checkInRange(int i, int i2, int i3, String str) {
        if (i >= i2 && i <= i3) {
            return i;
        }
        throw new IllegalArgumentException(str + ": " + i + " (expected: " + i2 + "-" + i3 + ")");
    }

    public static <T extends Collection<?>> T checkNonEmpty(T t, String str) {
        if (!((Collection) checkNotNull(t, str)).isEmpty()) {
            return t;
        }
        k530.l(d6e.B("Param '", str, "' must not be empty"));
        return null;
    }

    public static String checkNonEmptyAfterTrim(String str, String str2) {
        return checkNonEmpty(((String) checkNotNull(str, str2)).trim(), str2);
    }

    public static <T> T checkNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        k530.j(str);
        return null;
    }

    public static <T> T checkNotNullArrayParam(T t, int i, String str) throws IllegalArgumentException {
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("Array index " + i + " of parameter '" + str + "' must not be null");
    }

    public static <T> T checkNotNullWithIAE(T t, String str) throws IllegalArgumentException {
        if (t != null) {
            return t;
        }
        k530.l(d6e.B("Param '", str, "' must not be null"));
        return null;
    }

    public static double checkPositive(double d, String str) {
        if (d > 0.0d) {
            return d;
        }
        throw new IllegalArgumentException(str + " : " + d + " (expected: > 0)");
    }

    public static double checkPositiveOrZero(double d, String str) {
        if (d >= 0.0d) {
            return d;
        }
        throw new IllegalArgumentException(str + " : " + d + " (expected: >= 0)");
    }

    public static <T> T[] deepCheckNotNull(String str, T... tArr) {
        if (tArr == null) {
            k530.j(str);
            return null;
        }
        for (T t : tArr) {
            if (t == null) {
                k530.j(str);
                return null;
            }
        }
        return tArr;
    }

    public static int intValue(Integer num, int i) {
        return num != null ? num.intValue() : i;
    }

    public static long longValue(Long l, long j) {
        return l != null ? l.longValue() : j;
    }

    public static byte[] checkNonEmpty(byte[] bArr, String str) {
        if (((byte[]) checkNotNull(bArr, str)).length != 0) {
            return bArr;
        }
        k530.l(d6e.B("Param '", str, "' must not be empty"));
        return null;
    }

    public static char[] checkNonEmpty(char[] cArr, String str) {
        if (((char[]) checkNotNull(cArr, str)).length != 0) {
            return cArr;
        }
        k530.l(d6e.B("Param '", str, "' must not be empty"));
        return null;
    }

    public static <T> T[] checkNonEmpty(T[] tArr, String str) {
        if (((Object[]) checkNotNull(tArr, str)).length != 0) {
            return tArr;
        }
        k530.l(d6e.B("Param '", str, "' must not be empty"));
        return null;
    }

    public static String checkNonEmpty(String str, String str2) {
        if (!((String) checkNotNull(str, str2)).isEmpty()) {
            return str;
        }
        k530.l(d6e.B("Param '", str2, "' must not be empty"));
        return null;
    }

    public static long checkPositive(long j, String str) {
        if (j > 0) {
            return j;
        }
        yll.m(str, " : ", j, " (expected: > 0)");
        return 0L;
    }

    public static long checkPositiveOrZero(long j, String str) {
        if (j >= 0) {
            return j;
        }
        yll.m(str, " : ", j, " (expected: >= 0)");
        return 0L;
    }

    public static int checkPositive(int i, String str) {
        if (i > 0) {
            return i;
        }
        bwm.k(str, " : ", i, " (expected: > 0)");
        return 0;
    }

    public static int checkPositiveOrZero(int i, String str) {
        if (i >= 0) {
            return i;
        }
        bwm.k(str, " : ", i, " (expected: >= 0)");
        return 0;
    }

    public static float checkPositive(float f, String str) {
        if (f > 0.0f) {
            return f;
        }
        throw new IllegalArgumentException(str + " : " + f + " (expected: > 0)");
    }

    public static float checkPositiveOrZero(float f, String str) {
        if (f >= 0.0f) {
            return f;
        }
        throw new IllegalArgumentException(str + " : " + f + " (expected: >= 0)");
    }

    public static <K, V, T extends Map<K, V>> T checkNonEmpty(T t, String str) {
        if (!((Map) checkNotNull(t, str)).isEmpty()) {
            return t;
        }
        k530.l(d6e.B("Param '", str, "' must not be empty"));
        return null;
    }

    public static CharSequence checkNonEmpty(CharSequence charSequence, String str) {
        if (((CharSequence) checkNotNull(charSequence, str)).length() != 0) {
            return charSequence;
        }
        k530.l(d6e.B("Param '", str, "' must not be empty"));
        return null;
    }

    public static long checkInRange(long j, long j2, long j3, String str) {
        if (j >= j2 && j <= j3) {
            return j;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": ");
        sb.append(j);
        sb.append(" (expected: ");
        sb.append(j2);
        k530.l(hza.c(j3, "-", ")", sb));
        return 0L;
    }
}
