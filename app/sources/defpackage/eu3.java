package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 eu3[], still in use, count: 1, list:
  (r0v1 eu3[]) from 0x0030: CONSTRUCTOR (r0v1 eu3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class eu3 {
    ENABLED(true, true),
    READ_ONLY(true, false),
    WRITE_ONLY(false, true),
    DISABLED(false, false);

    public static final /* synthetic */ yra e;
    public final boolean b;
    public final boolean c;

    static {
        e = new yra(eu3VarArr);
    }

    public eu3(boolean z, boolean z2) {
        super(str, i);
        this.b = z;
        this.c = z2;
    }

    public static wra getEntries() {
        return e;
    }

    public static eu3 valueOf(String str) {
        return (eu3) Enum.valueOf(eu3.class, str);
    }

    public static eu3[] values() {
        return (eu3[]) d.clone();
    }

    public final boolean getReadEnabled() {
        return this.b;
    }

    public final boolean getWriteEnabled() {
        return this.c;
    }
}
