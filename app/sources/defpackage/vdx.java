package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 vdx[], still in use, count: 1, list:
  (r0v1 vdx[]) from 0x0024: CONSTRUCTOR (r0v1 vdx[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:37) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class vdx {
    Combo("36", "18"),
    Polyline("24", "10");

    public static final /* synthetic */ yra e;
    public final String b;
    public final String c;

    static {
        e = new yra(vdxVarArr);
    }

    public vdx(String str, String str2) {
        super(str, i);
        this.b = str;
        this.c = str2;
    }

    public static wra getEntries() {
        return e;
    }

    public static vdx valueOf(String str) {
        return (vdx) Enum.valueOf(vdx.class, str);
    }

    public static vdx[] values() {
        return (vdx[]) d.clone();
    }

    public final String getInnerWidthPx() {
        return this.c;
    }

    public final String getOuterWidthPx() {
        return this.b;
    }
}
