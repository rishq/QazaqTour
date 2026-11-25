package defpackage;

import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k4p implements add {
    public final /* synthetic */ ParkActivity b;

    public k4p(ParkActivity parkActivity) {
        this.b = parkActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        nap napVar = (nap) obj;
        if (napVar != null) {
            boolean z = napVar instanceof map;
            ParkActivity parkActivity = this.b;
            if (z) {
                baw bawVar = parkActivity.t;
                if (bawVar == null) {
                    Intrinsics.l("showUpsellUseCase");
                    throw null;
                }
                ((car) bawVar).c(parkActivity, UpsellTrigger.Feature.Paywall.ParkDownloadCta, parkActivity.H);
            } else if (napVar instanceof lap) {
                dol dolVar = parkActivity.v;
                if (dolVar == null) {
                    Intrinsics.l("navController");
                    throw null;
                }
                if (!dolVar.b.C()) {
                    parkActivity.finish();
                }
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
