package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zf10[], still in use, count: 1, list:
  (r0v1 zf10[]) from 0x005d: CONSTRUCTOR (r0v1 zf10[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:94) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class zf10 {
    None(false, 0, false, false),
    FirstLaunch(false, 1, false, false),
    VersionUpgrade(false, 2, false, false),
    LanguageChange(true, 3, false, true),
    LanguageChangeFromDefault(true, 4, true, true),
    LanguageChangeNotAuthenticated(false, 5, false, true);

    public static final /* synthetic */ yra g;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    static {
        g = new yra(zf10VarArr);
    }

    public zf10(boolean z, int i, boolean z2, boolean z3) {
        super(str, i);
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public static wra getEntries() {
        return g;
    }

    public static zf10 valueOf(String str) {
        return (zf10) Enum.valueOf(zf10.class, str);
    }

    public static zf10[] values() {
        return (zf10[]) f.clone();
    }

    public final boolean getAllowContinueInEnglish() {
        return this.d;
    }

    public final String getAnalyticsString() {
        return this.b;
    }

    public final boolean getClearLocalContent() {
        return this.e;
    }

    public final boolean getRequiresNetwork() {
        return this.c;
    }
}
