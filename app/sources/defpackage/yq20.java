package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yq20 implements vav {
    public final xq20 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public yq20(xq20 xq20Var, int i, long j, long j2) {
        this.a = xq20Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) xq20Var.c);
        this.d = j3;
        this.e = h(j3);
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        xq20 xq20Var = this.a;
        long j2 = (((long) xq20Var.b) * j) / (((long) this.b) * 1000000);
        long j3 = this.d - 1;
        long jK = va20.k(j2, 0L, j3);
        int i = xq20Var.c;
        long j4 = this.c;
        long jH = h(jK);
        xav xavVar = new xav(jH, (((long) i) * jK) + j4);
        if (jH >= j || jK == j3) {
            return new uav(xavVar, xavVar);
        }
        long j5 = jK + 1;
        return new uav(xavVar, new xav(h(j5), (((long) i) * j5) + j4));
    }

    @Override // defpackage.vav
    public final boolean d() {
        return true;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.e;
    }

    public final long h(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.b;
        String str = va20.a;
        return va20.X(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
