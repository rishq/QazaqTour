package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w3i {
    public static final w3i Promo;
    public static final w3i PromoFallback;
    public static final w3i Standard;
    public static final w3i TrialEligible;
    public static final /* synthetic */ w3i[] b;
    public static final /* synthetic */ yra c;

    static {
        w3i w3iVar = new w3i("Standard", 0);
        Standard = w3iVar;
        w3i w3iVar2 = new w3i("TrialEligible", 1);
        TrialEligible = w3iVar2;
        w3i w3iVar3 = new w3i("Promo", 2);
        Promo = w3iVar3;
        w3i w3iVar4 = new w3i("PromoFallback", 3);
        PromoFallback = w3iVar4;
        w3i[] w3iVarArr = {w3iVar, w3iVar2, w3iVar3, w3iVar4};
        b = w3iVarArr;
        c = new yra(w3iVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w3i valueOf(String str) {
        return (w3i) Enum.valueOf(w3i.class, str);
    }

    public static w3i[] values() {
        return (w3i[]) b.clone();
    }
}
