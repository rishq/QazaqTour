package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 koz[], still in use, count: 1, list:
  (r0v1 koz[]) from 0x0026: CONSTRUCTOR (r0v1 koz[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class koz {
    Default(b09.d, kz8.d),
    Peak(i29.d, ny8.d);

    public static final /* synthetic */ yra e;
    public final ufx b;
    public final ufx c;

    static {
        mx8 mx8Var = zfx.a;
        e = new yra(kozVarArr);
    }

    public koz(ufx ufxVar, ufx ufxVar2) {
        super(str, i);
        this.b = ufxVar;
        this.c = ufxVar2;
    }

    public static wra getEntries() {
        return e;
    }

    public static koz valueOf(String str) {
        return (koz) Enum.valueOf(koz.class, str);
    }

    public static koz[] values() {
        return (koz[]) d.clone();
    }

    public final ufx getLogoBackgroundColor() {
        return this.c;
    }

    public final ufx getMembershipNoteColor() {
        return this.b;
    }
}
