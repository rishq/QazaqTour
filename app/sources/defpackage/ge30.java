package defpackage;

import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lge30;", "Lbl20;", "feature-year-in-review-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ge30 extends bl20 {
    public final fd30 c;
    public final le30 d;
    public final io6 e;
    public final qf4 f;
    public final gj g;
    public final bps h;
    public final LinkedHashSet i;
    public mhq j;
    public final g1s k;

    public ge30(fd30 fd30Var, le30 le30Var, io6 io6Var, qf4 qf4Var, gj gjVar) {
        fd30Var.getClass();
        le30Var.getClass();
        io6Var.getClass();
        this.c = fd30Var;
        this.d = le30Var;
        this.e = io6Var;
        this.f = qf4Var;
        this.g = gjVar;
        bps bpsVar = new bps();
        this.h = bpsVar;
        this.i = new LinkedHashSet();
        this.j = mhq.Paused;
        this.k = oo3.U(ued.c(bpsVar, new jnz((Continuation) null, (Object) this, (byte) 9)), a930.G(this), i5w.b, ie30.a);
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.g.e(((ke30) this.k.b.getValue()).a(), this.i.size(), this.j);
    }
}
