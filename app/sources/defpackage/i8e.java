package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i8e[], still in use, count: 1, list:
  (r0v1 i8e[]) from 0x0020: CONSTRUCTOR (r0v1 i8e[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i8e {
    Grid(aj0.Grid),
    List(aj0.List);

    public static final /* synthetic */ yra d;
    public final aj0 b;

    static {
        d = new yra(i8eVarArr);
    }

    public i8e(aj0 aj0Var) {
        super(str, i);
        this.b = aj0Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static i8e valueOf(String str) {
        return (i8e) Enum.valueOf(i8e.class, str);
    }

    public static i8e[] values() {
        return (i8e[]) c.clone();
    }

    public final aj0 getAnalyticsValue() {
        return this.b;
    }

    public final i8e getToggle() {
        int i = h8e.a[ordinal()];
        if (i == 1) {
            return List;
        }
        if (i == 2) {
            return Grid;
        }
        k530.a();
        return null;
    }
}
