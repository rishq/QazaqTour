package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zc8[], still in use, count: 1, list:
  (r0v1 zc8[]) from 0x0045: CONSTRUCTOR (r0v1 zc8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:70) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class zc8 {
    VERBOSE(qfj.VERBOSE, 1),
    DEBUG(qfj.DEBUG, 2),
    INFO(qfj.INFO, 3),
    WARN(qfj.WARN, 4),
    ERROR(qfj.ERROR, 5);

    public static final yc8 Companion;
    public static final zc8 d;
    public static final /* synthetic */ yra f;
    public final qfj b;
    public final byte c;

    static {
        zc8 zc8Var = INFO;
        f = new yra(zc8VarArr);
        Companion = new yc8();
        d = zc8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zc8(qfj qfjVar, int i) {
        super(str, i);
        this.b = qfjVar;
        this.c = i;
    }

    public static wra getEntries() {
        return f;
    }

    public static zc8 valueOf(String str) {
        return (zc8) Enum.valueOf(zc8.class, str);
    }

    public static zc8[] values() {
        return (zc8[]) e.clone();
    }

    public final int getDbValue() {
        return this.c;
    }

    public final qfj getLogWriterLevel() {
        return this.b;
    }
}
