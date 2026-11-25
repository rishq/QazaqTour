package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jz5 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ nz5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz5(nz5 nz5Var, Continuation continuation) {
        super(2, continuation);
        this.i = nz5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new jz5(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jz5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        UpsellTrigger.Feature.Paywall paywall;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            nz5 nz5Var = this.i;
            int i = iz5.a[((oz5) nz5Var.t.getValue()).b.a().ordinal()];
            if (i == 1) {
                paywall = UpsellTrigger.Feature.Paywall.SendToGarminCta;
            } else {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                paywall = UpsellTrigger.Feature.Paywall.SendToCorosCta;
            }
            m4w m4wVar = nz5Var.v;
            xy5 xy5Var = new xy5(paywall);
            this.h = true;
            if (m4wVar.emit(xy5Var, this) == vo6Var) {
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
