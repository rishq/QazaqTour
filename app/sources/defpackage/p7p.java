package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p7p implements kpu {
    public final long b;
    public final phm c;
    public final a6x d;
    public final hxa e;
    public final dgn f;
    public final mr4 g;
    public final ofy h;
    public final ybp i;
    public final vhl j;
    public final hz0 k;

    public p7p(long j, phm phmVar, ga6 ga6Var, a6x a6xVar, hxa hxaVar, dgn dgnVar, mr4 mr4Var, ofy ofyVar, ybp ybpVar, e6x e6xVar, hz0 hz0Var) {
        ofyVar.getClass();
        ybpVar.getClass();
        e6xVar.getClass();
        hz0Var.getClass();
        this.b = j;
        this.c = phmVar;
        this.d = a6xVar;
        this.e = hxaVar;
        this.f = dgnVar;
        this.g = mr4Var;
        this.h = ofyVar;
        this.i = ybpVar;
        this.j = e6xVar;
        this.k = hz0Var;
    }

    @Override // defpackage.i2v
    public final void C5() {
        String str = ((y8p) this.d.U4()).e.a;
        e6x e6xVar = (e6x) this.j;
        e6xVar.getClass();
        e6xVar.m(null, str);
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        a6x a6xVar = this.d;
        if (((y8p) a6xVar.U4()).c.equals(q7p.a) && z) {
            a6xVar.I4(new t22(this, a6xVar, (byte) 1));
            this.e.K2(new vpo((byte) 15));
        }
    }

    @Override // defpackage.kpu
    public final void a() {
        a6x a6xVar = this.d;
        s7p s7pVar = ((y8p) a6xVar.U4()).c;
        boolean zEquals = s7pVar.equals(q7p.a);
        mr4 mr4Var = this.g;
        Continuation continuation = null;
        if (zEquals) {
            ln1.f0(mr4Var, null, null, new n7p(this, continuation, (byte) 0), 3);
            return;
        }
        if (!s7pVar.equals(r7p.a)) {
            k530.a();
            return;
        }
        a6xVar.I4(new m7p(this, (byte) 1));
        ln1.f0(mr4Var, null, null, new n7p(this, continuation, (byte) 1), 3);
        e6x e6xVar = (e6x) this.j;
        e6xVar.getClass();
        e6xVar.m(null, "");
        a6xVar.I4(new m7p(this, (byte) 2));
    }

    public final void b() {
        this.d.I4(new m7p(this, (byte) 3));
    }

    @Override // defpackage.i2v
    public final void z0() {
        e6x e6xVar = (e6x) this.j;
        e6xVar.getClass();
        e6xVar.m(null, "");
        this.d.I4(new m7p(this, (byte) 0));
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        this.d.I4(new agm((Object) this, (Object) str, (byte) 15));
    }

    @Override // defpackage.i2v
    public final void M1() {
    }
}
