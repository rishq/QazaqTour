package defpackage;

import android.app.Activity;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cjm implements add {
    public final /* synthetic */ djm b;

    public cjm(djm djmVar) {
        this.b = djmVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        wnq wnqVar = (wnq) obj;
        if (wnqVar != null) {
            boolean z = wnqVar instanceof vnq;
            djm djmVar = this.b;
            if (z) {
                Activity activityP = vzd.p(djmVar.a);
                if (activityP != null) {
                    gn.n(activityP, ((vnq) wnqVar).a);
                }
            } else if (wnqVar instanceof tnq) {
                gn.o(djmVar.a, ((tnq) wnqVar).a);
            } else if (wnqVar instanceof snq) {
                ((NavigatorComposeFragment) djmVar.c).z0(((snq) wnqVar).a, UpsellTrigger.Feature.Paywall.PoiTrailDownloadCta);
            } else if (wnqVar instanceof unq) {
                djmVar.d.invoke();
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
