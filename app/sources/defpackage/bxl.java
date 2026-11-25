package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bxl[], still in use, count: 1, list:
  (r0v1 bxl[]) from 0x0026: CONSTRUCTOR (r0v1 bxl[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class bxl {
    PersistentFooter(false),
    Drawer(true),
    NotAtTrailModal(true);

    public static final /* synthetic */ yra d;
    public final boolean b;

    static {
        d = new yra(bxlVarArr);
    }

    public bxl(boolean z) {
        super(str, i);
        this.b = z;
    }

    public static wra getEntries() {
        return d;
    }

    public static bxl valueOf(String str) {
        return (bxl) Enum.valueOf(bxl.class, str);
    }

    public static bxl[] values() {
        return (bxl[]) c.clone();
    }

    public final boolean getLogsLegacyAnalytics() {
        return this.b;
    }
}
