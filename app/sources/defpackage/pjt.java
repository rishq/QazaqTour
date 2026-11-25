package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pjt {
    public static final njt Companion;
    public static final pjt EditViaActivityDetails;
    public static final pjt EditViaDeepLinkTrailDetails;
    public static final pjt EditViaProfile;
    public static final pjt EditViaTrailDetails;
    public static final pjt NewViaPostNavigator;
    public static final pjt NewViaTrailDetailsCta;
    public static final pjt Unknown;
    public static final /* synthetic */ pjt[] b;
    public static final /* synthetic */ yra c;

    static {
        pjt pjtVar = new pjt("EditViaActivityDetails", 0);
        EditViaActivityDetails = pjtVar;
        pjt pjtVar2 = new pjt("EditViaDeepLinkTrailDetails", 1);
        EditViaDeepLinkTrailDetails = pjtVar2;
        pjt pjtVar3 = new pjt("EditViaProfile", 2);
        EditViaProfile = pjtVar3;
        pjt pjtVar4 = new pjt("EditViaTrailDetails", 3);
        EditViaTrailDetails = pjtVar4;
        pjt pjtVar5 = new pjt("NewViaPostNavigator", 4);
        NewViaPostNavigator = pjtVar5;
        pjt pjtVar6 = new pjt("NewViaTrailDetailsCta", 5);
        NewViaTrailDetailsCta = pjtVar6;
        pjt pjtVar7 = new pjt("Unknown", 6);
        Unknown = pjtVar7;
        pjt[] pjtVarArr = {pjtVar, pjtVar2, pjtVar3, pjtVar4, pjtVar5, pjtVar6, pjtVar7};
        b = pjtVarArr;
        c = new yra(pjtVarArr);
        Companion = new njt();
    }

    public static final pjt enumFromName(String str) {
        Companion.getClass();
        return njt.a(str);
    }

    public static wra getEntries() {
        return c;
    }

    public static pjt valueOf(String str) {
        return (pjt) Enum.valueOf(pjt.class, str);
    }

    public static pjt[] values() {
        return (pjt[]) b.clone();
    }

    public final or0 toAnalyticsEnum() {
        switch (ojt.a[ordinal()]) {
            case 1:
                return or0.EditViaActivityDetails;
            case 2:
                return or0.EditViaDeepLinkTrailDetails;
            case 3:
                return or0.EditViaProfile;
            case 4:
                return or0.EditViaTrailDetails;
            case 5:
                return or0.NewViaPostNavigator;
            case 6:
                return or0.NewViaTrailDetailsCta;
            case 7:
                return or0.Unknown;
            default:
                k530.a();
                return null;
        }
    }
}
