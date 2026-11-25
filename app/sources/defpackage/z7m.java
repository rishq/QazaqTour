package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z7m extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ NavigatorComposeFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7m(NavigatorComposeFragment navigatorComposeFragment, Continuation continuation) {
        super(2, continuation);
        this.i = navigatorComposeFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new z7m(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((z7m) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.i;
        if (!z) {
            hzg.W(obj);
            g1s g1sVar = navigatorComposeFragment.l0().E;
            this.h = true;
            obj = cn3.O(g1sVar, this);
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
        npm npmVar = (npm) obj;
        if (npmVar != null) {
            MapIdentifier mapIdentifier = npmVar.j;
            Long trailRemoteId = mapIdentifier.getTrailRemoteId();
            navigatorComposeFragment.z0(mapIdentifier, new UpsellTrigger.Feature.PaywallWithParams.MapViewDownloadCta(trailRemoteId != null ? new v30(trailRemoteId.longValue()) : null));
        }
        return Unit.a;
    }
}
