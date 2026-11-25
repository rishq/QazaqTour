package defpackage;

import android.os.Process;
import android.os.SystemClock;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mcu implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ mcu(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(pcu.a, (byte) 0);
            case 1:
                return new a52(bdu.a, (byte) 0);
            case 2:
                return new a52(oov.a, (byte) 0);
            case 3:
                return Unit.a;
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                vbd vbdVar = ivu.K;
                return evu.a();
            case 7:
                return new HashSet();
            case 8:
                uos uosVar = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition", uosVar.b(wyu.class), new ceh[]{uosVar.b(pyu.class), uosVar.b(qyu.class), uosVar.b(syu.class), uosVar.b(vyu.class)}, new egh[]{new mgn("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition.Bottom", pyu.INSTANCE, new Annotation[0]), new mgn("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition.CommentHeader", qyu.INSTANCE, new Annotation[0]), new mgn("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition.None", syu.INSTANCE, new Annotation[0]), tyu.a}, new Annotation[0]);
            case 9:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition.Bottom", pyu.INSTANCE, new Annotation[0]);
            case 10:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition.CommentHeader", qyu.INSTANCE, new Annotation[0]);
            case 11:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ScrollPosition.None", syu.INSTANCE, new Annotation[0]);
            case 12:
                return Long.valueOf(SystemClock.currentThreadTimeMillis());
            case 13:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 14:
                return d6e.h(Process.myTid(), "/proc/self/task/", "/schedstat");
            case 15:
                return new a52(gdx.a, (byte) 0);
            case 16:
                return new ugv(1L);
            case 17:
                return new ydi(gdx.a, o9h.a);
            case 18:
                ArrayList arrayList = new ArrayList(5);
                for (int i = 0; i < 5; i++) {
                    arrayList.add(new qmt(i));
                }
                return arrayList;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return nie.v("com.qazaqtour.byot.data.nigel.model.SentenceUnitsApiModel", glv.values(), new String[]{"m", IntegerTokenConverter.CONVERTER_KEY}, new Annotation[][]{null, null});
            case 24:
                return kov.Companion.serializer();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return nie.v("com.qazaqtour.byot.data.model.ServiceCustomRoutesApiModelShared.AlertLevel", kov.values(), new String[]{"danger", "closure", "caution", "information"}, new Annotation[][]{null, null, null, null});
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return nie.v("com.qazaqtour.byot.data.model.ServiceCustomRoutesApiModelShared.RoutingMode", tov.values(), new String[]{"hike", "bike", "mtb", "car", "offroad"}, new Annotation[][]{null, null, null, null, null});
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(qqv.a, (byte) 0);
            default:
                return new a52(nqv.a, (byte) 0);
        }
    }
}
