package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 l5a[], still in use, count: 1, list:
  (r0v1 l5a[]) from 0x0019: CONSTRUCTOR (r0v1 l5a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:26) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class l5a {
    ExploreFsaBanner;

    public static final /* synthetic */ yra d;
    public final long b;

    static {
        vu9 vu9Var = wu9.c;
        d = new yra(l5aVarArr);
    }

    public l5a() {
        super("ExploreFsaBanner", 0);
        this.b = j;
    }

    public static wra getEntries() {
        return d;
    }

    public static l5a valueOf(String str) {
        return (l5a) Enum.valueOf(l5a.class, str);
    }

    public static l5a[] values() {
        return (l5a[]) c.clone();
    }

    /* JADX INFO: renamed from: getDuration-UwyO8pc, reason: not valid java name */
    public final long m565getDurationUwyO8pc() {
        return this.b;
    }
}
