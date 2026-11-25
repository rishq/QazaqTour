package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ce6 extends lwx implements Function1 {
    public final /* synthetic */ re6 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce6(re6 re6Var, Continuation continuation) {
        super(1, continuation);
        this.h = re6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new ce6(this.h, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ce6) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        re6 re6Var = this.h;
        hpr hprVar = re6Var.W;
        n640 n640Var = re6Var.j;
        UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.CustomRouteEditorSavedTabCta;
        n640Var.getClass();
        paywall.getClass();
        hprVar.g(new v6o((baw) n640Var.d, paywall));
        return Unit.a;
    }
}
