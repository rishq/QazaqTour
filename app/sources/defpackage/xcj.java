package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xcj {
    public final hz0 a;

    public xcj(hz0 hz0Var, byte b) {
        hz0Var.getClass();
        switch (b) {
            case 3:
                this.a = hz0Var;
                break;
            case 4:
                this.a = hz0Var;
                break;
            default:
                this.a = hz0Var;
                break;
        }
    }

    public static ArrayList a(alo aloVar) {
        ArrayList arrayList = aloVar.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(e((qlo) it.next()));
        }
        return arrayList2;
    }

    public static void c(xcj xcjVar, Long l, long j, iy5 iy5Var) {
        xcjVar.getClass();
        iy5Var.getClass();
        xcjVar.a.b(new oqy(u8o.P(iy5Var), Long.valueOf(j), true, l));
    }

    public static kl0 d(MapPageContext mapPageContext) {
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

    public static ml0 e(qlo qloVar) {
        qloVar.getClass();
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

    public static void f(xcj xcjVar, long j, f6l f6lVar) {
        f6lVar.getClass();
        String str = null;
        xcjVar.a.b(new pu4(str, String.valueOf(j), f6lVar.getPrimaryActionType(), f6lVar.getModalType(), (Boolean) null, 49));
    }

    public static ml0 g(alo aloVar) {
        ml0 ml0VarE;
        qlo qloVar = (qlo) CollectionsKt.firstOrNull(aloVar.a);
        return (qloVar == null || (ml0VarE = e(qloVar)) == null) ? ml0.Unknown : ml0VarE;
    }

    public static long h(alo aloVar) {
        Integer num = aloVar.b;
        return num != null ? num.intValue() : 0;
    }

    public void b(oo0 oo0Var, qlo qloVar, Integer num, alo aloVar, MapPageContext mapPageContext) {
        this.a.b(new jio(a(aloVar), d(mapPageContext), e(qloVar), num != null ? Long.valueOf(num.intValue()) : null, oo0Var, g(aloVar), h(aloVar)));
    }

    public /* synthetic */ xcj(hz0 hz0Var, int i) {
        this.a = hz0Var;
    }
}
