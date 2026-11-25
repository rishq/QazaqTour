package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ja7 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ ka7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja7(ka7 ka7Var, Continuation continuation) {
        super(2, continuation);
        this.i = ka7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ja7(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ja7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        Continuation continuation = null;
        ka7 ka7Var = this.i;
        if (!z) {
            hzg.W(obj);
            yif yifVar = ka7Var.m;
            ofe ofeVar = ofe.b;
            this.h = true;
            obj = ((zif) yifVar).b(ofeVar, this);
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
        dl20 dl20Var = ka7Var.j;
        byte b = 29;
        if (zBooleanValue) {
            dl20Var.getClass();
            i97 i97Var = new i97(ka7Var.H);
            qxa qxaVar = dl20Var.c;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(i97Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, i97Var, continuation, b), 3);
        } else {
            dl20Var.getClass();
            v97 v97Var = new v97(UpsellTrigger.Feature.Paywall.SendToGarminCta);
            qxa qxaVar2 = dl20Var.c;
            if (qxaVar2 != null) {
                ((p8b) qxaVar2).b(v97Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, v97Var, continuation, b), 3);
        }
        return Unit.a;
    }
}
