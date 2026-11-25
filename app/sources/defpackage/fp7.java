package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fp7 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ yq7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp7(yq7 yq7Var, Continuation continuation) {
        super(2, continuation);
        this.i = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new fp7(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((fp7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        Continuation continuation = null;
        yq7 yq7Var = this.i;
        if (!z) {
            hzg.W(obj);
            g830 g830Var = yq7Var.w;
            tee teeVar = tee.b;
            this.h = true;
            if (g830Var.k(teeVar, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        yq7Var.T6();
        dl20 dl20Var = yq7Var.h;
        dl20Var.getClass();
        dm7 dm7Var = new dm7(UpsellTrigger.Feature.Paywall.CustomRouteEditorUnlockCta);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(dm7Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) dm7Var, continuation, (byte) 29), 3);
        return Unit.a;
    }
}
