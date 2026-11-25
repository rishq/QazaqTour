package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.qazaqtour.qazaqtour.apiclient.BandwidthRetryPingImpl;
import com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.http.content.BlockingBridgeKt;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class au1 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ au1(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return new a52(nu1.a, (byte) 0);
            case 2:
                return Unit.a;
            case 3:
                return Unit.a;
            case 4:
                return new Handler(Looper.getMainLooper());
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return new mgn("com.qazaqtour.infra.auth.domain.AuthTrigger.AppOpen", bl2.INSTANCE, new Annotation[0]);
            case 9:
                return new mgn("com.qazaqtour.infra.auth.domain.AuthTrigger.ForcedLogOut.ExpiredToken", hl2.INSTANCE, new Annotation[0]);
            case 10:
                return new mgn("com.qazaqtour.infra.auth.domain.AuthTrigger.LogOut", ml2.INSTANCE, new Annotation[0]);
            case 11:
                return new mgn("com.qazaqtour.infra.auth.domain.AuthTrigger.Unknown", nl2.INSTANCE, new Annotation[0]);
            case 12:
                return new wrw(uq50.b(1308617531));
            case 13:
                return Unit.a;
            case 14:
                zx2[] zx2VarArrValues = zx2.values();
                zx2VarArrValues.getClass();
                return new esa("com.qazaqtour.growth.plus.upsell.data.upsellcooloff.BackOnlineUpsellState", zx2VarArrValues);
            case 15:
                return BandwidthRetryPingImpl.client_delegate$lambda$0();
            case 16:
                return null;
            case 17:
                return BlockingBridgeKt.isParkingAllowedFunction_delegate$lambda$0();
            case 18:
                return new a52(ojj.a, (byte) 0);
            case 19:
                return Unit.a;
            case 20:
                return CacheStorage.Companion.Unlimited$lambda$0();
            case 21:
                return j920.Companion.serializer();
            case 22:
                return CameraEntryPoint._init_$_anonymous_();
            case 23:
                tfj.i(new z(), "AppStartupInitializerApplicator", "Parallelizing app startup initialization? (true)", null, 12);
                return Boolean.TRUE;
            case 24:
                return new a52(j94.a.INSTANCE, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return na4.Lg;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(o9h.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return se4.Companion.serializer();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(gdx.a, (byte) 0);
            default:
                return nie.v("com.qazaqtour.shared.challenges.data.responses.ChallengeMetadataApiResponse.Status", se4.values(), new String[]{"upcoming", "active", "ended"}, new Annotation[][]{null, null, null});
        }
    }
}
