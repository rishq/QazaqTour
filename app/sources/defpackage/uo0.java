package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uo0[], still in use, count: 1, list:
  (r0v1 uo0[]) from 0x0082: CONSTRUCTOR (r0v1 uo0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:131) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uo0 {
    Unknown("unknown"),
    ExploreListView("explore list view"),
    ExploreMapView("explore map view"),
    ExploreTab("explore tab"),
    ParksIndexPreview("parks index preview"),
    SavedCompleted("saved completed"),
    SavedDownloads("saved downloads"),
    SavedLists("saved lists"),
    SavedParks("saved parks"),
    TrailPage("trail page");

    public static final to0 Companion = new to0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new uo0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9});
    }

    public uo0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final uo0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (uo0 uo0Var : values()) {
                if (Intrinsics.f(uo0Var.getAnalyticsValue(), str)) {
                    if (uo0Var == null) {
                        return Unknown;
                    }
                    return uo0Var;
                }
            }
            uo0Var = null;
            if (uo0Var == null) {
                return Unknown;
            }
            return uo0Var;
        }
    }

    public static uo0 valueOf(String str) {
        return (uo0) Enum.valueOf(uo0.class, str);
    }

    public static uo0[] values() {
        return (uo0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
