package defpackage;

import com.qazaqtour.qazaqtour.apiclient.EndpointUpdatePrivacyPolicy;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y420 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ z420 i;
    public final /* synthetic */ a j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y420(z420 z420Var, a aVar, Continuation continuation) {
        super(2, continuation);
        this.i = z420Var;
        this.j = aVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new y420(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((y420) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            z420 z420Var = this.i;
            IQazaqTourService iQazaqTourService = z420Var.w;
            long jP = z420Var.t.a.k.p();
            EndpointUpdatePrivacyPolicy.UpdatePrivacyPolicyRequest updatePrivacyPolicyRequest = new EndpointUpdatePrivacyPolicy.UpdatePrivacyPolicyRequest(new g420(null, null, new sh6(null, null, null, null, new isy(l7r.a(this.j)))), true);
            this.h = true;
            obj = iQazaqTourService.updatePrivacyPolicy(jP, updatePrivacyPolicyRequest, this);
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
        lbt lbtVar = (lbt) obj;
        if (lbtVar.a.b()) {
            return Unit.a;
        }
        k530.d(fbu.f(lbtVar.a.e, "Bulk privacy update failed: "));
        return null;
    }
}
