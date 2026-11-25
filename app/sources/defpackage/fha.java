package defpackage;

import android.content.res.Resources;
import android.location.Location;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.Style;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fha extends pkk implements nuj {
    public final rtj e;
    public xna f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fha(rtj rtjVar) {
        super(rtjVar.dataSourceId(h98.Endpoint));
        rtjVar.getClass();
        this.e = rtjVar;
        this.f = xna.All;
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        h98 h98Var = h98.Endpoint;
        rtj rtjVar = this.e;
        String strDataSourceId = rtjVar.dataSourceId(h98Var);
        String strLayerId = rtjVar.layerId(cuh.Endpoints);
        if (style.removeStyleLayer(strLayerId).isValue()) {
            y.e("EndpointDataFactory", "Removed layer " + strLayerId);
        }
        if (style.removeStyleSource(strDataSourceId).isValue()) {
            y.e("EndpointDataFactory", "Removed source " + strDataSourceId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:96:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0198  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ad  */
    @Override // defpackage.nuj
    public final CoordinateBounds c(b40 b40Var, dgc dgcVar) {
        List<lci> lineTimedSegments;
        lci lciVar;
        List<lbz> trackPointLocationList;
        lbz lbzVar;
        Point point;
        List<lci> lineTimedSegments2;
        lci lciVar2;
        vtq polyline;
        LineString lineStringDecodeToLineString;
        List<Point> listCoordinates;
        List<lci> lineTimedSegments3;
        lci lciVar3;
        List<lbz> trackPointLocationList2;
        lbz lbzVar2;
        Point point2;
        List<lci> lineTimedSegments4;
        lci lciVar4;
        vtq polyline2;
        LineString lineStringDecodeToLineString2;
        List<Point> listCoordinates2;
        List<bci> lineSegments;
        bci bciVar;
        vtq polyline3;
        LineString lineStringDecodeToLineString3;
        List<Point> listCoordinates3;
        List<bci> lineSegments2;
        bci bciVar2;
        vtq polyline4;
        LineString lineStringDecodeToLineString4;
        List<Point> listCoordinates4;
        b40Var.getClass();
        dgcVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        copyOnWriteArrayList.clear();
        String presentationType = b40Var.getPresentationType();
        CoordinateBounds coordinateBoundsY = null;
        if (Intrinsics.f(presentationType, b40.PRESENTATION_TYPE_MAP)) {
            xwt xwtVar = (xwt) CollectionsKt.firstOrNull(b40Var.getRoutes());
            if (xwtVar == null || (lineSegments2 = xwtVar.getLineSegments()) == null || (bciVar2 = (bci) CollectionsKt.firstOrNull(lineSegments2)) == null || (polyline4 = bciVar2.getPolyline()) == null || (lineStringDecodeToLineString4 = iuq.decodeToLineString(polyline4)) == null || (listCoordinates4 = lineStringDecodeToLineString4.coordinates()) == null) {
                point = null;
            } else {
                point = (Point) CollectionsKt.firstOrNull(listCoordinates4);
            }
        } else if (Intrinsics.f(presentationType, "track")) {
            abz abzVar = (abz) CollectionsKt.firstOrNull(b40Var.getTracks());
            if (abzVar == null || (lineTimedSegments2 = abzVar.getLineTimedSegments()) == null || (lciVar2 = (lci) CollectionsKt.firstOrNull(lineTimedSegments2)) == null || (polyline = lciVar2.getPolyline()) == null || (lineStringDecodeToLineString = iuq.decodeToLineString(polyline)) == null || (listCoordinates = lineStringDecodeToLineString.coordinates()) == null || (point = (Point) CollectionsKt.firstOrNull(listCoordinates)) == null) {
                abz abzVar2 = (abz) CollectionsKt.firstOrNull(b40Var.getTracks());
                if (abzVar2 == null || (lineTimedSegments = abzVar2.getLineTimedSegments()) == null || (lciVar = (lci) CollectionsKt.firstOrNull(lineTimedSegments)) == null || (trackPointLocationList = lciVar.getTrackPointLocationList()) == null || (lbzVar = (lbz) CollectionsKt.firstOrNull(trackPointLocationList)) == null) {
                    point = null;
                } else {
                    point = mbz.toPoint(lbzVar);
                }
            }
        } else {
            point = null;
        }
        String presentationType2 = b40Var.getPresentationType();
        if (Intrinsics.f(presentationType2, b40.PRESENTATION_TYPE_MAP)) {
            xwt xwtVar2 = (xwt) CollectionsKt.f0(b40Var.getRoutes());
            if (xwtVar2 == null || (lineSegments = xwtVar2.getLineSegments()) == null || (bciVar = (bci) CollectionsKt.f0(lineSegments)) == null || (polyline3 = bciVar.getPolyline()) == null || (lineStringDecodeToLineString3 = iuq.decodeToLineString(polyline3)) == null || (listCoordinates3 = lineStringDecodeToLineString3.coordinates()) == null) {
                point2 = null;
            } else {
                point2 = (Point) CollectionsKt.f0(listCoordinates3);
            }
        } else if (Intrinsics.f(presentationType2, "track")) {
            abz abzVar3 = (abz) CollectionsKt.f0(b40Var.getTracks());
            if (abzVar3 == null || (lineTimedSegments4 = abzVar3.getLineTimedSegments()) == null || (lciVar4 = (lci) CollectionsKt.f0(lineTimedSegments4)) == null || (polyline2 = lciVar4.getPolyline()) == null || (lineStringDecodeToLineString2 = iuq.decodeToLineString(polyline2)) == null || (listCoordinates2 = lineStringDecodeToLineString2.coordinates()) == null || (point2 = (Point) CollectionsKt.f0(listCoordinates2)) == null) {
                abz abzVar4 = (abz) CollectionsKt.firstOrNull(b40Var.getTracks());
                if (abzVar4 == null || (lineTimedSegments3 = abzVar4.getLineTimedSegments()) == null || (lciVar3 = (lci) CollectionsKt.firstOrNull(lineTimedSegments3)) == null || (trackPointLocationList2 = lciVar3.getTrackPointLocationList()) == null || (lbzVar2 = (lbz) CollectionsKt.f0(trackPointLocationList2)) == null) {
                    point2 = null;
                } else {
                    point2 = mbz.toPoint(lbzVar2);
                }
            }
        } else {
            point2 = null;
        }
        if (point == null || point2 == null) {
            if (point != null) {
                Feature featureFromGeometry = Feature.fromGeometry(point);
                featureFromGeometry.getClass();
                k(featureFromGeometry, hha.START);
                copyOnWriteArrayList.add(featureFromGeometry);
                coordinateBoundsY = CoordinateBounds.singleton(point);
            }
            if (point2 != null) {
                Feature featureFromGeometry2 = Feature.fromGeometry(point2);
                featureFromGeometry2.getClass();
                k(featureFromGeometry2, hha.FINISH);
                copyOnWriteArrayList.add(featureFromGeometry2);
                coordinateBoundsY = hzg.Y(coordinateBoundsY, point2);
            }
        } else {
            float[] fArr = new float[1];
            Location.distanceBetween(point.latitude(), point.longitude(), point2.latitude(), point2.longitude(), fArr);
            if (fArr[0] <= 1.0f) {
                Feature featureFromGeometry3 = Feature.fromGeometry(point);
                featureFromGeometry3.getClass();
                k(featureFromGeometry3, hha.START_FINISH);
                copyOnWriteArrayList.add(featureFromGeometry3);
                if (point != null) {
                    coordinateBoundsY = CoordinateBounds.singleton(point);
                }
            } else {
                if (point != null) {
                    Feature featureFromGeometry4 = Feature.fromGeometry(point);
                    featureFromGeometry4.getClass();
                    k(featureFromGeometry4, hha.START);
                    copyOnWriteArrayList.add(featureFromGeometry4);
                    coordinateBoundsY = CoordinateBounds.singleton(point);
                }
                if (point2 != null) {
                    Feature featureFromGeometry5 = Feature.fromGeometry(point2);
                    featureFromGeometry5.getClass();
                    k(featureFromGeometry5, hha.FINISH);
                    copyOnWriteArrayList.add(featureFromGeometry5);
                    coordinateBoundsY = hzg.Y(coordinateBoundsY, point2);
                }
            }
        }
        j();
        return coordinateBoundsY;
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        resources.getClass();
        h98 h98Var = h98.Endpoint;
        rtj rtjVar = this.e;
        String strDataSourceId = rtjVar.dataSourceId(h98Var);
        String strLayerId = rtjVar.layerId(cuh.Endpoints);
        cn3.n(style, hha.START.fullId(rtjVar), R.drawable.icon_map_track_start, resources, ms9.MAP_MARKER_SELECTED);
        cn3.n(style, hha.FINISH.fullId(rtjVar), R.drawable.icon_map_track_end, resources, ms9.MAP_MARKER_SELECTED);
        cn3.n(style, hha.START_FINISH.fullId(rtjVar), R.drawable.icon_map_track_start_end, resources, ms9.MAP_MARKER_SELECTED);
        pkk.g(this, style, strDataSourceId);
        pkk.i(style, strDataSourceId, strLayerId, rtj.Trails.anchorLayerId(), new b7a((byte) 5));
    }

    @Override // defpackage.gzj
    public final void f(Style style, boolean z) {
        String strLayerId = this.e.layerId(cuh.Endpoints);
        cp20 cp20Var = z ? cp20.b : cp20.c;
        qrh qrhVarI = vbh.I(style, strLayerId);
        ayx ayxVar = qrhVarI instanceof ayx ? (ayx) qrhVarI : null;
        if (ayxVar != null) {
            ayxVar.g(new skr("visibility", cp20Var));
        }
    }

    public final void k(Feature feature, hha hhaVar) {
        feature.getClass();
        feature.addStringProperty("path", this.b);
        feature.addStringProperty("marker_type", hhaVar.getId());
        feature.addStringProperty("marker_image", hhaVar.fullId(this.e));
        feature.addBooleanProperty("endpoint_visible", Boolean.TRUE);
    }

    public final void l(xna xnaVar) {
        hha hhaVar;
        xnaVar.getClass();
        this.f = xnaVar;
        Iterator it = this.c.iterator();
        it.getClass();
        while (it.hasNext()) {
            Feature feature = (Feature) it.next();
            String stringProperty = feature.getStringProperty("marker_type");
            hha[] hhaVarArrValues = hha.values();
            int length = hhaVarArrValues.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    wg3.r("Array contains no element matching the predicate.");
                    return;
                }
                hhaVar = hhaVarArrValues[i];
                if (Intrinsics.f(hhaVar.getId(), stringProperty)) {
                    break;
                } else {
                    i++;
                }
            }
            xna xnaVar2 = this.f;
            if (xnaVar2 != xna.None && (xnaVar2 == xna.All || hhaVar != hha.FINISH)) {
                z = true;
            }
            feature.addBooleanProperty("endpoint_visible", Boolean.valueOf(z));
        }
        j();
    }
}
