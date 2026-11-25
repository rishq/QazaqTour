package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lc4[], still in use, count: 1, list:
  (r0v1 lc4[]) from 0x004b: CONSTRUCTOR (r0v1 lc4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:76) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lc4 {
    POOR(1),
    MODERATE(2),
    GOOD(3),
    GREAT(4),
    UNKNOWN(null);

    public static final kc4 Companion = new kc4();
    public static final /* synthetic */ yra d;
    public final Integer b;

    static {
        d = new yra(new lc4[]{r0, r2, r1, r3, r4});
    }

    public lc4(Integer num) {
        super(str, i);
        this.b = num;
    }

    public static wra getEntries() {
        return d;
    }

    public static lc4 valueOf(String str) {
        return (lc4) Enum.valueOf(lc4.class, str);
    }

    public static lc4[] values() {
        return (lc4[]) c.clone();
    }

    public final Integer getValue() {
        return this.b;
    }
}
