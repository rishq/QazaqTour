package defpackage;

import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.observations.domain.navigation.UploadEntryPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qhm implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ qhm(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        w3t w3tVar = w3t.b;
        gzm gzmVar = gzm.a;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(ud0.ScrimTap);
                break;
            case 1:
                function1.invoke(ud0.SwipeDown);
                break;
            case 2:
                function1.invoke(ud0.NoThanks);
                break;
            case 3:
                function1.invoke(Boolean.FALSE);
                break;
            case 4:
                function1.invoke(Boolean.TRUE);
                break;
            case 5:
                function1.invoke(w010.b);
                break;
            case 6:
                function1.invoke(w3tVar);
                break;
            case 7:
                function1.invoke(w3tVar);
                break;
            case 8:
                function1.invoke(l93.b);
                break;
            case 9:
                function1.invoke(rqm.a);
                break;
            case 10:
                function1.invoke(sqm.a);
                break;
            case 11:
                function1.invoke(qqm.a);
                break;
            case 12:
                vu9 vu9Var = wu9.c;
                function1.invoke(new wqm(bb20.G0(10, cv9.DAYS)));
                break;
            case 13:
                function1.invoke(pqm.a);
                break;
            case 14:
                function1.invoke(arm.a);
                break;
            case 15:
                function1.invoke(nqm.a);
                break;
            case 16:
                function1.invoke(oqm.a);
                break;
            case 17:
                function1.invoke(tqm.a);
                break;
            case 18:
                function1.invoke(omo.a);
                break;
            case 19:
                function1.invoke(ozm.a);
                break;
            case 20:
                function1.invoke(gzmVar);
                break;
            case 21:
                function1.invoke(gzmVar);
                break;
            case 22:
                function1.invoke(Boolean.TRUE);
                break;
            case 23:
                function1.invoke(Boolean.FALSE);
                break;
            case 24:
                function1.invoke(Boolean.FALSE);
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                function1.invoke(null);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                function1.invoke(CameraEntryPoint.Logbook);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                function1.invoke(UploadEntryPoint.Logbook);
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                function1.invoke(UpsellTrigger.Feature.Paywall.ObservationIdLogbook);
                break;
            default:
                function1.invoke(UpsellTrigger.Feature.Paywall.ObservationIdCamera);
                break;
        }
        return Unit.a;
    }
}
