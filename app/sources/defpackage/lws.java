package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lws implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ lws(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return Unit.a;
            case 3:
                return new a52(gdx.a, (byte) 1);
            case 4:
                return new a52(gdx.a, (byte) 1);
            case 5:
                return new a52(vwm.a, (byte) 1);
            case 6:
                i2t[] i2tVarArrValues = i2t.values();
                i2tVarArrValues.getClass();
                return new esa("com.alltrails.infra.purchases.domain.subscription.RenewalOffer.Type", i2tVarArrValues);
            case 7:
                f2t[] f2tVarArrValues = f2t.values();
                f2tVarArrValues.getClass();
                return new esa("com.alltrails.infra.purchases.domain.subscription.RenewalContextArea", f2tVarArrValues);
            case 8:
                return new mgn("com.alltrails.report.conditions.ui.navigation.ReportConditionsDestination.Conditions", q3t.INSTANCE, new Annotation[0]);
            case 9:
                return b.d("", vlf.t);
            case 10:
                return ResultEntryPoint._init_$_anonymous_();
            case 11:
                return b.d(Boolean.FALSE, vlf.t);
            case 12:
                return b.d(Boolean.FALSE, vlf.t);
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                return Unit.a;
            case 19:
                return new gut();
            case 20:
                return new a52(ojj.a, (byte) 0);
            case 21:
                return new a52(d0u.a, (byte) 0);
            case 22:
                return j1u.Companion.serializer();
            case 23:
                j1u[] j1uVarArrValues = j1u.values();
                j1uVarArrValues.getClass();
                return new esa("com.alltrails.byot.domain.draft.RouteHandleType", j1uVarArrValues);
            case 24:
                return new a52(z1u.a, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(w1u.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a52(f2u.a, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(u2u.a, (byte) 0);
            default:
                return new a52(p4u.a, (byte) 0);
        }
    }
}
