package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class uqr {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[pqr.values().length];
        try {
            iArr[pqr.GenericError.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pqr.NetworkError.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[pqr.NotConnectedToStore.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[pqr.UserBillingError.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[pqr.ItemAlreadyOwned.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[pqr.OperationFailedItemNotOwned.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[pqr.StoreOperationNotAvailableOnDevice.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[pqr.ItemNotAvailableForPurchase.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[pqr.DeveloperError.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[pqr.UnableToFetchSubscriptionFromStore.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[pqr.NoActivityFound.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        a = iArr;
    }
}
