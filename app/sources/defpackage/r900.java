package defpackage;

import kotlin.text.c;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v28 r900[], still in use, count: 1, list:
  (r0v28 r900[]) from 0x01aa: CONSTRUCTOR (r0v28 r900[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:427) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class r900 {
    ContentGuide("content_guide"),
    ContentCurated("content_curated"),
    ContentProgrammatic("content_programmatic"),
    ReviewWaterfalls("review_waterfalls"),
    ReviewHotSprings("review_hot-springs"),
    ReviewBeaches("review_beaches"),
    ReviewCaves("review_caves"),
    ReviewHistoricSites("review_historic-sites"),
    ReviewFallFoliage("review_fall-foliage"),
    ReviewWildflowers("review_wildflowers"),
    ReviewRockyTerrain("review_rocky-terrain"),
    ReviewScramble("review_scramble"),
    ReviewOvergrownObstructed("review_overgrown-obstructed"),
    ReviewBuggy("review_buggy"),
    ReviewSunExposed("review_sun-exposed"),
    ReviewWaterCrossing("review_water-crossing"),
    ReviewDogFriendly("review_dog-friendly"),
    ReviewKidFriendly("review_kid-friendly"),
    ReviewStrollerFriendly("review_stroller-friendly"),
    ReviewWheelchairFriendly("review_wheelchair-friendly"),
    ReviewWildlife("review_wildlife"),
    ReviewGreatViews("review_great-views"),
    ReviewForests("review_forests"),
    ReviewLakes("review_lakes"),
    ReviewRivers("review_rivers"),
    InfoLowCellService("info_low-cell-service"),
    InfoPermitRequired("info_permit-required"),
    Unknown("unknown");

    public static final q900 Companion = new q900();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new r900[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0});
    }

    public r900(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static r900 valueOf(String str) {
        return (r900) Enum.valueOf(r900.class, str);
    }

    public static r900[] values() {
        return (r900[]) c.clone();
    }

    public final String getValue() {
        return this.b;
    }

    public final boolean isReview() {
        return c.t(this.b, "review_", false);
    }
}
