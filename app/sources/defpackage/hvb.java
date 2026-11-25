package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hvb extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final spu d;
    public final sx5 e;
    public final v7b f;
    public final ptb g;
    public final g1s h;
    public final e6x i;
    public final g1s j;
    public boolean k;
    public ai0 l;
    public f7w m;
    public final g1s n;
    public final g1s o;
    public final e6x p;

    public hvb(spu spuVar, sx5 sx5Var, v7b v7bVar, ptb ptbVar, zoe zoeVar) {
        v7bVar.getClass();
        ptbVar.getClass();
        zoeVar.getClass();
        b6x b6xVar = new b6x(k7w.i);
        this.c = b6xVar;
        this.d = spuVar;
        this.e = sx5Var;
        this.f = v7bVar;
        this.g = ptbVar;
        this.h = b6xVar.d;
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.i = e6xVarO;
        g1s g1sVarS = oo3.s(e6xVarO);
        this.j = g1sVarS;
        this.l = ai0.Unknown;
        g1s g1sVar = ptbVar.b;
        this.n = g1sVar;
        Continuation continuation = null;
        this.o = oo3.U(new cgu(new zub(zoeVar, null)), a930.G(this), i5w.a, blb.a);
        e6x e6xVarO2 = al6.O(new i7w(null, false, false));
        this.p = e6xVarO2;
        byte b = 1;
        uq50.O(new ced(new w8b(new dm(new gvb(g1sVarS, (byte) 0), (byte) 14), (byte) 1), new or(this, continuation, (byte) 28), (byte) 2), a930.G(this));
        uq50.O(new ced(j740.v(new nfd(new qz(g1sVarS, (byte) 29), g1sVar, new vj5(3, continuation, b))), new ov5(this, continuation, b), (byte) 2), a930.G(this));
        uq50.O(new ced(e6xVarO2, new ov5(this, continuation, (byte) 2), (byte) 2), a930.G(this));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final k7w U4() {
        return (k7w) this.c.U4();
    }

    public final float C6(f7w f7wVar, float f) {
        f7wVar.getClass();
        g1s g1sVar = this.n;
        return p45.V(((s5w) g1sVar.b.getValue()).a.a == f7wVar ? 1.0f : 0.0f, ((s5w) g1sVar.b.getValue()).a.b == f7wVar ? 1.0f : 0.0f, f);
    }

    public final g1s D6() {
        return this.n;
    }

    public final void E6(f7w f7wVar) {
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        while (true) {
            Object value = e6xVar.getValue();
            ((k7w) b6xVar.U4()).getClass();
            k7w k7wVarU4 = U4();
            this.e.getClass();
            k7wVarU4.getClass();
            f7w f7wVar2 = f7wVar;
            if (e6xVar.k(value, k7w.c(k7wVarU4, f7wVar2, null, 0, 0, 0, false, 126))) {
                return;
            } else {
                f7wVar = f7wVar2;
            }
        }
    }

    public final void F6() {
        Object value;
        k7w k7wVarU4;
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((k7w) b6xVar.U4()).getClass();
            k7wVarU4 = U4();
            this.e.getClass();
            k7wVarU4.getClass();
        } while (!e6xVar.k(value, k7w.c(k7wVarU4, null, null, 0, 0, 0, false, 63)));
    }

    public final void G6() {
        Object value;
        k7w k7wVarU4;
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((k7w) b6xVar.U4()).getClass();
            k7wVarU4 = U4();
            this.e.getClass();
            k7wVarU4.getClass();
        } while (!e6xVar.k(value, k7w.c(k7wVarU4, null, null, 0, 0, 0, true, 63)));
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
