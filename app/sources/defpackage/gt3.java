package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gt3 extends n7l implements ozn, ln3, xr9 {
    public final jt3 p;
    public boolean q;
    public gxu r;
    public Function1 s;

    public gt3(jt3 jt3Var, Function1 function1) {
        this.p = jt3Var;
        this.s = function1;
        jt3Var.b = this;
        jt3Var.e = new hw(this, (byte) 11);
    }

    @Override // defpackage.wt8
    public final void D() {
        c1();
    }

    @Override // defpackage.ozn
    public final void M() {
        c1();
    }

    @Override // defpackage.n7l
    public final void V0() {
        gxu gxuVar = this.r;
        if (gxuVar != null) {
            gxuVar.c();
        }
    }

    @Override // defpackage.n7l
    public final void W0() {
        c1();
    }

    @Override // defpackage.ln3
    public final j39 b() {
        return ln1.y0(this).z;
    }

    public final void c1() {
        gxu gxuVar = this.r;
        if (gxuVar != null) {
            gxuVar.c();
        }
        this.q = false;
        this.p.c = null;
        hzg.y(this);
    }

    @Override // defpackage.wt8
    public final void d() {
        c1();
    }

    @Override // defpackage.ln3
    public final long e() {
        return bb20.K0(ln1.w0(this, 4).d);
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) {
        boolean z = this.q;
        jt3 jt3Var = this.p;
        if (!z) {
            jt3Var.c = null;
            jt3Var.d = dvhVar;
            isg.N(this, new nc0(this, jt3Var, (byte) 2));
            if (jt3Var.c == null) {
                throw u.y("DrawResult not defined, did you forget to call onDraw?");
            }
            this.q = true;
        }
        vn2 vn2Var = jt3Var.c;
        vn2Var.getClass();
        vn2Var.b.invoke(dvhVar);
    }

    @Override // defpackage.ln3
    public final huh getLayoutDirection() {
        return ln1.y0(this).A;
    }

    @Override // defpackage.xr9
    public final void n0() {
        c1();
    }
}
