package defpackage;

import android.graphics.Bitmap;
import android.os.HandlerThread;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.InvalidPluginConfigurationException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class og1 {
    public static final /* synthetic */ int v = 0;
    public final xs2 a;
    public final LinkedHashMap b;
    public final MapboxMap c;
    public int d;
    public int e;
    public lrq f;
    public final LinkedHashMap g;
    public final LinkedHashMap h;
    public final JsonObject i;
    public final LinkedHashSet j;
    public final ArrayList k;
    public final ArrayList l;
    public final hcl m;
    public final qrh n;
    public final wje o;
    public final qrh p;
    public final wje q;
    public final ArrayList r;
    public final ArrayList s;
    public final ArrayList t;
    public final ArrayList u;

    static {
        b5c[] b5cVarArr = {new b5c("point_count")};
        y4c y4cVar = new y4c("get");
        y4cVar.a(b5cVarArr[0]);
        y4cVar.c();
    }

    public og1(xs2 xs2Var, long j, String str, Function2 function2) throws InvalidPluginConfigurationException {
        xs2Var.getClass();
        this.a = xs2Var;
        this.b = new LinkedHashMap();
        MapboxMap mapboxMap = (MapboxMap) xs2Var.j;
        this.c = mapboxMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.g = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.h = linkedHashMap2;
        this.i = new JsonObject();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.j = linkedHashSet;
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.l = arrayList2;
        tke tkeVar = (tke) ((MapController) xs2Var.g).getPlugin("MAPBOX_GESTURES_PLUGIN_ID");
        if (tkeVar == null) {
            throw new InvalidPluginConfigurationException("Can't look up an instance of plugin, is it available on the clazz path and loaded through the map?");
        }
        dr5 dr5Var = ((fle) tkeVar).d;
        if (dr5Var == null) {
            Intrinsics.l("gesturesManager");
            throw null;
        }
        this.m = (hcl) dr5Var.h;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        this.u = new ArrayList();
        MapboxMap mapboxMap2 = (MapboxMap) xs2Var.i;
        String str2 = "mapbox-android-" + str + "-source-" + j;
        wje wjeVarR = cn3.R(str2, new vxr(1, (byte) 19));
        String str3 = wjeVarR.a;
        this.o = wjeVarR;
        qrh qrhVar = (qrh) function2.invoke("mapbox-android-" + str + "-layer-" + j, str2);
        this.n = qrhVar;
        String str4 = "mapbox-android-" + str + "-dragsource-" + j;
        wje wjeVarR2 = cn3.R(str4, new vxr(1, (byte) 18));
        String str5 = wjeVarR2.a;
        this.q = wjeVarR2;
        qrh qrhVar2 = (qrh) function2.invoke("mapbox-android-" + str + "-draglayer-" + j, str4);
        this.p = qrhVar2;
        if (!mapboxMap2.styleSourceExists(str3)) {
            wjeVarR.b(mapboxMap2);
            arrayList2.add(str3);
        }
        if (!mapboxMap2.styleLayerExists(qrhVar.e())) {
            vbh.d(mapboxMap2, qrhVar, null);
            arrayList.add(qrhVar.e());
        }
        if (!mapboxMap2.styleSourceExists(str5)) {
            wjeVarR2.b(mapboxMap2);
            arrayList2.add(str5);
        }
        if (!mapboxMap2.styleLayerExists(qrhVar2.e())) {
            vbh.d(mapboxMap2, qrhVar2, new LayerPosition(qrhVar.e(), null, null));
            arrayList.add(qrhVar2.e());
        }
        if (!(qrhVar instanceof ayx)) {
            boolean z = qrhVar instanceof gm4;
        }
        p();
        mg1 mg1Var = new mg1(this, (byte) 0);
        linkedHashSet.add(mapboxMap.addInteraction((MapInteraction) mg1Var.invoke(qrhVar.e(), linkedHashMap)));
        linkedHashSet.add(mapboxMap.addInteraction((MapInteraction) mg1Var.invoke(qrhVar2.e(), linkedHashMap2)));
        mg1 mg1Var2 = new mg1(this, (byte) 2);
        linkedHashSet.add(mapboxMap.addInteraction((MapInteraction) mg1Var2.invoke(qrhVar.e(), linkedHashMap)));
        linkedHashSet.add(mapboxMap.addInteraction((MapInteraction) mg1Var2.invoke(qrhVar2.e(), linkedHashMap2)));
        mg1 mg1Var3 = new mg1(this, (byte) 1);
        linkedHashSet.add(mapboxMap.addInteraction((MapInteraction) mg1Var3.invoke(qrhVar.e(), linkedHashMap)));
        linkedHashSet.add(mapboxMap.addInteraction((MapInteraction) mg1Var3.invoke(qrhVar2.e(), linkedHashMap2)));
    }

    public static void c(MapboxMap mapboxMap, Collection collection) {
        String strA;
        Bitmap bitmap;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            lrq lrqVar = (lrq) it.next();
            if (!(lrqVar instanceof lrq)) {
                lrqVar = null;
            }
            if (lrqVar != null && (strA = lrqVar.a()) != null && c.t(strA, "icon_default_name_", false) && !mapboxMap.hasStyleImage(strA) && (bitmap = lrqVar.g) != null) {
                psg.Q(bitmap, strA).a(mapboxMap);
            }
        }
    }

    public final ArrayList d(Collection collection) {
        Collection<lrq> collection2 = collection;
        ArrayList arrayList = new ArrayList(jz4.q(10, collection2));
        for (lrq lrqVar : collection2) {
            og1 og1Var = lrqVar.f;
            JsonObject jsonObject = lrqVar.b;
            if (jsonObject.get("icon-anchor") != null) {
                og1Var.e("icon-anchor");
            }
            if (jsonObject.get("icon-image") != null) {
                og1Var.e("icon-image");
            }
            if (jsonObject.get("icon-offset") != null) {
                og1Var.e("icon-offset");
            }
            if (jsonObject.get("icon-rotate") != null) {
                og1Var.e("icon-rotate");
            }
            if (jsonObject.get("icon-size") != null) {
                og1Var.e("icon-size");
            }
            if (jsonObject.get("icon-text-fit") != null) {
                og1Var.e("icon-text-fit");
            }
            if (jsonObject.get("icon-text-fit-padding") != null) {
                og1Var.e("icon-text-fit-padding");
            }
            if (jsonObject.get("symbol-sort-key") != null) {
                og1Var.e("symbol-sort-key");
            }
            if (jsonObject.get("text-anchor") != null) {
                og1Var.e("text-anchor");
            }
            if (jsonObject.get("text-field") != null) {
                og1Var.e("text-field");
            }
            if (jsonObject.get("text-justify") != null) {
                og1Var.e("text-justify");
            }
            if (jsonObject.get("text-letter-spacing") != null) {
                og1Var.e("text-letter-spacing");
            }
            if (jsonObject.get("text-line-height") != null) {
                og1Var.e("text-line-height");
            }
            if (jsonObject.get("text-max-width") != null) {
                og1Var.e("text-max-width");
            }
            if (jsonObject.get("text-offset") != null) {
                og1Var.e("text-offset");
            }
            if (jsonObject.get("text-radial-offset") != null) {
                og1Var.e("text-radial-offset");
            }
            if (jsonObject.get("text-rotate") != null) {
                og1Var.e("text-rotate");
            }
            if (jsonObject.get("text-size") != null) {
                og1Var.e("text-size");
            }
            if (jsonObject.get("text-transform") != null) {
                og1Var.e("text-transform");
            }
            if (jsonObject.get("icon-color") != null) {
                og1Var.e("icon-color");
            }
            if (jsonObject.get("icon-emissive-strength") != null) {
                og1Var.e("icon-emissive-strength");
            }
            if (jsonObject.get("icon-halo-blur") != null) {
                og1Var.e("icon-halo-blur");
            }
            if (jsonObject.get("icon-halo-color") != null) {
                og1Var.e("icon-halo-color");
            }
            if (jsonObject.get("icon-halo-width") != null) {
                og1Var.e("icon-halo-width");
            }
            if (jsonObject.get("icon-occlusion-opacity") != null) {
                og1Var.e("icon-occlusion-opacity");
            }
            if (jsonObject.get("icon-opacity") != null) {
                og1Var.e("icon-opacity");
            }
            if (jsonObject.get("symbol-z-offset") != null) {
                og1Var.e("symbol-z-offset");
            }
            if (jsonObject.get("text-color") != null) {
                og1Var.e("text-color");
            }
            if (jsonObject.get("text-emissive-strength") != null) {
                og1Var.e("text-emissive-strength");
            }
            if (jsonObject.get("text-halo-blur") != null) {
                og1Var.e("text-halo-blur");
            }
            if (jsonObject.get("text-halo-color") != null) {
                og1Var.e("text-halo-color");
            }
            if (jsonObject.get("text-halo-width") != null) {
                og1Var.e("text-halo-width");
            }
            if (jsonObject.get("text-occlusion-opacity") != null) {
                og1Var.e("text-occlusion-opacity");
            }
            if (jsonObject.get("text-opacity") != null) {
                og1Var.e("text-opacity");
            }
            if (jsonObject.get("icon-color-use-theme") != null) {
                og1Var.e("icon-color-use-theme");
            }
            if (jsonObject.get("icon-halo-color-use-theme") != null) {
                og1Var.e("icon-halo-color-use-theme");
            }
            if (jsonObject.get("text-color-use-theme") != null) {
                og1Var.e("text-color-use-theme");
            }
            if (jsonObject.get("text-halo-color-use-theme") != null) {
                og1Var.e("text-halo-color-use-theme");
            }
            Geometry geometry = lrqVar.c;
            JsonObject jsonObjectDeepCopy = lrqVar.b.deepCopy();
            jsonObjectDeepCopy.getClass();
            Set<Map.Entry<String, JsonElement>> setEntrySet = this.i.entrySet();
            setEntrySet.getClass();
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!jsonObjectDeepCopy.has((String) entry.getKey())) {
                    jsonObjectDeepCopy.add((String) entry.getKey(), (JsonElement) entry.getValue());
                }
            }
            arrayList.add(Feature.fromGeometry(geometry, jsonObjectDeepCopy, lrqVar.a));
        }
        return arrayList;
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.b;
        if (Intrinsics.f(linkedHashMap.get(str), Boolean.FALSE)) {
            linkedHashMap.put(str, Boolean.TRUE);
            j(str);
        }
    }

    public String f() {
        return "CircleAnnotation";
    }

    public final ArrayList g() {
        Collection collectionValues = this.g.values();
        collectionValues.getClass();
        Collection collectionValues2 = this.h.values();
        collectionValues2.getClass();
        return CollectionsKt.s0(collectionValues, collectionValues2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        MapboxMap mapboxMap = (MapboxMap) this.a.i;
        for (String str : this.k) {
            if (mapboxMap.styleLayerExists(str)) {
                mapboxMap.removeStyleLayer(str);
            }
        }
        for (String str2 : this.l) {
            if (mapboxMap.styleSourceExists(str2)) {
                mapboxMap.removeStyleSource(str2);
            }
        }
        LinkedHashSet linkedHashSet = this.j;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Cancelable) it.next()).cancel();
        }
        linkedHashSet.clear();
        this.g.clear();
        this.h.clear();
        this.r.clear();
        this.s.clear();
        this.t.clear();
        this.u.clear();
        if (this instanceof sr4) {
            sr4 sr4Var = (sr4) this;
            sr4Var.b().clear();
            sr4Var.a().clear();
        }
    }

    public final void i(int i, int i2) {
        this.d = i;
        this.e = i2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void j(String str) {
        int iHashCode = str.hashCode();
        qrh qrhVar = this.p;
        qrh qrhVar2 = this.n;
        switch (iHashCode) {
            case -1290287090:
                if (str.equals("circle-opacity")) {
                    jg3.k((gm4) qrhVar2, "circle-opacity", e78.y("circle-opacity"));
                    jg3.k((gm4) qrhVar, "circle-opacity", e78.y("circle-opacity"));
                    break;
                }
                break;
            case -939323345:
                if (str.equals("circle-radius")) {
                    jg3.k((gm4) qrhVar2, "circle-radius", e78.y("circle-radius"));
                    jg3.k((gm4) qrhVar, "circle-radius", e78.y("circle-radius"));
                    break;
                }
                break;
            case -917480164:
                if (str.equals("circle-color-use-theme")) {
                    jg3.k((gm4) qrhVar2, "circle-color-use-theme", e78.y("circle-color-use-theme"));
                    jg3.k((gm4) qrhVar, "circle-color-use-theme", e78.y("circle-color-use-theme"));
                    break;
                }
                break;
            case -735768543:
                if (str.equals("circle-stroke-color-use-theme")) {
                    jg3.k((gm4) qrhVar2, "circle-stroke-color-use-theme", e78.y("circle-stroke-color-use-theme"));
                    jg3.k((gm4) qrhVar, "circle-stroke-color-use-theme", e78.y("circle-stroke-color-use-theme"));
                    break;
                }
                break;
            case -585897621:
                if (str.equals("circle-stroke-color")) {
                    jg3.k((gm4) qrhVar2, "circle-stroke-color", e78.y("circle-stroke-color"));
                    jg3.k((gm4) qrhVar, "circle-stroke-color", e78.y("circle-stroke-color"));
                    break;
                }
                break;
            case -567613490:
                if (str.equals("circle-stroke-width")) {
                    jg3.k((gm4) qrhVar2, "circle-stroke-width", e78.y("circle-stroke-width"));
                    jg3.k((gm4) qrhVar, "circle-stroke-width", e78.y("circle-stroke-width"));
                    break;
                }
                break;
            case -113174716:
                if (str.equals("circle-blur")) {
                    jg3.k((gm4) qrhVar2, "circle-blur", e78.y("circle-blur"));
                    jg3.k((gm4) qrhVar, "circle-blur", e78.y("circle-blur"));
                    break;
                }
                break;
            case 787555366:
                if (str.equals("circle-color")) {
                    jg3.k((gm4) qrhVar2, "circle-color", e78.y("circle-color"));
                    jg3.k((gm4) qrhVar, "circle-color", e78.y("circle-color"));
                    break;
                }
                break;
            case 945175053:
                if (str.equals("circle-sort-key")) {
                    jg3.k((gm4) qrhVar2, "circle-sort-key", e78.y("circle-sort-key"));
                    jg3.k((gm4) qrhVar, "circle-sort-key", e78.y("circle-sort-key"));
                    break;
                }
                break;
            case 1671319571:
                if (str.equals("circle-stroke-opacity")) {
                    jg3.k((gm4) qrhVar2, "circle-stroke-opacity", e78.y("circle-stroke-opacity"));
                    jg3.k((gm4) qrhVar, "circle-stroke-opacity", e78.y("circle-stroke-opacity"));
                    break;
                }
                break;
        }
    }

    public final void k(String str, Value value) {
        value.getClass();
        try {
            MapboxMap mapboxMap = (MapboxMap) this.a.i;
            mapboxMap.setStyleLayerProperty(this.n.e(), str, value);
            mapboxMap.setStyleLayerProperty(this.p.e(), str, value);
        } catch (IllegalArgumentException e) {
            StringBuilder sbU = u.u("Incorrect property value for ", str, ": ");
            sbU.append(e.getMessage());
            bwm.q(sbU.toString(), e.getCause());
        }
    }

    public final void l() {
        lrq lrqVar;
        Function1 function1;
        Function1 function2;
        lrq lrqVar2 = this.f;
        if (lrqVar2 != null) {
            Iterator it = this.r.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f = null;
                    return;
                }
                prq prqVar = (prq) it.next();
                byte b = prqVar.a;
                lrqVar2.getClass();
                switch (b) {
                    case 0:
                        lrqVar = lrqVar2 instanceof lrq ? lrqVar2 : null;
                        if (lrqVar != null && (function2 = (Function1) ((nqw) ((rrq) prqVar.b).j).getValue()) != null) {
                            function2.invoke(lrqVar);
                        }
                        break;
                    default:
                        lrqVar = lrqVar2 instanceof lrq ? lrqVar2 : null;
                        if (lrqVar != null && (function1 = (Function1) ((nqw) ((yrq) prqVar.b).h).getValue()) != null) {
                            function1.invoke(lrqVar);
                        }
                        break;
                }
            }
        }
    }

    public final void m(lrq lrqVar) {
        lrqVar.getClass();
        String str = lrqVar.a;
        LinkedHashMap linkedHashMap = this.g;
        if (linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, lrqVar);
            p();
            return;
        }
        LinkedHashMap linkedHashMap2 = this.h;
        if (linkedHashMap2.containsKey(str)) {
            linkedHashMap2.put(str, lrqVar);
            o();
        } else {
            MapboxLogger.logW("AnnotationManagerImpl", "Can't update annotation: " + lrqVar + ", the annotation isn't an active annotation.");
        }
    }

    public final void n(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            lrq lrqVar = (lrq) it.next();
            String str = lrqVar.a;
            LinkedHashMap linkedHashMap = this.g;
            if (linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, lrqVar);
                z = true;
            } else {
                LinkedHashMap linkedHashMap2 = this.h;
                if (linkedHashMap2.containsKey(str)) {
                    linkedHashMap2.put(str, lrqVar);
                    z2 = true;
                } else {
                    MapboxLogger.logW("AnnotationManagerImpl", "Can't update annotation: " + lrqVar + ", the annotation isn't an active annotation.");
                }
            }
        }
        if (z) {
            p();
        }
        if (z2) {
            o();
        }
    }

    public final void o() {
        MapboxMap mapboxMap = (MapboxMap) this.a.i;
        wje wjeVar = this.q;
        if (!mapboxMap.styleSourceExists(wjeVar.a) || !mapboxMap.styleLayerExists(this.p.e())) {
            MapboxLogger.logW("AnnotationManagerImpl", "Can't update dragSource: drag source or layer has not been added to style.");
            return;
        }
        LinkedHashMap linkedHashMap = this.h;
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        c(mapboxMap, collectionValues);
        Collection collectionValues2 = linkedHashMap.values();
        collectionValues2.getClass();
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(d(collectionValues2));
        featureCollectionFromFeatures.getClass();
        HandlerThread handlerThread = wje.j;
        wjeVar.g(featureCollectionFromFeatures, "");
    }

    public final void p() {
        MapboxMap mapboxMap = (MapboxMap) this.a.i;
        wje wjeVar = this.o;
        if (!mapboxMap.styleSourceExists(wjeVar.a) || !mapboxMap.styleLayerExists(this.n.e())) {
            MapboxLogger.logW("AnnotationManagerImpl", "Can't update source: source or layer has not been added to style.");
            return;
        }
        LinkedHashMap linkedHashMap = this.g;
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        c(mapboxMap, collectionValues);
        Collection collectionValues2 = linkedHashMap.values();
        collectionValues2.getClass();
        FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(d(collectionValues2));
        featureCollectionFromFeatures.getClass();
        HandlerThread handlerThread = wje.j;
        wjeVar.g(featureCollectionFromFeatures, "");
    }
}
