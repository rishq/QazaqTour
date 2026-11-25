package defpackage;

import com.qazaqtour.review.flow.ui.ReviewFlowConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hb30 extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final sb60 d;
    public final kdw e;
    public final ReviewFlowConfig f;

    public hb30(spu spuVar, sb60 sb60Var, kdw kdwVar, io6 io6Var) {
        io6Var.getClass();
        this.c = new b6x(new ib30(""));
        this.d = sb60Var;
        this.e = kdwVar;
        ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) spuVar.b.h("REVIEW_CONFIG");
        this.f = reviewFlowConfig == null ? ReviewFlowConfig.j : reviewFlowConfig;
        ln1.f0(a930.G(this), io6Var, null, new j5z(this, null, (byte) 17), 2);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }

    @Override // defpackage.a6x
    public final p73 U4() {
        return (ib30) this.c.U4();
    }
}
