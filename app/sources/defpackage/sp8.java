package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sp8 implements vav {
    public final /* synthetic */ tp8 a;

    public sp8(tp8 tp8Var) {
        this.a = tp8Var;
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        tp8 tp8Var = this.a;
        long j2 = (((long) ((fcx) tp8Var.m).e) * j) / 1000000;
        long j3 = tp8Var.b;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
        long j4 = tp8Var.c;
        xav xavVar = new xav(j, va20.k((bigIntegerValueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(tp8Var.e)).longValue() + j3) - 30000, tp8Var.b, j4 - 1));
        return new uav(xavVar, xavVar);
    }

    @Override // defpackage.vav
    public final boolean d() {
        return true;
    }

    @Override // defpackage.vav
    public final long g() {
        tp8 tp8Var = this.a;
        return (tp8Var.e * 1000000) / ((long) ((fcx) tp8Var.m).e);
    }
}
