package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 pgq[], still in use, count: 1, list:
  (r0v1 pgq[]) from 0x0079: CONSTRUCTOR (r0v1 pgq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:122) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class pgq {
    GenericError(6),
    NetworkError(12),
    ServiceDisconnected(-1),
    BillingUnavailable(3),
    ItemAlreadyOwned(7),
    ItemNotOwned(8),
    FeatureNotSupported(-2),
    ItemUnavailable(4),
    DeveloperError(5),
    BadProductId(999);

    public static final ogq Companion = new ogq();
    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(new pgq[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9});
    }

    public pgq(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static pgq valueOf(String str) {
        return (pgq) Enum.valueOf(pgq.class, str);
    }

    public static pgq[] values() {
        return (pgq[]) c.clone();
    }

    public final int getCode() {
        return this.b;
    }
}
