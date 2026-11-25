package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v25 km0[], still in use, count: 1, list:
  (r0v25 km0[]) from 0x0179: CONSTRUCTOR (r0v25 km0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:378) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class km0 {
    Unknown("unknown"),
    Activity(ggz.ACTIVITY),
    AddRoute("add route"),
    AddWaypoint("add waypoint"),
    Alerts("alerts"),
    AlongTheTrailShowMore("along the trail show more"),
    AppleWatch("apple watch"),
    AudioAlerts("audio alerts"),
    AutoPause("auto pause"),
    ChangePrivacyLevel("change privacy level"),
    ChangeRoute("change route"),
    ClimbList("climb list"),
    ConnectWatch("connect watch"),
    DrivingDirections("driving directions"),
    GpsDetails("gps details"),
    KeepScreenOn("keep screen on"),
    LiveShare("live share"),
    MinimizeNavigator("minimize navigator"),
    NavigationSettings("navigation settings"),
    RouteDirections("route directions"),
    Share("share"),
    TrailConditions("trail conditions"),
    TrailOverview("trail overview"),
    TurnByTurn("turn by turn"),
    WrongTurnAlerts("wrong turn alerts");

    public static final jm0 Companion = new jm0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new km0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public km0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final km0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (km0 km0Var : values()) {
                if (Intrinsics.f(km0Var.getAnalyticsValue(), str)) {
                    if (km0Var == null) {
                        return Unknown;
                    }
                    return km0Var;
                }
            }
            km0Var = null;
            if (km0Var == null) {
                return Unknown;
            }
            return km0Var;
        }
    }

    public static km0 valueOf(String str) {
        return (km0) Enum.valueOf(km0.class, str);
    }

    public static km0[] values() {
        return (km0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
