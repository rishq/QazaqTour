package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uv30 implements sv30 {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public uv30(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = i2;
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.c;
    }

    @Override // defpackage.sv30
    public final long c(long j) {
        if (!h()) {
            return 0L;
        }
        long j2 = j - this.a;
        if (j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.g;
        i150.c(jArr);
        double d = (j2 * 256.0d) / this.e;
        int iK = vi50.k(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (((long) iK) * j3) / 100;
        long j5 = jArr[iK];
        int i = iK + 1;
        long j6 = (j3 * ((long) i)) / 100;
        long j7 = iK == 99 ? 256L : jArr[i];
        return Math.round((j5 == j7 ? 0.0d : (d - j5) / (j7 - j5)) * (j6 - j4)) + j4;
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return this.g != null;
    }

    @Override // defpackage.sv30
    public final int i() {
        return this.d;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        boolean zH = h();
        int i = this.b;
        long j2 = this.a;
        if (!zH) {
            ss30 ss30Var = new ss30(0L, j2 + ((long) i));
            return new qs30(ss30Var, ss30Var);
        }
        int i2 = vi50.a;
        long j3 = this.c;
        long jMax = Math.max(0L, Math.min(j, j3));
        double d = (jMax * 100.0d) / j3;
        double dA = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                dA = 256.0d;
            } else {
                int i3 = (int) d;
                long[] jArr = this.g;
                i150.c(jArr);
                double d2 = jArr[i3];
                dA = phd.a(i3 == 99 ? 256.0d : jArr[i3 + 1], d2, d - ((double) i3), d2);
            }
        }
        long j4 = this.e;
        ss30 ss30Var2 = new ss30(jMax, Math.max(i, Math.min(Math.round((dA / 256.0d) * j4), j4 - 1)) + j2);
        return new qs30(ss30Var2, ss30Var2);
    }

    @Override // defpackage.sv30
    public final long k() {
        return this.f;
    }
}
