package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.HandlerThread;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.apiclient.adapter.AdaptWaypoints;
import com.alltrails.model.rpc.response.WaypointCollectionResponse;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pt20 extends zb00 implements tzj {
    public final tuc b;
    public final xak c;
    public final AdaptWaypoints d;
    public final long e;
    public final qlo f;
    public final al5 g;
    public final CopyOnWriteArrayList h;
    public wje i;
    public final CopyOnWriteArrayList j;

    public pt20(tuc tucVar, xak xakVar, AdaptWaypoints adaptWaypoints, long j) {
        xakVar.getClass();
        this.b = tucVar;
        this.c = xakVar;
        this.d = adaptWaypoints;
        this.e = j;
        this.f = qlo.WaypointOverlay;
        this.g = new al5();
        this.h = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.getClass();
        this.g.d();
        style.removeStyleLayer("overlay.waypoint.selected");
        style.removeStyleLayer("overlay.waypoint.unselected");
        style.removeStyleSource("overlay.waypoint");
    }

    @Override // defpackage.tzj
    public final boolean d(Feature feature) {
        Object obj;
        Object next;
        feature.getClass();
        String stringProperty = feature.getStringProperty("path");
        boolean z = false;
        if (stringProperty == null ? false : stringProperty.equals("overlay.waypoint")) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.h;
            Iterator it = copyOnWriteArrayList.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((Feature) next).id(), feature.id()));
            Feature feature2 = (Feature) next;
            z = true;
            if (feature2 == null) {
                y.h("WaypointOverlayMapController", "Unable to locate feature " + feature.id() + ServerSentEventKt.SPACE + feature.properties());
                return true;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : copyOnWriteArrayList) {
                if (Intrinsics.f(((Feature) obj2).getBooleanProperty("selected"), Boolean.TRUE)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((Feature) it2.next()).addBooleanProperty("selected", Boolean.FALSE);
                arrayList2.add(Unit.a);
            }
            feature2.addBooleanProperty("selected", Boolean.TRUE);
            long jLongValue = feature2.getNumberProperty("local_id").longValue();
            long jLongValue2 = feature2.getNumberProperty("remote_id").longValue();
            for (Object obj3 : this.j) {
                zq20 zq20Var = (zq20) obj3;
                zq20Var.getClass();
                long localId = zq20Var.getLocalId();
                long remoteId = zq20Var.getRemoteId();
                if ((localId != 0 && localId == jLongValue) || (remoteId != 0 && remoteId == jLongValue2)) {
                    obj = obj3;
                    break;
                }
            }
            zq20 zq20Var2 = (zq20) obj;
            String stringProperty2 = feature.getStringProperty("icon_text");
            if (zq20Var2 != null) {
                hpr hprVar = this.c.a;
                stringProperty2.getClass();
                hprVar.g(new vak("overlay.waypoint", zq20Var2, stringProperty2));
            } else {
                y.c("WaypointOverlayMapController", "no waypoint found from feature when it was expected", true);
            }
            wje wjeVar = this.i;
            if (wjeVar != null) {
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
                featureCollectionFromFeatures.getClass();
                HandlerThread handlerThread = wje.j;
                wjeVar.g(featureCollectionFromFeatures, "");
            }
        }
        return z;
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        Bitmap bitmap;
        style.getClass();
        resources.getClass();
        if (jq6.G(style, "overlay.waypoint") == null) {
            wje wjeVarQ = cn3.Q("overlay.waypoint");
            wjeVarQ.b(style);
            this.i = wjeVarQ;
        } else {
            rsw rswVarG = jq6.G(style, "overlay.waypoint");
            if (!(rswVarG instanceof wje)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = overlay.waypoint is not requested type in getSourceAs.");
                rswVarG = null;
            }
            wje wjeVar = (wje) rswVarG;
            this.i = wjeVar;
            if (wjeVar != null) {
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(y9a.b);
                featureCollectionFromFeatures.getClass();
                HandlerThread handlerThread = wje.j;
                wjeVar.g(featureCollectionFromFeatures, "");
            }
        }
        cn3.n(style, "overlay.waypoint.unselected", R.drawable.ic_waypoint_default, resources, ms9.MAP_MARKER_SELECTED);
        final byte b = 0;
        if (style.getStyleImage("overlay.waypoint.selected") == null) {
            Drawable drawable = resources.getDrawable(R.drawable.ic_waypoint_selected);
            drawable.getClass();
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                bitmap.getClass();
            } else {
                Canvas canvas = new Canvas();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                canvas.setBitmap(bitmapCreateBitmap);
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                drawable.draw(canvas);
                bitmap = bitmapCreateBitmap;
            }
            style.addImage("overlay.waypoint.selected", bitmap, false);
        }
        ayx ayxVar = new ayx("overlay.waypoint.unselected", "overlay.waypoint");
        ayxVar.l("overlay.waypoint.unselected");
        ayxVar.j(r7g.b);
        final byte b2 = 1;
        ayxVar.i(true);
        ayxVar.k();
        y4c y4cVar = new y4c("==");
        y4cVar.e("selected");
        y4cVar.j(false);
        Unit unit = Unit.a;
        ayxVar.h(y4cVar.c());
        vbh.c(style, ayxVar, "overlay_map_divider");
        ayx ayxVar2 = new ayx("overlay.waypoint.selected", "overlay.waypoint");
        ayxVar2.l("overlay.waypoint.selected");
        ayxVar2.i(true);
        ayxVar2.k();
        b5c[] b5cVarArr = {new b5c("icon_text")};
        y4c y4cVar2 = new y4c("get");
        y4cVar2.a(b5cVarArr[0]);
        ayxVar2.n(y4cVar2.c());
        ayxVar2.m(resources.getColor(R.color.color_neutral_white));
        y4c y4cVar3 = new y4c("==");
        y4cVar3.e("selected");
        y4cVar3.j(true);
        ayxVar2.h(y4cVar3.c());
        vbh.c(style, ayxVar2, "overlay_map_divider");
        vnh vnhVarK0 = cn1.k0(this.c.a(), null, null, new Function1(this) { // from class: ot20
            public final /* synthetic */ pt20 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b;
                int i = 0;
                pt20 pt20Var = this.c;
                switch (b3) {
                    case 0:
                        wak wakVar = (wak) obj;
                        wakVar.getClass();
                        if (!(wakVar instanceof rak ? Intrinsics.f(((rak) wakVar).a, "overlay.waypoint") : false)) {
                            CopyOnWriteArrayList copyOnWriteArrayList = pt20Var.h;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : copyOnWriteArrayList) {
                                if (Intrinsics.f(((Feature) obj2).getBooleanProperty("selected"), Boolean.TRUE)) {
                                    arrayList.add(obj2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((Feature) it.next()).addBooleanProperty("selected", Boolean.FALSE);
                                arrayList2.add(Unit.a);
                            }
                            wje wjeVar2 = pt20Var.i;
                            if (wjeVar2 != null) {
                                FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
                                featureCollectionFromFeatures2.getClass();
                                HandlerThread handlerThread2 = wje.j;
                                wjeVar2.g(featureCollectionFromFeatures2, "");
                            }
                        }
                        return Unit.a;
                    default:
                        AdaptWaypoints adaptWaypoints = pt20Var.d;
                        CopyOnWriteArrayList copyOnWriteArrayList2 = pt20Var.h;
                        List<Pair<zq20, k8j>> listInvoke = adaptWaypoints.invoke(((WaypointCollectionResponse) obj).getWaypoints());
                        CopyOnWriteArrayList copyOnWriteArrayList3 = pt20Var.j;
                        copyOnWriteArrayList3.clear();
                        List<Pair<zq20, k8j>> list = listInvoke;
                        ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add((zq20) ((Pair) it2.next()).b);
                        }
                        copyOnWriteArrayList3.addAll(arrayList3);
                        copyOnWriteArrayList2.clear();
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, list));
                        for (Object obj3 : list) {
                            int i2 = i + 1;
                            if (i < 0) {
                                iz4.p();
                                throw null;
                            }
                            Pair pair = (Pair) obj3;
                            zq20 zq20Var = (zq20) pair.b;
                            Feature featureFromGeometry = Feature.fromGeometry(hzg.b0((k8j) pair.c), (JsonObject) null, UUID.randomUUID().toString());
                            featureFromGeometry.addNumberProperty("local_id", Long.valueOf(zq20Var.getLocalId()));
                            featureFromGeometry.addNumberProperty("remote_id", Long.valueOf(zq20Var.getRemoteId()));
                            featureFromGeometry.addStringProperty("icon_text", String.valueOf(i2));
                            featureFromGeometry.addBooleanProperty("selected", Boolean.FALSE);
                            featureFromGeometry.addStringProperty("path", "overlay.waypoint");
                            arrayList4.add(featureFromGeometry);
                            i = i2;
                        }
                        copyOnWriteArrayList2.addAll(arrayList4);
                        wje wjeVar3 = pt20Var.i;
                        if (wjeVar3 != null) {
                            FeatureCollection featureCollectionFromFeatures3 = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList2));
                            featureCollectionFromFeatures3.getClass();
                            HandlerThread handlerThread3 = wje.j;
                            wjeVar3.g(featureCollectionFromFeatures3, "");
                        }
                        return Unit.a;
                }
            }
        }, 3);
        al5 al5Var = this.g;
        al5Var.a(vnhVarK0);
        long j = this.e;
        if (j > 0) {
            tuc tucVar = this.b;
            qgn<WaypointCollectionResponse> trailOverlayWaypoints = ((IAllTrailsService) tucVar.b).getTrailOverlayWaypoints(j);
            mqe mqeVar = new mqe(new ojd(tucVar, (byte) 14), (byte) 12);
            trailOverlayWaypoints.getClass();
            al5Var.a(ln1.D0(new qin(trailOverlayWaypoints, mqeVar, (byte) 1).E((q0b) tucVar.d).w(tvu.e), "WaypointOverlayMapController", d6e.i(j, "Error creating waypoint overlay for remote trail id "), null, new Function1(this) { // from class: ot20
                public final /* synthetic */ pt20 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    byte b3 = b2;
                    int i = 0;
                    pt20 pt20Var = this.c;
                    switch (b3) {
                        case 0:
                            wak wakVar = (wak) obj;
                            wakVar.getClass();
                            if (!(wakVar instanceof rak ? Intrinsics.f(((rak) wakVar).a, "overlay.waypoint") : false)) {
                                CopyOnWriteArrayList copyOnWriteArrayList = pt20Var.h;
                                ArrayList arrayList = new ArrayList();
                                for (Object obj2 : copyOnWriteArrayList) {
                                    if (Intrinsics.f(((Feature) obj2).getBooleanProperty("selected"), Boolean.TRUE)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((Feature) it.next()).addBooleanProperty("selected", Boolean.FALSE);
                                    arrayList2.add(Unit.a);
                                }
                                wje wjeVar2 = pt20Var.i;
                                if (wjeVar2 != null) {
                                    FeatureCollection featureCollectionFromFeatures2 = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
                                    featureCollectionFromFeatures2.getClass();
                                    HandlerThread handlerThread2 = wje.j;
                                    wjeVar2.g(featureCollectionFromFeatures2, "");
                                }
                            }
                            return Unit.a;
                        default:
                            AdaptWaypoints adaptWaypoints = pt20Var.d;
                            CopyOnWriteArrayList copyOnWriteArrayList2 = pt20Var.h;
                            List<Pair<zq20, k8j>> listInvoke = adaptWaypoints.invoke(((WaypointCollectionResponse) obj).getWaypoints());
                            CopyOnWriteArrayList copyOnWriteArrayList3 = pt20Var.j;
                            copyOnWriteArrayList3.clear();
                            List<Pair<zq20, k8j>> list = listInvoke;
                            ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add((zq20) ((Pair) it2.next()).b);
                            }
                            copyOnWriteArrayList3.addAll(arrayList3);
                            copyOnWriteArrayList2.clear();
                            ArrayList arrayList4 = new ArrayList(jz4.q(10, list));
                            for (Object obj3 : list) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    iz4.p();
                                    throw null;
                                }
                                Pair pair = (Pair) obj3;
                                zq20 zq20Var = (zq20) pair.b;
                                Feature featureFromGeometry = Feature.fromGeometry(hzg.b0((k8j) pair.c), (JsonObject) null, UUID.randomUUID().toString());
                                featureFromGeometry.addNumberProperty("local_id", Long.valueOf(zq20Var.getLocalId()));
                                featureFromGeometry.addNumberProperty("remote_id", Long.valueOf(zq20Var.getRemoteId()));
                                featureFromGeometry.addStringProperty("icon_text", String.valueOf(i2));
                                featureFromGeometry.addBooleanProperty("selected", Boolean.FALSE);
                                featureFromGeometry.addStringProperty("path", "overlay.waypoint");
                                arrayList4.add(featureFromGeometry);
                                i = i2;
                            }
                            copyOnWriteArrayList2.addAll(arrayList4);
                            wje wjeVar3 = pt20Var.i;
                            if (wjeVar3 != null) {
                                FeatureCollection featureCollectionFromFeatures3 = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList2));
                                featureCollectionFromFeatures3.getClass();
                                HandlerThread handlerThread3 = wje.j;
                                wjeVar3.g(featureCollectionFromFeatures3, "");
                            }
                            return Unit.a;
                    }
                }
            }, 4));
        }
    }

    @Override // defpackage.gio
    public final qlo getType() {
        return this.f;
    }
}
