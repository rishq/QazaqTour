package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n1m implements hhm, ghm, uo6 {
    public final zt9 b;
    public final nre c;
    public final kvf d;
    public final vu e;
    public final zfk f;
    public final io6 g;
    public final e6x h;
    public final g1s i;
    public final e6x j;
    public final e6x k;
    public final e6x l;
    public final e6x m;
    public Function1 n;
    public r30 o;

    public n1m(zt9 zt9Var, nre nreVar, kvf kvfVar, vu vuVar, zfk zfkVar, io6 io6Var) {
        nreVar.getClass();
        io6Var.getClass();
        this.b = zt9Var;
        this.c = nreVar;
        this.d = kvfVar;
        this.e = vuVar;
        this.f = zfkVar;
        this.g = io6Var;
        e6x e6xVarO = al6.O(kpl.d);
        this.h = e6xVarO;
        this.i = oo3.s(e6xVarO);
        this.j = al6.O(null);
        this.k = al6.O(x3u.a);
        this.l = al6.O(null);
        this.m = al6.O(Boolean.FALSE);
        this.n = new i1m((byte) 1);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof e68) {
            this.j.l(((e68) fhmVar).b);
            return;
        }
        if (fhmVar instanceof hbm) {
            hbm hbmVar = (hbm) fhmVar;
            this.l.m(null, new zl9(hbmVar.b, hbmVar.c));
        } else if (fhmVar instanceof rkm) {
            this.k.l(((rkm) fhmVar).b);
        } else if (fhmVar instanceof qkm) {
            this.m.m(null, Boolean.valueOf(((qkm) fhmVar).b instanceof tkm));
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, this.g, null, new wdj(this, (Continuation) null, HttpConstants.CR), 2);
    }

    @Override // defpackage.ghm
    public final void g6(ijm ijmVar) {
        this.n = ijmVar;
    }
}
