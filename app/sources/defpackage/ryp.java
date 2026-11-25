package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.trails.ui.playpause.PlayPauseComponent;
import java.lang.annotation.Annotation;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ryp implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ryp(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return b.d(Boolean.FALSE, vlf.t);
            case 1:
                return b.d(Boolean.FALSE, vlf.t);
            case 2:
                return b.d(Boolean.FALSE, vlf.t);
            case 3:
                return new a52(gd00.a, (byte) 0);
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return b.d(Boolean.TRUE, vlf.t);
            case 7:
                return new a52(g8q.a, (byte) 0);
            case 8:
                am0[] am0VarArrValues = am0.values();
                am0VarArrValues.getClass();
                return new esa("com.qazaqtour.qazaqtour.util.analytics.AnalyticsEnumerations.NavigatedFromValues", am0VarArrValues);
            case 9:
                pi9 pi9Var = pi9.a;
                return yn8.b;
            case 10:
                int i = PlayPauseComponent.c;
                return Unit.a;
            case 11:
                int i2 = PlayPauseComponent.c;
                return Unit.a;
            case 12:
                return new ov3();
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                kuq[] kuqVarArrValues = kuq.values();
                kuqVarArrValues.getClass();
                return new esa("com.qazaqtour.byot.domain.draft.PolylineFormatId", kuqVarArrValues);
            case 18:
                return Unit.a;
            case 19:
                return new HashSet();
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return gir.Companion.serializer();
            case 24:
                return nie.v("com.qazaqtour.shared.page.ui.data.dto.ProgressTrackerStateDto", gir.values(), new String[]{"in_progress", "completed"}, new Annotation[][]{null, null});
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return new pur();
        }
    }
}
