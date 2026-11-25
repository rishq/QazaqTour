package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 cy20[], still in use, count: 1, list:
  (r0v29 cy20[]) from 0x01bb: CONSTRUCTOR (r0v29 cy20[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:444) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cy20 {
    Calm("calm"),
    LightAir("light_air"),
    LightBreeze("light_breeze"),
    GentleBreeze("gentle_breeze"),
    ModerateBreeze("moderate_breeze"),
    FreshBreeze("fresh_breeze"),
    StrongBreeze("strong_breeze"),
    HighWind("high_wind"),
    Gale("gale"),
    StrongGale("strong_gale"),
    Storm("storm"),
    ViolentStorm("violent_storm"),
    HurricaneForce("hurricane_force"),
    UnknownWind("unknown_wind"),
    Dry("dry"),
    DryDusty("dry_dusty"),
    Muddy("muddy"),
    Icy("icy"),
    Snowy("snowy"),
    MuddyIcy("muddy_icy"),
    SnowyIcy("snowy_icy"),
    Wet("wet"),
    UnknownTerrain("unknown_terrain"),
    Extreme("extreme"),
    VeryHigh("very_high"),
    High("high"),
    Moderate("moderate"),
    Low("low"),
    UnknownUV("unknown_uv");

    public static final by20 Companion = new by20();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new cy20[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public cy20(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static cy20 valueOf(String str) {
        return (cy20) Enum.valueOf(cy20.class, str);
    }

    public static cy20[] values() {
        return (cy20[]) c.clone();
    }

    public final String getValue() {
        return this.b;
    }
}
