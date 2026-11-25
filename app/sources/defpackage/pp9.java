package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pp9 extends n7l implements fr00, euh {
    public pp9 p;
    public pp9 q;
    public long r;

    @Override // defpackage.n7l
    public final void V0() {
        this.q = null;
        this.p = null;
    }

    @Override // defpackage.euh, defpackage.sok
    public final void a(long j) {
        this.r = j;
    }

    public final boolean c1() {
        pp9 pp9Var = this.p;
        if (pp9Var != null) {
            return pp9Var.c1();
        }
        pp9 pp9Var2 = this.q;
        if (pp9Var2 != null) {
            return pp9Var2.c1();
        }
        return false;
    }

    public final void d1() {
        pp9 pp9Var = this.q;
        if (pp9Var != null) {
            pp9Var.d1();
            return;
        }
        pp9 pp9Var2 = this.p;
        if (pp9Var2 != null) {
            pp9Var2.d1();
        }
    }

    public final void e1() {
        pp9 pp9Var = this.q;
        if (pp9Var != null) {
            pp9Var.e1();
        }
        pp9 pp9Var2 = this.p;
        if (pp9Var2 != null) {
            pp9Var2.e1();
        }
        this.p = null;
    }

    public final void f1(mpd mpdVar) {
        fr00 fr00Var;
        pp9 pp9Var;
        pp9 pp9Var2 = this.p;
        if (pp9Var2 == null || !d0f.K(pp9Var2, v5g.P(mpdVar))) {
            if (this.b.o) {
                els elsVar = new els();
                gr00.g(this, new cc1((Object) elsVar, (Object) this, (Object) mpdVar, (byte) 2));
                fr00Var = (fr00) elsVar.b;
            } else {
                fr00Var = null;
            }
            pp9Var = (pp9) fr00Var;
        } else {
            pp9Var = pp9Var2;
        }
        if (pp9Var != null && pp9Var2 == null) {
            d0f.p(pp9Var, mpdVar);
            pp9 pp9Var3 = this.q;
            if (pp9Var3 != null) {
                pp9Var3.e1();
            }
        } else if (pp9Var == null && pp9Var2 != null) {
            pp9 pp9Var4 = this.q;
            if (pp9Var4 != null) {
                d0f.p(pp9Var4, mpdVar);
            }
            pp9Var2.e1();
        } else if (!Intrinsics.f(pp9Var, pp9Var2)) {
            if (pp9Var != null) {
                d0f.p(pp9Var, mpdVar);
            }
            if (pp9Var2 != null) {
                pp9Var2.e1();
            }
        } else if (pp9Var != null) {
            pp9Var.f1(mpdVar);
        } else {
            pp9 pp9Var5 = this.q;
            if (pp9Var5 != null) {
                pp9Var5.f1(mpdVar);
            }
        }
        this.p = pp9Var;
    }

    public final void g1() {
        pp9 pp9Var = this.q;
        if (pp9Var != null) {
            pp9Var.g1();
            return;
        }
        pp9 pp9Var2 = this.p;
        if (pp9Var2 != null) {
            pp9Var2.g1();
        }
    }

    @Override // defpackage.fr00
    public final Object i() {
        return vlf.g;
    }
}
