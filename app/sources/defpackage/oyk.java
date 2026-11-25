package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 oyk[], still in use, count: 1, list:
  (r0v1 oyk[]) from 0x0044: CONSTRUCTOR (r0v1 oyk[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class oyk {
    Title(qq0.TitleScreen),
    Flyover(qq0.FlyoverClip),
    Logo(qq0.Logo),
    Carousel(qq0.ShareScreen),
    EmptyState(qq0.Unknown);

    public static final /* synthetic */ yra d;
    public final qq0 b;

    static {
        d = new yra(oykVarArr);
    }

    public oyk(qq0 qq0Var) {
        super(str, i);
        this.b = qq0Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static oyk valueOf(String str) {
        return (oyk) Enum.valueOf(oyk.class, str);
    }

    public static oyk[] values() {
        return (oyk[]) c.clone();
    }

    public final qq0 getAnalyticsValue$memories_ui() {
        return this.b;
    }
}
