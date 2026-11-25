package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class mvs {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ovs.values().length];
        try {
            iArr[ovs.DiscountActiveClaimIneligible.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ovs.DiscountActiveClaimEligible.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ovs.DiscountActivePendingDiscountClaimed.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
