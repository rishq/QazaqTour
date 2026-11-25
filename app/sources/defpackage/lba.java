package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lba[], still in use, count: 1, list:
  (r0v1 lba[]) from 0x0048: CONSTRUCTOR (r0v1 lba[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:73) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lba {
    LOGS("logs", "v2"),
    SESSIONS("spans", "v2"),
    CONFIG("config", "v2"),
    ATTACHMENTS("attachments", "v2"),
    UNKNOWN("unknown", rlc.V1);

    public static final /* synthetic */ yra e;
    public final String b;
    public final String c;

    static {
        e = new yra(lbaVarArr);
    }

    public lba(String str, String str2) {
        super(str, i);
        this.b = str;
        this.c = str2;
    }

    public static wra getEntries() {
        return e;
    }

    public static lba valueOf(String str) {
        return (lba) Enum.valueOf(lba.class, str);
    }

    public static lba[] values() {
        return (lba[]) d.clone();
    }

    public final String getPath() {
        return this.b;
    }

    public final String getVersion() {
        return this.c;
    }
}
