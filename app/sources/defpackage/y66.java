package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y66 implements ibv, vav {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final long i;
    public final long j;

    public y66(long j, long j2, int i, int i2, boolean z, boolean z2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j4 = j - j2;
            this.d = j4;
            this.f = (Math.max(0L, j4) * 8000000) / ((long) i);
        }
        this.i = j3;
        this.j = j == -1 ? -1L : j;
    }

    @Override // defpackage.vav
    public final boolean a() {
        return this.h;
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        long j2 = this.i;
        if (j2 != -9223372036854775807L && j >= j2) {
            long j3 = this.j;
            if (j3 != -1) {
                long j4 = this.c;
                long j5 = this.b;
                xav xavVar = new xav(Math.max(0L, j2 - ((Math.max(0L, (j4 + j5) - j5) * 8000000) / ((long) this.e))), Math.max(j5, j3 - j4));
                return new uav(xavVar, xavVar);
            }
        }
        long j6 = this.d;
        long j7 = this.b;
        if (j6 == -1 && !this.g) {
            xav xavVar2 = new xav(0L, j7);
            return new uav(xavVar2, xavVar2);
        }
        int i = this.e;
        long j8 = this.c;
        long jMin = (((((long) i) * j) / 8000000) / j8) * j8;
        if (j6 != -1) {
            jMin = Math.min(jMin, j6 - j8);
        }
        long jMax = Math.max(jMin, 0L) + j7;
        long jMax2 = (Math.max(0L, jMax - j7) * 8000000) / ((long) i);
        xav xavVar3 = new xav(jMax2, jMax);
        if (j6 != -1 && jMax2 < j) {
            long j9 = jMax + j8;
            if (j9 < this.a) {
                return new uav(xavVar3, new xav((Math.max(0L, j9 - j7) * 8000000) / ((long) i), j9));
            }
        }
        return new uav(xavVar3, xavVar3);
    }

    @Override // defpackage.ibv
    public final long c() {
        return this.j;
    }

    @Override // defpackage.vav
    public final boolean d() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.ibv
    public final long e(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / ((long) this.e);
    }

    @Override // defpackage.ibv
    public final int f() {
        return this.e;
    }

    @Override // defpackage.vav
    public final long g() {
        long j = this.i;
        return j != -9223372036854775807L ? j : this.f;
    }
}
