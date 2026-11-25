package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 eov[], still in use, count: 1, list:
  (r0v1 eov[]) from 0x009c: CONSTRUCTOR (r0v1 eov[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:157) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@lmv(with = fov.class)
public final class eov {
    Hiking("hiking"),
    RoadBiking("road-biking"),
    MountainBiking("mountain-biking"),
    ScenicDriving("scenic-driving"),
    OffRoadDriving("off-road-driving"),
    Walking("walking"),
    Running("running"),
    TrailRunning("trail-running"),
    Backpacking("backpacking"),
    Camping("camping"),
    BikeTouring("bike-touring"),
    Unknown("unknown");

    public static final cov Companion = new cov();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new eov[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public eov(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static eov valueOf(String str) {
        return (eov) Enum.valueOf(eov.class, str);
    }

    public static eov[] values() {
        return (eov[]) c.clone();
    }

    public final String getRawName() {
        return this.b;
    }

    public final uz toDomain() {
        switch (dov.a[ordinal()]) {
            case 1:
                return uz.Hiking;
            case 2:
                return uz.MountainBiking;
            case 3:
                return uz.OffRoadDriving;
            case 4:
                return uz.RoadBiking;
            case 5:
                return uz.ScenicDriving;
            case 6:
                return uz.Walking;
            case 7:
                return uz.Running;
            case 8:
                return uz.TrailRunning;
            case 9:
                return uz.Backpacking;
            case 10:
                return uz.Camping;
            case 11:
                return uz.BikeTouring;
            case 12:
                return uz.Unknown;
            default:
                k530.a();
                return null;
        }
    }
}
