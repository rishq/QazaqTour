package defpackage;

import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.shared.tooltips.domain.Tooltip;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dcb extends lwx implements Function2 {
    public final /* synthetic */ ExploreFragment h;
    public final /* synthetic */ w5x i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dcb(ExploreFragment exploreFragment, w5x w5xVar, Continuation continuation) {
        super(2, continuation);
        this.h = exploreFragment;
        this.i = w5xVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new dcb(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((dcb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        dgh[] dghVarArr = ExploreFragment.O;
        g7 g7Var = this.h.f;
        q5z q5zVar = (q5z) g7Var.getValue();
        w5x w5xVar = this.i;
        q5zVar.H6(((whb) w5xVar.getValue()).a);
        if (((whb) w5xVar.getValue()).b) {
            q5z q5zVar2 = (q5z) g7Var.getValue();
            Tooltip.Explore.LiveShare liveShare = Tooltip.Explore.LiveShare.INSTANCE;
            liveShare.getClass();
            ln1.f0(a930.G(q5zVar2), null, null, new h7x(q5zVar2, liveShare, null, (byte) 9), 3);
        }
        return Unit.a;
    }
}
