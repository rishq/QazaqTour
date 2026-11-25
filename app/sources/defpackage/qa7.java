package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 qa7[], still in use, count: 1, list:
  (r0v1 qa7[]) from 0x0020: CONSTRUCTOR (r0v1 qa7[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qa7 {
    None("none", false),
    NoConnection("no_connection", true);

    public static final /* synthetic */ yra e;
    public final String b;
    public final boolean c;

    static {
        e = new yra(qa7VarArr);
    }

    public qa7(String str, boolean z) {
        super(str, i);
        this.b = str;
        this.c = z;
    }

    public static wra getEntries() {
        return e;
    }

    public static qa7 valueOf(String str) {
        return (qa7) Enum.valueOf(qa7.class, str);
    }

    public static qa7[] values() {
        return (qa7[]) d.clone();
    }

    public final boolean getDismissible() {
        return this.c;
    }

    public final String getId() {
        return this.b;
    }
}
