package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r78[], still in use, count: 1, list:
  (r0v1 r78[]) from 0x002c: CONSTRUCTOR (r0v1 r78[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class r78 {
    ThirtyMinutes(30),
    SixtyMinutes(60),
    OneDay(1440);

    public static final /* synthetic */ yra d;
    public final short b;

    static {
        d = new yra(r78VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r78(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static r78 valueOf(String str) {
        return (r78) Enum.valueOf(r78.class, str);
    }

    public static r78[] values() {
        return (r78[]) c.clone();
    }

    public final int getMinutes() {
        return this.b;
    }
}
