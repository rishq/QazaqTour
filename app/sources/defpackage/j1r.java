package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 j1r[], still in use, count: 1, list:
  (r0v1 j1r[]) from 0x0040: CONSTRUCTOR (r0v1 j1r[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:65) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class j1r {
    Small(isg.i(54.0f, 20.0f), new cso(6.0f, 1.0f, 6.0f, 1.0f), 4.0f),
    Medium(isg.i(60.0f, 24.0f), new cso(6.0f, 3.0f, 6.0f, 3.0f), 5.0f);

    public static final /* synthetic */ yra f;
    public final long b;
    public final cso c;
    public final float d;

    static {
        f = new yra(j1rVarArr);
    }

    public j1r(long j, cso csoVar, float f2) {
        super(str, i);
        this.b = j;
        this.c = csoVar;
        this.d = f2;
    }

    public static wra getEntries() {
        return f;
    }

    public static j1r valueOf(String str) {
        return (j1r) Enum.valueOf(j1r.class, str);
    }

    public static j1r[] values() {
        return (j1r[]) e.clone();
    }

    /* JADX INFO: renamed from: getCornerSize-D9Ej5fM, reason: not valid java name */
    public final float m547getCornerSizeD9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: getDpSize-MYxV2XQ, reason: not valid java name */
    public final long m548getDpSizeMYxV2XQ() {
        return this.b;
    }

    public final aso getPadding() {
        return this.c;
    }
}
