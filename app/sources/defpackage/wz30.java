package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wz30 implements rs30 {
    public final mop a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public wz30(mop mopVar, int i, long j, long j2) {
        this.a = mopVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) mopVar.c);
        this.d = j3;
        this.e = a(j3);
    }

    public final long a(long j) {
        return vi50.v(j * ((long) this.b), 1000000L, this.a.b, RoundingMode.DOWN);
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.e;
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        long j2 = this.b;
        mop mopVar = this.a;
        long j3 = (((long) mopVar.b) * j) / (j2 * 1000000);
        int i = vi50.a;
        long j4 = this.d - 1;
        long jMax = Math.max(0L, Math.min(j3, j4));
        int i2 = mopVar.c;
        long jA = a(jMax);
        long j5 = this.c;
        ss30 ss30Var = new ss30(jA, (((long) i2) * jMax) + j5);
        if (jA >= j || jMax == j4) {
            return new qs30(ss30Var, ss30Var);
        }
        long j6 = jMax + 1;
        return new qs30(ss30Var, new ss30(a(j6), (j6 * ((long) i2)) + j5));
    }
}
