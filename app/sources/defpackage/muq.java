package defpackage;

import android.content.res.Resources;
import android.os.HandlerThread;
import com.alltrails.alltrails.ui.map.util.mapelementcontrollers.InvalidConfigurationException;
import com.google.gson.JsonObject;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class muq implements gzj, nuj {
    public final rtj b;
    public final String c;
    public final String d;
    public wje e;
    public wje f;
    public final CopyOnWriteArrayList g;

    public muq(rtj rtjVar) {
        rtjVar.getClass();
        this.b = rtjVar;
        this.c = "";
        this.d = "PolylineMapElementController (" + rtjVar + ".)";
        this.g = new CopyOnWriteArrayList();
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        String str = this.d;
        y.a(str, "disintegrate");
        String strG = bb20.g(this.b.dataSourceId(h98.Polyline), this.c);
        String strConcat = strG.concat(".topLine");
        if (style.removeStyleSource(strG).isValue()) {
            y.e(str, "Removed source ".concat(strG));
        }
        if (style.removeStyleSource(strConcat).isValue()) {
            y.e(str, "Removed source ".concat(strConcat));
        }
        if (style.removeStyleLayer(b()).isValue()) {
            y.e(str, "Removed layer ".concat(b()));
        }
        if (style.removeStyleLayer(g()).isValue()) {
            y.e(str, "Removed layer ".concat(g()));
        }
    }

    public final String b() {
        return bb20.g(this.b.layerId(cuh.Polyline), this.c);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081 A[PHI: r6
  0x0081: PHI (r6v22 com.mapbox.maps.CoordinateBounds) = 
  (r6v21 com.mapbox.maps.CoordinateBounds)
  (r6v21 com.mapbox.maps.CoordinateBounds)
  (r6v24 com.mapbox.maps.CoordinateBounds)
 binds: [B:13:0x0069, B:15:0x006f, B:18:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ba  */
    @Override // defpackage.nuj
    public final CoordinateBounds c(b40 b40Var, dgc dgcVar) {
        CoordinateBounds coordinateBoundsExtend;
        Object objValueOf;
        Iterator it;
        BoundingBox boundingBoxFromLngLats;
        JsonObject jsonObject;
        BoundingBox boundingBoxFromLngLats2;
        CoordinateBounds extendedBounds;
        Feature featureP;
        CoordinateBounds extendedBounds2;
        Feature featureP2;
        Feature featureP3;
        cuq polylineData;
        b40Var.getClass();
        dgcVar.getClass();
        if (this.e == null) {
            throw new InvalidConfigurationException(rr4.l("Missing data source ", this.b.dataSourceId(h98.Polyline)));
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.g;
        String str = "populateMapAndCalculateBounds: segmentFeatures: " + copyOnWriteArrayList.size();
        String str2 = this.d;
        y.a(str2, str);
        if (copyOnWriteArrayList.isEmpty()) {
            List<xwt> routes = b40Var.getRoutes();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = routes.iterator();
            coordinateBoundsExtend = null;
            while (it2.hasNext()) {
                List<bci> lineSegments = ((xwt) it2.next()).getLineSegments();
                lineSegments.getClass();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it3 = lineSegments.iterator();
                while (it3.hasNext()) {
                    vtq polyline = ((bci) it3.next()).getPolyline();
                    if (polyline == null || (polylineData = polyline.toPolylineData()) == null) {
                        featureP3 = null;
                    } else {
                        coordinateBoundsExtend = u2j.F(polylineData);
                        LineString lineStringR = u2j.R(polylineData);
                        if (lineStringR != null) {
                            featureP3 = s7j.P(lineStringR);
                        } else {
                            featureP3 = null;
                        }
                    }
                    if (featureP3 != null) {
                        arrayList2.add(featureP3);
                    }
                }
                oz4.w(arrayList, arrayList2);
            }
            List<abz> tracks = b40Var.getTracks();
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it4 = tracks.iterator();
            while (it4.hasNext()) {
                List<lci> lineTimedSegments = ((abz) it4.next()).getLineTimedSegments();
                lineTimedSegments.getClass();
                ArrayList arrayList4 = new ArrayList();
                for (lci lciVar : lineTimedSegments) {
                    vtq polyline2 = lciVar.getPolyline();
                    cuq polylineData2 = polyline2 != null ? polyline2.toPolylineData() : null;
                    if (polylineData2 == null || (extendedBounds2 = u2j.F(polylineData2)) == null) {
                        List<lbz> trackPointLocationList = lciVar.getTrackPointLocationList();
                        trackPointLocationList.getClass();
                        extendedBounds2 = mbz.getExtendedBounds(trackPointLocationList);
                    }
                    if (extendedBounds2 != null && (coordinateBoundsExtend == null || (coordinateBoundsExtend = coordinateBoundsExtend.extend(extendedBounds2)) == null)) {
                        coordinateBoundsExtend = extendedBounds2;
                    }
                    if (polylineData2 != null) {
                        LineString lineStringR2 = u2j.R(polylineData2);
                        if (lineStringR2 != null) {
                            featureP2 = s7j.P(lineStringR2);
                        } else {
                            featureP2 = null;
                        }
                    } else {
                        List<lbz> trackPointLocationList2 = lciVar.getTrackPointLocationList();
                        trackPointLocationList2.getClass();
                        LineString lineString = mbz.toLineString(trackPointLocationList2);
                        if (lineString != null) {
                            featureP2 = s7j.P(lineString);
                        } else {
                            featureP2 = null;
                        }
                    }
                    if (featureP2 != null) {
                        arrayList4.add(featureP2);
                    }
                }
                oz4.w(arrayList3, arrayList4);
            }
            y.a(str2, "routeFeatures: " + arrayList.size() + ", trackFeatures: " + arrayList3.size());
            copyOnWriteArrayList.addAll(arrayList);
            copyOnWriteArrayList.addAll(arrayList3);
        } else {
            List<abz> tracks2 = b40Var.getTracks();
            ArrayList arrayList5 = new ArrayList();
            Iterator<T> it5 = tracks2.iterator();
            coordinateBoundsExtend = null;
            while (it5.hasNext()) {
                List<lci> lineTimedSegments2 = ((abz) it5.next()).getLineTimedSegments();
                lineTimedSegments2.getClass();
                ArrayList arrayList6 = new ArrayList();
                for (lci lciVar2 : lineTimedSegments2) {
                    vtq polyline3 = lciVar2.getPolyline();
                    cuq polylineData3 = polyline3 != null ? polyline3.toPolylineData() : null;
                    if (polylineData3 == null || (extendedBounds = u2j.F(polylineData3)) == null) {
                        List<lbz> trackPointLocationList3 = lciVar2.getTrackPointLocationList();
                        trackPointLocationList3.getClass();
                        extendedBounds = mbz.getExtendedBounds(trackPointLocationList3);
                    }
                    if (polylineData3 != null) {
                        LineString lineStringR3 = u2j.R(polylineData3);
                        if (lineStringR3 != null) {
                            featureP = s7j.P(lineStringR3);
                        } else {
                            featureP = null;
                        }
                    } else {
                        List<lbz> trackPointLocationList4 = lciVar2.getTrackPointLocationList();
                        trackPointLocationList4.getClass();
                        LineString lineString2 = mbz.toLineString(trackPointLocationList4);
                        if (lineString2 != null) {
                            featureP = s7j.P(lineString2);
                        } else {
                            featureP = null;
                        }
                    }
                    if (featureP != null) {
                        arrayList6.add(featureP);
                    }
                    coordinateBoundsExtend = extendedBounds;
                }
                oz4.w(arrayList5, arrayList6);
            }
            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList5));
            Iterator it6 = arrayList5.iterator();
            int i = 0;
            while (it6.hasNext()) {
                Object next = it6.next();
                int i2 = i + 1;
                if (i < 0) {
                    iz4.p();
                    throw null;
                }
                Feature feature = (Feature) next;
                Feature feature2 = (Feature) CollectionsKt.W(i, copyOnWriteArrayList);
                if (feature2 != null) {
                    Geometry geometry = feature2.geometry();
                    geometry.getClass();
                    LineString lineString3 = (LineString) geometry;
                    List<Point> listCoordinates = lineString3.coordinates();
                    listCoordinates.getClass();
                    List<Point> list = listCoordinates;
                    ArrayList arrayList8 = new ArrayList(jz4.q(10, list));
                    for (Point point : list) {
                        point.getClass();
                        Point pointFromLngLat = Point.fromLngLat(point.longitude(), point.latitude());
                        pointFromLngLat.getClass();
                        arrayList8.add(pointFromLngLat);
                        it6 = it6;
                        feature2 = feature2;
                    }
                    it = it6;
                    Feature feature3 = feature2;
                    BoundingBox boundingBoxBbox = lineString3.bbox();
                    if (boundingBoxBbox != null) {
                        boundingBoxFromLngLats = BoundingBox.fromLngLats(boundingBoxBbox.west(), boundingBoxBbox.south(), boundingBoxBbox.east(), boundingBoxBbox.north());
                        boundingBoxFromLngLats.getClass();
                    } else {
                        boundingBoxFromLngLats = null;
                    }
                    LineString lineStringFromLngLats = LineString.fromLngLats(arrayList8, boundingBoxFromLngLats);
                    lineStringFromLngLats.getClass();
                    JsonObject jsonObjectProperties = feature3.properties();
                    if (jsonObjectProperties == null || (jsonObject = jsonObjectProperties.deepCopy()) == null) {
                        jsonObject = new JsonObject();
                    }
                    String strId = feature3.id();
                    BoundingBox boundingBoxBbox2 = feature3.bbox();
                    if (boundingBoxBbox2 != null) {
                        boundingBoxFromLngLats2 = BoundingBox.fromLngLats(boundingBoxBbox2.west(), boundingBoxBbox2.south(), boundingBoxBbox2.east(), boundingBoxBbox2.north());
                        boundingBoxFromLngLats2.getClass();
                    } else {
                        boundingBoxFromLngLats2 = null;
                    }
                    Feature featureFromGeometry = Feature.fromGeometry(lineStringFromLngLats, jsonObject, strId, boundingBoxFromLngLats2);
                    featureFromGeometry.getClass();
                    Geometry geometry2 = feature.geometry();
                    geometry2.getClass();
                    LineString lineString4 = (LineString) geometry2;
                    Geometry geometry3 = featureFromGeometry.geometry();
                    geometry3.getClass();
                    LineString lineString5 = (LineString) geometry3;
                    if (lineString4.coordinates().size() <= lineString5.coordinates().size()) {
                        y.a(str2, "no new coordinates incoming");
                        feature = feature3;
                    } else {
                        List<Point> listCoordinates2 = lineString5.coordinates();
                        List<Point> listCoordinates3 = lineString4.coordinates();
                        listCoordinates3.getClass();
                        listCoordinates2.addAll(CollectionsKt.Q(lineString5.coordinates().size(), listCoordinates3));
                        feature = featureFromGeometry;
                    }
                } else {
                    it = it6;
                }
                arrayList7.add(feature);
                it6 = it;
                i = i2;
            }
            ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList7));
            int i3 = 0;
            for (Object obj : arrayList7) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                Feature feature4 = (Feature) obj;
                if (i3 < copyOnWriteArrayList.size()) {
                    copyOnWriteArrayList.set(i3, feature4);
                    objValueOf = Unit.a;
                } else {
                    objValueOf = Boolean.valueOf(copyOnWriteArrayList.add(feature4));
                }
                arrayList9.add(objValueOf);
                i3 = i4;
            }
        }
        wje wjeVar = this.e;
        if (wjeVar != null) {
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
            featureCollectionFromFeatures.getClass();
            String id = dgcVar.getId();
            id.getClass();
            wjeVar.g(featureCollectionFromFeatures, id);
        }
        wje wjeVar2 = this.f;
        if (wjeVar2 != null) {
            FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
            featureCollectionFromFeatures2.getClass();
            HandlerThread handlerThread = wje.j;
            wjeVar2.g(featureCollectionFromFeatures2, "");
        }
        y.a(str2, "updatedBounds: " + coordinateBoundsExtend);
        return coordinateBoundsExtend;
    }

    public final ouq d() {
        return this.b == rtj.Recording ? ouq.RECORDED_ROUTE_LINE : ouq.ROUTE_LINE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:37:0x012e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0144 A[EDGE_INSN: B:41:0x0144->B:43:0x014f BREAK  A[LOOP:2: B:35:0x0128->B:67:?]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:2: B:35:0x0128->B:67:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        String strP;
        List<StyleObjectInfo> styleLayers;
        Iterator<T> it;
        resources.getClass();
        h98 h98Var = h98.Polyline;
        rtj rtjVar = this.b;
        String strG = bb20.g(rtjVar.dataSourceId(h98Var), this.c);
        String strConcat = "integrate : ".concat(strG);
        String str = this.d;
        y.a(str, strConcat);
        String strConcat2 = strG.concat(".topLine");
        rsw rswVarG = jq6.G(style, strG);
        Object obj = null;
        if (!(rswVarG instanceof wje)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + strG + " is not requested type in getSourceAs.");
            rswVarG = null;
        }
        wje wjeVar = (wje) rswVarG;
        this.e = wjeVar;
        if (wjeVar == null) {
            wje wjeVarQ = cn3.Q(strG);
            wjeVarQ.b(style);
            this.e = wjeVarQ;
            y.e(str, "Added source ".concat(strG));
        }
        rsw rswVarG2 = jq6.G(style, strConcat2);
        if (!(rswVarG2 instanceof wje)) {
            MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = " + strConcat2 + " is not requested type in getSourceAs.");
            rswVarG2 = null;
        }
        wje wjeVar2 = (wje) rswVarG2;
        this.f = wjeVar2;
        if (wjeVar2 == null) {
            wje wjeVarQ2 = cn3.Q(strConcat2);
            wjeVarQ2.b(style);
            this.f = wjeVarQ2;
        }
        if (vbh.I(style, b()) == null) {
            y.a(str, "did not find ".concat(b()));
            xbi xbiVar = new xbi(b(), strG);
            s9i s9iVar = s9i.d;
            xbiVar.h(s9iVar);
            vbi vbiVar = vbi.c;
            xbiVar.k(vbiVar);
            xbiVar.l(d().getBaseOpacity());
            xbiVar.m(d().getBaseWidth());
            xbiVar.j(z7j.v(d(), resources, d().getBaseColor()));
            List<StyleObjectInfo> styleLayers2 = style.getStyleLayers();
            if ((styleLayers2 instanceof Collection) && styleLayers2.isEmpty()) {
                styleLayers = style.getStyleLayers();
                if (!(styleLayers instanceof Collection)) {
                    it = styleLayers.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strP = bb20.P(style, rtjVar.anchorLayerId());
                            break;
                        }
                        strP = "at_polyline_anchor";
                        if (Intrinsics.f(((StyleObjectInfo) it.next()).getId(), "at_polyline_anchor")) {
                            if (rtjVar != rtj.Recording) {
                                break;
                            }
                            strP = "at_recording_anchor";
                            break;
                        }
                    }
                } else {
                    it = styleLayers.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strP = bb20.P(style, rtjVar.anchorLayerId());
                            break;
                        }
                        strP = "at_polyline_anchor";
                        if (Intrinsics.f(((StyleObjectInfo) it.next()).getId(), "at_polyline_anchor")) {
                            if (rtjVar != rtj.Recording) {
                                break;
                            }
                            strP = "at_recording_anchor";
                            break;
                        }
                    }
                }
            } else {
                Iterator<T> it2 = styleLayers2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        styleLayers = style.getStyleLayers();
                        if (!(styleLayers instanceof Collection) && styleLayers.isEmpty()) {
                            strP = bb20.P(style, rtjVar.anchorLayerId());
                            break;
                        }
                        it = styleLayers.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                strP = bb20.P(style, rtjVar.anchorLayerId());
                                break;
                            }
                            strP = "at_polyline_anchor";
                            if (Intrinsics.f(((StyleObjectInfo) it.next()).getId(), "at_polyline_anchor")) {
                                if (rtjVar != rtj.Recording) {
                                    break;
                                }
                                strP = "at_recording_anchor";
                                break;
                            }
                        }
                    } else {
                        strP = "osm-alltrails-lines-private";
                        if (Intrinsics.f(((StyleObjectInfo) it2.next()).getId(), "osm-alltrails-lines-private")) {
                            if (rtjVar == rtj.Recording) {
                                strP = "osm-alltrails-lines-private-name-labels";
                            }
                        }
                    }
                }
            }
            y.a(str, "adding " + b() + " -> " + strP);
            String lowerCase = strP.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List<StyleObjectInfo> styleLayers3 = style.getStyleLayers();
            ArrayList arrayList = new ArrayList(jz4.q(10, styleLayers3));
            Iterator<T> it3 = styleLayers3.iterator();
            while (it3.hasNext()) {
                arrayList.add(((StyleObjectInfo) it3.next()).getId());
            }
            for (Object obj2 : arrayList) {
                String str2 = (String) obj2;
                str2.getClass();
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (lowerCase2.equals(lowerCase)) {
                    obj = obj2;
                    break;
                }
            }
            String str3 = (String) obj;
            if (str3 != null) {
                strP = str3;
            }
            vbh.c(style, xbiVar, strP);
            if (vbh.I(style, g()) == null) {
                xbi xbiVar2 = new xbi(g(), strConcat2);
                xbiVar2.h(s9iVar);
                xbiVar2.k(vbiVar);
                xbiVar2.l(d().getTopOpacity());
                xbiVar2.m(d().getTopWidth());
                xbiVar2.j(z7j.v(d(), resources, d().getTopColor()));
                vbh.b(style, xbiVar2, b());
            }
        }
    }

    public final String g() {
        return b().concat(".topLine");
    }
}
