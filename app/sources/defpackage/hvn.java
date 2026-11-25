package defpackage;

import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.observations.domain.navigation.UploadEntryPoint;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hvn implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ObservationsActivity c;

    public /* synthetic */ hvn(ObservationsActivity observationsActivity, byte b) {
        this.b = b;
        this.c = observationsActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Continuation continuation = null;
        ObservationsActivity observationsActivity = this.c;
        switch (b) {
            case 0:
                UploadEntryPoint uploadEntryPoint = (UploadEntryPoint) obj;
                int i = ObservationsActivity.F;
                uploadEntryPoint.getClass();
                ln1.f0(vbh.B(observationsActivity.getLifecycle()), null, null, new rhm(observationsActivity, uploadEntryPoint, continuation, (byte) 12), 3);
                break;
            case 1:
                qn10 qn10Var = (qn10) obj;
                int i2 = ObservationsActivity.F;
                qn10Var.getClass();
                if (qn10Var instanceof ln10) {
                    ((emn) observationsActivity.x.getValue()).C6();
                }
                break;
            case 2:
                UpsellTrigger upsellTrigger = (UpsellTrigger) obj;
                int i3 = ObservationsActivity.F;
                upsellTrigger.getClass();
                if (upsellTrigger == UpsellTrigger.Feature.Paywall.ObservationIdLogbook) {
                    wpn wpnVar = (wpn) observationsActivity.A.getValue();
                    ln1.f0(a930.G(wpnVar), null, null, new opn(wpnVar, null, (byte) 1), 3);
                }
                Object value = observationsActivity.v.getValue();
                value.getClass();
                ((car) ((baw) value)).c(observationsActivity, upsellTrigger, observationsActivity.y);
                break;
            default:
                ln1.f0(szr.x(observationsActivity), null, null, new tim((Object) observationsActivity, obj, continuation, (byte) 22), 3);
                break;
        }
        return Unit.a;
    }
}
