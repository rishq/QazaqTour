package defpackage;

import io.ktor.http.FileContentTypeKt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jyb implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ jyb(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(gdx.a, (byte) 0);
            case 1:
                return new a52(gdx.a, (byte) 0);
            case 2:
                return new a52(uxb.a, (byte) 0);
            case 3:
                return new a52(nxb.d, (byte) 0);
            case 4:
                return new mgn("com.alltrails.explore.search.data.model.response.ExploreSuggestionsResponseApiModel.UnknownCuratedListInfo", nyb.INSTANCE, new Annotation[0]);
            case 5:
                return j920.Companion.serializer();
            case 6:
                return j920.Companion.serializer();
            case 7:
                return new mgn("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.Error.CrossPlatformCannotCancelIos", occ.INSTANCE, new Annotation[0]);
            case 8:
                return new mgn("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.Error.CrossPlatformCannotCancelWeb", pcc.INSTANCE, new Annotation[0]);
            case 9:
                return new mgn("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.Error.FailedToCancelWebSub", qcc.INSTANCE, new Annotation[0]);
            case 10:
                return new mgn("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.Error.FailedToClaimWebRetentionDiscount", rcc.INSTANCE, new Annotation[0]);
            case 11:
                return nnx.Companion.serializer();
            case 12:
                return nnx.Companion.serializer();
            case 13:
                return new mgn("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.RoutedToStoreForCancellation", zcc.INSTANCE, new Annotation[0]);
            case 14:
                return nnx.Companion.serializer();
            case 15:
                return nnx.Companion.serializer();
            case 16:
                return k7b.Companion.serializer();
            case 17:
                return nnx.Companion.serializer();
            case 18:
                return nnx.Companion.serializer();
            case 19:
                return nnx.Companion.serializer();
            case 20:
                return nnx.Companion.serializer();
            case 21:
                return nnx.Companion.serializer();
            case 22:
                return new a52(chv.a, (byte) 0);
            case 23:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.FeedPostDeepLink", uosVar.b(inc.class), new ceh[]{uosVar.b(hnc.class)}, new egh[]{fnc.a}, new Annotation[0]);
            case 24:
                return new a52(gdx.a, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new a52(gdx.a, (byte) 0);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a52(duc.a, (byte) 0);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a52(ojj.a, (byte) 0);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a52(otc.a, (byte) 0);
            default:
                return FileContentTypeKt.contentTypesByExtensions_delegate$lambda$1();
        }
    }
}
