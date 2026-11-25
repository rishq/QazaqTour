package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i4y[], still in use, count: 1, list:
  (r0v1 i4y[]) from 0x0044: CONSTRUCTOR (r0v1 i4y[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class i4y implements cd20 {
    CONTROL("control"),
    TREATMENT_1("treatment-1"),
    TREATMENT_2("treatment-2"),
    TREATMENT_3("treatment-3"),
    TREATMENT_4("treatment-4");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(i4yVarArr);
    }

    public i4y(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static i4y valueOf(String str) {
        return (i4y) Enum.valueOf(i4y.class, str);
    }

    public static i4y[] values() {
        return (i4y[]) c.clone();
    }

    @Override // defpackage.cd20
    public String getKey() {
        return this.b;
    }

    public final boolean getShowCancelInSettings() {
        return this == TREATMENT_2 || this == TREATMENT_4;
    }

    public final boolean getShowPricingSubtext() {
        return this != CONTROL;
    }

    public final boolean getShowTimeline() {
        return this == TREATMENT_3 || this == TREATMENT_4;
    }

    public final boolean isEnabled() {
        return this != CONTROL;
    }
}
