package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jh7 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ lh7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh7(lh7 lh7Var, Continuation continuation) {
        super(1, continuation);
        this.i = lh7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new jh7(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((jh7) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.CustomRouteEditorPreviewEnded;
            this.h = true;
            Object objEmit = this.i.e.emit(new hh7(paywall), this);
            if (objEmit != vo6Var) {
                objEmit = Unit.a;
            }
            if (objEmit == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
