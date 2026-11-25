package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 eo0[], still in use, count: 1, list:
  (r0v4 eo0[]) from 0x00cb: CONSTRUCTOR (r0v4 eo0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:204) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class eo0 {
    Unknown("unknown"),
    ActiveRecordingNavigatorMap("active recording navigator map"),
    ActivityPhotoPrompt("activity photo prompt"),
    AlternateIdentification("alternate identification"),
    CameraState("camera state"),
    DeepLink("deep link"),
    LogbookPriorIdentification("logbook prior identification"),
    LogbookPriorOfflineEntry("logbook prior offline entry"),
    LogbookUpload("logbook upload"),
    Notification("notification"),
    ObservationIdResultsPage("observation ID results page"),
    OverviewTab("overview tab"),
    PostReviewDetection("post review detection"),
    PreRecordingNavigatorMap("pre recording navigator map"),
    Profile("profile");

    public static final do0 Companion = new do0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new eo0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14});
    }

    public eo0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final eo0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (eo0 eo0Var : values()) {
                if (Intrinsics.f(eo0Var.getAnalyticsValue(), str)) {
                    if (eo0Var == null) {
                        return Unknown;
                    }
                    return eo0Var;
                }
            }
            eo0Var = null;
            if (eo0Var == null) {
                return Unknown;
            }
            return eo0Var;
        }
    }

    public static eo0 valueOf(String str) {
        return (eo0) Enum.valueOf(eo0.class, str);
    }

    public static eo0[] values() {
        return (eo0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
