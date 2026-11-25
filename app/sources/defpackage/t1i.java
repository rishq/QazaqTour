package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t1i implements d0i {
    public final /* synthetic */ ywh a;

    public t1i(ywh ywhVar) {
        this.a = ywhVar;
    }

    @Override // defpackage.d0i
    public final int a() {
        ywh ywhVar = this.a;
        return (-ywhVar.g().n) + ywhVar.g().r;
    }

    @Override // defpackage.d0i
    public final float b() {
        ywh ywhVar = this.a;
        int iK = ywhVar.d.k();
        int iL = ywhVar.d.l();
        return ywhVar.d() ? (iK * 500) + iL + 100.0f : (iK * 500) + iL;
    }

    @Override // defpackage.d0i
    public final dz4 c() {
        return new dz4(-1, -1);
    }

    @Override // defpackage.d0i
    public final int d() {
        ywh ywhVar = this.a;
        return (int) (ywhVar.g().q == lbo.Vertical ? ywhVar.g().f() & 4294967295L : ywhVar.g().f() >> 32);
    }

    @Override // defpackage.d0i
    public final float e() {
        ywh ywhVar = this.a;
        return (ywhVar.d.k() * 500) + ywhVar.d.l();
    }

    @Override // defpackage.d0i
    public final Object f(int i, cq7 cq7Var) {
        Object objI = ywh.i(this.a, i, cq7Var);
        return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
    }
}
