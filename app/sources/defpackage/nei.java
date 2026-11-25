package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.alltrails.community.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.navigator.liveshare.ui.LiveShareExpiringLinkDialog;
import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nei implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ nei(byte b) {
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
                return new a52(ojj.a, (byte) 0);
            case 3:
                return new a52(ahi.a, (byte) 0);
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                return new LiveShareExpiringLinkDialog();
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return new LiveShareIntroScreen();
            case 18:
                uos uosVar = tos.a;
                return new v1v("com.alltrails.infra.deeplink.navtypes.LoadConfig", uosVar.b(qzi.class), new ceh[]{uosVar.b(yyi.class), uosVar.b(czi.class), uosVar.b(fzi.class), uosVar.b(gzi.class), uosVar.b(hzi.class), uosVar.b(kzi.class), uosVar.b(nzi.class), uosVar.b(ozi.class), uosVar.b(pzi.class)}, new egh[]{wyi.a, azi.a, dzi.a, new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.Empty", gzi.INSTANCE, new Annotation[0]), new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.Favorites", hzi.INSTANCE, new Annotation[0]), izi.a, lzi.a, new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.NearbyTrails", ozi.INSTANCE, new Annotation[0]), new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.OfflineMaps", pzi.INSTANCE, new Annotation[0])}, new Annotation[0]);
            case 19:
                return new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.Empty", gzi.INSTANCE, new Annotation[0]);
            case 20:
                return new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.Favorites", hzi.INSTANCE, new Annotation[0]);
            case 21:
                return new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.NearbyTrails", ozi.INSTANCE, new Annotation[0]);
            case 22:
                return new mgn("com.alltrails.infra.deeplink.navtypes.LoadConfig.OfflineMaps", pzi.INSTANCE, new Annotation[0]);
            case 23:
                return null;
            case 24:
                js1 js1Var = new js1();
                js1Var.a = dr9.c;
                return js1Var;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                fv5 fv5Var = LocalFeedSearchFragment.k;
                return b.d(Boolean.FALSE, vlf.t);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                u7e u7eVar = new u7e();
                u7eVar.a = "Unknown";
                return u7eVar;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                throw new IllegalStateException("Must provide logWriter instance!");
            default:
                throw new IllegalStateException("Unexpected access to LocalNavAnimatedContentScope. You should only access LocalNavAnimatedContentScope inside a NavEntry passed to NavDisplay. AnimatedContentScope in OverlayScenes are no-op.");
        }
    }
}
