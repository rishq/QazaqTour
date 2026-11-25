package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lnst;", "Lbl20;", "lst", "reviews-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class nst extends bl20 {
    public final xst c;
    public final lnt d;
    public final tfj e;
    public final s9 f;
    public final tqt g;
    public final wr10 h;
    public final s0o i;
    public final roe j;
    public final tq1 k;
    public final bkt l;
    public final e6x m;
    public final e6x n;

    public nst(spu spuVar, xst xstVar, lnt lntVar, tfj tfjVar, s9 s9Var, tqt tqtVar, wr10 wr10Var, s0o s0oVar, roe roeVar, tq1 tq1Var, bkt bktVar) {
        spuVar.getClass();
        xstVar.getClass();
        lntVar.getClass();
        tfjVar.getClass();
        s9Var.getClass();
        tqtVar.getClass();
        wr10Var.getClass();
        s0oVar.getClass();
        roeVar.getClass();
        bktVar.getClass();
        this.c = xstVar;
        this.d = lntVar;
        this.e = tfjVar;
        this.f = s9Var;
        this.g = tqtVar;
        this.h = wr10Var;
        this.i = s0oVar;
        this.j = roeVar;
        this.k = tq1Var;
        this.l = bktVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        long jLongValue = ((Number) objH).longValue();
        e6x e6xVarO = al6.O(itt.a);
        this.m = e6xVarO;
        this.n = e6xVarO;
        ln1.f0(a930.G(this), null, null, new uds(this, jLongValue, null, (byte) 3), 3);
    }
}
