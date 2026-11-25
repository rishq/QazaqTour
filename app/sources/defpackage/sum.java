package defpackage;

import android.content.res.Resources;
import android.os.HandlerThread;
import com.alltrails.alltrails.R;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sum implements gio, tzj, ur4 {
    public final e1s b;
    public final kx50 c;
    public final xak d;
    public final ti00 e;
    public final qlo f;
    public final al5 g;
    public final CopyOnWriteArrayList h;
    public final CopyOnWriteArrayList i;
    public wje j;
    public wje k;

    public sum(e1s e1sVar, kx50 kx50Var, xak xakVar, ti00 ti00Var) {
        xakVar.getClass();
        ti00Var.getClass();
        this.b = e1sVar;
        this.c = kx50Var;
        this.d = xakVar;
        this.e = ti00Var;
        this.f = qlo.NearbyTrailsOverlay;
        this.g = new al5();
        this.h = new CopyOnWriteArrayList();
        this.i = new CopyOnWriteArrayList();
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.getClass();
        this.g.d();
        style.removeStyleLayer("overlay.nearbytrails_unselected");
        style.removeStyleLayer("overlay.nearbytrails_selected");
        style.removeStyleLayer("overlay.nearbytrails_cluster");
    }

    public final void b(Feature feature) {
        y.a("NearbyTrailsOverylayMapController", "onTrailFeatureSelected: " + feature);
        long jLongValue = feature.getNumberProperty("remote_id").longValue();
        boolean zBooleanValue = feature.getBooleanProperty("selected").booleanValue();
        hpr hprVar = this.d.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.i) {
            if (v30.b(((t60) obj).f.b, jLongValue)) {
                arrayList.add(obj);
            }
        }
        hprVar.g(new tak(jLongValue, arrayList, zBooleanValue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r6v1 */
    @Override // defpackage.ur4
    public final void c(Feature feature, List list) {
        ?? arrayList;
        feature.getClass();
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Geometry geometry = ((Feature) it.next()).geometry();
                Point point = geometry instanceof Point ? (Point) geometry : null;
                if (point != null) {
                    arrayList.add(point);
                }
            }
        } else {
            arrayList = y9a.b;
        }
        boolean zIsEmpty = ((Collection) arrayList).isEmpty();
        xak xakVar = this.d;
        if (zIsEmpty) {
            Geometry geometry2 = feature.geometry();
            Point point2 = geometry2 instanceof Point ? (Point) geometry2 : null;
            if (point2 != null) {
                xakVar.a.g(new sak("overylay.nearbytrails", new qbw(j740.c0(point2), j740.c0(point2))));
                return;
            }
            return;
        }
        CoordinateBounds coordinateBoundsSingleton = CoordinateBounds.singleton((Point) arrayList.get(0));
        Iterator it2 = ((Iterable) arrayList).iterator();
        while (it2.hasNext()) {
            coordinateBoundsSingleton = coordinateBoundsSingleton.extend((Point) it2.next());
        }
        coordinateBoundsSingleton.getClass();
        xakVar.a.g(new sak("overylay.nearbytrails", bb20.H(bb20.I0(coordinateBoundsSingleton))));
    }

    @Override // defpackage.tzj
    public final boolean d(Feature feature) {
        feature.getClass();
        if (feature.hasProperty("point_count")) {
            y.c("NearbyTrailsOverylayMapController", "do not use handleFeatureTap for cluster, call onClusterSelected instead", true);
            c(feature, null);
            return true;
        }
        String stringProperty = feature.getStringProperty("path");
        if (!(stringProperty == null ? false : stringProperty.equals("overylay.nearbytrails"))) {
            return false;
        }
        y.a("NearbyTrailsOverylayMapController", "selectNewFeature from handleFeatureTap: " + feature);
        h(feature);
        b(feature);
        return true;
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        style.getClass();
        resources.getClass();
        if (jq6.G(style, "overylay.nearbytrails") == null) {
            wje wjeVarR = cn3.R("overylay.nearbytrails", new i1m((byte) 20));
            wjeVarR.b(style);
            this.j = wjeVarR;
        } else {
            rsw rswVarG = jq6.G(style, "overylay.nearbytrails");
            if (!(rswVarG instanceof wje)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = overylay.nearbytrails is not requested type in getSourceAs.");
                rswVarG = null;
            }
            wje wjeVar = (wje) rswVarG;
            this.j = wjeVar;
            if (wjeVar != null) {
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(y9a.b);
                featureCollectionFromFeatures.getClass();
                HandlerThread handlerThread = wje.j;
                wjeVar.g(featureCollectionFromFeatures, "");
            }
        }
        if (jq6.G(style, "overlay.nearbytrails_selected") == null) {
            wje wjeVarQ = cn3.Q("overlay.nearbytrails_selected");
            wjeVarQ.b(style);
            this.k = wjeVarQ;
        }
        cn3.n(style, "overlay.nearbytrails_unselected", R.drawable.map_pin_explore_default, resources, ms9.MAP_PIN_NORMAL);
        cn3.n(style, "overlay.nearbytrails_selected", R.drawable.map_pin_explore_selected, resources, ms9.MAP_PIN_SELECTED);
        cn3.n(style, "overlay.nearbytrails_cluster", R.drawable.map_pin_cluster, resources, ms9.MAP_CLUSTER);
        qrh qrhVarI = vbh.I(style, "overlay.nearbytrails_unselected");
        r7g r7gVar = r7g.b;
        byte b = 0;
        if (qrhVarI == null) {
            ayx ayxVar = new ayx("overlay.nearbytrails_unselected", "overylay.nearbytrails");
            ayxVar.l("overlay.nearbytrails_unselected");
            ayxVar.j(r7gVar);
            ayxVar.i(true);
            y4c y4cVar = new y4c("all");
            b5c[] b5cVarArr = {new b5c("selected")};
            y4c y4cVar2 = new y4c("has");
            y4cVar2.a(b5cVarArr[0]);
            b5c b5cVarC = y4cVar2.c();
            ArrayList arrayList = y4cVar.b;
            arrayList.add(b5cVarC);
            y4c y4cVar3 = new y4c("==");
            y4cVar3.e("selected");
            y4cVar3.j(false);
            Unit unit = Unit.a;
            arrayList.add(y4cVar3.c());
            ayxVar.h(y4cVar.c());
            vbh.c(style, ayxVar, "overlay_map_divider");
        }
        if (vbh.I(style, "overlay.nearbytrails_cluster") == null) {
            ayx ayxVar2 = new ayx("overlay.nearbytrails_cluster", "overylay.nearbytrails");
            ayxVar2.l("overlay.nearbytrails_cluster");
            ayxVar2.n(yg8.C("point_count"));
            ayxVar2.m(resources.getColor(R.color.color_neutral_white));
            List listC = a.c("Manrope Bold");
            listC.getClass();
            ayxVar2.g(new skr("text-font", listC));
            ayxVar2.g(new skr("text-size", Double.valueOf(13.0d)));
            List listJ = iz4.j(Double.valueOf(0.0d), Double.valueOf(-0.2d));
            listJ.getClass();
            ayxVar2.g(new skr("text-offset", listJ));
            ayxVar2.g(new skr("text-allow-overlap", Boolean.TRUE));
            ayxVar2.i(true);
            b5c[] b5cVarArr2 = {new b5c("point_count")};
            y4c y4cVar4 = new y4c("has");
            y4cVar4.a(b5cVarArr2[0]);
            ayxVar2.h(y4cVar4.c());
            vbh.c(style, ayxVar2, "overlay_map_divider");
        }
        if (vbh.I(style, "overlay.nearbytrails_selected") == null) {
            ayx ayxVar3 = new ayx("overlay.nearbytrails_selected", "overlay.nearbytrails_selected");
            ayxVar3.l("overlay.nearbytrails_selected");
            ayxVar3.j(r7gVar);
            ayxVar3.i(true);
            ayxVar3.k();
            vbh.c(style, ayxVar3, "overlay_map_divider");
        }
        xak xakVar = this.d;
        vnh vnhVarK0 = cn1.k0(xakVar.a(), null, null, new rum(this, b), 3);
        al5 al5Var = this.g;
        al5Var.a(vnhVarK0);
        al5Var.a(ln1.D0(xakVar.b.x(tak.class).q(new lgk(new i1m((byte) 21), (byte) 12)), "NearbyTrailsOverylayMapController", "can't handle selection request", null, new rum(this, (byte) 3), 4));
        al5Var.a(ln1.D0(ln1.R(new din(cn1.j(this.b, h.b), new lgk(new rum(this, (byte) 1), (byte) 11), (byte) 1)), "NearbyTrailsOverylayMapController", "Error getting nearby trails", null, new rum(this, (byte) 2), 4));
    }

    public final void g() {
        y.a("NearbyTrailsOverylayMapController", "refreshDataSource");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = this.h;
        for (Object obj : copyOnWriteArrayList) {
            if (Intrinsics.f(((Feature) obj).getBooleanProperty("selected"), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : copyOnWriteArrayList) {
            if (!((Feature) obj2).getBooleanProperty("selected").booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        wje wjeVar = this.j;
        if (wjeVar != null) {
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(arrayList2));
            featureCollectionFromFeatures.getClass();
            HandlerThread handlerThread = wje.j;
            wjeVar.g(featureCollectionFromFeatures, "");
        }
        wje wjeVar2 = this.k;
        if (wjeVar2 != null) {
            FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures(new ArrayList(arrayList));
            featureCollectionFromFeatures2.getClass();
            HandlerThread handlerThread2 = wje.j;
            wjeVar2.g(featureCollectionFromFeatures2, "");
        }
    }

    @Override // defpackage.gio
    public final qlo getType() {
        return this.f;
    }

    public final void h(Feature feature) {
        Object next;
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = this.h;
        for (Object obj : copyOnWriteArrayList) {
            if (Intrinsics.f(((Feature) obj).getBooleanProperty("selected"), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Feature) it.next()).addBooleanProperty("selected", Boolean.FALSE);
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.f(((Feature) next).id(), feature.id()));
        Feature feature2 = (Feature) next;
        if (feature2 != null) {
            feature2.addBooleanProperty("selected", Boolean.TRUE);
            g();
            return;
        }
        y.h("NearbyTrailsOverylayMapController", "Unable to locate feature " + feature.id() + ServerSentEventKt.SPACE + feature.properties());
    }
}
