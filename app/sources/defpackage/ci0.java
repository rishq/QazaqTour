package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ci0[], still in use, count: 1, list:
  (r0v1 ci0[]) from 0x008f: CONSTRUCTOR (r0v1 ci0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:144) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ci0 {
    Unknown("unknown"),
    AdvancedRoutingEditor("advanced routing editor"),
    ExploreListView("explore list view"),
    ExploreMap("explore map"),
    NavigatorMapWithTrail("navigator map with trail"),
    NavigatorMapWithoutTrail("navigator map without trail"),
    SearchResult("search result"),
    TrailDetailsNavbar("trail details navbar"),
    TrailDetailsPageOverview("trail details page overview"),
    TrailMap("trail map"),
    WebHomepageButtonGroupBelowSearchBar("web homepage button group below search bar");

    public static final bi0 Companion = new bi0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ci0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10});
    }

    public ci0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final ci0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (ci0 ci0Var : values()) {
                if (Intrinsics.f(ci0Var.getAnalyticsValue(), str)) {
                    if (ci0Var == null) {
                        return Unknown;
                    }
                    return ci0Var;
                }
            }
            ci0Var = null;
            if (ci0Var == null) {
                return Unknown;
            }
            return ci0Var;
        }
    }

    public static ci0 valueOf(String str) {
        return (ci0) Enum.valueOf(ci0.class, str);
    }

    public static ci0[] values() {
        return (ci0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
