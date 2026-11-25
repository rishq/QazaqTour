package io.netty.util.internal.shaded.org.jctools.util;

import defpackage.fbu;
import defpackage.k530;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class UnsafeLongArrayAccess {
    public static final long LONG_ARRAY_BASE;
    public static final int LONG_ELEMENT_SHIFT;

    static {
        Unsafe unsafe = UnsafeAccess.UNSAFE;
        int iArrayIndexScale = unsafe.arrayIndexScale(long[].class);
        if (8 != iArrayIndexScale) {
            k530.f(fbu.f(iArrayIndexScale, "Unknown pointer size: "));
        } else {
            LONG_ELEMENT_SHIFT = 3;
            LONG_ARRAY_BASE = unsafe.arrayBaseOffset(long[].class);
        }
    }

    public static long[] allocateLongArray(int i) {
        return new long[i];
    }

    public static long calcCircularLongElementOffset(long j, long j2) {
        return LONG_ARRAY_BASE + ((j & j2) << LONG_ELEMENT_SHIFT);
    }

    public static long calcLongElementOffset(long j) {
        return LONG_ARRAY_BASE + (j << LONG_ELEMENT_SHIFT);
    }

    public static long lpLongElement(long[] jArr, long j) {
        return UnsafeAccess.UNSAFE.getLong(jArr, j);
    }

    public static long lvLongElement(long[] jArr, long j) {
        return UnsafeAccess.UNSAFE.getLongVolatile(jArr, j);
    }

    public static void soLongElement(long[] jArr, long j, long j2) {
        UnsafeAccess.UNSAFE.putOrderedLong(jArr, j, j2);
    }

    public static void spLongElement(long[] jArr, long j, long j2) {
        UnsafeAccess.UNSAFE.putLong(jArr, j, j2);
    }
}
