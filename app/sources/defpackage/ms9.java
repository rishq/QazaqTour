package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ms9[], still in use, count: 1, list:
  (r0v1 ms9[]) from 0x0069: CONSTRUCTOR (r0v1 ms9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:106) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ms9 {
    MAP_PIN_NORMAL(2, 1.0d, 4.0d, true),
    MAP_CLUSTER(2, 8.0d, 4.0d, false),
    MAP_PIN_SELECTED(4, 1.0d, 4.0d, true),
    MAP_MARKER(0, "MAP_MARKER"),
    MAP_MARKER_SELECTED(2, "MAP_MARKER_SELECTED"),
    POI_MARKER(2, 8.0d, 0.4d, false);

    public static final /* synthetic */ yra g;
    public final byte b;
    public final double c;
    public final double d;
    public final boolean e;

    static {
        g = new yra(ms9VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ms9(int i, double d, double d2, boolean z) {
        super(str, i);
        this.b = i;
        this.c = d;
        this.d = d2;
        this.e = z;
    }

    public static wra getEntries() {
        return g;
    }

    public static ms9 valueOf(String str) {
        return (ms9) Enum.valueOf(ms9.class, str);
    }

    public static ms9[] values() {
        return (ms9[]) f.clone();
    }

    public final double getAlpha() {
        return this.d;
    }

    public final double getBlur() {
        return this.c;
    }

    public final int getDy() {
        return this.b;
    }

    public final boolean getIncludeRadius() {
        return this.e;
    }

    public /* synthetic */ ms9(int i, String str) {
        this(i, 8.0d, d, false);
    }
}
