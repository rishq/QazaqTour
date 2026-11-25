package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 l1r[], still in use, count: 1, list:
  (r0v1 l1r[]) from 0x0024: CONSTRUCTOR (r0v1 l1r[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:37) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class l1r {
    Medium(32.0f, 16.0f),
    Large(36.0f, 20.0f);

    public static final /* synthetic */ yra e;
    public final float b;
    public final float c;

    static {
        e = new yra(l1rVarArr);
    }

    public l1r(float f, float f2) {
        super(str, i);
        this.b = f;
        this.c = f2;
    }

    public static wra getEntries() {
        return e;
    }

    public static l1r valueOf(String str) {
        return (l1r) Enum.valueOf(l1r.class, str);
    }

    public static l1r[] values() {
        return (l1r[]) d.clone();
    }

    /* JADX INFO: renamed from: getContainerSize-D9Ej5fM, reason: not valid java name */
    public final float m559getContainerSizeD9Ej5fM() {
        return this.b;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m560getIconSizeD9Ej5fM() {
        return this.c;
    }
}
