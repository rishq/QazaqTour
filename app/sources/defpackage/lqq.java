package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v56 lqq[], still in use, count: 1, list:
  (r0v56 lqq[]) from 0x0386: CONSTRUCTOR (r0v56 lqq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:903) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lqq {
    AlpineHut("alpine_hut"),
    ArchaeologicalSite("archaeological_site"),
    Attraction("attraction"),
    Bathroom("bathroom"),
    Bay("bay"),
    Beach("beach"),
    BeachHut("beach_hut"),
    BirdHide("bird_hide"),
    Building("building"),
    Campsite("campsite"),
    Canal("canal"),
    Cape("cape"),
    CaravanSite("caravan_site"),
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
    HotSprings("hot_springs"),
    Hut("hut"),
    Lagoon("lagoon"),
    Lake("lake"),
    Lock("lock"),
    Manor("manor"),
    Monastery("monastery"),
    Monument("monument"),
    Other("other"),
    Peak("peak"),
    PhotoSpot("photospot"),
    PicnicSite("picnic_site"),
    Pond("pond"),
    Rapids("rapids"),
    Reservoir("reservoir"),
    Ridge("ridge"),
    River("river"),
    RockShelter("rock_shelter"),
    Ruins("ruins"),
    Spring("spring"),
    Stream("stream"),
    SunShelter("sun_shelter"),
    Tower("tower"),
    Trail("trail"),
    Valley("valley"),
    Viewpoint("viewpoint"),
    Volcano("volcano"),
    Water("water"),
    Waterfall("waterfall"),
    WeatherShelter("weather_shelter"),
    WildlifeHide("wildlife_hide");

    public static final kqq Companion = new kqq();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new lqq[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public lqq(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static lqq valueOf(String str) {
        return (lqq) Enum.valueOf(lqq.class, str);
    }

    public static lqq[] values() {
        return (lqq[]) c.clone();
    }

    public final String getValue() {
        return this.b;
    }
}
