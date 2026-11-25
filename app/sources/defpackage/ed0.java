package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v22 ed0[], still in use, count: 1, list:
  (r0v22 ed0[]) from 0x0144: CONSTRUCTOR (r0v22 ed0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:325) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ed0 {
    Unknown("unknown"),
    Backpacking("backpacking"),
    BikeTouring("bike-touring"),
    Birding("birding"),
    Camping("camping"),
    CrossCountrySkiing("cross-country-skiing"),
    Fishing("fishing"),
    Hiking("hiking"),
    HorsebackRiding("horseback-riding"),
    MountainBiking("mountain-biking"),
    NatureTrips("nature-trips"),
    OffRoadDriving("off-road-driving"),
    PaddleSports("paddle-sports"),
    RoadBiking("road-biking"),
    RockClimbing("rock-climbing"),
    Running("running"),
    ScenicDriving("scenic-driving"),
    Skiing("skiing"),
    Snowshoeing("snowshoeing"),
    TrailRunning("trail-running"),
    ViaFerrata("via-ferrata"),
    Walking("walking");

    public static final dd0 Companion = new dd0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ed0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0});
    }

    public ed0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static final ed0 lookup(String str) {
        Companion.getClass();
        return dd0.a(str);
    }

    public static ed0 valueOf(String str) {
        return (ed0) Enum.valueOf(ed0.class, str);
    }

    public static ed0[] values() {
        return (ed0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
