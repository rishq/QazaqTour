package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e36[], still in use, count: 1, list:
  (r0v1 e36[]) from 0x0038: CONSTRUCTOR (r0v1 e36[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes5.dex */
public final class e36 {
    WIFI("WIFI", "wifi"),
    WAN("WAN", "wan"),
    UNKNOWN("UNKNOWN", "unknown"),
    NONE("NONE", "none");

    public static final /* synthetic */ yra e;
    public final boolean b;
    public final String c;

    static {
        e = new yra(e36VarArr);
    }

    public e36(String str, String str2) {
        super(str, i);
        this.b = z;
        this.c = str2;
    }

    public static wra getEntries() {
        return e;
    }

    public static e36 valueOf(String str) {
        return (e36) Enum.valueOf(e36.class, str);
    }

    public static e36[] values() {
        return (e36[]) d.clone();
    }

    public final boolean getOpenForDelivery() {
        return this.b;
    }

    public final String getTypeName() {
        return this.c;
    }
}
