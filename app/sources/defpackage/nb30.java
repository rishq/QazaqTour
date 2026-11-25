package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nb30 implements ibv {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public nb30(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = z7j.x(j3 - ((long) i), j2);
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        double d;
        double d2;
        boolean zD = d();
        int i = this.b;
        long j2 = this.a;
        if (!zD) {
            xav xavVar = new xav(0L, j2 + ((long) i));
            return new uav(xavVar, xavVar);
        }
        long jK = va20.k(j, 0L, this.c);
        double d3 = (jK * 100.0d) / this.c;
        double dA = 0.0d;
        if (d3 <= 0.0d) {
            d = 256.0d;
        } else if (d3 >= 100.0d) {
            d = 256.0d;
            dA = 256.0d;
        } else {
            int i2 = (int) d3;
            long[] jArr = this.g;
            jArr.getClass();
            double d4 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            dA = phd.a(d2, d4, d3 - ((double) i2), d4);
        }
        long j3 = this.e;
        xav xavVar2 = new xav(jK, j2 + va20.k(Math.round((dA / d) * j3), i, j3 - 1));
        return new uav(xavVar2, xavVar2);
    }

    @Override // defpackage.ibv
    public final long c() {
        return this.f;
    }

    @Override // defpackage.vav
    public final boolean d() {
        return this.g != null;
    }

    @Override // defpackage.ibv
    public final long e(long j) {
        long j2 = j - this.a;
        if (!d() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.e;
        int iF = va20.f(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (((long) iF) * j3) / 100;
        long j5 = jArr[iF];
        int i = iF + 1;
        long j6 = (j3 * ((long) i)) / 100;
        long j7 = iF == 99 ? 256L : jArr[i];
        return Math.round((j5 == j7 ? 0.0d : (d - j5) / (j7 - j5)) * (j6 - j4)) + j4;
    }

    @Override // defpackage.ibv
    public final int f() {
        return this.d;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.c;
    }
}
