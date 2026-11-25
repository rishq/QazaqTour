package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d460 {
    public static final /* synthetic */ int a = 0;

    static {
        Math.log(2.0d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public static int a(double d) {
        boolean zC;
        RoundingMode roundingMode = RoundingMode.CEILING;
        boolean z = false;
        oz50.j("x must be positive and finite", d > 0.0d && yp40.d(d));
        int exponent = Math.getExponent(d);
        if (Math.getExponent(d) < -1022) {
            return a(d * 4.503599627370496E15d) - 52;
        }
        switch (c460.a[roundingMode.ordinal()]) {
            case 1:
                ox40.e(c(d));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z = !c(d);
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z = exponent < 0;
                zC = c(d);
                z &= !zC;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z = exponent >= 0;
                zC = c(d);
                z &= !zC;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z = true;
                }
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }

    public static boolean b(double d) {
        if (yp40.d(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(yp40.a(d)) <= Math.getExponent(d);
        }
        return false;
    }

    public static boolean c(double d) {
        if (d > 0.0d && yp40.d(d)) {
            long jA = yp40.a(d);
            if ((jA & ((-1) + jA)) == 0) {
                return true;
            }
        }
        return false;
    }
}
