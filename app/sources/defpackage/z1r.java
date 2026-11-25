package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 z1r[], still in use, count: 1, list:
  (r0v1 z1r[]) from 0x0020: CONSTRUCTOR (r0v1 z1r[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class z1r {
    AdvancedConditions(c2r.AdvancedConditions),
    CustomRoutes(c2r.CustomRoutes);

    public static final /* synthetic */ yra d;
    public final c2r b;

    static {
        d = new yra(z1rVarArr);
    }

    public z1r(c2r c2rVar) {
        super(str, i);
        this.b = c2rVar;
    }

    public static wra getEntries() {
        return d;
    }

    public static z1r valueOf(String str) {
        return (z1r) Enum.valueOf(z1r.class, str);
    }

    public static z1r[] values() {
        return (z1r[]) c.clone();
    }

    public final c2r getFallbackForControlBehavior() {
        return this.b;
    }
}
