package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import com.qazaqtour.infra.deeplink.navtypes.LogbookEntryPoint;
import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c3n implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ c3n(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(gdx.a, (byte) 0);
            case 1:
                return nie.v("com.qazaqtour.byot.data.nigel.model.NigelTaskStateApiModel", i3n.values(), new String[]{"pending", "running", "completed", "failed"}, new Annotation[][]{null, null, null, null});
            case 2:
                return new a52(dln.a, (byte) 0);
            case 3:
                return cln.Companion.serializer();
            case 4:
                return nie.v("com.qazaqtour.observations.data.models.ObservationApiResponse.Status", cln.values(), new String[]{"A", "P"}, new Annotation[][]{null, null});
            case 5:
                return new a52(skn.a, (byte) 0);
            case 6:
                return Unit.a;
            case 7:
                return b.d("", vlf.t);
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return new a52(kkn.a, (byte) 0);
            case 12:
                uos uosVar = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.navtypes.ObservationsDestination", uosVar.b(ywn.class), new ceh[]{uosVar.b(mwn.class), uosVar.b(own.class), uosVar.b(rwn.class), uosVar.b(uwn.class), uosVar.b(xwn.class)}, new egh[]{kwn.a, new mgn("com.qazaqtour.infra.deeplink.navtypes.ObservationsDestination.Education", own.INSTANCE, new Annotation[0]), pwn.a, swn.a, vwn.a}, new Annotation[0]);
            case 13:
                return CameraEntryPoint.Companion.serializer();
            case 14:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ObservationsDestination.Education", own.INSTANCE, new Annotation[0]);
            case 15:
                return LogbookEntryPoint.Companion.serializer();
            case 16:
                return ResultEntryPoint.Companion.serializer();
            case 17:
                return Unit.a;
            case 18:
                return syi.a;
            case 19:
                return 1;
            case 20:
                return new mgn("com.qazaqtour.outdoor.lens.domain.navigation.destination.OutdoorLensDestination.Landmark", ndo.INSTANCE, new Annotation[0]);
            case 21:
                return new mgn("com.qazaqtour.outdoor.lens.domain.navigation.destination.OutdoorLensDestination.Observations", odo.INSTANCE, new Annotation[0]);
            case 22:
                return new a52(yfo.a, (byte) 0);
            case 23:
                return new a52(bgo.a, (byte) 0);
            case 24:
                return new a52(kgo.a, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(mgo.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a52(dqo.a, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uos uosVar2 = tos.a;
                return new v1v("com.qazaqtour.overlays.data.model.OverlaysMetadataResponse.Legend", uosVar2.b(zpo.class), new ceh[]{uosVar2.b(upo.class), uosVar2.b(ypo.class)}, new egh[]{spo.a, wpo.a}, new Annotation[0]);
            default:
                return new a52(gdx.a, (byte) 0);
        }
    }
}
