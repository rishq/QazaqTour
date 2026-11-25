package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kn4[], still in use, count: 1, list:
  (r0v1 kn4[]) from 0x004e: CONSTRUCTOR (r0v1 kn4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kn4 {
    CLASS(0),
    INTERFACE(1),
    ENUM_CLASS(2),
    ENUM_ENTRY(3),
    ANNOTATION_CLASS(4),
    OBJECT(5),
    COMPANION_OBJECT(6);

    public static final /* synthetic */ yra d;
    public final c6d b;

    static {
        d = new yra(kn4VarArr);
    }

    public kn4(int i) {
        super(str, i);
        k6d k6dVar = m6d.f;
        k6dVar.getClass();
        this.b = new c6d(k6dVar, i);
    }

    public static wra getEntries() {
        return d;
    }

    public static kn4 valueOf(String str) {
        return (kn4) Enum.valueOf(kn4.class, str);
    }

    public static kn4[] values() {
        return (kn4[]) c.clone();
    }

    public final c6d getFlag$org_jetbrains_kotlin_kotlin_metadata() {
        return this.b;
    }
}
