package defpackage;

import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PhotosAlongTheTrail' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7c implements q2k {
    public static final h7c CommunityWaypoints;
    public static final h7c CommunityWaypointsLandmarks;
    public static final h7c CommunityWaypointsOvernightSpots;
    public static final h7c CommunityWaypointsWaterSources;
    public static final g7c Companion;
    public static final h7c GroundReports;
    public static final h7c LastSavedRoute;
    public static final h7c NearbyTrails;
    public static final h7c PhotosAlongTheTrail;
    public static final h7c Poi;
    public static final h7c SurfaceType;
    public static final h7c WayPoints;
    public static final h7c YourWaypoints;
    public static final Set f;
    public static final /* synthetic */ h7c[] g;
    public static final /* synthetic */ yra h;
    public final x8g b;
    public qlo c;
    public final boolean d;
    public final bpy e;

    static {
        qlo qloVar = qlo.PhotosOverlay;
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        h7c h7cVar = new h7c("PhotosAlongTheTrail", 0, fx8.n, qloVar, false, new bpy(R.string.map_layer_menu_option_extra_photos_along_trail_title));
        PhotosAlongTheTrail = h7cVar;
        h7c h7cVar2 = new h7c("WayPoints", 1, fx8.y, qlo.WaypointOverlay, true, new bpy(R.string.map_layer_menu_option_extra_waypoints_title));
        WayPoints = h7cVar2;
        h7c h7cVar3 = new h7c("SurfaceType", 2, hx8.q, qlo.SurfaceTypeOverlay, false, new bpy(R.string.map_layer_menu_option_extra_surface_type_title));
        SurfaceType = h7cVar3;
        qlo qloVar2 = qlo.NearbyTrailsOverlay;
        gx8 gx8Var = gx8.h;
        h7c h7cVar4 = new h7c("NearbyTrails", 3, gx8Var, qloVar2, false, new bpy(R.string.map_layer_menu_option_extra_nearby_trails_title));
        NearbyTrails = h7cVar4;
        h7c h7cVar5 = new h7c("Poi", 4, ex8.G, qlo.PoiOverlay, false, new bpy(R.string.map_layer_menu_option_extra_points_of_interest_title));
        Poi = h7cVar5;
        h7c h7cVar6 = new h7c("GroundReports", 5, bx8.r, qlo.GroundReportsOverlay, false, new bpy(R.string.map_layer_menu_option_extra_condition_reports_title));
        GroundReports = h7cVar6;
        qlo qloVar3 = qlo.YourWaypointsOverlay;
        gx8 gx8Var2 = gx8.g;
        h7c h7cVar7 = new h7c("YourWaypoints", 6, gx8Var2, qloVar3, true, new bpy(R.string.map_layer_menu_option_extra_your_waypoints_title));
        YourWaypoints = h7cVar7;
        h7c h7cVar8 = new h7c("CommunityWaypoints", 7, gx8Var2, qlo.CommunityWaypointsOverlay, false, new bpy(R.string.map_layer_menu_option_extra_community_waypoints_title));
        CommunityWaypoints = h7cVar8;
        h7c h7cVar9 = new h7c("CommunityWaypointsOvernightSpots", 8, null, qlo.CommunityWaypointsOvernightSpotsOverlay, false, new bpy(R.string.map_layer_menu_option_extra_community_waypoints_overnight_spots_title));
        CommunityWaypointsOvernightSpots = h7cVar9;
        h7c h7cVar10 = new h7c("CommunityWaypointsWaterSources", 9, null, qlo.CommunityWaypointsWaterSourcesOverlay, false, new bpy(R.string.map_layer_menu_option_extra_community_waypoints_water_sources_title));
        CommunityWaypointsWaterSources = h7cVar10;
        h7c h7cVar11 = new h7c("CommunityWaypointsLandmarks", 10, null, qlo.CommunityWaypointsLandmarksOverlay, false, new bpy(R.string.map_layer_menu_option_extra_community_waypoints_landmarks_title));
        CommunityWaypointsLandmarks = h7cVar11;
        h7c h7cVar12 = new h7c("LastSavedRoute", 11, gx8Var, qlo.LastSavedRouteOverlay, true, new bpy(R.string.map_layer_menu_option_extra_last_saved_route_title));
        LastSavedRoute = h7cVar12;
        h7c[] h7cVarArr = {h7cVar, h7cVar2, h7cVar3, h7cVar4, h7cVar5, h7cVar6, h7cVar7, h7cVar8, h7cVar9, h7cVar10, h7cVar11, h7cVar12};
        g = h7cVarArr;
        h = new yra(h7cVarArr);
        Companion = new g7c();
        wra entries = getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (((h7c) obj).getParentOption() == CommunityWaypoints) {
                arrayList.add(obj);
            }
        }
        f = CollectionsKt.Q0(arrayList);
    }

    public h7c(String str, int i, x8g x8gVar, qlo qloVar, boolean z, bpy bpyVar) {
        super(str, i);
        this.b = x8gVar;
        this.c = qloVar;
        this.d = z;
        this.e = bpyVar;
    }

    public static wra getEntries() {
        return h;
    }

    public static h7c valueOf(String str) {
        return (h7c) Enum.valueOf(h7c.class, str);
    }

    public static h7c[] values() {
        return (h7c[]) g.clone();
    }

    @Override // defpackage.q2k
    public qlo getOverlayType() {
        return this.c;
    }

    public final h7c getParentOption() {
        qlo parentOverlayType = getOverlayType().getParentOverlayType();
        Object obj = null;
        if (parentOverlayType == null) {
            return null;
        }
        Companion.getClass();
        for (Object obj2 : getEntries()) {
            if (((h7c) obj2).getOverlayType() == parentOverlayType) {
                obj = obj2;
                break;
            }
        }
        return (h7c) obj;
    }

    public int getSortIndex() {
        return 0;
    }

    public final x8g getStartContentIcon() {
        return this.b;
    }

    public cpy getSubTitleText() {
        return this.e;
    }

    public cpy getTitleText() {
        return null;
    }

    public final boolean isAvailableOffline() {
        return this.d;
    }

    public void setOverlayType(qlo qloVar) {
        qloVar.getClass();
        this.c = qloVar;
    }

    @Override // defpackage.r2k
    public ith toLayerMenuItemViewState(boolean z, boolean z2) {
        gth gthVar;
        x8g x8gVar = this.b;
        o3x l3xVar = x8gVar != null ? new l3x(x8gVar, null) : m3x.a;
        fba fbaVar = new fba(new apy(d6e.m(name(), " checkbox")));
        if (getParentOption() == null) {
            ufx ufxVar = (ufx) hth.c.a;
            gthVar = new gth(ufxVar, ufxVar);
        } else {
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            gthVar = new gth(o29Var, o29Var);
        }
        gth gthVar2 = gthVar;
        if (z2) {
            cpy titleText = getTitleText();
            cpy subTitleText = getSubTitleText();
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var2 = zfx.a;
            gz8 gz8Var = gz8.d;
            return new fth(l3xVar, getTitleText(), titleText, subTitleText, uiyVar, (jba) fbaVar, false, gthVar2, false, false, false, 0, (ipe) null, 10240);
        }
        if (z) {
            cpy titleText2 = getTitleText();
            cpy subTitleText2 = getSubTitleText();
            uiy uiyVar2 = uiy.Size200;
            mx8 mx8Var3 = zfx.a;
            gz8 gz8Var2 = gz8.d;
            return new dth(l3xVar, getTitleText(), titleText2, subTitleText2, uiyVar2, (jba) fbaVar, false, gthVar2, false, false, false, 0, (ipe) null, 10240);
        }
        cpy titleText3 = getTitleText();
        cpy subTitleText3 = getSubTitleText();
        uiy uiyVar3 = uiy.Size200;
        mx8 mx8Var4 = zfx.a;
        gz8 gz8Var3 = gz8.d;
        return new eth(l3xVar, getTitleText(), titleText3, subTitleText3, uiyVar3, (jba) fbaVar, false, gthVar2, false, false, false, 0, (ipe) null, 10240);
    }
}
