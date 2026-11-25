package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uo1[], still in use, count: 1, list:
  (r0v1 uo1[]) from 0x0074: CONSTRUCTOR (r0v1 uo1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:117) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uo1 {
    EXPLORE(wd0.Explore),
    COMMUNITY(wd0.Community),
    ACTIVITY(wd0.Activity),
    NAVIGATOR(wd0.Navigator),
    SAVED(wd0.Saved),
    PROFILE(wd0.Profile),
    FOR_YOU(wd0.ForYou),
    MEMBERSHIP(wd0.Membership),
    AUTH(null);

    public static final /* synthetic */ yra d;
    public final wd0 b;

    static {
        d = new yra(uo1VarArr);
    }

    public uo1(wd0 wd0Var) {
        super(str, i);
        this.b = wd0Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static uo1 valueOf(String str) {
        return (uo1) Enum.valueOf(uo1.class, str);
    }

    public static uo1[] values() {
        return (uo1[]) c.clone();
    }

    public final wd0 getAnalyticsId() {
        return this.b;
    }
}
