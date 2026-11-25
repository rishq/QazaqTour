package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bfy[], still in use, count: 1, list:
  (r0v1 bfy[]) from 0x0038: CONSTRUCTOR (r0v1 bfy[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class bfy implements cd20 {
    CONTROL("control"),
    STRIPPED("stripped"),
    STRIPPED_WITH_UPSELL("stripped_with_upsell"),
    BLURRED("blurred");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(bfyVarArr);
    }

    public bfy(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static bfy valueOf(String str) {
        return (bfy) Enum.valueOf(bfy.class, str);
    }

    public static bfy[] values() {
        return (bfy[]) c.clone();
    }

    @Override // defpackage.cd20
    public String getKey() {
        return this.b;
    }
}
