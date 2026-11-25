package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uxu[], still in use, count: 1, list:
  (r0v1 uxu[]) from 0x0020: CONSTRUCTOR (r0v1 uxu[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uxu {
    Narrow("Narrow"),
    Standard("Standard");

    public static final txu Companion = new txu();
    public static final /* synthetic */ yra d;
    public final float b;

    static {
        d = new yra(new uxu[]{r0, r1});
    }

    public uxu(String str) {
        super(str, i);
        this.b = f;
    }

    public static wra getEntries() {
        return d;
    }

    public static uxu valueOf(String str) {
        return (uxu) Enum.valueOf(uxu.class, str);
    }

    public static uxu[] values() {
        return (uxu[]) c.clone();
    }

    public final boolean fitsIn(uxu uxuVar) {
        uxuVar.getClass();
        return fp9.a(this.b, uxuVar.b) <= 0;
    }

    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m650getMaxWidthD9Ej5fM() {
        return this.b;
    }
}
