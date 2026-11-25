package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v14 qlo[], still in use, count: 1, list:
  (r0v14 qlo[]) from 0x0139: CONSTRUCTOR (r0v14 qlo[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:314) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class qlo {
    LegacyHeatmapOverlay(null),
    HeatmapOverlay(null),
    WaypointOverlay(null),
    YourWaypointsOverlay(null),
    CommunityWaypointsOverlay(null),
    CommunityWaypointsOvernightSpotsOverlay(CommunityWaypointsOverlay),
    CommunityWaypointsWaterSourcesOverlay(CommunityWaypointsOverlay),
    CommunityWaypointsLandmarksOverlay(CommunityWaypointsOverlay),
    PhotosOverlay(null),
    NearbyTrailsOverlay(null),
    TemperatureOverlay(null),
    SnowDepthOverlay(null),
    PrecipitationOverlay(null),
    GroundConditionsOverlay(null),
    SurfaceTypeOverlay(null),
    PoiOverlay(null),
    LandBoundariesOverlay(null),
    PrivateLandsOverlay(null),
    SlopeAngleOverlay(null),
    HillshadeOverlay(null),
    LastSavedRouteOverlay(null),
    ActiveWildfireOverlay(null),
    FallFoliageOverlay(null),
    GroundReportsOverlay(null);

    public static final plo Companion;
    public static final List c;
    public static final List d;
    public static final ArrayList e;
    public static final ArrayList f;
    public static final ArrayList g;
    public static final Set h;
    public static final /* synthetic */ yra j;
    public final qlo b;

    static {
        qlo qloVar = HeatmapOverlay;
        qlo qloVar2 = TemperatureOverlay;
        qlo qloVar3 = SnowDepthOverlay;
        qlo qloVar4 = PrecipitationOverlay;
        qlo qloVar5 = GroundConditionsOverlay;
        qlo qloVar6 = SurfaceTypeOverlay;
        qlo qloVar7 = LandBoundariesOverlay;
        qlo qloVar8 = PrivateLandsOverlay;
        qlo qloVar9 = SlopeAngleOverlay;
        qlo qloVar10 = HillshadeOverlay;
        qlo qloVar11 = ActiveWildfireOverlay;
        qlo qloVar12 = FallFoliageOverlay;
        j = new yra(qloVarArr);
        Companion = new plo();
        List listJ = iz4.j(qloVar2, qloVar3, qloVar4);
        c = listJ;
        d = iz4.j(qloVar2, qloVar4);
        ArrayList arrayListS0 = CollectionsKt.s0(listJ, a.c(qloVar5));
        e = arrayListS0;
        ArrayList arrayListS1 = CollectionsKt.s0(arrayListS0, iz4.j(qloVar, qloVar7, qloVar8, qloVar9, qloVar10, qloVar12));
        f = arrayListS1;
        g = CollectionsKt.t0(arrayListS1, qloVar11);
        h = w52.a0(new qlo[]{qloVar5, qloVar6});
    }

    public qlo(qlo qloVar) {
        super(str, i);
        this.b = qloVar;
    }

    public static wra getEntries() {
        return j;
    }

    public static qlo valueOf(String str) {
        return (qlo) Enum.valueOf(qlo.class, str);
    }

    public static qlo[] values() {
        return (qlo[]) i.clone();
    }

    public final qlo getParentOverlayType() {
        return this.b;
    }

    public final String key() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }
}
