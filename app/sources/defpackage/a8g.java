package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 a8g[], still in use, count: 1, list:
  (r0v1 a8g[]) from 0x004f: CONSTRUCTOR (r0v1 a8g[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:80) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class a8g {
    XSMALL("XSMALL"),
    SMALL("SMALL"),
    MD("MD"),
    MEDIUM("MEDIUM"),
    LARGE("LARGE"),
    XLARGE("XLARGE");

    public static final /* synthetic */ yra d;
    public final float b;

    static {
        d = new yra(a8gVarArr);
    }

    public a8g(String str) {
        super(str, i);
        this.b = f;
    }

    public static wra getEntries() {
        return d;
    }

    public static a8g valueOf(String str) {
        return (a8g) Enum.valueOf(a8g.class, str);
    }

    public static a8g[] values() {
        return (a8g[]) c.clone();
    }

    /* JADX INFO: renamed from: getAccessibleSize-D9Ej5fM, reason: not valid java name */
    public final float m10getAccessibleSizeD9Ej5fM() {
        float f = this.b;
        float f2 = 48.0f - f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        return f2 + f;
    }

    /* JADX INFO: renamed from: getManualPadding-D9Ej5fM, reason: not valid java name */
    public final float m11getManualPaddingD9Ej5fM() {
        return 0.0f;
    }

    /* JADX INFO: renamed from: getVisualSize-D9Ej5fM, reason: not valid java name */
    public final float m12getVisualSizeD9Ej5fM() {
        return this.b;
    }
}
