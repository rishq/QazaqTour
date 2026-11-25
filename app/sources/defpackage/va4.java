package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 va4[], still in use, count: 1, list:
  (r0v1 va4[]) from 0x0020: CONSTRUCTOR (r0v1 va4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class va4 {
    Default("Default"),
    Large("Large");

    public static final /* synthetic */ yra d;
    public final float b;

    static {
        d = new yra(va4VarArr);
    }

    public va4(String str) {
        super(str, i);
        this.b = f;
    }

    public static wra getEntries() {
        return d;
    }

    public static va4 valueOf(String str) {
        return (va4) Enum.valueOf(va4.class, str);
    }

    public static va4[] values() {
        return (va4[]) c.clone();
    }

    /* JADX INFO: renamed from: getCardImageSize-D9Ej5fM, reason: not valid java name */
    public final float m664getCardImageSizeD9Ej5fM() {
        return this.b;
    }
}
