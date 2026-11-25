package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ydm extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ a i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydm(a aVar, Continuation continuation) {
        super(2, continuation);
        this.i = aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ydm(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ydm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        a aVar = this.i;
        if (!z) {
            hzg.W(obj);
            yif yifVar = aVar.t;
            oee oeeVar = oee.b;
            this.h = true;
            obj = ((zif) yifVar).b(oeeVar, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) aVar.O.o.b.getValue()).booleanValue();
        if (zBooleanValue || zBooleanValue2) {
            of8 of8Var = aVar.Q;
            ozq ozqVar = of8Var.a;
            Boolean bool = Boolean.FALSE;
            kzq kzqVar = kzq.Apply;
            q4m q4mVar = q4m.b;
            of8Var.a.f(q4mVar, Boolean.valueOf(!((Boolean) ozqVar.a(q4mVar, bool, kzqVar)).booleanValue()), kzq.Apply);
        } else {
            aVar.L6(new ytm(UpsellTrigger.Feature.Paywall.AudioAlertsNavigatorToggleCta));
        }
        return Unit.a;
    }
}
