package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w56 extends bl20 {
    public final o16 c;
    public final cdo d;
    public final uhg e;
    public final zz5 f;
    public final tuc g;
    public final unm h;
    public final tb60 i;
    public final s0o j;
    public final e6x k;
    public final ehn l;
    public final cl20 m;
    public final eh4 n;
    public final al5 o;
    public final hpr p;
    public final hpr q;
    public final x93 r;

    public w56(o16 o16Var, cdo cdoVar, uhg uhgVar, zz5 zz5Var, tuc tucVar, unm unmVar, tb60 tb60Var, vo5 vo5Var, gif gifVar, s0o s0oVar, knc kncVar) {
        o16Var.getClass();
        cdoVar.getClass();
        uhgVar.getClass();
        zz5Var.getClass();
        s0oVar.getClass();
        kncVar.getClass();
        this.c = o16Var;
        this.d = cdoVar;
        this.e = uhgVar;
        this.f = zz5Var;
        this.g = tucVar;
        this.h = unmVar;
        this.i = tb60Var;
        this.j = s0oVar;
        e6x e6xVarO = al6.O(new b66(y9a.b, new nyi(), new nyi(), new nyi(), new kyi(n56.c), false, false));
        this.k = e6xVarO;
        ehn ehnVarW = cn1.j(e6xVarO, a930.G(this).b).w(gifVar);
        this.l = ehnVarW;
        cl20 cl20Var = new cl20(this);
        this.m = cl20Var;
        this.n = j740.S(cl20Var.c);
        al5 al5Var = new al5();
        this.o = al5Var;
        this.p = new hpr();
        this.q = new hpr();
        this.r = x93.J(Boolean.FALSE);
        al5Var.a(ln1.D0(new qin(new nhn(ehnVarW.q(new p36(new r36((byte) 5), HttpConstants.CR)), (byte) 3), new p36(new r36((byte) 9), (byte) 17), (byte) 0).w(tvu.a), "ConnectionsViewModel", null, null, new v56(this, HttpConstants.CR), 6));
        hpr hprVar = kncVar.a;
        al5Var.a(cn1.k0(ln1.I(new nhn(hprVar, (byte) 1), s0oVar.d()), new v56(this, (byte) 14), null, new v56(this, (byte) 15), 2));
        hprVar.g(Boolean.TRUE);
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.o.d();
    }

    public final void B6() {
        if (this.j.isConnected()) {
            this.m.b(z56.a);
        }
    }
}
