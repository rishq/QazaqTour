package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pqr implements sqr {
    public static final pqr DeveloperError;
    public static final pqr GenericError;
    public static final pqr ItemAlreadyOwned;
    public static final pqr ItemNotAvailableForPurchase;
    public static final pqr NetworkError;
    public static final pqr NoActivityFound;
    public static final pqr NotConnectedToStore;
    public static final pqr OperationFailedItemNotOwned;
    public static final pqr StoreOperationNotAvailableOnDevice;
    public static final pqr UnableToFetchSubscriptionFromStore;
    public static final pqr UserBillingError;
    public static final /* synthetic */ pqr[] b;
    public static final /* synthetic */ yra c;

    static {
        pqr pqrVar = new pqr("GenericError", 0);
        GenericError = pqrVar;
        pqr pqrVar2 = new pqr("NetworkError", 1);
        NetworkError = pqrVar2;
        pqr pqrVar3 = new pqr("NotConnectedToStore", 2);
        NotConnectedToStore = pqrVar3;
        pqr pqrVar4 = new pqr("UserBillingError", 3);
        UserBillingError = pqrVar4;
        pqr pqrVar5 = new pqr("ItemAlreadyOwned", 4);
        ItemAlreadyOwned = pqrVar5;
        pqr pqrVar6 = new pqr("OperationFailedItemNotOwned", 5);
        OperationFailedItemNotOwned = pqrVar6;
        pqr pqrVar7 = new pqr("StoreOperationNotAvailableOnDevice", 6);
        StoreOperationNotAvailableOnDevice = pqrVar7;
        pqr pqrVar8 = new pqr("ItemNotAvailableForPurchase", 7);
        ItemNotAvailableForPurchase = pqrVar8;
        pqr pqrVar9 = new pqr("DeveloperError", 8);
        DeveloperError = pqrVar9;
        pqr pqrVar10 = new pqr("UnableToFetchSubscriptionFromStore", 9);
        UnableToFetchSubscriptionFromStore = pqrVar10;
        pqr pqrVar11 = new pqr("NoActivityFound", 10);
        NoActivityFound = pqrVar11;
        pqr[] pqrVarArr = {pqrVar, pqrVar2, pqrVar3, pqrVar4, pqrVar5, pqrVar6, pqrVar7, pqrVar8, pqrVar9, pqrVar10, pqrVar11};
        b = pqrVarArr;
        c = new yra(pqrVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pqr valueOf(String str) {
        return (pqr) Enum.valueOf(pqr.class, str);
    }

    public static pqr[] values() {
        return (pqr[]) b.clone();
    }
}
