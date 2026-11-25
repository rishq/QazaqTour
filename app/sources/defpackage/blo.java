package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class blo {
    public static final qjo a;
    public static final qjo b;
    public static final qjo c;
    public static final ojo d;
    public static final ojo e;
    public static final ojo f;
    public static final rjo g;
    public static final rjo h;
    public static final rjo i;
    public static final rjo j;

    static {
        vu9 vu9Var = wu9.c;
        cv9 cv9Var = cv9.MINUTES;
        long jG0 = bb20.G0(30, cv9Var);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        a = b("precipitation", jG0, true, aaaVar);
        long jG1 = bb20.G0(60, cv9Var);
        aaaVar.getClass();
        b = b("temperature", jG1, true, aaaVar);
        c = b("snowDepth", bb20.G0(30, cv9Var), false, d6e.w("snodas", "true"));
        d = new ojo(new ysy("overlay.heatmaps", "wmts/static/heatmaps/{period}/{activity}/{z}/{x}/{y}.png", 0L, 16L, 512L, null, null, null, 1632), "overlay.heatmaps", 1.0d, uio.a, jxr.HeatmapPhaseOne);
        e = a(0.35d, 19L, "slopeAngle");
        f = a(1.0d, 17L, "hillshade");
        g = new rjo(new ysy("public-lands-source", "wmts/overlay/publicLands/{z}/{x}/{y}", 0L, 14L, null, null, null, null, 2032), wio.a, nho.PublicLandFeature);
        h = new rjo(new ysy("overlay.privateLands", "wmts/overlay/privateLands/{z}/{x}/{y}", 12L, 22L, null, null, null, null, 2000), nho.PrivateLandFeature, 2);
        m3j m3jVar = m3j.VectorTiles;
        i = new rjo(new ysy("overlay.wildfireBoundaries", "wmts/overlay/wildfireBoundaries/{z}/{x}/{y}", 5L, 22L, null, null, null, m3jVar, 976), nho.WildfireDetail, 2);
        j = new rjo(new ysy("fall-foliage", "wmts/overlay/fallFoliageHeatmap/{z}/{x}/{y}", 0L, 14L, null, null, null, m3jVar, 976), (nho) null, 4);
    }

    public static ojo a(double d2, long j2, String str) {
        String strConcat = "overlay.".concat(str);
        String strB = d6e.B("wmts/overlay/", str, "/{z}/{x}/{y}");
        vu9 vu9Var = wu9.c;
        return new ojo(new ysy(strConcat, strB, 8L, j2, 256L, null, new wu9(bb20.G0(200, cv9.MILLISECONDS)), m3j.RasterTiles, 352), "overlay.".concat(str), d2, vio.a, null);
    }

    public static qjo b(String str, long j2, boolean z, Map map) {
        return new qjo(new ysy("overlay.".concat(str), d6e.B("wmts/weather/{time}/", str, "/{z}/{x}/{y}.webp"), 0L, 11L, 256L, map, null, null, 1824), "overlay.".concat(str), new tio(new buy(j2, z)));
    }
}
