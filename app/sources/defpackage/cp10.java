package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cp10 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ kp10 i;
    public final /* synthetic */ UpsellTrigger.Behavioral j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp10(kp10 kp10Var, UpsellTrigger.Behavioral behavioral, Continuation continuation) {
        super(2, continuation);
        this.i = kp10Var;
        this.j = behavioral;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new cp10(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((cp10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            ep4 ep4Var = this.i.d;
            this.h = true;
            Object objB = ((fp4) ep4Var).a.b(this.j, this);
            if (objB != vo6Var) {
                objB = Unit.a;
            }
            if (objB == vo6Var) {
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
