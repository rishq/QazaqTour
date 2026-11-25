package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz0 {
    public static String a(r020.b bVar) {
        bVar.getClass();
        int i = cz0.d[bVar.ordinal()];
        if (i == 1) {
            return "cloned";
        }
        if (i == 2) {
            return ggz.ACTIVITY;
        }
        if (i == 3) {
            return "trail";
        }
        k530.a();
        return null;
    }

    public static kl0 b(MapPageContext mapPageContext) {
        mapPageContext.getClass();
        switch (cz0.b[mapPageContext.ordinal()]) {
            case 1:
                return kl0.Activity;
            case 2:
                return kl0.AddCustomMap;
            case 3:
                return kl0.CustomRoute;
            case 4:
                return kl0.Explore;
            case 5:
                return kl0.Navigator;
            case 6:
                return kl0.SavedMap;
            case 7:
                return kl0.Trail;
            case 8:
                return kl0.UserLists;
            case 9:
                return kl0.Unknown;
            default:
                k530.a();
                return null;
        }
    }

    public static ml0 c(qlo qloVar) {
        switch (cz0.a[qloVar.ordinal()]) {
            case 1:
                return ml0.Heatmap;
            case 2:
                return ml0.Heatmap;
            case 3:
                return ml0.Waypoints;
            case 4:
                return ml0.YourWaypoints;
            case 5:
                return ml0.CommunityWaypoints;
            case 6:
            case 7:
            case 8:
                return ml0.Unknown;
            case 9:
                return ml0.Photos;
            case 10:
                return ml0.NearbyTrails;
            case 11:
                return ml0.Temperature;
            case 12:
                return ml0.SnowDepth;
            case 13:
                return ml0.Precipitation;
            case 14:
                return ml0.GroundConditions;
            case 15:
                return ml0.Surface;
            case 16:
                return ml0.Pois;
            case 17:
                return ml0.PublicLands;
            case 18:
                return ml0.PrivateLands;
            case 19:
                return ml0.SlopeAngle;
            case 20:
                return ml0.LidarHillshade;
            case 21:
                return ml0.Wildfires;
            case 22:
                return ml0.FallFoliage;
            case 23:
                return ml0.Unknown;
            case 24:
                return ml0.GroundReports;
            default:
                k530.a();
                return null;
        }
    }
}
