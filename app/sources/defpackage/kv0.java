package defpackage;

import com.mapbox.common.MapboxServices;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v26 kv0[], still in use, count: 1, list:
  (r0v26 kv0[]) from 0x0188: CONSTRUCTOR (r0v26 kv0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:393) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kv0 {
    Unknown("unknown"),
    ActivitySearch("activity search"),
    CropRecording("crop recording"),
    CustomRoutes("custom routes"),
    DownloadArea("download area"),
    DownloadPark("download park"),
    ExploreMapCta("explore map cta"),
    Fab("fab"),
    Heatmaps("heatmaps"),
    HikeTogether("hike together"),
    ListDrawer("list drawer"),
    NavigatorMapCta("navigator map cta"),
    Nearby("nearby"),
    ObservationId("observation ID"),
    ReportConditions("report conditions"),
    RouteUpload("route upload"),
    Save("save"),
    Search(MapboxServices.SEARCH),
    SendToCoros("send to Coros"),
    SendToGarmin("send to Garmin"),
    StartNavigation("start navigation"),
    TagAFriend("tag a friend"),
    TakeMeThere("take me there"),
    TrailConditions("trail conditions"),
    TrailPins("trail pins"),
    UserProfileMoved("user profile moved");

    public static final jv0 Companion = new jv0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new kv0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public kv0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final kv0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (kv0 kv0Var : values()) {
                if (Intrinsics.f(kv0Var.getAnalyticsValue(), str)) {
                    if (kv0Var == null) {
                        return Unknown;
                    }
                    return kv0Var;
                }
            }
            kv0Var = null;
            if (kv0Var == null) {
                return Unknown;
            }
            return kv0Var;
        }
    }

    public static kv0 valueOf(String str) {
        return (kv0) Enum.valueOf(kv0.class, str);
    }

    public static kv0[] values() {
        return (kv0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
