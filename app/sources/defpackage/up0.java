package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v58 up0[], still in use, count: 1, list:
  (r0v58 up0[]) from 0x03a8: CONSTRUCTOR (r0v58 up0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:937) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class up0 {
    Unknown("unknown"),
    AlpineHut("alpine_hut"),
    ArchaeologicalSite("archaeological site"),
    Attraction("attraction"),
    Bathroom("bathroom"),
    Bay("bay"),
    Beach("beach"),
    BeachHut("beach hut"),
    BirdHide("bird hide"),
    Building("building"),
    Campsite("campsite"),
    Canal("canal"),
    Cape("cape"),
    CaravanSite("caravan site"),
    Castle("castle"),
    Cave("cave"),
    Church("church"),
    Cliff("cliff"),
    Coastline("coastline"),
    Dam("dam"),
    Dune("dune"),
    Fort("fort"),
    Garden("garden"),
    Geyser("geyser"),
    Glacier("glacier"),
    Gorge("gorge"),
    HistoricSite("historic site"),
    HotSpring("hot spring"),
    Hut("hut"),
    Lagoon("lagoon"),
    Lake("lake"),
    Lock("lock"),
    Manor("manor"),
    Monastery("monastery"),
    Monument("monument"),
    Peak("peak"),
    PhotoSpot("photo spot"),
    PicnicArea("picnic area"),
    Pond("pond"),
    Rapids("rapids"),
    Reservoir("reservoir"),
    Ridge("ridge"),
    River("river"),
    RockShelter("rock shelter"),
    Ruins("ruins"),
    Spring("spring"),
    Stream("stream"),
    SunShelter("sun shelter"),
    Tower("tower"),
    Trail("trail"),
    Valley("valley"),
    Viewpoint("viewpoint"),
    Volcano("volcano"),
    Water("water"),
    Waterfall("waterfall"),
    WeatherShelter("weather shelter"),
    WildernessHut("wilderness hut"),
    WildlifeHide("wildlife hide");

    public static final tp0 Companion = new tp0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new up0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public up0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static final up0 lookup(String str) {
        Companion.getClass();
        str.getClass();
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            for (up0 up0Var : values()) {
                if (Intrinsics.f(up0Var.getAnalyticsValue(), str)) {
                    if (up0Var == null) {
                        return Unknown;
                    }
                    return up0Var;
                }
            }
            up0Var = null;
            if (up0Var == null) {
                return Unknown;
            }
            return up0Var;
        }
    }

    public static up0 valueOf(String str) {
        return (up0) Enum.valueOf(up0.class, str);
    }

    public static up0[] values() {
        return (up0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
