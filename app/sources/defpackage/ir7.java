package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ir7[], still in use, count: 1, list:
  (r0v1 ir7[]) from 0x0075: CONSTRUCTOR (r0v1 ir7[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:118) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ir7 {
    InvalidCosting("invalidCosting"),
    InvalidRoutingType("invalidRoutingType"),
    PointNotFound("pointNotFoundError"),
    PointTooFarFromPath("pointTooFarFromPath"),
    RouteCannotBeCalculated("routeCannotBeCalculated"),
    RouteIsTooLong("routeIsTooLong"),
    RoutingServiceTimeout("routingServiceTimeout"),
    NetworkDisconnected("networkDisconnected"),
    Unknown("unknownError");

    public static final hr7 Companion = new hr7();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ir7[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
    }

    public ir7(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static ir7 valueOf(String str) {
        return (ir7) Enum.valueOf(ir7.class, str);
    }

    public static ir7[] values() {
        return (ir7[]) c.clone();
    }

    public final String getKey() {
        return this.b;
    }
}
