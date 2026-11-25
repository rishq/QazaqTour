package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i1b {
    public final long a;
    public final long b;

    public i1b(long j, long j2) {
        if (j2 == 0) {
            this.a = 0L;
            this.b = 1L;
        } else {
            this.a = j;
            this.b = j2;
        }
    }

    public static i1b b(double d) {
        long j;
        long j2;
        long j3 = 1;
        if (d >= 9.223372036854776E18d || d <= -9.223372036854776E18d) {
            return new i1b(d > 0.0d ? Long.MAX_VALUE : Long.MIN_VALUE, 1L);
        }
        double dAbs = Math.abs(d);
        long j4 = 0;
        long j5 = 1;
        double d2 = dAbs;
        long j6 = 0;
        while (true) {
            double d3 = d2 % 1.0d;
            long j7 = (long) (d2 - d3);
            j = j6 + (j7 * j3);
            j2 = (j7 * j4) + j5;
            d2 = 1.0d / d3;
            long j8 = j3;
            if (Math.abs(dAbs - (j / j2)) <= 1.0E-8d * dAbs) {
                break;
            }
            j5 = j4;
            j3 = j;
            j6 = j8;
            j4 = j2;
        }
        if (d < 0.0d) {
            j = -j;
        }
        return new i1b(j, j2);
    }

    public final double a() {
        return this.a / this.b;
    }

    public final String toString() {
        return this.a + "/" + this.b;
    }

    public /* synthetic */ i1b(long j, int i, long j2) {
        this(j, j2);
    }
}
