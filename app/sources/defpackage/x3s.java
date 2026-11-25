package defpackage;

import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x3s extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final Long d;
    public final xst e;
    public final vs5 f;
    public final s0o g;
    public final tr10 h;
    public final i710 i;
    public final i3t j;
    public final s9 k;
    public final g1s l;
    public final e6x m;
    public final no6 n;

    public x3s(Long l, xst xstVar, vs5 vs5Var, s0o s0oVar, tr10 tr10Var, i710 i710Var, i3t i3tVar, s9 s9Var) {
        xstVar.getClass();
        s0oVar.getClass();
        tr10Var.getClass();
        i710Var.getClass();
        i3tVar.getClass();
        s9Var.getClass();
        b6x b6xVar = new b6x(new jnt(new LinkedHashMap()));
        this.c = b6xVar;
        this.d = l;
        this.e = xstVar;
        this.f = vs5Var;
        this.g = s0oVar;
        this.h = tr10Var;
        this.i = i710Var;
        this.j = i3tVar;
        this.k = s9Var;
        mr4 mr4VarG = a930.G(this);
        t4x t4xVar = new t4x(5000L, Long.MAX_VALUE);
        g1s g1sVar = b6xVar.d;
        rwj rwjVar = new rwj(g1sVar, (byte) 16);
        Collection collectionValues = ((jnt) g1sVar.b.getValue()).b.values();
        collectionValues.getClass();
        this.l = oo3.U(rwjVar, mr4VarG, t4xVar, CollectionsKt.M0(collectionValues));
        e6x e6xVarO = al6.O(y9a.b);
        this.m = e6xVarO;
        this.n = p9q.r(new olm(e6xVarO, (byte) 1), a930.G(this).b, 2);
        ln1.f0(a930.G(this), null, null, new bio((Object) this, (Continuation) null, (byte) 19), 3);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (jnt) this.c.U4();
    }
}
