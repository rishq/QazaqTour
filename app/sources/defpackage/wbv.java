package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wbv[], still in use, count: 1, list:
  (r0v1 wbv[]) from 0x0044: CONSTRUCTOR (r0v1 wbv[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wbv {
    CustomRouteMap("#94F477"),
    CustomRouteMap1("#65DDE1"),
    CustomRouteMap2("#7D76FF"),
    CustomRouteMap3("#AB7EE5"),
    CustomRouteMap4("#EDB326");

    public static final vbv Companion;
    public static final wbv c;
    public static final /* synthetic */ yra e;
    public final String b;

    static {
        wbv wbvVar = CustomRouteMap1;
        e = new yra(wbvVarArr);
        Companion = new vbv();
        c = wbvVar;
    }

    public wbv(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return e;
    }

    public static wbv valueOf(String str) {
        return (wbv) Enum.valueOf(wbv.class, str);
    }

    public static wbv[] values() {
        return (wbv[]) d.clone();
    }

    public final String getLineColorHex() {
        return this.b;
    }
}
