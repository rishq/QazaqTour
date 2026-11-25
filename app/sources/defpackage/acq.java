package defpackage;

import android.content.res.Resources;
import android.os.HandlerThread;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.qazaqtour.ui.map.util.mapelementcontrollers.overlays.PhotoNotFoundFromFeature;
import com.qazaqtour.model.rpc.response.PhotoCollectionResponse;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class acq extends zb00 implements tzj {
    public final xme b;
    public final xak c;
    public final i710 d;
    public final io6 e;
    public final long f;
    public final qlo g;
    public final al5 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;
    public wje k;
    public mj6 l;

    public acq(xme xmeVar, xak xakVar, i710 i710Var, io6 io6Var, long j) {
        xakVar.getClass();
        i710Var.getClass();
        io6Var.getClass();
        this.b = xmeVar;
        this.c = xakVar;
        this.d = i710Var;
        this.e = io6Var;
        this.f = j;
        this.g = qlo.PhotosOverlay;
        this.h = new al5();
        this.i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.l = al6.J(io6Var);
    }

    @Override // defpackage.gzj
    public final void a(Style style) {
        style.getClass();
        this.h.d();
        style.removeStyleLayer("overlay.photos.selected");
        style.removeStyleLayer("overlay.photos");
        wje wjeVar = this.k;
        if (wjeVar != null) {
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(y9a.b);
            featureCollectionFromFeatures.getClass();
            HandlerThread handlerThread = wje.j;
            wjeVar.g(featureCollectionFromFeatures, "");
            style.removeStyleSource(wjeVar.a);
        }
        al6.Z(this.l, cn3.c("disintegrate: " + this, null));
    }

    public final void b() {
        CopyOnWriteArrayList<Feature> copyOnWriteArrayList = this.i;
        ArrayList arrayList = new ArrayList(jz4.q(10, copyOnWriteArrayList));
        for (Feature feature : copyOnWriteArrayList) {
            feature.addBooleanProperty("selected", Boolean.FALSE);
            arrayList.add(feature);
        }
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList);
        wje wjeVar = this.k;
        if (wjeVar != null) {
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
            featureCollectionFromFeatures.getClass();
            HandlerThread handlerThread = wje.j;
            wjeVar.g(featureCollectionFromFeatures, "");
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.i) {
            if (Intrinsics.f(((Feature) obj).getBooleanProperty("selected"), Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.tzj
    public final boolean d(Feature feature) {
        feature.getClass();
        y.a("PhotosOverlayWaypointController", "handleFeatureTap: " + feature);
        String stringProperty = feature.getStringProperty("path");
        if (stringProperty == null ? false : stringProperty.equals("overlay.photos")) {
            g(feature);
            return true;
        }
        b();
        return false;
    }

    @Override // defpackage.gzj
    public final void e(Style style, Resources resources) {
        style.getClass();
        resources.getClass();
        if (!al6.t0(this.l)) {
            this.l = al6.J(this.e);
        }
        Continuation continuation = null;
        if (jq6.G(style, "overlay.photos") == null) {
            wje wjeVarQ = cn3.Q("overlay.photos");
            wjeVarQ.b(style);
            this.k = wjeVarQ;
        } else {
            rsw rswVarG = jq6.G(style, "overlay.photos");
            if (!(rswVarG instanceof wje)) {
                MapboxLogger.logW("StyleSourcePlugin", "Given sourceId = overlay.photos is not requested type in getSourceAs.");
                rswVarG = null;
            }
            wje wjeVar = (wje) rswVarG;
            this.k = wjeVar;
            if (wjeVar != null) {
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(y9a.b);
                featureCollectionFromFeatures.getClass();
                HandlerThread handlerThread = wje.j;
                wjeVar.g(featureCollectionFromFeatures, "");
            }
        }
        cn3.n(style, "overlay.photos", R.drawable.ic_map_track_photo_default, resources, ms9.MAP_MARKER_SELECTED);
        cn3.n(style, "overlay.photos.selected", R.drawable.ic_map_track_photo_selected, resources, ms9.MAP_MARKER_SELECTED);
        ayx ayxVar = new ayx("overlay.photos", "overlay.photos");
        ayxVar.l("overlay.photos");
        r7g r7gVar = r7g.b;
        ayxVar.j(r7gVar);
        final byte b = 1;
        ayxVar.i(true);
        ayxVar.k();
        y4c y4cVar = new y4c("!");
        y4cVar.e("selected");
        Unit unit = Unit.a;
        ayxVar.h(y4cVar.c());
        vbh.c(style, ayxVar, "overlay_map_divider");
        ayx ayxVar2 = new ayx("overlay.photos.selected", "overlay.photos");
        ayxVar2.l("overlay.photos.selected");
        ayxVar2.j(r7gVar);
        ayxVar2.i(true);
        ayxVar2.g(new skr("icon-size", Double.valueOf(1.0d)));
        ayxVar2.h(yg8.C("selected"));
        vbh.c(style, ayxVar2, "overlay_map_divider");
        xak xakVar = this.c;
        final byte b2 = 0;
        vnh vnhVarK0 = cn1.k0(xakVar.a(), null, null, new Function1(this) { // from class: zbq
            public final /* synthetic */ acq c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0056  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object next;
                byte b3 = b2;
                acq acqVar = this.c;
                wak wakVar = (wak) obj;
                switch (b3) {
                    case 0:
                        wakVar.getClass();
                        if (!(wakVar instanceof rak ? Intrinsics.f(((rak) wakVar).a, "overlay.photos") : false)) {
                            acqVar.b();
                        }
                        break;
                    default:
                        if (wakVar instanceof uak) {
                            uak uakVar = (uak) wakVar;
                            String str = uakVar.b;
                            if (str.length() == 0 || str.equals("overlay.photos")) {
                                long j = uakVar.c;
                                Iterator it = acqVar.i.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        Feature feature = (Feature) next;
                                        if (!feature.hasProperty("remote_id") || !Intrinsics.f(feature.getNumberProperty("remote_id"), Long.valueOf(j))) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                Feature feature2 = (Feature) next;
                                if (feature2 != null) {
                                    acqVar.g(feature2);
                                }
                            } else if ((wakVar instanceof nak) && !acqVar.c().isEmpty()) {
                                acqVar.b();
                            }
                        } else if (wakVar instanceof nak) {
                            acqVar.b();
                        }
                        break;
                }
                return Unit.a;
            }
        }, 3);
        al5 al5Var = this.h;
        al5Var.a(vnhVarK0);
        al5Var.a(cn1.k0(xakVar.b, null, null, new Function1(this) { // from class: zbq
            public final /* synthetic */ acq c;

            {
                this.c = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0056  */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object next;
                byte b3 = b;
                acq acqVar = this.c;
                wak wakVar = (wak) obj;
                switch (b3) {
                    case 0:
                        wakVar.getClass();
                        if (!(wakVar instanceof rak ? Intrinsics.f(((rak) wakVar).a, "overlay.photos") : false)) {
                            acqVar.b();
                        }
                        break;
                    default:
                        if (wakVar instanceof uak) {
                            uak uakVar = (uak) wakVar;
                            String str = uakVar.b;
                            if (str.length() == 0 || str.equals("overlay.photos")) {
                                long j = uakVar.c;
                                Iterator it = acqVar.i.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        Feature feature = (Feature) next;
                                        if (!feature.hasProperty("remote_id") || !Intrinsics.f(feature.getNumberProperty("remote_id"), Long.valueOf(j))) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                Feature feature2 = (Feature) next;
                                if (feature2 != null) {
                                    acqVar.g(feature2);
                                }
                            } else if ((wakVar instanceof nak) && !acqVar.c().isEmpty()) {
                                acqVar.b();
                            }
                        } else if (wakVar instanceof nak) {
                            acqVar.b();
                        }
                        break;
                }
                return Unit.a;
            }
        }, 3));
        long j = this.f;
        if (j > 0) {
            byte b3 = 6;
            kmu kmuVar = new kmu(b3);
            xme xmeVar = this.b;
            qgn<PhotoCollectionResponse> trailOverlayPhotos = ((IQazaqTourService) xmeVar.b).getTrailOverlayPhotos(j);
            mqe mqeVar = new mqe(new ojd(xmeVar, (byte) 12), (byte) 10);
            trailOverlayPhotos.getClass();
            nfd nfdVarC = this.d.c(kmuVar, eo1.m(cn1.i(new qin(new qin(trailOverlayPhotos, mqeVar, (byte) 1).E((q0b) xmeVar.d), new wco(new v3q(b3), (byte) 4), (byte) 0)), "PhotosOverlayWaypointController", "Error creating photos overlay for remote trail id: " + j));
            byte b4 = 2;
            uq50.O(new ced(nfdVarC, new cbq(this, continuation, b4), b4), this.l);
        }
    }

    public final void g(Feature feature) {
        Object obj;
        Object next;
        if (feature == null) {
            return;
        }
        y.a("PhotosOverlayWaypointController", "selectNewFeature: " + feature);
        CopyOnWriteArrayList copyOnWriteArrayList = this.i;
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
        if (feature2 == null) {
            y.h("PhotosOverlayWaypointController", "Unable to locate feature " + feature.id() + ServerSentEventKt.SPACE + feature.properties());
            return;
        }
        long jLongValue = feature2.getNumberProperty("remote_id").longValue();
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.j;
        for (Object obj2 : copyOnWriteArrayList2) {
            if (((pd00) obj2).getRemoteId() == jLongValue) {
                obj = obj2;
                break;
            }
        }
        pd00 pd00Var = (pd00) obj;
        if (pd00Var == null) {
            throw new PhotoNotFoundFromFeature(jLongValue);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : copyOnWriteArrayList) {
            if (Intrinsics.f(((Feature) obj3).getBooleanProperty("selected"), Boolean.TRUE)) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Feature) it2.next()).addBooleanProperty("selected", Boolean.FALSE);
            arrayList2.add(Unit.a);
        }
        feature2.addBooleanProperty("selected", Boolean.TRUE);
        this.c.a.g(new uak("overlay.photos", copyOnWriteArrayList2, pd00Var.getRemoteId()));
        wje wjeVar = this.k;
        if (wjeVar != null) {
            FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(copyOnWriteArrayList));
            featureCollectionFromFeatures.getClass();
            HandlerThread handlerThread = wje.j;
            wjeVar.g(featureCollectionFromFeatures, "");
        }
    }

    @Override // defpackage.gio
    public final qlo getType() {
        return this.g;
    }
}
