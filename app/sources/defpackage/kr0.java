package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v19 kr0[], still in use, count: 1, list:
  (r0v19 kr0[]) from 0x0113: CONSTRUCTOR (r0v19 kr0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:276) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kr0 {
    Unknown("unknown"),
    MobileActivity("mobile activity"),
    MobileAddPhotos("mobile add photos"),
    MobileCelebratoryScreen("mobile celebratory screen"),
    MobileDifficultyChips("mobile difficulty chips"),
    MobileIssueReported("mobile issue reported"),
    MobileNameTrip("mobile name trip"),
    MobileParkingChip("mobile parking chip"),
    MobileStarRating("mobile star rating"),
    MobileTextReview("mobile text review"),
    MobileTrailConditions("mobile trail conditions"),
    WebActivityType("web activity type"),
    WebActivityTypeAndTrailConditions("web activity type and trail conditions"),
    WebDifficultyChip("web difficulty chip"),
    WebParkingChips("web parking chips"),
    WebStarRating("web star rating"),
    WebStarRatingAndTextReview("web star rating and text review"),
    WebTextReview("web text review"),
    WebTrailConditions("web trail conditions");

    public static final jr0 Companion = new jr0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new kr0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1});
    }

    public kr0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final kr0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (kr0 kr0Var : values()) {
                if (Intrinsics.f(kr0Var.getAnalyticsValue(), str)) {
                    if (kr0Var == null) {
                        return Unknown;
                    }
                    return kr0Var;
                }
            }
            kr0Var = null;
            if (kr0Var == null) {
                return Unknown;
            }
            return kr0Var;
        }
    }

    public static kr0 valueOf(String str) {
        return (kr0) Enum.valueOf(kr0.class, str);
    }

    public static kr0[] values() {
        return (kr0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
