package io.netty.util.internal.shaded.org.jctools.util;

import ch.qos.logback.core.CoreConstants;
import defpackage.bwm;
import defpackage.k530;
import defpackage.u;
import defpackage.yll;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class RangeUtil {
    public static int checkGreaterThanOrEqual(int i, int i2, String str) {
        if (i >= i2) {
            return i;
        }
        throw new IllegalArgumentException(str + ": " + i + " (expected: >= " + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public static int checkLessThan(int i, int i2, String str) {
        if (i < i2) {
            return i;
        }
        throw new IllegalArgumentException(str + ": " + i + " (expected: < " + i2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public static int checkLessThanOrEqual(int i, long j, String str) {
        if (i <= j) {
            return i;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": ");
        sb.append(i);
        sb.append(" (expected: <= ");
        k530.l(u.n(sb, j, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        return 0;
    }

    public static long checkPositive(long j, String str) {
        if (j > 0) {
            return j;
        }
        yll.m(str, ": ", j, " (expected: > 0)");
        return 0L;
    }

    public static int checkPositiveOrZero(int i, String str) {
        if (i >= 0) {
            return i;
        }
        bwm.k(str, ": ", i, " (expected: >= 0)");
        return 0;
    }
}
