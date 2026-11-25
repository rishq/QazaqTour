package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lw200;", "Lbl20;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class w200 extends bl20 {
    public final cl00 c;
    public final uzz d;
    public final xst e;
    public final io6 f;
    public final e6x g;
    public final g1s h;
    public final e6x i;
    public final g1s j;
    public y1x k;

    public w200(cl00 cl00Var, uzz uzzVar, xst xstVar, io6 io6Var) {
        cl00Var.getClass();
        uzzVar.getClass();
        xstVar.getClass();
        io6Var.getClass();
        this.c = cl00Var;
        this.d = uzzVar;
        this.e = xstVar;
        this.f = io6Var;
        e6x e6xVarO = al6.O(z200.a);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(xpt.a);
        this.i = e6xVarO2;
        this.j = oo3.s(e6xVarO2);
        ln1.f0(a930.G(this), null, null, new ea(this, null, (byte) 26), 3);
    }

    public final void B6(long j) {
        cqt cqtVar = (cqt) this.i.getValue();
        if (!Intrinsics.f(cqtVar, xpt.a) && !Intrinsics.f(cqtVar, ypt.a)) {
            if (Intrinsics.f(cqtVar, aqt.a) || (cqtVar instanceof bqt) || Intrinsics.f(cqtVar, zpt.a)) {
                return;
            }
            k530.a();
            return;
        }
        y1x y1xVar = this.k;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.k = ln1.f0(a930.G(this), this.f, null, new z32((Object) this, j, continuation, (byte) 11), 2);
    }
}
