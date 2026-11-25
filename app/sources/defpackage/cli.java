package defpackage;

import android.app.Activity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cli extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ Activity i;
    public final /* synthetic */ uad j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ i60 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cli(Activity activity, uad uadVar, Function1 function1, i60 i60Var, Continuation continuation) {
        super(2, continuation);
        this.i = activity;
        this.j = uadVar;
        this.k = function1;
        this.l = i60Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        cli cliVar = new cli(this.i, this.j, this.k, this.l, continuation);
        cliVar.h = obj;
        return cliVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((cli) create((hbd) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        hbd hbdVar = (hbd) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if (hbdVar != null) {
            boolean z = hbdVar instanceof gbd;
            uad uadVar = this.j;
            if (z) {
                Activity activity = this.i;
                if (activity != null) {
                    Object obj2 = ((wvh) this.l.b).get();
                    obj2.getClass();
                    ((car) ((baw) obj2)).c(activity, UpsellTrigger.Feature.Paywall.Map3DCta, null);
                    uadVar.B6();
                }
            } else if (hbdVar instanceof ebd) {
                uadVar.J4(((ebd) hbdVar).a);
                uadVar.B6();
            } else {
                if (!(hbdVar instanceof fbd)) {
                    k530.a();
                    return null;
                }
                Function1 function1 = this.k;
                if (function1 != null) {
                    function1.invoke(hbdVar);
                }
                uadVar.B6();
            }
        }
        return Unit.a;
    }
}
