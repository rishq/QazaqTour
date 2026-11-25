package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e39[], still in use, count: 1, list:
  (r0v1 e39[]) from 0x00ae: CONSTRUCTOR (r0v1 e39[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:175) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e39 {
    LetterSpacing50(roy.l(4294967296L, 0.025f)),
    LetterSpacing100(roy.l(4294967296L, 0.025f)),
    LetterSpacing150(roy.l(4294967296L, 0.02f)),
    LetterSpacing200(roy.l(4294967296L, 0.02f)),
    LetterSpacing300(roy.l(4294967296L, 0.01f)),
    LetterSpacing400(roy.l(4294967296L, 0.01f)),
    LetterSpacing500(roy.l(4294967296L, 0.0f)),
    LetterSpacing600(roy.l(4294967296L, 0.0f)),
    LetterSpacing700(roy.l(4294967296L, -0.01f)),
    LetterSpacingDefault(roy.l(4294967296L, 0.0f));

    public static final /* synthetic */ yra d;
    public final long b;

    static {
        d = new yra(e39VarArr);
    }

    public e39(long j) {
        super(str, i);
        this.b = j;
    }

    public static wra getEntries() {
        return d;
    }

    public static e39 valueOf(String str) {
        return (e39) Enum.valueOf(e39.class, str);
    }

    public static e39[] values() {
        return (e39[]) c.clone();
    }

    /* JADX INFO: renamed from: getValue-XSAIIZE, reason: not valid java name */
    public final long m400getValueXSAIIZE() {
        return this.b;
    }
}
