package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class xss {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ovs.values().length];
        try {
            iArr[ovs.NotConnected.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ovs.IneligibleForReiDiscounts.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ovs.FreeUser.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ovs.DiscountInactiveClaimEligible.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ovs.DiscountInactivePendingDiscountClaimed.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ovs.DiscountActiveClaimIneligible.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ovs.DiscountActiveClaimEligible.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ovs.DiscountActivePendingDiscountClaimed.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        a = iArr;
        int[] iArr2 = new int[smx.values().length];
        try {
            iArr2[smx.Android.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[smx.IOS.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[smx.Web.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
    }
}
