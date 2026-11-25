package defpackage;

import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.Style;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mm00 implements wtj, nuj, ho8 {
    public final faj b;
    public final Resources c;
    public wje d;
    public Point e;
    public Point f;
    public final ouq g;
    public k7i h;
    public boolean i;
    public wnh j;
    public long k;

    public mm00(faj fajVar, xak xakVar, Resources resources) {
        fajVar.getClass();
        xakVar.getClass();
        resources.getClass();
        this.b = fajVar;
        this.c = resources;
        this.g = ouq.RECORDED_ROUTE_LINE;
        this.h = k7i.INITIALIZED;
    }

    @Override // defpackage.wtj
    public final void a(Style style) {
        y.a("TrailingLineSegmentMapController", "disintegrate");
        wnh wnhVar = this.j;
        if (wnhVar != null) {
            zjx.cancel(wnhVar);
        }
        this.j = null;
        this.i = false;
        style.removeStyleLayer("trailingLineSegmentBottom");
        style.removeStyleLayer("trailingLineSegmentTop");
        style.removeStyleSource("trailingLineSegment");
    }

    @Override // defpackage.wtj
    public final void b(Style style) {
        y.a("TrailingLineSegmentMapController", "integrate");
        if (jq6.G(style, "trailingLineSegment") == null) {
            wje wjeVarQ = cn3.Q("trailingLineSegment");
            wjeVarQ.b(style);
            this.d = wjeVarQ;
            y.a("TrailingLineSegmentMapController", "addSource");
        }
        if (vbh.I(style, "trailingLineSegmentBottom") == null) {
            xbi xbiVar = new xbi("trailingLineSegmentBottom", "trailingLineSegment");
            xbiVar.h(s9i.b);
            vbi vbiVar = vbi.c;
            xbiVar.k(vbiVar);
            ouq ouqVar = this.g;
            xbiVar.l(ouqVar.getBaseOpacity());
            xbiVar.m(ouqVar.getBaseWidth());
            int baseColor = ouqVar.getBaseColor();
            Resources resources = this.c;
            xbiVar.j(z7j.v(ouqVar, resources, baseColor));
            Unit unit = Unit.a;
            vbh.c(style, xbiVar, "recorder_map_divider");
            if (vbh.I(style, "trailingLineSegmentTop") == null) {
                xbi xbiVar2 = new xbi("trailingLineSegmentTop", "trailingLineSegment");
                xbiVar2.h(s9i.d);
                xbiVar2.k(vbiVar);
                xbiVar2.l(ouqVar.getTopOpacity());
                xbiVar2.m(ouqVar.getTopWidth());
                xbiVar2.j(z7j.v(ouqVar, resources, ouqVar.getTopColor()));
                Unit unit2 = Unit.a;
                vbh.c(style, xbiVar2, "recorder_map_divider");
            }
        }
        this.i = true;
        if (this.h == k7i.RESUMED) {
            e();
        }
    }

    @Override // defpackage.nuj
    public final CoordinateBounds c(b40 b40Var, dgc dgcVar) {
        List<lci> lineTimedSegments;
        lci lciVar;
        List<lbz> trackPointLocationList;
        lbz lbzVar;
        b40Var.getClass();
        dgcVar.getClass();
        y.a("TrailingLineSegmentMapController", "populateMapAndCalculateBounds");
        abz abzVar = (abz) CollectionsKt.f0(b40Var.getTracks());
        if (abzVar == null || (lineTimedSegments = abzVar.getLineTimedSegments()) == null || (lciVar = (lci) CollectionsKt.f0(lineTimedSegments)) == null || (trackPointLocationList = lciVar.getTrackPointLocationList()) == null || (lbzVar = (lbz) CollectionsKt.f0(trackPointLocationList)) == null) {
            return null;
        }
        this.e = Point.fromLngLat(lbzVar.getLongitude(), lbzVar.getLatitude());
        return null;
    }

    public final void d() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.k > 500) {
            this.k = jElapsedRealtime;
            Point point = this.e;
            Point point2 = this.f;
            if (point == null || point2 == null) {
                return;
            }
            y.a("TrailingLineSegmentMapController", "refreshDataSource; lastTrackPoint=" + point + ", lastUserLocation=" + point2);
            LineString lineStringFromLngLats = LineString.fromLngLats((List<Point>) iz4.j(point, point2));
            wje wjeVar = this.d;
            if (wjeVar != null) {
                String json = lineStringFromLngLats.toJson();
                json.getClass();
                HandlerThread handlerThread = wje.j;
                GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf(json);
                geoJSONSourceDataValueOf.getClass();
                v2y v2yVar = wjeVar.h;
                MapboxStyleManager mapboxStyleManager = wjeVar.d;
                if (mapboxStyleManager != null) {
                    ((Handler) v2yVar.getValue()).removeCallbacksAndMessages(null);
                    ((Handler) v2yVar.getValue()).post(new fr8(mapboxStyleManager, wjeVar, "", geoJSONSourceDataValueOf, (byte) 2));
                }
                wjeVar.f = json;
                wjeVar.g = "";
                wjeVar.e = null;
            }
        }
    }

    public final void e() {
        if (this.j == null) {
            this.j = ln1.E0(this.b.b("TrailingLineSegmentMapController"), "TrailingLineSegmentMapController", new tc00(this, (byte) 2), 6);
        }
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        this.h = k7i.STARTED;
        if (this.i) {
            wnh wnhVar = this.j;
            if (wnhVar != null) {
                zjx.cancel(wnhVar);
            }
            this.j = null;
        }
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        this.h = k7i.RESUMED;
        if (this.i) {
            e();
        }
    }
}
