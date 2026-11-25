package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bwv[], still in use, count: 1, list:
  (r0v1 bwv[]) from 0x0053: CONSTRUCTOR (r0v1 bwv[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:84) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class bwv {
    MALE(175.0d, 0, "MALE"),
    FEMALE(163.0d, 1, "FEMALE"),
    UNDEFINED(169.0d, 2, "UNDEFINED");

    public static final /* synthetic */ yra f;
    public final double b;
    public final double c;
    public final double d;

    static {
        f = new yra(bwvVarArr);
    }

    public bwv(double d, int i, String str) {
        super(str, i);
        this.b = d;
        this.c = d;
        this.d = d;
    }

    public static wra getEntries() {
        return f;
    }

    public static bwv valueOf(String str) {
        return (bwv) Enum.valueOf(bwv.class, str);
    }

    public static bwv[] values() {
        return (bwv[]) e.clone();
    }

    public final double getAvgAge() {
        return this.b;
    }

    public final double getAvgHeight() {
        return this.d;
    }

    public final double getAvgWeight() {
        return this.c;
    }
}
