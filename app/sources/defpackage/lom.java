package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.shared.premium.upsell.ui.embedded.NavigatorSelectRouteUpsell$Type;
import com.qazaqtour.shared.premium.upsell.ui.embedded.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lom extends v4e implements Function2 {
    public static final lom b = new lom(2, h.class, "onNavigatorSelectRouteAction", "onNavigatorSelectRouteAction(Lcom/qazaqtour/shared/premium/upsell/ui/embedded/infra/FeatureManagedEmbeddedViewModel;Lcom/qazaqtour/shared/premium/upsell/ui/embedded/NavigatorSelectRouteUpsell$Action;)V", 1);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        xgc xgcVar = (xgc) obj;
        kom komVar = (kom) obj2;
        xgcVar.getClass();
        komVar.getClass();
        if (xgcVar.i instanceof NavigatorSelectRouteUpsell$Type) {
            if (!komVar.equals(kom.a)) {
                k530.a();
                return null;
            }
            xgcVar.j.b(new w((byte) 26));
            xgcVar.F6(UpsellTrigger.Feature.Paywall.SelectRouteUpsellCta);
        }
        return Unit.a;
    }
}
