package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nhg[], still in use, count: 1, list:
  (r0v1 nhg[]) from 0x002c: CONSTRUCTOR (r0v1 nhg[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nhg {
    ThinksOfflineButOnline("Thinks I'm offline and I'm not"),
    ThinksPoorButFine("Thinks I have poor connection and I don't"),
    ThinksGoodButBad("Thinks I have a good connection when it's actually bad");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(nhgVarArr);
    }

    public nhg(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static nhg valueOf(String str) {
        return (nhg) Enum.valueOf(nhg.class, str);
    }

    public static nhg[] values() {
        return (nhg[]) c.clone();
    }

    public final String getLabel() {
        return this.b;
    }
}
