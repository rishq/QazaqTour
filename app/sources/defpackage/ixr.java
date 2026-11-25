package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.ranges.IntRange;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ixr extends hxr {
    public static int a(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static double b(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        StringBuilder sbT = rr4.t("Cannot coerce value to an empty range: maximum ", d3, " is less than minimum ");
        sbT.append(d2);
        sbT.append(CoreConstants.DOT);
        throw new IllegalArgumentException(sbT.toString());
    }

    public static float c(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + CoreConstants.DOT);
    }

    public static int d(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + CoreConstants.DOT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int e(int i, IntRange intRange) {
        intRange.getClass();
        int i2 = intRange.c;
        int i3 = intRange.b;
        if (intRange instanceof pr4) {
            return ((Number) h(Integer.valueOf(i), (pr4) intRange)).intValue();
        }
        if (intRange.isEmpty()) {
            bwm.i(46, "Cannot coerce value to an empty range: ", intRange);
            return 0;
        }
        if (i < Integer.valueOf(i3).intValue()) {
            return Integer.valueOf(i3).intValue();
        }
        return i > Integer.valueOf(i2).intValue() ? Integer.valueOf(i2).intValue() : i;
    }

    public static long f(long j, long j2, long j3) {
        if (j2 > j3) {
            k530.l(u.n(fbu.p(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum "), j2, CoreConstants.DOT));
            return 0L;
        }
        if (j < j2) {
            return j2;
        }
        return j > j3 ? j3 : j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long g(long j, njj njjVar) {
        long j2 = njjVar.c;
        long j3 = njjVar.b;
        if (njjVar instanceof pr4) {
            return ((Number) h(Long.valueOf(j), (pr4) njjVar)).longValue();
        }
        if (njjVar.isEmpty()) {
            bwm.i(46, "Cannot coerce value to an empty range: ", njjVar);
            return 0L;
        }
        if (j < Long.valueOf(j3).longValue()) {
            return Long.valueOf(j3).longValue();
        }
        return j > Long.valueOf(j2).longValue() ? Long.valueOf(j2).longValue() : j;
    }

    public static Comparable h(Comparable comparable, pr4 pr4Var) {
        pr4Var.getClass();
        if (pr4Var.isEmpty()) {
            bwm.i(46, "Cannot coerce value to an empty range: ", pr4Var);
            return null;
        }
        if (!pr4Var.d(comparable, pr4Var.f()) || pr4Var.d(pr4Var.f(), comparable)) {
            return (!pr4Var.d(pr4Var.l(), comparable) || pr4Var.d(comparable, pr4Var.l())) ? comparable : pr4Var.l();
        }
        return pr4Var.f();
    }

    public static Comparable i(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        if (comparable2 == null || comparable3 == null) {
            if (comparable2 != null && comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable3 != null && comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        } else {
            if (comparable2.compareTo(comparable3) > 0) {
                wg3.p("Cannot coerce value to an empty range: maximum ", comparable3, " is less than minimum ", comparable2, 46);
                return null;
            }
            if (comparable.compareTo(comparable2) < 0) {
                return comparable2;
            }
            if (comparable.compareTo(comparable3) > 0) {
                return comparable3;
            }
        }
        return comparable;
    }

    public static a j(int i, int i2) {
        a.e.getClass();
        return new a(i, i2, -1);
    }

    public static a k(int i, IntRange intRange) {
        intRange.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            bwm.i(46, "Step must be positive, was: ", numValueOf);
            return null;
        }
        nug nugVar = a.e;
        int i2 = intRange.b;
        int i3 = intRange.c;
        if (intRange.d <= 0) {
            i = -i;
        }
        nugVar.getClass();
        return new a(i2, i3, i);
    }

    public static IntRange l(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new IntRange(i, i2 - 1, 1);
        }
        IntRange.f.getClass();
        return IntRange.g;
    }
}
