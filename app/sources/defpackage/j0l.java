package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j0l {
    public static final Set a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final List i;
    public static final List j;

    static {
        Set setA = a("Explore", "CreateCustomMap", "EditCustomMap", "Navigator");
        a = setA;
        Set setA2 = a("Explore", "CreateCustomMap", "EditCustomMap", "Navigator");
        b = setA2;
        Set setA3 = a("Explore", "CreateCustomMap", "EditCustomMap");
        c = setA3;
        Set setA4 = a("Explore", "Navigator", "CreateCustomMap", "EditCustomMap");
        d = setA4;
        Set setA5 = a("Explore", "Navigator", "CreateCustomMap", "EditCustomMap");
        e = setA5;
        Set setA6 = a("Navigator");
        f = setA6;
        Set setA7 = a("Explore", "CreateCustomMap", "EditCustomMap", "Navigator");
        g = setA7;
        Set setA8 = a("EditCustomMap");
        h = setA8;
        i = iz4.j(new Pair(qlo.ActiveWildfireOverlay, setA4), new Pair(qlo.PrecipitationOverlay, setA), new Pair(qlo.TemperatureOverlay, setA), new Pair(qlo.GroundConditionsOverlay, setA), new Pair(qlo.SnowDepthOverlay, setA), new Pair(qlo.FallFoliageOverlay, setA5), new Pair(qlo.HeatmapOverlay, setA), new Pair(qlo.SlopeAngleOverlay, setA2), new Pair(qlo.HillshadeOverlay, setA2), new Pair(qlo.LandBoundariesOverlay, setA3), new Pair(qlo.PrivateLandsOverlay, setA3));
        j = iz4.j(new Pair(qlo.PhotosOverlay, setA6), new Pair(qlo.WaypointOverlay, setA6), new Pair(qlo.SurfaceTypeOverlay, setA6), new Pair(qlo.NearbyTrailsOverlay, setA6), new Pair(qlo.PoiOverlay, setA6), new Pair(qlo.GroundReportsOverlay, setA6), new Pair(qlo.YourWaypointsOverlay, setA7), new Pair(qlo.CommunityWaypointsOverlay, setA7), new Pair(qlo.CommunityWaypointsOvernightSpotsOverlay, setA7), new Pair(qlo.CommunityWaypointsWaterSourcesOverlay, setA7), new Pair(qlo.CommunityWaypointsLandmarksOverlay, setA7), new Pair(qlo.LastSavedRouteOverlay, setA8));
    }

    public static final Set a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            str.getClass();
            arrayList.add(new w7k(str));
        }
        return CollectionsKt.Q0(arrayList);
    }
}
