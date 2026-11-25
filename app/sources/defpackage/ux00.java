package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.observations.domain.navigation.UploadEntryPoint;
import io.ktor.util.collections.ConcurrentSetKt;
import java.lang.annotation.Annotation;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ux00 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ux00(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(gdx.a, (byte) 0);
            case 1:
                return new a52(wy00.a, (byte) 0);
            case 2:
                return new a52(qy00.a, (byte) 0);
            case 3:
                return new a52(gdx.a, (byte) 0);
            case 4:
                return new a52(gdx.a, (byte) 0);
            case 5:
                return new HashSet();
            case 6:
                return new a52(cn3.V(new a52(cn3.V(new a52(cn3.V(ql9.a), (byte) 0)), (byte) 0)), (byte) 0);
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return new mgn("com.alltrails.debug.drawer.toolboxes.uiSandbox.UiSandboxScreen.Destination.ByComposeNav.ComposeDialogSamples", u910.INSTANCE, new Annotation[0]);
            case 10:
                return new mgn("com.alltrails.debug.drawer.toolboxes.uiSandbox.UiSandboxScreen.Destination.ByComposeNav.SizedImageScreen", v910.INSTANCE, new Annotation[0]);
            case 11:
                return new mgn("com.alltrails.debug.drawer.toolboxes.uiSandbox.UiSandboxScreen.Destination.ByComposeNav.UiSandbox", w910.INSTANCE, new Annotation[0]);
            case 12:
                return new mgn("com.alltrails.debug.drawer.toolboxes.uiSandbox.UiSandboxScreen.Destination.ByComposeNav.VideoSandbox", x910.INSTANCE, new Annotation[0]);
            case 13:
                return ConcurrentSetKt.ConcurrentSet();
            case 14:
                return ConcurrentSetKt.ConcurrentSet();
            case 15:
                return ConcurrentSetKt.ConcurrentSet();
            case 16:
                return ConcurrentSetKt.ConcurrentSet();
            case 17:
                return new a52(te10.a, (byte) 0);
            case 18:
                return new a52(gdx.a, (byte) 0);
            case 19:
                return new a52(jg10.a, (byte) 0);
            case 20:
                return UploadEntryPoint._init_$_anonymous_();
            case 21:
                return Unit.a;
            case 22:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.BandwidthMessage", fi10.INSTANCE, new Annotation[0]);
            case 23:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.LoadError", hi10.INSTANCE, new Annotation[0]);
            case 24:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.LogoutNeeded", ii10.INSTANCE, new Annotation[0]);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.OfflineMessage", ji10.INSTANCE, new Annotation[0]);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.ReminderAlreadyRequested", vi10.INSTANCE, new Annotation[0]);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.ReminderConfirmation", wi10.INSTANCE, new Annotation[0]);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new mgn("com.alltrails.shared.premium.upsell.ui.UpsellAlert.SatelliteMessage", xi10.INSTANCE, new Annotation[0]);
            default:
                return b.d(Boolean.FALSE, vlf.t);
        }
    }
}
