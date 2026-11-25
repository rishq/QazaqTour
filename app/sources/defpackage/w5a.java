package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 w5a[], still in use, count: 1, list:
  (r0v1 w5a[]) from 0x0013: CONSTRUCTOR (r0v1 w5a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:20) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class w5a {
    TdpInlineUpsell;

    public static final /* synthetic */ yra e;
    public final qh0 b;
    public final mx0 c;

    static {
        e = new yra(w5aVarArr);
    }

    public w5a() {
        super("TdpInlineUpsell", 0);
        this.b = qh0Var;
        this.c = mx0Var;
    }

    public static wra getEntries() {
        return e;
    }

    public static w5a valueOf(String str) {
        return (w5a) Enum.valueOf(w5a.class, str);
    }

    public static w5a[] values() {
        return (w5a[]) d.clone();
    }

    public final qh0 getAnalyticsEnum() {
        return this.b;
    }

    public final mx0 getUpsellAnalyticsEnum() {
        return this.c;
    }
}
