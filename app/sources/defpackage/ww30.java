package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ww30 implements rs30 {
    public final /* synthetic */ tp8 a;

    @Override // defpackage.rs30
    public final long b() {
        tp8 tp8Var = this.a;
        fcx fcxVar = (fcx) tp8Var.m;
        return (tp8Var.e * 1000000) / ((long) fcxVar.e);
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        tp8 tp8Var = this.a;
        long j2 = (((long) ((fcx) tp8Var.m).e) * j) / 1000000;
        long j3 = tp8Var.b;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
        long j4 = tp8Var.c;
        long jLongValue = bigIntegerValueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(tp8Var.e)).longValue() + j3;
        int i = vi50.a;
        ss30 ss30Var = new ss30(j, Math.max(j3, Math.min(jLongValue - 30000, j4 - 1)));
        return new qs30(ss30Var, ss30Var);
    }
}
