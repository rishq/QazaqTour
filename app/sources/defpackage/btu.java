package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class btu extends bl20 {
    public final ybp c;
    public final hz0 d;
    public final g1s e;
    public final g1s f;
    public final e6x g;
    public final g1s h;

    public btu(ybp ybpVar, kx50 kx50Var, v9 v9Var, hz0 hz0Var, zxm zxmVar) {
        ybpVar.getClass();
        hz0Var.getClass();
        this.c = ybpVar;
        this.d = hz0Var;
        byte b = 3;
        Continuation continuation = null;
        this.e = oo3.U(j740.v(new nfd(j740.v(new atu(v9Var.a(), (byte) 0)), oo3.U(kx50Var.l(), a930.G(this), i5w.a(3), null), new f75(b, continuation, b))), a930.G(this), i5w.a(3), ncr.c);
        this.f = oo3.U(new cgu(new dpu(zxmVar, continuation, (byte) 1)), a930.G(this), i5w.a(2), null);
        e6x e6xVarO = al6.O(nqu.Lists);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
    }

    public final g1s B6() {
        return this.f;
    }

    public final g1s C6() {
        return this.e;
    }

    public final g1s D6() {
        return this.h;
    }

    public final void E6(nqu nquVar) {
        nquVar.getClass();
        e6x e6xVar = this.g;
        e6xVar.getClass();
        Continuation continuation = null;
        e6xVar.m(null, nquVar);
        int i = xsu.a[nquVar.ordinal()];
        if (i == 1) {
            ln1.f0(a930.G(this), null, null, new egt(this, continuation, (byte) 11), 3);
        } else {
            if (i != 2) {
                return;
            }
            this.d.b(new uln((byte) 23));
        }
    }
}
