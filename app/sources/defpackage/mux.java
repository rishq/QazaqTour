package defpackage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lmux;", "Lbl20;", "overlays-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class mux extends bl20 {
    public final dgn c;
    public final long d;
    public final g1s e;

    public mux(dgn dgnVar, spu spuVar) {
        spuVar.getClass();
        this.c = dgnVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        Continuation continuation = null;
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.d = ((Number) objH).longValue();
        this.e = oo3.U(new cgu(new dpu(this, continuation, (byte) 7)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), oux.a);
    }
}
