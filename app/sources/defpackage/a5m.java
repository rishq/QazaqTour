package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a5m implements hhm, uo6 {
    public final ip2 b;
    public final v4m c;
    public final tq1 d;
    public final zt9 e;
    public final io6 f;
    public final e6x g;
    public final g1s h;
    public final e6x i;
    public final e6x j;
    public final g1s k;
    public final e6x l;
    public final g1s m;

    public a5m(ip2 ip2Var, v4m v4mVar, tq1 tq1Var, zt9 zt9Var, io6 io6Var) {
        ip2Var.getClass();
        io6Var.getClass();
        this.b = ip2Var;
        this.c = v4mVar;
        this.d = tq1Var;
        this.e = zt9Var;
        this.f = io6Var;
        e6x e6xVarO = al6.O(null);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        Boolean bool = Boolean.FALSE;
        this.i = al6.O(bool);
        e6x e6xVarO2 = al6.O(bool);
        this.j = e6xVarO2;
        this.k = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(bool);
        this.l = e6xVarO3;
        this.m = oo3.s(e6xVarO3);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof jp2) {
            boolean z = ((jp2) fhmVar).b;
            ip2 ip2Var = this.b;
            if (z && (ip2Var.j.b.getValue() instanceof mp2)) {
                ip2Var.d();
                return;
            } else {
                if (z) {
                    return;
                }
                ip2Var.e();
                return;
            }
        }
        if (fhmVar.equals(kp2.b) && ((Boolean) this.k.b.getValue()).booleanValue()) {
            v4m v4mVar = this.c;
            v0s v0sVar = v4mVar.c;
            dgh[] dghVarArr = v4m.d;
            if (((Number) v0sVar.getValue(v4mVar, dghVarArr[1])).intValue() < 10) {
                v0sVar.setValue(v4mVar, dghVarArr[1], Integer.valueOf(((Number) v0sVar.getValue(v4mVar, dghVarArr[1])).intValue() + 1));
            }
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        Continuation continuation = null;
        w4m w4mVar = new w4m(this, continuation, (byte) 0);
        io6 io6Var = this.f;
        ln1.f0(mr4Var, io6Var, null, w4mVar, 2);
        ln1.f0(mr4Var, io6Var, null, new w4m(this, continuation, (byte) 1), 2);
    }
}
