package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v61 gr0[], still in use, count: 1, list:
  (r0v61 gr0[]) from 0x03dd: CONSTRUCTOR (r0v61 gr0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:990) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gr0 {
    Unknown("unknown"),
    BathroomsAvailable("bathrooms-available"),
    Bugs("bugs"),
    ChallengingTerrain("challenging-terrain"),
    Closed("closed"),
    Crowded("crowded"),
    DifficultWayfinding("difficult-wayfinding"),
    DogFriendly("dog-friendly"),
    Dusty("dusty"),
    Easy("easy"),
    EasyParking("easy-parking"),
    EntryFee("entry-fee"),
    Eroded("eroded"),
    Exposure("exposure"),
    FairConditions("fair-conditions"),
    FallFoliage("fall-foliage"),
    Flooded("flooded"),
    FreeParking("free-parking"),
    GentleInclines("gentle-inclines"),
    GoodConditions("good-conditions"),
    GoodViews("good-views"),
    GreatConditions("great-conditions"),
    GreatViews("great-views"),
    Hard("hard"),
    HardParking("hard-parking"),
    Hazardous("hazardous"),
    HighElevation("high-elevation"),
    Icy("icy"),
    KidFriendly("kid-friendly"),
    LargeLot("large-lot"),
    MediumLot("medium-lot"),
    Moderate("moderate"),
    Muddy("muddy"),
    NoBathrooms("no-bathrooms"),
    NoShade("no-shade"),
    NotCrowded("not-crowded"),
    Obstructions("obstructions"),
    OverGrown("over-grown"),
    PaidParking("paid-parking"),
    Paved(ggz.PAVED),
    PermitRequired("permit-required"),
    PoisonPlants("poison-plants"),
    Pollen("pollen"),
    PoorAir("poor-air"),
    PoorConditions("poor-conditions"),
    PrivateProperty("private-property"),
    Rocky("rocky"),
    Scramble("scramble"),
    SmallLot("small-lot"),
    Snow("snow"),
    Steep("steep"),
    Strenuous("strenuous"),
    Technical("technical"),
    Trash("trash"),
    UnmarkedSections("unmarked-sections"),
    WaterCrossing("water-crossing"),
    WellMarked("well-marked"),
    WidePath("wide-path"),
    Wildflowers("wildflowers"),
    Wildlife("wildlife"),
    WrongDirections("wrong-directions");

    public static final fr0 Companion = new fr0();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new gr0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public gr0(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static final gr0 lookup(String str) {
        Companion.getClass();
        return fr0.a(str);
    }

    public static gr0 valueOf(String str) {
        return (gr0) Enum.valueOf(gr0.class, str);
    }

    public static gr0[] values() {
        return (gr0[]) c.clone();
    }

    public final String getAnalyticsValue() {
        return this.b;
    }
}
