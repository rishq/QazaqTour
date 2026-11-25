package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v20 xrb[], still in use, count: 1, list:
  (r0v20 xrb[]) from 0x0122: CONSTRUCTOR (r0v20 xrb[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:291) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class xrb {
    Hiking("hiking"),
    MountainBiking("mountain-biking"),
    Running("running"),
    TrailRunning("trail-running"),
    Backpacking("backpacking"),
    Walking("walking"),
    RoadBiking("road-biking"),
    OffRoadDriving("off-road-driving"),
    Birding("birding"),
    HorsebackRiding("horseback-riding"),
    Fishing("fishing"),
    Snowshoeing("snowshoeing"),
    ScenicDriving("scenic-driving"),
    RockClimbing("rock-climbing"),
    PaddleSports("paddle-sports"),
    Camping("camping"),
    CrossCountrySkiing("cross-country-skiing"),
    Skiing("skiing"),
    BikeTouring("bike-touring"),
    ViaFerrata("via-ferrata");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(xrbVarArr);
    }

    public xrb(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static xrb valueOf(String str) {
        return (xrb) Enum.valueOf(xrb.class, str);
    }

    public static xrb[] values() {
        return (xrb[]) c.clone();
    }

    public final String getId() {
        return this.b;
    }
}
