package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v26 ig0[], still in use, count: 1, list:
  (r0v26 ig0[]) from 0x0188: CONSTRUCTOR (r0v26 ig0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:393) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes3.dex */
public final class ig0 {
    Unknown("unknown"),
    CustomRouteDownloadClicked("custom route download clicked"),
    CustomizeOnDesktopViewed("customize on desktop viewed"),
    DeleteClicked("delete clicked"),
    DescriptionExpanded("description expanded"),
    DuplicateRoute("duplicate route"),
    EditRouteClicked("edit route clicked"),
    ExploreRouteFile("explore route file"),
    GalleryTapped("gallery tapped"),
    GetDirectionsClicked("get directions clicked"),
    MapClicked("map clicked"),
    OverflowMenuClicked("overflow menu clicked"),
    PhotoSwiped("photo swiped"),
    PhotoTourStarted("photo tour started"),
    PoiClicked("poi clicked"),
    PrivacyLevelChanged("privacy level changed"),
    PrivacyLevelClicked("privacy level clicked"),
    SaveClicked("save clicked"),
    SendToGarmin("send to garmin"),
    ShareClicked("share clicked"),
    StaticMapClicked("static map clicked"),
    SuggestANewTrailSubmitted("suggest a new trail submitted"),
    SuggestAsANewTrailClicked("suggest as a new trail clicked"),
    TrailConditionsClicked("trail conditions clicked"),
    TrailPreviewStarted("trail preview started"),
    WaypointClicked("waypoint clicked");

    public static final hg0 Companion = new hg0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ig0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public ig0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ig0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ig0 ig0Var : values()) {
                if (Intrinsics.f(ig0Var.getAnalyticsValue(), str)) {
                    if (ig0Var == null) {
                        return Unknown;
                    }
                    return ig0Var;
                }
            }
            ig0Var = null;
            if (ig0Var == null) {
                return Unknown;
            }
            return ig0Var;
        }
    }

    public static ig0 valueOf(String str) {
        return (ig0) Enum.valueOf(ig0.class, str);
    }

    public static ig0[] values() {
        return (ig0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
