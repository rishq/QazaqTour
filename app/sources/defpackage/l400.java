package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l400 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ n500 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l400(n500 n500Var, Continuation continuation) {
        super(2, continuation);
        this.i = n500Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new l400(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((l400) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        Continuation continuation = null;
        n500 n500Var = this.i;
        if (!z) {
            hzg.W(obj);
            yif yifVar = n500Var.p;
            nfe nfeVar = nfe.b;
            this.h = true;
            obj = ((zif) yifVar).b(nfeVar, this);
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
        dl20 dl20Var = n500Var.c;
        byte b = 29;
        if (zBooleanValue) {
            dl20Var.getClass();
            qxa qxaVar = dl20Var.c;
            c300 c300Var = c300.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(c300Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, c300Var, continuation, b), 3);
        } else {
            dl20Var.getClass();
            l300 l300Var = new l300(UpsellTrigger.Feature.Paywall.SendToCorosCta);
            qxa qxaVar2 = dl20Var.c;
            if (qxaVar2 != null) {
                ((p8b) qxaVar2).b(l300Var);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, l300Var, continuation, b), 3);
        }
        return Unit.a;
    }
}
