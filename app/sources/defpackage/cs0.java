package defpackage;

import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v16 cs0[], still in use, count: 1, list:
  (r0v16 cs0[]) from 0x00de: CONSTRUCTOR (r0v16 cs0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:223) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cs0 {
    Unknown("unknown"),
    Address("address"),
    Area("area"),
    Attribute("attribute"),
    ExploreCollection("explore collection"),
    Filter("filter"),
    Guide("guide"),
    GuideIndex("guide index"),
    List("list"),
    Map(b40.PRESENTATION_TYPE_MAP),
    MultiDayRoute("multi day route"),
    Place("place"),
    Poi(StandardPoi.FEATURESET_ID),
    SponsoredList("sponsored list"),
    Track("track"),
    Trail("trail");

    public static final bs0 Companion = new bs0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new cs0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0});
    }

    public cs0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final cs0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (cs0 cs0Var : values()) {
                if (Intrinsics.f(cs0Var.getAnalyticsValue(), str)) {
                    if (cs0Var == null) {
                        return Unknown;
                    }
                    return cs0Var;
                }
            }
            cs0Var = null;
            if (cs0Var == null) {
                return Unknown;
            }
            return cs0Var;
        }
    }

    public static cs0 valueOf(String str) {
        return (cs0) Enum.valueOf(cs0.class, str);
    }

    public static cs0[] values() {
        return (cs0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
