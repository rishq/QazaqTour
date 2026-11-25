package defpackage;

import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class auz implements add {
    public final /* synthetic */ TrailDetailsFragment b;

    public auz(TrailDetailsFragment trailDetailsFragment) {
        this.b = trailDetailsFragment;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ymj ymjVar = (ymj) obj;
        if (ymjVar != null) {
            boolean z = ymjVar instanceof wmj;
            TrailDetailsFragment trailDetailsFragment = this.b;
            if (z) {
                trailDetailsFragment.T0(new UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta(trailDetailsFragment.v0()));
            } else if (ymjVar instanceof xmj) {
                wtz wtzVar = TrailDetailsFragment.A2;
                vnz vnzVar = (vnz) trailDetailsFragment.w0().m.b.getValue();
                if (vnzVar instanceof unz) {
                    TrailDetailsFragment.S0(trailDetailsFragment, null, ((unz) vnzVar).a.c, ((xmj) ymjVar).a, 1);
                }
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
