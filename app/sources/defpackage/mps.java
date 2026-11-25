package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mps {
    public static final mps CancelDowngrade;
    public static final mps DeferredRenewalOffer;
    public static final mps MarketingDeeplink;
    public static final mps PeakToPlusDowngrade;
    public static final mps PlusToPeakUpgrade;
    public static final mps Resubscribe;
    public static final mps StandardUpsell;
    public static final /* synthetic */ mps[] b;
    public static final /* synthetic */ yra c;

    static {
        mps mpsVar = new mps("StandardUpsell", 0);
        StandardUpsell = mpsVar;
        mps mpsVar2 = new mps("PlusToPeakUpgrade", 1);
        PlusToPeakUpgrade = mpsVar2;
        mps mpsVar3 = new mps("PeakToPlusDowngrade", 2);
        PeakToPlusDowngrade = mpsVar3;
        mps mpsVar4 = new mps("MarketingDeeplink", 3);
        MarketingDeeplink = mpsVar4;
        mps mpsVar5 = new mps("CancelDowngrade", 4);
        CancelDowngrade = mpsVar5;
        mps mpsVar6 = new mps("Resubscribe", 5);
        Resubscribe = mpsVar6;
        mps mpsVar7 = new mps("DeferredRenewalOffer", 6);
        DeferredRenewalOffer = mpsVar7;
        mps[] mpsVarArr = {mpsVar, mpsVar2, mpsVar3, mpsVar4, mpsVar5, mpsVar6, mpsVar7};
        b = mpsVarArr;
        c = new yra(mpsVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mps valueOf(String str) {
        return (mps) Enum.valueOf(mps.class, str);
    }

    public static mps[] values() {
        return (mps[]) b.clone();
    }
}
