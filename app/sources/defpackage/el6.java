package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 el6[], still in use, count: 1, list:
  (r0v1 el6[]) from 0x0023: CONSTRUCTOR (r0v1 el6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:36) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes6.dex */
public final class el6 {
    WithTour(8.0f, 16.0f),
    Basic(24.0f, 0.0f);

    public static final /* synthetic */ yra e;
    public final float b;
    public final float c;

    static {
        e = new yra(el6VarArr);
    }

    public el6(float f, float f2) {
        super(str, i);
        this.b = f;
        this.c = f2;
    }

    public static wra getEntries() {
        return e;
    }

    public static el6 valueOf(String str) {
        return (el6) Enum.valueOf(el6.class, str);
    }

    public static el6[] values() {
        return (el6[]) d.clone();
    }

    /* JADX INFO: renamed from: getMargin-D9Ej5fM, reason: not valid java name */
    public final float m402getMarginD9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: getPadding-D9Ej5fM, reason: not valid java name */
    public final float m403getPaddingD9Ej5fM() {
        return this.c;
    }
}
