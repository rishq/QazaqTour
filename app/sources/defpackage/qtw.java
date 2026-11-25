package defpackage;

import androidx.compose.runtime.b;
import io.ktor.server.http.content.StaticContentResolutionKt;
import io.ktor.util.CryptoKt;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qtw implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ qtw(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return utw.Companion.serializer();
            case 1:
                return new a52(huw.a, (byte) 0);
            case 2:
                return new a52(ha2.a, (byte) 0);
            case 3:
                return new a52(bdi.a, (byte) 0);
            case 4:
                return new a52(ha2.a, (byte) 0);
            case 5:
                return new yks();
            case 6:
                return new a52(sug.a, (byte) 0);
            case 7:
                return new a52(gdx.a, (byte) 0);
            case 8:
                return glv.Companion.serializer();
            case 9:
                return new a52(txw.a, (byte) 0);
            case 10:
                y.e("StartActivity", "Completed resuming mapbox downloads");
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return CryptoKt.generateNonce();
            case 13:
                return CryptoKt.generateNonce();
            case 14:
                return StaticContentResolutionKt.resourceCache_delegate$lambda$3();
            case 15:
                return b.d(Boolean.FALSE, vlf.t);
            case 16:
                return new ydi(gdx.a, dtw.a);
            case 17:
                return new a52(wsh.a, (byte) 0);
            case 18:
                return new ydi(gdx.a, lic.a);
            case 19:
                return ffc.Companion.serializer();
            case 20:
                return dss.Companion.serializer();
            case 21:
                return new mgn("com.alltrails.feature.subscription.mgmt.ui.SubManagementRoute.UpdateWebPayment", qgx.INSTANCE, new Annotation[0]);
            case 22:
                return new a52(vjx.a, (byte) 0);
            case 23:
                return new d0r("alltrails_subscription_cache_map");
            case 24:
                return new d0r("alltrails_subscription_cache_timestamp");
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return nnx.Companion.serializer();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return qkx.Companion.serializer();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return smx.Companion.serializer();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return dkx.Companion.serializer();
            default:
                dkx[] dkxVarArrValues = dkx.values();
                dkxVarArrValues.getClass();
                return new esa("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo.DiscountSource", dkxVarArrValues);
        }
    }
}
