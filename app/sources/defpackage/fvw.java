package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fvw {
    public final sl5 a;
    public final AtomicInteger b = new AtomicInteger(0);

    public fvw(sl5 sl5Var) {
        this.a = sl5Var;
    }

    public final boolean a() {
        tfj tfjVar = this.a.b;
        int iIncrementAndGet = this.b.incrementAndGet();
        if (iIncrementAndGet > 500) {
            return false;
        }
        if (iIncrementAndGet == 500) {
            tfj.h(tfjVar, "SpanQuotaTracker", d6e.h(iIncrementAndGet, "Span quota reached: ", "/500"), null, null, null, 28);
            return true;
        }
        if (iIncrementAndGet == 450) {
            tfj.h(tfjVar, "SpanQuotaTracker", d6e.h(iIncrementAndGet, "Span quota almost reached: ", "/500"), null, null, null, 28);
        }
        return true;
    }
}
