package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ccc[], still in use, count: 1, list:
  (r0v1 ccc[]) from 0x0068: CONSTRUCTOR (r0v1 ccc[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:105) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ccc {
    WebRetentionDiscountTrial("Web Retention Discount — Trial"),
    WebRetentionDiscountNonTrial("Web Retention Discount — Non-Trial"),
    CrossPlatRetentionGeneric("Cross-Plat Retention Generic"),
    NativeRetentionGeneric("Native Retention Generic"),
    NativeRetentionDiscount("Native Retention Discount"),
    NativeResumeCancelledSub("Native Resume Cancelled Sub"),
    NativeResubscribeExpiredSub("Native Resubscribe Expired Sub"),
    FeatureInfoForAutorenewingSub("Feature Info (Autorenewing Sub)");

    public static final /* synthetic */ yra d;
    public final String b;

    static {
        d = new yra(cccVarArr);
    }

    public ccc(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return d;
    }

    public static ccc valueOf(String str) {
        return (ccc) Enum.valueOf(ccc.class, str);
    }

    public static ccc[] values() {
        return (ccc[]) c.clone();
    }

    public final String getDisplayName() {
        return this.b;
    }
}
