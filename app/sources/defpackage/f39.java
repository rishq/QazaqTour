package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f39[], still in use, count: 1, list:
  (r0v1 f39[]) from 0x0088: CONSTRUCTOR (r0v1 f39[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:137) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class f39 {
    LineHeightExtraLoose(roy.l(8589934592L, 1.7f)),
    LineHeightExtraNone(roy.l(8589934592L, 1.0f)),
    LineHeight400(roy.l(8589934592L, 1.2f)),
    LineHeight500(roy.l(8589934592L, 1.18f)),
    LineHeight600(roy.l(8589934592L, 1.15f)),
    LineHeight700(roy.l(8589934592L, 1.1f)),
    LineHeightDefault(roy.l(8589934592L, 1.5f));

    public static final /* synthetic */ yra d;
    public final long b;

    static {
        d = new yra(f39VarArr);
    }

    public f39(long j) {
        super(str, i);
        this.b = j;
    }

    public static wra getEntries() {
        return d;
    }

    public static f39 valueOf(String str) {
        return (f39) Enum.valueOf(f39.class, str);
    }

    public static f39[] values() {
        return (f39[]) c.clone();
    }

    /* JADX INFO: renamed from: getValue-XSAIIZE, reason: not valid java name */
    public final long m407getValueXSAIIZE() {
        return this.b;
    }
}
