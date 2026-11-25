package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cxr {
    public static final bxr b = new bxr(null);
    public static final e5 c;

    static {
        Integer num = p4h.b;
        c = (num == null || num.intValue() >= 34) ? new yfq() : new jbc();
    }

    public abstract int a(int i);

    public void b(byte[] bArr) {
        bArr.getClass();
        c(bArr.length, bArr);
    }

    public byte[] c(int i, byte[] bArr) {
        bArr.getClass();
        if (bArr.length < 0 || i < 0 || i > bArr.length) {
            wg3.l(rr4.p(fbu.o(i, "fromIndex (0) or toIndex (", ") are out of range: 0.."), bArr.length, CoreConstants.DOT));
            return null;
        }
        if (i < 0) {
            wg3.l(d6e.h(i, "fromIndex (0) must be not greater than toIndex (", ")."));
            return null;
        }
        int i2 = i / 4;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int iE = e();
            bArr[i3] = (byte) iE;
            bArr[i3 + 1] = (byte) (iE >>> 8);
            bArr[i3 + 2] = (byte) (iE >>> 16);
            bArr[i3 + 3] = (byte) (iE >>> 24);
            i3 += 4;
        }
        int i5 = i - i3;
        int iA = a(i5 * 8);
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i3 + i6] = (byte) (iA >>> (i6 * 8));
        }
        return bArr;
    }

    public double d() {
        return e9j.D(a(26), a(27));
    }

    public int e() {
        return a(32);
    }

    public int f(int i, int i2) {
        int iE;
        int i3;
        int iA;
        gfj.Y(i, i2);
        int i4 = i2 - i;
        if (i4 > 0 || i4 == Integer.MIN_VALUE) {
            if (((-i4) & i4) == i4) {
                iA = a(gfj.b0(i4));
            } else {
                do {
                    iE = e() >>> 1;
                    i3 = iE % i4;
                } while ((i4 - 1) + (iE - i3) < 0);
                iA = i3;
            }
            return i + iA;
        }
        while (true) {
            int iE2 = e();
            if (i <= iE2 && iE2 < i2) {
                return iE2;
            }
        }
    }

    public long g() {
        return (((long) e()) << 32) + ((long) e());
    }

    public long h(long j) {
        return i(j);
    }

    public long i(long j) {
        long jG;
        long j2;
        int iE;
        gfj.Z(j);
        if (j > 0) {
            if (((-j) & j) != j) {
                do {
                    jG = g() >>> 1;
                    j2 = jG % j;
                } while ((j - 1) + (jG - j2) < 0);
                return j2;
            }
            int i = (int) j;
            int i2 = (int) (j >>> 32);
            if (i != 0) {
                iE = a(gfj.b0(i));
            } else {
                if (i2 != 1) {
                    return (((long) a(gfj.b0(i2))) << 32) + (((long) e()) & 4294967295L);
                }
                iE = e();
            }
            return ((long) iE) & 4294967295L;
        }
        while (true) {
            long jG2 = g();
            if (0 <= jG2 && jG2 < j) {
                return jG2;
            }
        }
    }
}
