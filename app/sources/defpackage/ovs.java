package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ovs[], still in use, count: 1, list:
  (r0v1 ovs[]) from 0x0068: CONSTRUCTOR (r0v1 ovs[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:105) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ovs {
    NotConnected("REI account not connected"),
    IneligibleForReiDiscounts("Ineligible for REI discounts"),
    FreeUser("Free user"),
    DiscountInactiveClaimEligible("Premium: discount inactive, claim eligible"),
    DiscountInactivePendingDiscountClaimed("Premium: discount inactive, pending discount claimed"),
    DiscountActiveClaimIneligible("Premium: discount active, claim ineligible"),
    DiscountActiveClaimEligible("Premium: discount active, claim eligible"),
    DiscountActivePendingDiscountClaimed("Premium: discount active, pending discount claimed");

    public static final nvs Companion = new nvs();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new ovs[]{r0, r1, r2, r3, r4, r5, r6, r7});
    }

    public ovs(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static ovs valueOf(String str) {
        return (ovs) Enum.valueOf(ovs.class, str);
    }

    public static ovs[] values() {
        return (ovs[]) c.clone();
    }

    public final String getDisplayName() {
        return this.b;
    }
}
