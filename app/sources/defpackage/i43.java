package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v20 i43[], still in use, count: 1, list:
  (r0v20 i43[]) from 0x012a: CONSTRUCTOR (r0v20 i43[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:299) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i43 {
    AllTrails("alltrailsv2_vector"),
    Satellite("satellite_vector"),
    Road("road_vector"),
    WorldParks("worldparks_vector"),
    AllTrailsOfflineBase("alltrails_offline_base"),
    OSM("osm_vector"),
    OCM("ocm_vector"),
    Topo("topo_vector"),
    WorldTopo("worldtopo_vector"),
    AllTrailsLegacy("alltrailsv2"),
    SatelliteLegacy("satellite"),
    RoadLegacy("road"),
    WorldParksLegacy("worldparks"),
    OSMLegacy("osm"),
    OCMLegacy("ocm"),
    TopoLegacy("topo"),
    WorldTopoLegacy("worldtopo"),
    IgnPlan("ign-plan"),
    IgnScan25("ign-scan25"),
    OsGreatBritain("os-gb");

    public static final g43 Companion;
    public static final i43 c;
    public static final List d;
    public static final /* synthetic */ yra f;
    public final String b;

    static {
        i43 i43Var = AllTrails;
        i43 i43Var2 = AllTrailsLegacy;
        i43 i43Var3 = SatelliteLegacy;
        i43 i43Var4 = RoadLegacy;
        i43 i43Var5 = WorldParksLegacy;
        i43 i43Var6 = OSMLegacy;
        i43 i43Var7 = OCMLegacy;
        i43 i43Var8 = TopoLegacy;
        i43 i43Var9 = WorldTopoLegacy;
        f = new yra(i43VarArr);
        Companion = new g43();
        c = i43Var;
        d = iz4.j(i43Var2, i43Var3, i43Var4, i43Var5, i43Var6, i43Var7, i43Var8, i43Var9);
    }

    public i43(String str) {
        super(str, i);
        this.b = str;
    }

    public static wra getEntries() {
        return f;
    }

    public static i43 valueOf(String str) {
        return (i43) Enum.valueOf(i43.class, str);
    }

    public static i43[] values() {
        return (i43[]) e.clone();
    }

    public final i43 fromLegacyEquivalent() {
        switch (h43.a[ordinal()]) {
            case 1:
                return AllTrails;
            case 2:
                return Satellite;
            case 3:
                return Road;
            case 4:
                return AllTrailsOfflineBase;
            case 5:
                return WorldParks;
            case 6:
                return OSM;
            case 7:
                return OCM;
            case 8:
                return Topo;
            case 9:
                return WorldTopo;
            case 10:
                return AllTrails;
            case 11:
                return Satellite;
            case 12:
                return Road;
            case 13:
                return WorldParks;
            case 14:
                return OSM;
            case 15:
                return OCM;
            case 16:
                return Topo;
            case 17:
                return WorldTopo;
            case 18:
                return IgnPlan;
            case 19:
                return IgnScan25;
            case 20:
                return OsGreatBritain;
            default:
                k530.a();
                return null;
        }
    }

    public final String getLayerUid() {
        return this.b;
    }

    public final boolean isLegacyType() {
        return d.contains(this);
    }

    public final boolean isSatelliteLayer() {
        return this == Satellite || this == SatelliteLegacy;
    }

    public final y50 toAlltrailsMapLayer() {
        y50.Companion.getClass();
        String str = this.b;
        y50 y50VarB = k50.b(str);
        if (y50VarB != null) {
            return y50VarB;
        }
        k530.l("No AlltrailsMapLayer found for layerUid: ".concat(str));
        return null;
    }

    public final i43 toLegacyEquivalent() {
        switch (h43.a[ordinal()]) {
            case 1:
                return AllTrailsLegacy;
            case 2:
                return SatelliteLegacy;
            case 3:
                return RoadLegacy;
            case 4:
                return AllTrailsOfflineBase;
            case 5:
                return WorldParksLegacy;
            case 6:
                return OSMLegacy;
            case 7:
                return OCMLegacy;
            case 8:
                return TopoLegacy;
            case 9:
                return WorldTopoLegacy;
            case 10:
                return AllTrailsLegacy;
            case 11:
                return SatelliteLegacy;
            case 12:
                return RoadLegacy;
            case 13:
                return WorldParksLegacy;
            case 14:
                return OSMLegacy;
            case 15:
                return OCMLegacy;
            case 16:
                return TopoLegacy;
            case 17:
                return WorldTopoLegacy;
            case 18:
                return IgnPlan;
            case 19:
                return IgnScan25;
            case 20:
                return OsGreatBritain;
            default:
                k530.a();
                return null;
        }
    }
}
