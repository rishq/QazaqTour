package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v18 kp0[], still in use, count: 1, list:
  (r0v18 kp0[]) from 0x0100: CONSTRUCTOR (r0v18 kp0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:257) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kp0 {
    Unknown("unknown"),
    CustomRouteBuilder("custom route builder"),
    ExploreMapDefaultState("explore map default state"),
    ExploreMapPoiCard("explore map poi card"),
    ExploreMapPoiFocusedState("explore map poi focused state"),
    LiveActivityAlert("live activity alert"),
    NavigatorMapAlert("navigator map alert"),
    NavigatorMapArea("navigator map area"),
    NavigatorMapDrawer("navigator map drawer"),
    NavigatorMapPoiPill("navigator map poi pill"),
    NavigatorMapPolyline("navigator map polyline"),
    NavigatorMapSearchResult("navigator map search result"),
    PushNotificationAlert("push notification alert"),
    TapAnywhereMenu("tap anywhere menu"),
    TrailCardLinkBelowRouteCard("trail card link below route card"),
    TrailCardOverflowLinkBelowRouteCard("trail card overflow link below route card"),
    TrailCardRouteCard("trail card route card"),
    TrailPageMapPoiPill("trail page map poi pill");

    public static final jp0 Companion = new jp0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new kp0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0});
    }

    public kp0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final kp0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (kp0 kp0Var : values()) {
                if (Intrinsics.f(kp0Var.getAnalyticsValue(), str)) {
                    if (kp0Var == null) {
                        return Unknown;
                    }
                    return kp0Var;
                }
            }
            kp0Var = null;
            if (kp0Var == null) {
                return Unknown;
            }
            return kp0Var;
        }
    }

    public static kp0 valueOf(String str) {
        return (kp0) Enum.valueOf(kp0.class, str);
    }

    public static kp0[] values() {
        return (kp0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
