package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e0i implements d0i {
    public final /* synthetic */ h0p a;
    public final /* synthetic */ boolean b;

    public e0i(h0p h0pVar, boolean z) {
        this.a = h0pVar;
        this.b = z;
    }

    @Override // defpackage.d0i
    public final int a() {
        h0p h0pVar = this.a;
        return (-h0pVar.k().f) + h0pVar.k().d;
    }

    @Override // defpackage.d0i
    public final float b() {
        h0p h0pVar = this.a;
        return k0p.a(h0pVar.k(), h0pVar.m());
    }

    @Override // defpackage.d0i
    public final dz4 c() {
        boolean z = this.b;
        h0p h0pVar = this.a;
        return z ? new dz4(h0pVar.m(), 1) : new dz4(1, h0pVar.m());
    }

    @Override // defpackage.d0i
    public final int d() {
        h0p h0pVar = this.a;
        return (int) (h0pVar.k().e == lbo.Vertical ? h0pVar.k().f() & 4294967295L : h0pVar.k().f() >> 32);
    }

    @Override // defpackage.d0i
    public final float e() {
        return mri.C(this.a);
    }

    @Override // defpackage.d0i
    public final Object f(int i, cq7 cq7Var) {
        Object objT = h0p.t(this.a, i, cq7Var);
        return objT == vo6.COROUTINE_SUSPENDED ? objT : Unit.a;
    }
}
