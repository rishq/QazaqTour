package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u22 implements a6x, kpu {
    public final long b;
    public final a6x c;
    public final vhi d;
    public final hxa e;
    public final mr4 f;
    public final i550 g;
    public final vhl h;

    public u22(long j, a6x a6xVar, elv elvVar, vhi vhiVar, hxa hxaVar, mr4 mr4Var, i550 i550Var, e6x e6xVar) {
        e6xVar.getClass();
        this.b = j;
        this.c = a6xVar;
        this.d = vhiVar;
        this.e = hxaVar;
        this.f = mr4Var;
        this.g = i550Var;
        this.h = e6xVar;
    }

    @Override // defpackage.i2v
    public final void C5() {
        String str = ((b42) this.c.U4()).e.a;
        e6x e6xVar = (e6x) this.h;
        e6xVar.getClass();
        e6xVar.m(null, str);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.i2v
    public final void T(boolean z) {
        a6x a6xVar = this.c;
        if (((b42) a6xVar.U4()).b.equals(w22.a) && z) {
            a6xVar.I4(new t22(this, a6xVar, (byte) 0));
            b(new s32(v22.a));
        }
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (b42) this.c.U4();
    }

    @Override // defpackage.kpu
    public final void a() {
        a6x a6xVar = this.c;
        x22 x22Var = ((b42) a6xVar.U4()).b;
        w22 w22Var = w22.a;
        if (x22Var.equals(w22Var)) {
            b(q32.a);
            return;
        }
        if (!x22Var.equals(v22.a)) {
            k530.a();
            return;
        }
        a6xVar.I4(new s22(this, (byte) 1));
        b(new s32(w22Var));
        e6x e6xVar = (e6x) this.h;
        e6xVar.getClass();
        e6xVar.m(null, "");
        a6xVar.I4(new s22(this, (byte) 2));
    }

    public final void b(w32 w32Var) {
        ln1.f0(this.f, null, null, new fl(this, w32Var, null, (byte) 7), 3);
    }

    @Override // defpackage.i2v
    public final void z0() {
        e6x e6xVar = (e6x) this.h;
        e6xVar.getClass();
        e6xVar.m(null, "");
        this.c.I4(new s22(this, (byte) 0));
    }

    @Override // defpackage.i2v
    public final void z2(String str) {
        this.c.I4(new o1(this, str, (byte) 15));
    }

    @Override // defpackage.i2v
    public final void M1() {
    }
}
