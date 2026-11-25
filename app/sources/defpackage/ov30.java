package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ov30 implements sv30, rs30 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final long g;
    public final int h;
    public final int i;
    public final long j;

    public ov30(long j, int i, int i2, long j2) {
        long jMax;
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        if (j == -1) {
            this.d = -1L;
            jMax = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            jMax = (Math.max(0L, j3) * 8000000) / ((long) i);
        }
        this.f = jMax;
        this.g = j2;
        this.h = i;
        this.i = i2;
        this.j = j == -1 ? -1L : j;
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.f;
    }

    @Override // defpackage.sv30
    public final long c(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / ((long) this.e);
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return this.d != -1;
    }

    @Override // defpackage.sv30
    public final int i() {
        return this.h;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1) {
            ss30 ss30Var = new ss30(0L, j3);
            return new qs30(ss30Var, ss30Var);
        }
        int i = this.e;
        long j4 = this.c;
        long jMin = (((((long) i) * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / ((long) i);
        ss30 ss30Var2 = new ss30(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new qs30(ss30Var2, new ss30((Math.max(0L, j5 - j3) * 8000000) / ((long) i), j5));
            }
        }
        return new qs30(ss30Var2, ss30Var2);
    }

    @Override // defpackage.sv30
    public final long k() {
        return this.j;
    }
}
