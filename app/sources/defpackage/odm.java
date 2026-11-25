package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class odm extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ a i;
    public final /* synthetic */ UpsellTrigger.Feature.Paywall j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odm(a aVar, UpsellTrigger.Feature.Paywall paywall, Continuation continuation) {
        super(2, continuation);
        this.i = aVar;
        this.j = paywall;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new odm(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((odm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        UpsellTrigger.Feature.Paywall paywall = this.j;
        a aVar = this.i;
        if (!z) {
            hzg.W(obj);
            yif yifVar = aVar.t;
            bge b = paywall.getB();
            this.h = true;
            obj = ((zif) yifVar).b(b, this);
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
        if (((Boolean) obj).booleanValue()) {
            dgh[] dghVarArr = a.q2;
            aVar.L6(stm.a);
        } else {
            ytm ytmVar = new ytm(paywall);
            dgh[] dghVarArr2 = a.q2;
            aVar.L6(ytmVar);
        }
        return Unit.a;
    }
}
