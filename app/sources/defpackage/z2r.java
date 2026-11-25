package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z2r {
    public static final z2r AdvancedConditions;
    public static final z2r FallFoliage;
    public static final z2r Heatmap;
    public static final z2r Hillshade;
    public static final z2r PrivateLands;
    public static final z2r SlopeAngle;
    public static final z2r UsPublicLands;
    public static final /* synthetic */ z2r[] b;
    public static final /* synthetic */ yra c;

    static {
        z2r z2rVar = new z2r("Heatmap", 0);
        Heatmap = z2rVar;
        z2r z2rVar2 = new z2r("AdvancedConditions", 1);
        AdvancedConditions = z2rVar2;
        z2r z2rVar3 = new z2r("UsPublicLands", 2);
        UsPublicLands = z2rVar3;
        z2r z2rVar4 = new z2r("PrivateLands", 3);
        PrivateLands = z2rVar4;
        z2r z2rVar5 = new z2r("SlopeAngle", 4);
        SlopeAngle = z2rVar5;
        z2r z2rVar6 = new z2r("Hillshade", 5);
        Hillshade = z2rVar6;
        z2r z2rVar7 = new z2r("FallFoliage", 6);
        FallFoliage = z2rVar7;
        z2r[] z2rVarArr = {z2rVar, z2rVar2, z2rVar3, z2rVar4, z2rVar5, z2rVar6, z2rVar7};
        b = z2rVarArr;
        c = new yra(z2rVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static z2r valueOf(String str) {
        return (z2r) Enum.valueOf(z2r.class, str);
    }

    public static z2r[] values() {
        return (z2r[]) b.clone();
    }
}
