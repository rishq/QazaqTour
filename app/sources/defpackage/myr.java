package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.review.flow.ui.ReviewFlowConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class myr extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final sb60 d;
    public final ir5 e;
    public final nxe f;
    public final ReviewFlowConfig g;

    public myr(spu spuVar, sb60 sb60Var, ir5 ir5Var, nxe nxeVar, io6 io6Var) {
        nxeVar.getClass();
        io6Var.getClass();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        y9a y9aVar = y9a.b;
        byte b = 2;
        this.c = new b6x(new nyr(null, aaaVar, y9aVar, y9aVar, sjk.e(new Pair(1, Integer.valueOf(R.string.review_compose_one_star_review_title)), new Pair(2, Integer.valueOf(R.string.review_compose_two_star_review_title)), new Pair(3, Integer.valueOf(R.string.review_compose_three_star_review_title)), new Pair(4, Integer.valueOf(R.string.review_compose_four_star_review_title)), new Pair(5, Integer.valueOf(R.string.review_compose_five_star_review_title))), R.string.empty, false, 0L));
        this.d = sb60Var;
        this.e = ir5Var;
        this.f = nxeVar;
        ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) spuVar.b.h("REVIEW_CONFIG");
        this.g = reviewFlowConfig == null ? ReviewFlowConfig.j : reviewFlowConfig;
        ln1.f0(a930.G(this), io6Var, null, new moq(this, null, b), 2);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final nyr U4() {
        return (nyr) this.c.U4();
    }

    public final void C6(List list) {
        b6x b6xVar = this.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        while (true) {
            Object value = e6xVar.getValue();
            ((nyr) b6xVar.U4()).getClass();
            nyr nyrVarU4 = U4();
            this.e.getClass();
            nyrVarU4.getClass();
            List list2 = list;
            if (e6xVar.k(value, nyr.c(nyrVarU4, null, null, null, list2, 0, 0L, 247))) {
                return;
            } else {
                list = list2;
            }
        }
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
