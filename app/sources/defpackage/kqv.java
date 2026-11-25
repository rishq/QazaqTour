package defpackage;

import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kqv implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ kqv(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new ydi(gdx.a, new a52(nqv.a, (byte) 0));
            case 1:
                return tqv.Companion.serializer();
            case 2:
                return new a52(arv.a, (byte) 0);
            case 3:
                return new a52(uqv.a, (byte) 0);
            case 4:
                return new a52(nqv.a, (byte) 0);
            case 5:
                return new a52(xqv.a, (byte) 0);
            case 6:
                return new a52(gdx.a, (byte) 0);
            case 7:
                return nie.v("com.qazaqtour.qazaqtour.util.telemetry.export.sessionData.SessionDataExport.SessionDataSession.SessionAppState", tqv.values(), new String[]{"foreground", "background", "unknown"}, new Annotation[][]{null, null, null});
            case 8:
                gdx gdxVar = gdx.a;
                return new ydi(gdxVar, gdxVar);
            case 9:
                gdx gdxVar2 = gdx.a;
                return new ydi(gdxVar2, gdxVar2);
            case 10:
                gdx gdxVar3 = gdx.a;
                return new ydi(gdxVar3, gdxVar3);
            case 11:
                return new a52(uqv.a, (byte) 0);
            case 12:
                return new a52(rtw.a, (byte) 0);
            case 13:
                return new a52(rtw.a, (byte) 0);
            case 14:
                gdx gdxVar4 = gdx.a;
                return new ydi(gdxVar4, gdxVar4);
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return null;
            case 18:
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                uos uosVar = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.navtypes.SingleCommunityFeedPostFragmentLaunchConfiguration", uosVar.b(dew.class), new ceh[]{uosVar.b(ydw.class), uosVar.b(cew.class)}, new egh[]{wdw.a, aew.a}, new Annotation[0]);
            case 22:
                return wyu.Companion.serializer();
            case 23:
                return Unit.a;
            case 24:
                int i = SmartDownloadActivity.e;
                return Boolean.TRUE;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(gdx.a, (byte) 0);
            default:
                return Boolean.FALSE;
        }
    }
}
