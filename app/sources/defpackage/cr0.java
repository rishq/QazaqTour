package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v16 cr0[], still in use, count: 1, list:
  (r0v16 cr0[]) from 0x00de: CONSTRUCTOR (r0v16 cr0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:223) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cr0 {
    Unknown("unknown"),
    PoiPage("POI page"),
    ActivityDetails("activity details"),
    ConditionReportDetails("condition report details"),
    ContributeWebPage("contribute web page"),
    Feed("feed"),
    FollowingFeed("following feed"),
    List("list"),
    LocationFeed("location feed"),
    LocationWebPage("location web page"),
    MapDetails("map details"),
    PhotoGallery("photo gallery"),
    Portal("portal"),
    ThirdPartyProfile("third party profile"),
    TrailDetails("trail details"),
    WaypointDetails("waypoint details");

    public static final br0 Companion = new br0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new cr0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0});
    }

    public cr0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final cr0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (cr0 cr0Var : values()) {
                if (Intrinsics.f(cr0Var.getAnalyticsValue(), str)) {
                    if (cr0Var == null) {
                        return Unknown;
                    }
                    return cr0Var;
                }
            }
            cr0Var = null;
            if (cr0Var == null) {
                return Unknown;
            }
            return cr0Var;
        }
    }

    public static cr0 valueOf(String str) {
        return (cr0) Enum.valueOf(cr0.class, str);
    }

    public static cr0[] values() {
        return (cr0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
