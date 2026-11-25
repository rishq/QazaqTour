package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class ngq {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[pgq.values().length];
        try {
            iArr[pgq.GenericError.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pgq.NetworkError.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[pgq.ServiceDisconnected.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[pgq.BillingUnavailable.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[pgq.ItemAlreadyOwned.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[pgq.ItemNotOwned.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[pgq.FeatureNotSupported.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[pgq.ItemUnavailable.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[pgq.DeveloperError.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[pgq.BadProductId.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        a = iArr;
    }
}
