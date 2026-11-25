package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o7k {
    public static final o7k ActiveWildfireOverlay;
    public static final o7k CommunityWaypointsLandmarksOverlay;
    public static final o7k CommunityWaypointsOverlay;
    public static final o7k CommunityWaypointsOvernightSpotsOverlay;
    public static final o7k CommunityWaypointsWaterSourcesOverlay;
    public static final o7k ConditionReportsOverlay;
    public static final o7k FallFoliageOverlay;
    public static final o7k GroundConditionsOverlay;
    public static final o7k HeatmapOverlay;
    public static final o7k HillshadeOverlay;
    public static final o7k LastSavedRouteOverlay;
    public static final o7k LegacyHeatmapOverlay;
    public static final o7k NearbyTrailsOverlay;
    public static final o7k PhotosOverlay;
    public static final o7k PoiOverlay;
    public static final o7k PrecipitationOverlay;
    public static final o7k PrivateLands;
    public static final o7k PublicLandsOverlay;
    public static final o7k SlopeAngleOverlay;
    public static final o7k SnowDepthOverlay;
    public static final o7k SurfaceTypeOverlay;
    public static final o7k TemperatureOverlay;
    public static final o7k WaypointOverlay;
    public static final o7k YourWaypointsOverlay;
    public static final /* synthetic */ o7k[] b;
    public static final /* synthetic */ yra c;

    static {
        o7k o7kVar = new o7k("LegacyHeatmapOverlay", 0);
        LegacyHeatmapOverlay = o7kVar;
        o7k o7kVar2 = new o7k("HeatmapOverlay", 1);
        HeatmapOverlay = o7kVar2;
        o7k o7kVar3 = new o7k("WaypointOverlay", 2);
        WaypointOverlay = o7kVar3;
        o7k o7kVar4 = new o7k("YourWaypointsOverlay", 3);
        YourWaypointsOverlay = o7kVar4;
        o7k o7kVar5 = new o7k("CommunityWaypointsOverlay", 4);
        CommunityWaypointsOverlay = o7kVar5;
        o7k o7kVar6 = new o7k("CommunityWaypointsOvernightSpotsOverlay", 5);
        CommunityWaypointsOvernightSpotsOverlay = o7kVar6;
        o7k o7kVar7 = new o7k("CommunityWaypointsWaterSourcesOverlay", 6);
        CommunityWaypointsWaterSourcesOverlay = o7kVar7;
        o7k o7kVar8 = new o7k("CommunityWaypointsLandmarksOverlay", 7);
        CommunityWaypointsLandmarksOverlay = o7kVar8;
        o7k o7kVar9 = new o7k("PhotosOverlay", 8);
        PhotosOverlay = o7kVar9;
        o7k o7kVar10 = new o7k("NearbyTrailsOverlay", 9);
        NearbyTrailsOverlay = o7kVar10;
        o7k o7kVar11 = new o7k("TemperatureOverlay", 10);
        TemperatureOverlay = o7kVar11;
        o7k o7kVar12 = new o7k("SnowDepthOverlay", 11);
        SnowDepthOverlay = o7kVar12;
        o7k o7kVar13 = new o7k("PrecipitationOverlay", 12);
        PrecipitationOverlay = o7kVar13;
        o7k o7kVar14 = new o7k("GroundConditionsOverlay", 13);
        GroundConditionsOverlay = o7kVar14;
        o7k o7kVar15 = new o7k("SurfaceTypeOverlay", 14);
        SurfaceTypeOverlay = o7kVar15;
        o7k o7kVar16 = new o7k("PoiOverlay", 15);
        PoiOverlay = o7kVar16;
        o7k o7kVar17 = new o7k("PublicLandsOverlay", 16);
        PublicLandsOverlay = o7kVar17;
        o7k o7kVar18 = new o7k("PrivateLands", 17);
        PrivateLands = o7kVar18;
        o7k o7kVar19 = new o7k("SlopeAngleOverlay", 18);
        SlopeAngleOverlay = o7kVar19;
        o7k o7kVar20 = new o7k("HillshadeOverlay", 19);
        HillshadeOverlay = o7kVar20;
        o7k o7kVar21 = new o7k("LastSavedRouteOverlay", 20);
        LastSavedRouteOverlay = o7kVar21;
        o7k o7kVar22 = new o7k("ActiveWildfireOverlay", 21);
        ActiveWildfireOverlay = o7kVar22;
        o7k o7kVar23 = new o7k("FallFoliageOverlay", 22);
        FallFoliageOverlay = o7kVar23;
        o7k o7kVar24 = new o7k("ConditionReportsOverlay", 23);
        ConditionReportsOverlay = o7kVar24;
        o7k[] o7kVarArr = {o7kVar, o7kVar2, o7kVar3, o7kVar4, o7kVar5, o7kVar6, o7kVar7, o7kVar8, o7kVar9, o7kVar10, o7kVar11, o7kVar12, o7kVar13, o7kVar14, o7kVar15, o7kVar16, o7kVar17, o7kVar18, o7kVar19, o7kVar20, o7kVar21, o7kVar22, o7kVar23, o7kVar24};
        b = o7kVarArr;
        c = new yra(o7kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static o7k valueOf(String str) {
        return (o7k) Enum.valueOf(o7k.class, str);
    }

    public static o7k[] values() {
        return (o7k[]) b.clone();
    }
}
