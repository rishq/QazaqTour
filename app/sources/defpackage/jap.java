package defpackage;

import com.qazaqtour.qazaqtour.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jap implements add {
    public final /* synthetic */ ParkDownloadEducationActivity b;

    public jap(ParkDownloadEducationActivity parkDownloadEducationActivity) {
        this.b = parkDownloadEducationActivity;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        nap napVar = (nap) obj;
        if (napVar != null) {
            boolean z = napVar instanceof map;
            ParkDownloadEducationActivity parkDownloadEducationActivity = this.b;
            if (z) {
                int i = ParkDownloadEducationActivity.u;
                ((car) ((baw) parkDownloadEducationActivity.s.getValue())).c(parkDownloadEducationActivity, UpsellTrigger.Feature.Paywall.ParkDownloadEducationPageCta, parkDownloadEducationActivity.t);
            } else if (napVar instanceof lap) {
                parkDownloadEducationActivity.onBackPressed();
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
