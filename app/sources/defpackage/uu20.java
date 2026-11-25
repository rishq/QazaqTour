package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uu20[], still in use, count: 1, list:
  (r0v1 uu20[]) from 0x005c: CONSTRUCTOR (r0v1 uu20[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class uu20 {
    Default("default"),
    Other("other"),
    OvernightSpot("overnight_spot"),
    Water("water"),
    Navigation("navigation"),
    Landmark("landmark"),
    EventMarker("event_marker");

    public static final tu20 Companion = new tu20();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new uu20[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public uu20(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static uu20 valueOf(String str) {
        return (uu20) Enum.valueOf(uu20.class, str);
    }

    public static uu20[] values() {
        return (uu20[]) c.clone();
    }

    public final String getValue() {
        return this.b;
    }
}
