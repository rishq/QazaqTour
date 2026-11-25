package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v58 cpb[], still in use, count: 1, list:
  (r0v58 cpb[]) from 0x03a8: CONSTRUCTOR (r0v58 cpb[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:937) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cpb {
    ALPINE_HUT("alpine_hut"),
    ARCHAEOLOGICAL_SITE("archaeological_site"),
    ATTRACTION("attraction"),
    BAY("bay"),
    BEACH("beach"),
    BEACH_HUT("beach_hut"),
    BIRD_HIDE("bird_hide"),
    BUILDING("building"),
    CAMP_SITE("camp_site"),
    CANAL("canal"),
    CAPE("cape"),
    CARAVAN_SITE("caravan_site"),
    CASTLE("castle"),
    CAVE_ENTRANCE("cave_entrance"),
    CHURCH("church"),
    CLIFF("cliff"),
    COASTLINE("coastline"),
    DAM("dam"),
    DESERT("desert"),
    DUNE("dune"),
    FORT("fort"),
    FOREST("forest"),
    GARDEN("garden"),
    GEYSER("geyser"),
    GLACIER("glacier"),
    GORGE("goruge"),
    GUIDES("guides"),
    HISTORIC_SITE("historic_site"),
    HOT_SPRING("hot_spring"),
    HUT("hut"),
    LAGOON("lagoon"),
    LAKE("lake"),
    LOCK("lock"),
    MANOR("manor"),
    MONASTERY("monastery"),
    MONUMENT("monument"),
    NATURE_RESERVE("nature_reserve"),
    PARK("park"),
    PEAK("peak"),
    PICNIC_SITE("picnic_site"),
    POND("pond"),
    RAPIDS("rapids"),
    RESERVOIR("reservoir"),
    RIVER("river"),
    ROCK_SHELTER("rock_shelter"),
    RUINS("ruins"),
    SPRING("spring"),
    STREAM("stream"),
    SUN_SHELTER("sun_shelter"),
    TOWER("tower"),
    VALLEY("valley"),
    VIEWPOINT("viewpoint"),
    VOLCANO("volcano"),
    WATERFALL("waterfall"),
    WEATHER_SHELTER("weather_shelter"),
    WILDERNESS_HUT("wilderness_hut"),
    WILDLIFE_HIDE("wildlife_hide"),
    UNKNOWN("unknown");

    public static final bpb Companion = new bpb();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new cpb[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public cpb(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static cpb valueOf(String str) {
        return (cpb) Enum.valueOf(cpb.class, str);
    }

    public static cpb[] values() {
        return (cpb[]) c.clone();
    }

    public final String getSubType() {
        return this.b;
    }
}
