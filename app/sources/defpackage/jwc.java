package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 jwc[], still in use, count: 1, list:
  (r0v1 jwc[]) from 0x0022: CONSTRUCTOR (r0v1 jwc[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:35) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class jwc {
    PNG("png", "png"),
    JPEG("jpg", "jpeg");

    public static final /* synthetic */ yra e;
    public final String b;
    public final String c;

    static {
        e = new yra(jwcVarArr);
    }

    public jwc(String str, String str2) {
        super(str, i);
        this.b = str;
        this.c = str2;
    }

    public static wra getEntries() {
        return e;
    }

    public static jwc valueOf(String str) {
        return (jwc) Enum.valueOf(jwc.class, str);
    }

    public static jwc[] values() {
        return (jwc[]) d.clone();
    }

    public final String getExtension() {
        return this.b;
    }

    public final String getType() {
        return this.c;
    }
}
