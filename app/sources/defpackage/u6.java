package defpackage;

import android.net.NetworkRequest;
import androidx.compose.runtime.b;
import io.ktor.util.date.DateJvmKt;
import java.lang.annotation.Annotation;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u6 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ u6(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Long.valueOf(DateJvmKt.getTimeMillis());
            case 1:
                return Unit.a;
            case 2:
                return new a52(gh.a, (byte) 0);
            case 3:
                return UUID.randomUUID().toString();
            case 4:
                return b.d(y9a.b, vlf.t);
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return new a52(xs.a, (byte) 0);
            case 10:
                return new a52(ojj.a, (byte) 0);
            case 11:
                return new a52(at.a, (byte) 0);
            case 12:
                return 16;
            case 13:
                return new NetworkRequest.Builder().addCapability(12).removeCapability(37).build();
            case 14:
                return a20.Companion.serializer();
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return Unit.a;
            case 18:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.AnalyticsPost", uosVar.b(qz0.class), new ceh[]{uosVar.b(pz0.class)}, new egh[]{nz0.a}, new Annotation[0]);
            case 19:
                of0[] of0VarArrValues = of0.values();
                of0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.CommunityPostContentTypeValues", of0VarArrValues);
            case 20:
                qf0[] qf0VarArrValues = qf0.values();
                qf0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.CommunityPostTypeValues", qf0VarArrValues);
            case 21:
                ol0[] ol0VarArrValues = ol0.values();
                ol0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.MapTypeValues", ol0VarArrValues);
            case 22:
                af0[] af0VarArrValues = af0.values();
                af0VarArrValues.getClass();
                return new esa("com.alltrails.alltrails.util.analytics.AnalyticsEnumerations.CommunityFeedLocationValues", af0VarArrValues);
            case 23:
                return Unit.a;
            case 24:
                return jj1.Companion.serializer();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return lj1.Companion.serializer();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return nie.v("com.alltrails.infra.purchases.data.renewal.ApiRenewalOffer.Context", jj1.values(), new String[]{"explore_page", "for_you_page", "disabling_autorenew", "rei_annual_opt_in", "deep_link"}, new Annotation[][]{null, null, null, null, null});
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return nie.v("com.alltrails.infra.purchases.data.renewal.ApiRenewalOffer.Name", lj1.values(), new String[]{"retention_30", "rei"}, new Annotation[][]{null, null});
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return nie.v("io.embrace.android.embracesdk.internal.capture.metadata.AppEnvironment.Environment", xm1.values(), new String[]{"dev", "prod", "UNKNOWN"}, new Annotation[][]{null, null, null});
            default:
                Pattern patternCompile = Pattern.compile("^[0-9a-fA-F]{32}$");
                patternCompile.getClass();
                return new Regex(patternCompile);
        }
    }
}
