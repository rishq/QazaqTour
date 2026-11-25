package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 fc30[], still in use, count: 1, list:
  (r0v1 fc30[]) from 0x001f: CONSTRUCTOR (r0v1 fc30[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:32) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class fc30 {
    ColorBackgroundBrandBirch("color-background-brand-birch"),
    Unknown(null);

    public static final ec30 Companion = new ec30();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new fc30[]{r0, r1});
    }

    public fc30(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static fc30 valueOf(String str) {
        return (fc30) Enum.valueOf(fc30.class, str);
    }

    public static fc30[] values() {
        return (fc30[]) c.clone();
    }
}
