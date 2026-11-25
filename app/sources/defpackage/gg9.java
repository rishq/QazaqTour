package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gg9[], still in use, count: 1, list:
  (r0v1 gg9[]) from 0x0088: CONSTRUCTOR (r0v1 gg9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:137) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gg9 {
    LATITUDE(100000.0d),
    LONGITUDE(100000.0d),
    ELEVATION(100000.0d),
    TIMESTAMP(100.0d),
    HACCURACY(100000.0d),
    VACCURACY(100000.0d),
    REFERENCE_INDEX(100000.0d),
    COURSE(100000.0d),
    COURSE_ACCURACY(100000.0d),
    SPEED(100000.0d),
    SPEED_ACCURACY(100000.0d);

    public static final /* synthetic */ yra d;
    public final double b;

    static {
        d = new yra(gg9VarArr);
    }

    public gg9(double d2) {
        super(str, i);
        this.b = d2;
    }

    public static wra getEntries() {
        return d;
    }

    public static gg9 valueOf(String str) {
        return (gg9) Enum.valueOf(gg9.class, str);
    }

    public static gg9[] values() {
        return (gg9[]) c.clone();
    }

    public final double getPrecision() {
        return this.b;
    }
}
