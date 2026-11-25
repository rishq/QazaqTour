package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'HeatmapFromNavigator' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ygo implements aho {
    public static final ygo FallFoliageFromCustomRouteEditor;
    public static final ygo FallFoliageFromExplore;
    public static final ygo FallFoliageFromNavigator;
    public static final ygo FallFoliageFromTrail;
    public static final ygo HeatmapFromExplore;
    public static final ygo HeatmapFromNavigator;
    public static final ygo HillshadeFromCustomRouteEditor;
    public static final ygo HillshadeFromExplore;
    public static final ygo HillshadeFromNavigator;
    public static final ygo PrivateLandsFromCustomRouteEditor;
    public static final ygo PrivateLandsFromExplore;
    public static final ygo PrivateLandsFromNavigator;
    public static final ygo SlopeAngleFromCustomRouteEditor;
    public static final ygo SlopeAngleFromExplore;
    public static final ygo SlopeAngleFromNavigator;
    public static final ygo UsPublicLandsFromCustomRouteEditor;
    public static final ygo UsPublicLandsFromExplore;
    public static final ygo UsPublicLandsFromNavigator;
    public static final /* synthetic */ ygo[] e;
    public static final /* synthetic */ yra f;
    public final sfe b;
    public final z2r c;
    public final UpsellTrigger.Feature.Paywall d;

    static {
        ree reeVar = ree.b;
        z2r z2rVar = z2r.Heatmap;
        ygo ygoVar = new ygo("HeatmapFromNavigator", 0, reeVar, z2rVar, UpsellTrigger.Feature.Paywall.HeatmapsOverlaySelectedNavigator);
        HeatmapFromNavigator = ygoVar;
        ygo ygoVar2 = new ygo("HeatmapFromExplore", 1, reeVar, z2rVar, UpsellTrigger.Feature.Paywall.HeatmapsOverlaySelectedExplore);
        HeatmapFromExplore = ygoVar2;
        qfe qfeVar = qfe.b;
        z2r z2rVar2 = z2r.SlopeAngle;
        ygo ygoVar3 = new ygo("SlopeAngleFromNavigator", 2, qfeVar, z2rVar2, UpsellTrigger.Feature.Paywall.SlopeAngleOverlaySelectedNavigator);
        SlopeAngleFromNavigator = ygoVar3;
        ygo ygoVar4 = new ygo("SlopeAngleFromExplore", 3, qfeVar, z2rVar2, UpsellTrigger.Feature.Paywall.SlopeAngleOverlaySelectedExplore);
        SlopeAngleFromExplore = ygoVar4;
        ygo ygoVar5 = new ygo("SlopeAngleFromCustomRouteEditor", 4, qfeVar, z2rVar2, UpsellTrigger.Feature.Paywall.SlopeAngleOverlaySelectedCustomRouteEditor);
        SlopeAngleFromCustomRouteEditor = ygoVar5;
        yee yeeVar = yee.b;
        z2r z2rVar3 = z2r.Hillshade;
        ygo ygoVar6 = new ygo("HillshadeFromNavigator", 5, yeeVar, z2rVar3, UpsellTrigger.Feature.Paywall.HillshadeOverlaySelectedNavigator);
        HillshadeFromNavigator = ygoVar6;
        ygo ygoVar7 = new ygo("HillshadeFromExplore", 6, yeeVar, z2rVar3, UpsellTrigger.Feature.Paywall.HillshadeOverlaySelectedExplore);
        HillshadeFromExplore = ygoVar7;
        ygo ygoVar8 = new ygo("HillshadeFromCustomRouteEditor", 7, yeeVar, z2rVar3, UpsellTrigger.Feature.Paywall.HillshadeOverlaySelectedCustomRouteEditor);
        HillshadeFromCustomRouteEditor = ygoVar8;
        zfe zfeVar = zfe.b;
        z2r z2rVar4 = z2r.UsPublicLands;
        ygo ygoVar9 = new ygo("UsPublicLandsFromNavigator", 8, zfeVar, z2rVar4, UpsellTrigger.Feature.Paywall.PublicLandsOverlaySelectedNavigator);
        UsPublicLandsFromNavigator = ygoVar9;
        ygo ygoVar10 = new ygo("UsPublicLandsFromExplore", 9, zfeVar, z2rVar4, UpsellTrigger.Feature.Paywall.PublicLandsOverlaySelectedExplore);
        UsPublicLandsFromExplore = ygoVar10;
        ygo ygoVar11 = new ygo("UsPublicLandsFromCustomRouteEditor", 10, zfeVar, z2rVar4, UpsellTrigger.Feature.Paywall.PublicLandsOverlaySelectedCustomRouteEditor);
        UsPublicLandsFromCustomRouteEditor = ygoVar11;
        kfe kfeVar = kfe.b;
        z2r z2rVar5 = z2r.PrivateLands;
        ygo ygoVar12 = new ygo("PrivateLandsFromNavigator", 11, kfeVar, z2rVar5, UpsellTrigger.Feature.Paywall.PrivateLandsOverlaySelectedNavigator);
        PrivateLandsFromNavigator = ygoVar12;
        ygo ygoVar13 = new ygo("PrivateLandsFromExplore", 12, kfeVar, z2rVar5, UpsellTrigger.Feature.Paywall.PrivateLandsOverlaySelectedExplore);
        PrivateLandsFromExplore = ygoVar13;
        ygo ygoVar14 = new ygo("PrivateLandsFromCustomRouteEditor", 13, kfeVar, z2rVar5, UpsellTrigger.Feature.Paywall.PrivateLandsOverlaySelectedCustomRouteEditor);
        PrivateLandsFromCustomRouteEditor = ygoVar14;
        vee veeVar = vee.b;
        z2r z2rVar6 = z2r.FallFoliage;
        ygo ygoVar15 = new ygo("FallFoliageFromExplore", 14, veeVar, z2rVar6, UpsellTrigger.Feature.Paywall.FallFoliageOverlaySelectedExplore);
        FallFoliageFromExplore = ygoVar15;
        ygo ygoVar16 = new ygo("FallFoliageFromTrail", 15, veeVar, z2rVar6, UpsellTrigger.Feature.Paywall.FallFoliageOverlaySelectedTrail);
        FallFoliageFromTrail = ygoVar16;
        ygo ygoVar17 = new ygo("FallFoliageFromNavigator", 16, veeVar, z2rVar6, UpsellTrigger.Feature.Paywall.FallFoliageOverlaySelectedNavigator);
        FallFoliageFromNavigator = ygoVar17;
        ygo ygoVar18 = new ygo("FallFoliageFromCustomRouteEditor", 17, veeVar, z2rVar6, UpsellTrigger.Feature.Paywall.FallFoliageOverlaySelectedCustomRouteEditor);
        FallFoliageFromCustomRouteEditor = ygoVar18;
        ygo[] ygoVarArr = {ygoVar, ygoVar2, ygoVar3, ygoVar4, ygoVar5, ygoVar6, ygoVar7, ygoVar8, ygoVar9, ygoVar10, ygoVar11, ygoVar12, ygoVar13, ygoVar14, ygoVar15, ygoVar16, ygoVar17, ygoVar18};
        e = ygoVarArr;
        f = new yra(ygoVarArr);
    }

    public ygo(String str, int i, sfe sfeVar, z2r z2rVar, UpsellTrigger.Feature.Paywall paywall) {
        super(str, i);
        this.b = sfeVar;
        this.c = z2rVar;
        this.d = paywall;
    }

    public static wra getEntries() {
        return f;
    }

    public static ygo valueOf(String str) {
        return (ygo) Enum.valueOf(ygo.class, str);
    }

    public static ygo[] values() {
        return (ygo[]) e.clone();
    }

    public UpsellTrigger.Feature.Paywall getPaywallTrigger() {
        return this.d;
    }

    @Override // defpackage.aho
    public z2r getPremiumOverlayType() {
        return this.c;
    }

    public sfe getFeature() {
        return this.b;
    }
}
