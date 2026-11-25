package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 es0[], still in use, count: 1, list:
  (r0v3 es0[]) from 0x00ba: CONSTRUCTOR (r0v3 es0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:187) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class es0 {
    Unknown("unknown"),
    ActivitiesFeed("activities feed"),
    ActivitiesSearch("activities search"),
    CustomRouteCreator("custom route creator"),
    ExploreListView("explore list view"),
    ExploreMapView("explore map view"),
    GlobalNav("global nav"),
    Homepage("homepage"),
    ImmersiveSearch("immersive search"),
    LocationFeed("location feed"),
    LocationPage("location-page"),
    ParksPage("parks page"),
    SavedTab("saved tab"),
    TrailPage("trail page");

    public static final ds0 Companion = new ds0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new es0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
    }

    public es0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static final es0 lookup(String str) {
        Companion.getClass();
        return ds0.a(str);
    }

    public static es0 valueOf(String str) {
        return (es0) Enum.valueOf(es0.class, str);
    }

    public static es0[] values() {
        return (es0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
