package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xgg {
    public static final xgg FeatureIntro;
    public static final xgg NavigationUpsell;
    public static final xgg None;
    public static final xgg OtherUpsell;
    public static final xgg PaywallUpsell;
    public static final xgg PostAuthUpsell;
    public static final xgg SmartDownloadsUpsell;
    public static final /* synthetic */ xgg[] b;
    public static final /* synthetic */ yra c;

    static {
        xgg xggVar = new xgg("None", 0);
        None = xggVar;
        xgg xggVar2 = new xgg("PaywallUpsell", 1);
        PaywallUpsell = xggVar2;
        xgg xggVar3 = new xgg("PostAuthUpsell", 2);
        PostAuthUpsell = xggVar3;
        xgg xggVar4 = new xgg("SmartDownloadsUpsell", 3);
        SmartDownloadsUpsell = xggVar4;
        xgg xggVar5 = new xgg("FeatureIntro", 4);
        FeatureIntro = xggVar5;
        xgg xggVar6 = new xgg("NavigationUpsell", 5);
        NavigationUpsell = xggVar6;
        xgg xggVar7 = new xgg("OtherUpsell", 6);
        OtherUpsell = xggVar7;
        xgg[] xggVarArr = {xggVar, xggVar2, xggVar3, xggVar4, xggVar5, xggVar6, xggVar7};
        b = xggVarArr;
        c = new yra(xggVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xgg valueOf(String str) {
        return (xgg) Enum.valueOf(xgg.class, str);
    }

    public static xgg[] values() {
        return (xgg[]) b.clone();
    }
}
