package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 at0[], still in use, count: 1, list:
  (r0v3 at0[]) from 0x00ba: CONSTRUCTOR (r0v3 at0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:187) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class at0 {
    Unknown("unknown"),
    Contact("contact"),
    Facilities("facilities"),
    ForYouPageListPage("for you page list page"),
    GettingThere("getting there"),
    NavigatorPoiList("navigator poi list"),
    Overview("overview"),
    Reviews("reviews"),
    SavedListsPage("saved lists page"),
    SponsoredList("sponsored list"),
    Tips("tips"),
    TopTrails("top trails"),
    TrailDetailsDescription("trail details description"),
    Waypoints("waypoints");

    public static final zs0 Companion = new zs0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new at0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
    }

    public at0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final at0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (at0 at0Var : values()) {
                if (Intrinsics.f(at0Var.getAnalyticsValue(), str)) {
                    if (at0Var == null) {
                        return Unknown;
                    }
                    return at0Var;
                }
            }
            at0Var = null;
            if (at0Var == null) {
                return Unknown;
            }
            return at0Var;
        }
    }

    public static at0 valueOf(String str) {
        return (at0) Enum.valueOf(at0.class, str);
    }

    public static at0[] values() {
        return (at0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
