package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 g50[], still in use, count: 1, list:
  (r0v1 g50[]) from 0x005c: CONSTRUCTOR (r0v1 g50[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class g50 {
    OTHER("other", 0),
    OVERNIGHT_SPOT("camping", 1),
    WATER("water", 2),
    NAVIGATION("navigation", 3),
    LANDMARK("landmark", 4),
    EVENT_MARKER("event-marker", 5);

    public static final f50 Companion = new f50();
    public static final /* synthetic */ yra e;
    public final byte b;
    public final String c;

    static {
        e = new yra(new g50[]{r0, r1, r2, r3, r4, r5});
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
    public g50(String str, int i) {
        super(str, i);
        this.b = (int) j;
        this.c = str;
    }

    public static wra getEntries() {
        return e;
    }

    public static g50 valueOf(String str) {
        return (g50) Enum.valueOf(g50.class, str);
    }

    public static g50[] values() {
        return (g50[]) d.clone();
    }

    /* JADX INFO: renamed from: getCanonicalId-8pZCcOg, reason: not valid java name */
    public final long m423getCanonicalId8pZCcOg() {
        return this.b;
    }

    public final String getUid() {
        return this.c;
    }
}
