package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wo10 implements j3z {
    public static final wo10 ClearCachedSubscriptionDetails;
    public static final wo10 ClearPeakPromotion;
    public static final wo10 ClearPlusPromotion;
    public static final /* synthetic */ wo10[] b;
    public static final /* synthetic */ yra c;

    static {
        wo10 wo10Var = new wo10("ClearCachedSubscriptionDetails", 0);
        ClearCachedSubscriptionDetails = wo10Var;
        wo10 wo10Var2 = new wo10("ClearPlusPromotion", 1);
        ClearPlusPromotion = wo10Var2;
        wo10 wo10Var3 = new wo10("ClearPeakPromotion", 2);
        ClearPeakPromotion = wo10Var3;
        wo10[] wo10VarArr = {wo10Var, wo10Var2, wo10Var3};
        b = wo10VarArr;
        c = new yra(wo10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wo10 valueOf(String str) {
        return (wo10) Enum.valueOf(wo10.class, str);
    }

    public static wo10[] values() {
        return (wo10[]) b.clone();
    }

    @Override // defpackage.j3z
    public /* bridge */ /* synthetic */ String getName() {
        return name();
    }
}
