package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 m0a[], still in use, count: 1, list:
  (r0v1 m0a[]) from 0x003e: CONSTRUCTOR (r0v1 m0a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:63) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class m0a {
    Easy(d19.d),
    Moderate(new sfx(v29.d, 0.3f)),
    Difficult(new sfx(t19.d, 0.4f));

    public static final /* synthetic */ yra d;
    public final ufx b;

    static {
        mx8 mx8Var = zfx.a;
        d = new yra(m0aVarArr);
    }

    public m0a(ufx ufxVar) {
        super(str, i);
        this.b = ufxVar;
    }

    public static wra getEntries() {
        return d;
    }

    public static m0a valueOf(String str) {
        return (m0a) Enum.valueOf(m0a.class, str);
    }

    public static m0a[] values() {
        return (m0a[]) c.clone();
    }

    public final ufx getGraphSectionColor() {
        return this.b;
    }
}
