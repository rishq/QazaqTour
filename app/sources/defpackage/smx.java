package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 smx[], still in use, count: 1, list:
  (r0v1 smx[]) from 0x002c: CONSTRUCTOR (r0v1 smx[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@lmv
public final class smx {
    Android(cix.PROVIDER_GOOGLE),
    IOS(cix.PROVIDER_APPLE),
    Web(cix.PROVIDER_RECURLY);

    public static final /* synthetic */ yra e;
    public final String b;
    public static final rmx Companion = new rmx();
    public static final xvh c = myh.a(f2i.PUBLICATION, new ekx(6));

    static {
        e = new yra(new smx[]{r0, r1, r2});
    }

    public smx(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return e;
    }

    public static smx valueOf(String str) {
        return (smx) Enum.valueOf(smx.class, str);
    }

    public static smx[] values() {
        return (smx[]) d.clone();
    }

    public final String getSerializedName() {
        return this.b;
    }
}
