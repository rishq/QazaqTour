package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class lp10 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ccc.values().length];
        try {
            iArr[ccc.WebRetentionDiscountTrial.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ccc.WebRetentionDiscountNonTrial.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ccc.CrossPlatRetentionGeneric.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ccc.NativeRetentionGeneric.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ccc.NativeRetentionDiscount.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ccc.NativeResumeCancelledSub.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[ccc.NativeResubscribeExpiredSub.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[ccc.FeatureInfoForAutorenewingSub.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        a = iArr;
    }
}
