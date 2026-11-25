package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wll {
    public static final wll BehaviorContextualUpsell;
    public static final vll Companion;
    public static final wll FeaturePaywallUpsell;
    public static final wll GenericUpsell;
    public static final wll ProductIntro;
    public static final wll Unknown;
    public static final /* synthetic */ wll[] b;
    public static final /* synthetic */ yra c;

    static {
        wll wllVar = new wll("Unknown", 0);
        Unknown = wllVar;
        wll wllVar2 = new wll("FeaturePaywallUpsell", 1);
        FeaturePaywallUpsell = wllVar2;
        wll wllVar3 = new wll("BehaviorContextualUpsell", 2);
        BehaviorContextualUpsell = wllVar3;
        wll wllVar4 = new wll("ProductIntro", 3);
        ProductIntro = wllVar4;
        wll wllVar5 = new wll("GenericUpsell", 4);
        GenericUpsell = wllVar5;
        wll[] wllVarArr = {wllVar, wllVar2, wllVar3, wllVar4, wllVar5};
        b = wllVarArr;
        c = new yra(wllVarArr);
        Companion = new vll();
    }

    public static wra getEntries() {
        return c;
    }

    public static wll valueOf(String str) {
        return (wll) Enum.valueOf(wll.class, str);
    }

    public static wll[] values() {
        return (wll[]) b.clone();
    }
}
