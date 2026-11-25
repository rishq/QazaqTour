package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 dp6[], still in use, count: 1, list:
  (r0v1 dp6[]) from 0x0034: CONSTRUCTOR (r0v1 dp6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:53) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class dp6 {
    Accent(yx8.d, b29.d),
    Default(ry8.d, l29.d),
    Inverse(my8.d, m29.d);

    public static final /* synthetic */ yra e;
    public final vfx b;
    public final xfx c;

    static {
        mx8 mx8Var = zfx.a;
        e = new yra(dp6VarArr);
    }

    public dp6(vfx vfxVar, xfx xfxVar) {
        super(str, i);
        this.b = vfxVar;
        this.c = xfxVar;
    }

    public static wra getEntries() {
        return e;
    }

    public static dp6 valueOf(String str) {
        return (dp6) Enum.valueOf(dp6.class, str);
    }

    public static dp6[] values() {
        return (dp6[]) d.clone();
    }

    public final vfx getBackgroundColor() {
        return this.b;
    }

    public final xfx getTextColor() {
        return this.c;
    }
}
