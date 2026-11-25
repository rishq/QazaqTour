package defpackage;

import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ery implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ery(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return new a52(gdx.a, (byte) 0);
            case 1:
                throw new IllegalStateException("No PreferenceDelegate provided");
            case 2:
                throw new IllegalStateException("No Datastore provided");
            case 3:
                return new mgn("com.alltrails.debug.drawer.toolboxes.denali.ToolboxDenaliScreen.Route.Hub", a2z.INSTANCE, new Annotation[0]);
            case 4:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.AnalyticsToolboxDestination", d2z.INSTANCE, new Annotation[0]);
            case 5:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ArFinderToolboxDestination", e2z.INSTANCE, new Annotation[0]);
            case 6:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.AuthToolboxDestination", f2z.INSTANCE, new Annotation[0]);
            case 7:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.BatterySaverToolboxDestination", g2z.INSTANCE, new Annotation[0]);
            case 8:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.CurrentUserToolboxDestination", i2z.INSTANCE, new Annotation[0]);
            case 9:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.DeeplinkToolboxDestination", j2z.INSTANCE, new Annotation[0]);
            case 10:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.DownloadToolboxDestination", k2z.INSTANCE, new Annotation[0]);
            case 11:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ExperimentsToolboxDestination", l2z.INSTANCE, new Annotation[0]);
            case 12:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ExploreToolboxDestination", m2z.INSTANCE, new Annotation[0]);
            case 13:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ForYouToolboxDestination", n2z.INSTANCE, new Annotation[0]);
            case 14:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.MapToolboxDestination", o2z.INSTANCE, new Annotation[0]);
            case 15:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.MediaToolboxDestination", p2z.INSTANCE, new Annotation[0]);
            case 16:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.NavigatorSandboxToolboxDestination", q2z.INSTANCE, new Annotation[0]);
            case 17:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.NavigatorToolboxDestination", r2z.INSTANCE, new Annotation[0]);
            case 18:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.NetworkToolboxDestination", s2z.INSTANCE, new Annotation[0]);
            case 19:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ObservationsToolboxDestination", t2z.INSTANCE, new Annotation[0]);
            case 20:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ParkAndAreaToolboxDestination", u2z.INSTANCE, new Annotation[0]);
            case 21:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ParkPassportToolboxDestination", v2z.INSTANCE, new Annotation[0]);
            case 22:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.PermitsToolboxDestination", w2z.INSTANCE, new Annotation[0]);
            case 23:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.PinToolboxDestination", x2z.INSTANCE, new Annotation[0]);
            case 24:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.SharedPrefsToolboxDestination", y2z.INSTANCE, new Annotation[0]);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.SyncToolboxDestination", z2z.INSTANCE, new Annotation[0]);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.ToolboxDenaliDestination", a3z.INSTANCE, new Annotation[0]);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.TooltipToolboxDestination", b3z.INSTANCE, new Annotation[0]);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.UiSandboxDestination", c3z.INSTANCE, new Annotation[0]);
            default:
                return new mgn("com.alltrails.debug.drawer.toolboxes.ToolboxDestination.UpsellToolboxDestination", d3z.INSTANCE, new Annotation[0]);
        }
    }
}
