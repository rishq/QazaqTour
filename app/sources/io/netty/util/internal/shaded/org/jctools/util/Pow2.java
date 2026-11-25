package io.netty.util.internal.shaded.org.jctools.util;

import defpackage.d6e;
import defpackage.fbu;
import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class Pow2 {
    public static final int MAX_POW2 = 1073741824;

    public static long align(long j, int i) {
        if (isPowerOfTwo(i)) {
            int i2 = i - 1;
            return (j + ((long) i2)) & ((long) (~i2));
        }
        k530.l(fbu.f(i, "alignment must be a power of 2:"));
        return 0L;
    }

    public static boolean isPowerOfTwo(int i) {
        return (i & (i + (-1))) == 0;
    }

    public static int roundToPowerOfTwo(int i) {
        if (i > 1073741824) {
            k530.l(d6e.h(i, "There is no larger power of 2 int for value:", " since it exceeds 2^31."));
            return 0;
        }
        if (i >= 0) {
            return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
        }
        k530.l(d6e.h(i, "Given value:", ". Expecting value >= 0."));
        return 0;
    }
}
