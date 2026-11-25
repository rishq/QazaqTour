package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 irr[], still in use, count: 1, list:
  (r0v1 irr[]) from 0x0047: CONSTRUCTOR (r0v1 irr[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:72) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class irr {
    Default("Standard Purchase", mps.StandardUpsell, null),
    TierUpgrade("Immediate Tier Upgrade", mps.PlusToPeakUpgrade, djx.ImmediateUpgrade),
    DeferredChange("Deferred Change to Current Tier", mps.DeferredRenewalOffer, djx.DeferredChangeForCurrentTier),
    DeferredDowngrade("Deferred Tier Downgrade", mps.PeakToPlusDowngrade, djx.DeferredDowngrade);

    public static final /* synthetic */ yra f;
    public final String b;
    public final mps c;
    public final djx d;

    static {
        f = new yra(irrVarArr);
    }

    public irr(String str, mps mpsVar, djx djxVar) {
        super(str, i);
        this.b = str;
        this.c = mpsVar;
        this.d = djxVar;
    }

    public static wra getEntries() {
        return f;
    }

    public static irr valueOf(String str) {
        return (irr) Enum.valueOf(irr.class, str);
    }

    public static irr[] values() {
        return (irr[]) e.clone();
    }

    public final String getDisplayName() {
        return this.b;
    }

    public final mps getPurchaseFlowContext() {
        return this.c;
    }

    public final djx getSubscriptionChange() {
        return this.d;
    }
}
