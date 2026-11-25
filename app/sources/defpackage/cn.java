package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v19 cn[], still in use, count: 1, list:
  (r0v19 cn[]) from 0x0113: CONSTRUCTOR (r0v19 cn[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:276) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class cn {
    Backpacking("backpacking"),
    Birding("birding"),
    Camping("camping"),
    CrossCountrySkiing("xc_skiing"),
    Fishing("fishing"),
    Hiking("hiking"),
    Horses("horses"),
    MountainBiking("mountain_biking"),
    OffRoadBiking("off_road_driving"),
    PaddleSports("paddle_sports"),
    RoadBiking("road_biking"),
    RockClimbing("rock_climbing"),
    ScenicDriving("scenic_driving"),
    Skiing("skiing"),
    SnowShoeing("snowshoeing"),
    TrailRunning("trail_running"),
    Walking("walking"),
    BikeTouring("bike_touring"),
    ViaFerrata("via_ferrata");

    public static final zm Companion = new zm();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new cn[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1});
    }

    public cn(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static cn valueOf(String str) {
        return (cn) Enum.valueOf(cn.class, str);
    }

    public static cn[] values() {
        return (cn[]) c.clone();
    }

    public final String getServerValue() {
        return this.b;
    }
}
