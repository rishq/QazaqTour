package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v40 wi0[], still in use, count: 1, list:
  (r0v40 wi0[]) from 0x0276: CONSTRUCTOR (r0v40 wi0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:631) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wi0 {
    Unknown("unknown"),
    Beach("beach"),
    Bridge("bridge"),
    Cactus("cactus"),
    Campsite("campsite"),
    Cave("cave"),
    Coastline("coastline"),
    Dam("dam"),
    Desert("desert"),
    Dune("dune"),
    Event("event"),
    Foliage("foliage"),
    Forest("forest"),
    Geyser("geyser"),
    Glacier("glacier"),
    HighPlainMesa("high plain mesa"),
    HistoricSite("historic site"),
    HotSpring("hot spring"),
    Lagoon("lagoon"),
    Lake("lake"),
    Latest("latest"),
    Meadow("meadow"),
    Mountain("mountain"),
    Peak("peak"),
    Pond("pond"),
    PubWalk("pub walk"),
    RailTrail("rail trail"),
    River("river"),
    Seasons("seasons"),
    Sights("sights"),
    SwimmingHole("swimming hole"),
    Top("top"),
    Tour("tour"),
    Trails("trails"),
    Valley("valley"),
    View("view"),
    Volcano("volcano"),
    Waterfall("waterfall"),
    Wildflowers("wildflowers"),
    Wildlife("wildlife");

    public static final vi0 Companion = new vi0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new wi0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public wi0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static final wi0 lookup(String str) {
        Companion.getClass();
        return vi0.a(str);
    }

    public static wi0 valueOf(String str) {
        return (wi0) Enum.valueOf(wi0.class, str);
    }

    public static wi0[] values() {
        return (wi0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
