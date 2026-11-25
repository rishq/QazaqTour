package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 l8u[], still in use, count: 1, list:
  (r0v1 l8u[]) from 0x009c: CONSTRUCTOR (r0v1 l8u[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:157) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
@lmv(with = m8u.class)
public final class l8u {
    Camping("camping"),
    Hiking("hiking"),
    MountainBiking("biking-mtn"),
    OffRoadDriving("ohv"),
    RoadBiking("biking-road"),
    ScenicDriving("scenic-driving"),
    Walking("walking"),
    Backpacking("backpacking"),
    BikeTouring("biking-touring"),
    Running("running"),
    TrailRunning("running-trail"),
    Unknown("unknown");

    public static final j8u Companion = new j8u();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new l8u[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11});
    }

    public l8u(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static l8u valueOf(String str) {
        return (l8u) Enum.valueOf(l8u.class, str);
    }

    public static l8u[] values() {
        return (l8u[]) c.clone();
    }

    public final String getRawName() {
        return this.b;
    }

    public final fi toDomain() {
        switch (k8u.a[ordinal()]) {
            case 1:
                return fi.Camping;
            case 2:
                return fi.Hiking;
            case 3:
                return fi.MountainBiking;
            case 4:
                return fi.OffRoadDriving;
            case 5:
                return fi.RoadBiking;
            case 6:
                return fi.ScenicDriving;
            case 7:
                return fi.Walking;
            case 8:
                return fi.Backpacking;
            case 9:
                return fi.BikeTouring;
            case 10:
                return fi.Running;
            case 11:
                return fi.TrailRunning;
            case 12:
                return fi.Hiking;
            default:
                k530.a();
                return null;
        }
    }
}
