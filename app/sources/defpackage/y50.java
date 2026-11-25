package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y50 {
    public static final y50 AllTrails;
    public static final k50 Companion;
    public static final y50 IgnPlan;
    public static final y50 IgnScan25;
    public static final y50 OCM;
    public static final y50 OSM;
    public static final y50 OsGreatBritain;
    public static final y50 Road;
    public static final y50 Satellite;
    public static final y50 Terrain;
    public static final y50 USGSTopo;
    public static final y50 WorldParks;
    public static final j50 h;
    public static final /* synthetic */ y50[] i;
    public static final /* synthetic */ yra j;
    public final t50 b;
    public final u50 c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    static {
        s50 s50Var = s50.MapBoxInitialSupport;
        j50 j50Var = new j50("AllTrails", 0, new t50(s50Var, null), null, "alltrailsv2_vector", false, 34);
        AllTrails = j50Var;
        r50 r50Var = new r50("Satellite", 1, new t50(s50Var, null), null, "satellite_vector", true, 34);
        Satellite = r50Var;
        x50 x50Var = new x50("WorldParks", 2, new t50(s50Var, null), null, "worldparks_vector", true, 50);
        WorldParks = x50Var;
        q50 q50Var = new q50("Road", 3, new t50(s50Var, null), null, "road_vector", true, 50);
        Road = q50Var;
        s50 s50Var2 = s50.MapBoxUpgradeAndMapDownloaderRefactor2024;
        v50 v50Var = new v50("Terrain", 4, new t50(s50Var, s50Var2), null, "worldtopo_vector", true, 50);
        Terrain = v50Var;
        w50 w50Var = new w50("USGSTopo", 5, new t50(s50Var, s50Var2), u50.OnlyUS, "topo_vector", true, 48);
        USGSTopo = w50Var;
        o50 o50Var = new o50("OSM", 6, new t50(s50Var, s50Var2), null, "osm_vector", true, 50);
        OSM = o50Var;
        n50 n50Var = new n50("OCM", 7, new t50(s50Var, s50Var2), null, "ocm_vector", true, 50);
        OCM = n50Var;
        y50 y50Var = new y50() { // from class: l50
            {
                new t50(s50.MapBoxUpgradeAndMapDownloaderRefactor2024, null);
            }

            @Override // defpackage.y50
            public final List getHistoricalUIDList() {
                return a.c("ign-plan");
            }
        };
        IgnPlan = y50Var;
        y50 y50Var2 = new y50() { // from class: m50
            {
                new t50(s50.MapBoxUpgradeAndMapDownloaderRefactor2024, null);
            }

            @Override // defpackage.y50
            public final List getHistoricalUIDList() {
                return a.c("ign-scan25");
            }
        };
        IgnScan25 = y50Var2;
        y50 y50Var3 = new y50() { // from class: p50
            {
                new t50(s50.MapBoxUpgradeAndMapDownloaderRefactor2024, null);
            }

            @Override // defpackage.y50
            public final List getHistoricalUIDList() {
                return a.c("os-gb");
            }
        };
        OsGreatBritain = y50Var3;
        y50[] y50VarArr = {j50Var, r50Var, x50Var, q50Var, v50Var, w50Var, o50Var, n50Var, y50Var, y50Var2, y50Var3};
        i = y50VarArr;
        j = new yra(y50VarArr);
        Companion = new k50();
        h = j50Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y50(String str, int i2, t50 t50Var, u50 u50Var, String str2, boolean z, int i3) {
        super(str, i2);
        u50Var = (i3 & 2) != 0 ? u50.Unspecified : u50Var;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) != 0;
        this.b = t50Var;
        this.c = u50Var;
        this.d = str2;
        this.e = z;
        this.f = z2;
        this.g = z3;
    }

    public static wra getEntries() {
        return j;
    }

    public static y50 valueOf(String str) {
        return (y50) Enum.valueOf(y50.class, str);
    }

    public static y50[] values() {
        return (y50[]) i.clone();
    }

    public List getHistoricalUIDList() {
        return iz4.j("alltrailsv2_vector", "alltrailsv2", "alltrails");
    }

    public final String getLayerUid() {
        return this.d;
    }

    public final boolean getRequireAuthentication() {
        return this.e;
    }

    public final t50 getSupportLevel() {
        return this.b;
    }

    public final u50 getSupportedRegionLimitations() {
        return this.c;
    }

    public final String getUid() {
        return (String) CollectionsKt.U(getHistoricalUIDList());
    }

    public final boolean is3dAvailable() {
        return this.f;
    }

    public final boolean isDownloadable() {
        return this.g;
    }
}
