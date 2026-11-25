package defpackage;

import android.content.Context;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.common.NetworkRestriction;
import com.mapbox.common.TileRegionLoadOptions;
import com.mapbox.common.TileStore;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.geojson.CoordinateContainer;
import com.mapbox.maps.GlyphsRasterizationMode;
import com.mapbox.maps.OfflineManager;
import com.mapbox.maps.StylePackLoadOptions;
import com.mapbox.maps.TilesetDescriptorOptions;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rgk {
    public final gif a;
    public final Context b;
    public final to6 c;
    public final io6 d;
    public final y6x e;
    public final ConcurrentHashMap f;
    public final m4w g;
    public final LinkedHashMap h;
    public final rb20 i;

    public rgk(gif gifVar, Context context, to6 to6Var, io6 io6Var, y6x y6xVar, scn scnVar, ofy ofyVar, aty atyVar, boolean z) {
        to6Var.getClass();
        io6Var.getClass();
        y6xVar.getClass();
        scnVar.getClass();
        ofyVar.getClass();
        atyVar.getClass();
        this.a = gifVar;
        this.b = context;
        this.c = to6Var;
        this.d = io6Var;
        this.e = y6xVar;
        this.f = new ConcurrentHashMap();
        this.g = cn1.c(1, 0, im3.DROP_OLDEST, 2);
        this.h = new LinkedHashMap();
        int i = 0;
        Class<rgk> cls = rgk.class;
        this.i = new rb20(scnVar, new m79(1, this, cls, "getStateForKey", "getStateForKey(Lcom/qazaqtour/qazaqtour/worker/map/MapboxDownloadRegionKey;)Lcom/qazaqtour/qazaqtour/worker/map/DownloadState;", i, (byte) 2), new m9h(2, this, cls, "trackStateChangeAndEmit", "trackStateChangeAndEmit(Lcom/qazaqtour/qazaqtour/worker/map/MapboxDownloadRegionKey;Lcom/qazaqtour/qazaqtour/worker/map/DownloadState;)V", i, (byte) 1), ofyVar, atyVar, z);
    }

    public final void a(s0k s0kVar, njk njkVar, CoordinateContainer coordinateContainer, String str, float f) {
        s0kVar.getClass();
        njkVar.getClass();
        str.getClass();
        ogk ogkVar = new ogk(s0kVar, njkVar);
        StringBuilder sb = new StringBuilder("startDownload: ");
        sb.append(ogkVar);
        sb.append(" , existing: ");
        ConcurrentHashMap concurrentHashMap = this.f;
        sb.append(concurrentHashMap);
        y.a("MapDownloadStore", sb.toString());
        int iB = coi.B((on9) concurrentHashMap.get(ogkVar));
        if (iB == 0 || iB == 1) {
            y.c("MapDownloadStore", "duplicate download requested for " + ogkVar + ", ignoring", true);
            return;
        }
        y.e("MapDownloadStore", "starting download for " + ogkVar);
        this.g.a(new Pair(ogkVar, new jn9(0L, 0.0f)));
        Long lJ = s0kVar.j();
        Continuation continuation = null;
        if (lJ != null && x2j.d0(lJ)) {
            LinkedHashMap linkedHashMap = this.h;
            if (!linkedHashMap.containsKey(lJ)) {
                y.e("MapDownloadStore", "Starting static map image download for: " + ogkVar);
                linkedHashMap.put(lJ, Boolean.TRUE);
                ln1.f0(this.c, null, null, new qgk(this, s0kVar, lJ, continuation, (byte) 1), 3);
            }
        }
        String strG = s0kVar.g();
        rb20 rb20Var = this.i;
        OfflineManager offlineManager = rb20Var.h;
        strG.getClass();
        ConcurrentHashMap concurrentHashMap2 = rb20Var.g;
        boolean zContainsKey = concurrentHashMap2.containsKey(ogkVar);
        ofy ofyVar = rb20Var.d;
        if (zContainsKey) {
            tfj.b(ofyVar.a(), "V11OfflineManagerBehavior", "Skipping download for " + ogkVar + " — already active", null, 12);
            return;
        }
        tfj.b(ofyVar.a(), "V11OfflineManagerBehavior", "Using V11 Downloader", null, 12);
        StylePackLoadOptions stylePackLoadOptionsBuild = new StylePackLoadOptions.Builder().glyphsRasterizationMode(GlyphsRasterizationMode.IDEOGRAPHS_RASTERIZED_LOCALLY).metadata(new Value(strG)).build();
        TilesetDescriptorOptions.Builder builderStyleURI = new TilesetDescriptorOptions.Builder().styleURI(str);
        IntRange intRangeM574toMapboxZoomRange5Fy4A = ogkVar.e().m574toMapboxZoomRange5Fy4A();
        TilesetDescriptor tilesetDescriptorCreateTilesetDescriptor = offlineManager.createTilesetDescriptor(builderStyleURI.minZoom((byte) zti.F(intRangeM574toMapboxZoomRange5Fy4A)).maxZoom((byte) zti.E(intRangeM574toMapboxZoomRange5Fy4A)).pixelRatio(f).build());
        tilesetDescriptorCreateTilesetDescriptor.getClass();
        TileRegionLoadOptions tileRegionLoadOptionsBuild = new TileRegionLoadOptions.Builder().geometry(coordinateContainer).descriptors(a.c(tilesetDescriptorCreateTilesetDescriptor)).metadata(new Value(ogkVar.d())).acceptExpired(true).networkRestriction(NetworkRestriction.NONE).build();
        offlineManager.loadStylePack(str, stylePackLoadOptionsBuild, new vaz((byte) 24), new kty((Object) rb20Var, (Object) str, (byte) 10));
        Cancelable cancelableLoadTileRegion = ((TileStore) rb20Var.i.getValue()).loadTileRegion(ogkVar.toString(), tileRegionLoadOptionsBuild, new pb20(rb20Var, ogkVar), new pb20(rb20Var, ogkVar));
        cancelableLoadTileRegion.getClass();
        tfj.i(ofyVar.a(), "V11OfflineManagerBehavior", "Tracking active download for " + ogkVar, null, 12);
        concurrentHashMap2.put(ogkVar, cancelableLoadTileRegion);
    }
}
