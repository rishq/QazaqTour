package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xm1[], still in use, count: 1, list:
  (r0v1 xm1[]) from 0x002a: CONSTRUCTOR (r0v1 xm1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class xm1 {
    DEV("dev"),
    PROD("prod"),
    UNKNOWN("UNKNOWN");

    public static final /* synthetic */ yra e;
    public final String b;
    public static final wm1 Companion = new wm1();
    public static final xvh c = myh.a(f2i.PUBLICATION, new u6(28));

    static {
        e = new yra(new xm1[]{r0, r1, r2});
    }

    public xm1(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return e;
    }

    public static xm1 valueOf(String str) {
        return (xm1) Enum.valueOf(xm1.class, str);
    }

    public static xm1[] values() {
        return (xm1[]) d.clone();
    }

    public final String getValue() {
        return this.b;
    }
}
