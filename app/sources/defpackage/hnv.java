package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 hnv[], still in use, count: 1, list:
  (r0v1 hnv[]) from 0x0044: CONSTRUCTOR (r0v1 hnv[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class hnv {
    AnnualPrice("regular_price"),
    MonthlyPrice("regular_price_monthly"),
    DiscountPercentage("promo_percentage"),
    IntroductoryPrice("introductory_price"),
    MonthlyIntroductoryPrice("introductory_price_monthly");

    public static final gnv Companion = new gnv();
    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(new hnv[]{r0, r1, r2, r3, r4});
    }

    public hnv(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static hnv valueOf(String str) {
        return (hnv) Enum.valueOf(hnv.class, str);
    }

    public static hnv[] values() {
        return (hnv[]) c.clone();
    }

    public final String getKey() {
        return this.b;
    }
}
