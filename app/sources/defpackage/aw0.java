package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v31 aw0[], still in use, count: 1, list:
  (r0v31 aw0[]) from 0x01df: CONSTRUCTOR (r0v31 aw0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:480) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class aw0 {
    Unknown("unknown"),
    AddToCompleted("add to completed"),
    AddToList("add to list"),
    CustomizeMap("customize map"),
    DownloadInApp("download in app"),
    DownloadOverflowMenuButton("download overflow menu button"),
    DownloadRoute("download route"),
    ExportMapFile("export map file"),
    GetDirections("get directions"),
    LiveShareInApp("live share in app"),
    MapLayer("map layer"),
    MarkTrailAsComplete("mark trail as complete"),
    Navigate("navigate"),
    OpenInApp("open in app"),
    OpenMap("open map"),
    ParkOrLocationLinkClicked("park or location link clicked"),
    PhotoClicked("photo clicked"),
    Print("print"),
    RemoveFromCompleted("remove from completed"),
    Save("save"),
    SendToGarmin("send to garmin"),
    Share("share"),
    ShowAllReviews("show all reviews"),
    ShowMoreDetails("show more details"),
    SuggestEdit("suggest edit"),
    SurfaceTypeShowAsMapTapped("surface type show as map tapped"),
    TerrainTrailConditionsTapped("terrain trail conditions tapped"),
    ThreeDMapButton("three d map button"),
    TrailMapButtonClicked("trail map button clicked"),
    ViewMap("view map"),
    ViewPhotos("view photos");

    public static final zv0 Companion = new zv0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new aw0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public aw0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final aw0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (aw0 aw0Var : values()) {
                if (Intrinsics.f(aw0Var.getAnalyticsValue(), str)) {
                    if (aw0Var == null) {
                        return Unknown;
                    }
                    return aw0Var;
                }
            }
            aw0Var = null;
            if (aw0Var == null) {
                return Unknown;
            }
            return aw0Var;
        }
    }

    public static aw0 valueOf(String str) {
        return (aw0) Enum.valueOf(aw0.class, str);
    }

    public static aw0[] values() {
        return (aw0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
