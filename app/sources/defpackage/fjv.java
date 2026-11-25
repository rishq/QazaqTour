package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 fjv[], still in use, count: 1, list:
  (r0v1 fjv[]) from 0x0073: CONSTRUCTOR (r0v1 fjv[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:116) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class fjv implements hjv {
    BadRequestFromCoros(400),
    UserNotEntitledOrAuthRequired(403),
    MapNotFound(404),
    GpxGenerationFailed(422),
    TooManyRequests(429),
    UpstreamCorosError(502),
    GenericError(null);

    public static final ejv Companion = new ejv();
    public static final /* synthetic */ yra d;
    public final Integer b;

    static {
        d = new yra(new fjv[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public fjv(Integer num) {
        super(str, i);
        this.b = num;
    }

    public static wra getEntries() {
        return d;
    }

    public static fjv valueOf(String str) {
        return (fjv) Enum.valueOf(fjv.class, str);
    }

    public static fjv[] values() {
        return (fjv[]) c.clone();
    }

    public final Integer getCode() {
        return this.b;
    }
}
