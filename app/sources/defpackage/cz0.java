package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class cz0 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[qlo.values().length];
        try {
            iArr[qlo.LegacyHeatmapOverlay.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qlo.HeatmapOverlay.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[qlo.WaypointOverlay.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[qlo.YourWaypointsOverlay.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[qlo.CommunityWaypointsOverlay.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[qlo.CommunityWaypointsOvernightSpotsOverlay.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[qlo.CommunityWaypointsWaterSourcesOverlay.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[qlo.CommunityWaypointsLandmarksOverlay.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[qlo.PhotosOverlay.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[qlo.NearbyTrailsOverlay.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[qlo.TemperatureOverlay.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[qlo.SnowDepthOverlay.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[qlo.PrecipitationOverlay.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[qlo.GroundConditionsOverlay.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[qlo.SurfaceTypeOverlay.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[qlo.PoiOverlay.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[qlo.LandBoundariesOverlay.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[qlo.PrivateLandsOverlay.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[qlo.SlopeAngleOverlay.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[qlo.HillshadeOverlay.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[qlo.ActiveWildfireOverlay.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[qlo.FallFoliageOverlay.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[qlo.LastSavedRouteOverlay.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[qlo.GroundReportsOverlay.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        a = iArr;
        int[] iArr2 = new int[MapPageContext.values().length];
        try {
            iArr2[MapPageContext.Activity.ordinal()] = 1;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr2[MapPageContext.CreateCustomMap.ordinal()] = 2;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr2[MapPageContext.EditCustomMap.ordinal()] = 3;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr2[MapPageContext.Explore.ordinal()] = 4;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr2[MapPageContext.Navigator.ordinal()] = 5;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr2[MapPageContext.SavedMap.ordinal()] = 6;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr2[MapPageContext.Trail.ordinal()] = 7;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr2[MapPageContext.ListView.ordinal()] = 8;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr2[MapPageContext.Unknown.ordinal()] = 9;
        } catch (NoSuchFieldError unused33) {
        }
        b = iArr2;
        int[] iArr3 = new int[i43.values().length];
        try {
            iArr3[i43.AllTrails.ordinal()] = 1;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr3[i43.OSM.ordinal()] = 2;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr3[i43.OCM.ordinal()] = 3;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr3[i43.Road.ordinal()] = 4;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr3[i43.Satellite.ordinal()] = 5;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr3[i43.Topo.ordinal()] = 6;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr3[i43.WorldParks.ordinal()] = 7;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr3[i43.WorldTopo.ordinal()] = 8;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr3[i43.IgnPlan.ordinal()] = 9;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr3[i43.IgnScan25.ordinal()] = 10;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr3[i43.OsGreatBritain.ordinal()] = 11;
        } catch (NoSuchFieldError unused44) {
        }
        c = iArr3;
        int[] iArr4 = new int[r020.b.values().length];
        try {
            iArr4[r020.b.Map.ordinal()] = 1;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr4[r020.b.Recording.ordinal()] = 2;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr4[r020.b.Trail.ordinal()] = 3;
        } catch (NoSuchFieldError unused47) {
        }
        d = iArr4;
    }
}
