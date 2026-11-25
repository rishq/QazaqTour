package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zv20[], still in use, count: 1, list:
  (r0v1 zv20[]) from 0x0075: CONSTRUCTOR (r0v1 zv20[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:118) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class zv20 {
    Stats("/recorderStats"),
    Auth("/auth"),
    NearbyTrails("/nearbyTrailsPath"),
    IsMetric("/isMetric"),
    HasVerifiedMap("/hasVerifiedMap"),
    MapStyle("/style"),
    TurnByTurn("/turnByTurn"),
    BugReport("/wearBugReport"),
    Unknown("");

    public static final yv20 Companion = new yv20();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new zv20[]{r0, r1, r2, r3, r4, r5, r6, r7, r8});
    }

    public zv20(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static zv20 valueOf(String str) {
        return (zv20) Enum.valueOf(zv20.class, str);
    }

    public static zv20[] values() {
        return (zv20[]) c.clone();
    }

    public final String getRoute() {
        return this.b;
    }

    public final String getWildcardUri() {
        return "wear://*".concat(this.b);
    }
}
