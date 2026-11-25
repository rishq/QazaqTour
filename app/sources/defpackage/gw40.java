package defpackage;

import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gw40 {
    public static Boolean a;

    public static long a(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(d6e.r(fbu.p(j, "overflow: checkedAdd(", ", "), ")", j2));
    }

    public static long c(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (f460.a[roundingMode.ordinal()]) {
            case 1:
                ox40.e(false);
                return j3;
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i <= 0) {
                    return j3;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
            default:
                throw new AssertionError();
        }
        return j3 + ((long) i);
    }

    public static long e(long j, long j2) {
        ox40.b(j, "a");
        ox40.b(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
            j3 += j5;
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static long g(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = j ^ j2;
        long j4 = (j3 >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j5 = j * j2;
            if (j == 0 || j5 / j == j2) {
                return j5;
            }
        }
        return j4;
    }

    public yv40 b(z450 z450Var) {
        return (yv40) hw40.e.getAndSet(z450Var, yv40.d);
    }

    public kw40 d(z450 z450Var) {
        return (kw40) hw40.d.getAndSet(z450Var, kw40.c);
    }

    public void f(kw40 kw40Var, kw40 kw40Var2) {
        hw40.c.lazySet(kw40Var, kw40Var2);
    }

    public void h(kw40 kw40Var, Thread thread) {
        hw40.b.lazySet(kw40Var, thread);
    }

    public boolean i(z450 z450Var, yv40 yv40Var, yv40 yv40Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = hw40.e;
        while (!n830.p(atomicReferenceFieldUpdater, z450Var, yv40Var, yv40Var2)) {
            if (atomicReferenceFieldUpdater.get(z450Var) != yv40Var) {
                return false;
            }
        }
        return true;
    }

    public boolean j(nw40 nw40Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = hw40.f;
        while (!n830.p(atomicReferenceFieldUpdater, nw40Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(nw40Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public boolean k(nw40 nw40Var, kw40 kw40Var, kw40 kw40Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = hw40.d;
        while (!n830.p(atomicReferenceFieldUpdater, nw40Var, kw40Var, kw40Var2)) {
            if (atomicReferenceFieldUpdater.get(nw40Var) != kw40Var) {
                return false;
            }
        }
        return true;
    }
}
