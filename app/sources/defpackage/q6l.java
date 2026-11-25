package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.plugin.LocationPuck3D;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q6l implements t9j {
    public final LocationPuck3D b;
    public MapboxStyleManager c;
    public Point d;
    public double e;
    public final r6l f;
    public final vge g;

    public q6l(LocationPuck3D locationPuck3D) throws Throwable {
        Value value;
        Value value2;
        Throwable th;
        Value value3;
        Object obj;
        Object obj2;
        Value value4;
        Object objC;
        locationPuck3D.getClass();
        this.b = locationPuck3D;
        List list = locationPuck3D.e;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Number) it.next()).floatValue()));
        }
        List list2 = locationPuck3D.h;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((Number) it2.next()).floatValue()));
        }
        String str = locationPuck3D.o;
        if (str != null) {
            Expected<String, Value> expectedFromJson = Value.fromJson(str);
            expectedFromJson.getClass();
            String error = expectedFromJson.getError();
            if (error != null) {
                throw new MapboxLocationComponentException(error);
            }
            Value value5 = expectedFromJson.getValue();
            if (value5 == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            value = value5;
        } else {
            value = null;
        }
        List list3 = locationPuck3D.g;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Double.valueOf(((Number) it3.next()).floatValue()));
        }
        boolean z = locationPuck3D.i;
        boolean z2 = locationPuck3D.j;
        double d = locationPuck3D.d;
        String str2 = locationPuck3D.n;
        if (str2 != null) {
            Expected<String, Value> expectedFromJson2 = Value.fromJson(str2);
            expectedFromJson2.getClass();
            String error2 = expectedFromJson2.getError();
            if (error2 != null) {
                throw new MapboxLocationComponentException(error2);
            }
            Value value6 = expectedFromJson2.getValue();
            if (value6 == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            value2 = value6;
        } else {
            value2 = null;
        }
        h7l h7lVar = locationPuck3D.k;
        double d2 = locationPuck3D.l;
        String str3 = locationPuck3D.m;
        if (str3 != null) {
            Expected<String, Value> expectedFromJson3 = Value.fromJson(str3);
            expectedFromJson3.getClass();
            th = null;
            String error3 = expectedFromJson3.getError();
            if (error3 != null) {
                throw new MapboxLocationComponentException(error3);
            }
            Value value7 = expectedFromJson3.getValue();
            if (value7 == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            value3 = value7;
        } else {
            th = null;
            value3 = null;
        }
        int i = locationPuck3D.p;
        Value value8 = value;
        String str4 = locationPuck3D.q;
        if (str4 != null) {
            Expected<String, Value> expectedFromJson4 = Value.fromJson(str4);
            expectedFromJson4.getClass();
            String error4 = expectedFromJson4.getError();
            if (error4 != null) {
                throw new MapboxLocationComponentException(error4);
            }
            Value value9 = expectedFromJson4.getValue();
            if (value9 == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            obj = value9;
        } else {
            obj = th;
        }
        Value value10 = value2;
        double d3 = locationPuck3D.r;
        String str5 = locationPuck3D.s;
        if (str5 != null) {
            Expected<String, Value> expectedFromJson5 = Value.fromJson(str5);
            expectedFromJson5.getClass();
            String error5 = expectedFromJson5.getError();
            if (error5 != null) {
                throw new MapboxLocationComponentException(error5);
            }
            Object value11 = expectedFromJson5.getValue();
            if (value11 == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            obj2 = (Value) value11;
        } else {
            obj2 = th;
        }
        p6l p6lVar = locationPuck3D.v;
        h7lVar.getClass();
        p6lVar.getClass();
        r6l r6lVar = new r6l("mapbox-location-model-layer");
        Object obj3 = obj2;
        Value value12 = value3;
        ((HashMap) r6lVar.d).put("id", new Value("mapbox-location-model-layer"));
        ((HashMap) r6lVar.d).put(LinkHeader.Parameters.Type, new Value("model"));
        ((HashMap) r6lVar.d).put("source", new Value("mapbox-location-model-source"));
        ((HashMap) r6lVar.d).put("model-type", new Value("location-indicator"));
        HashMap map = (HashMap) r6lVar.d;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList4.add(new Value(((Number) it4.next()).doubleValue()));
            d3 = d3;
        }
        double d4 = d3;
        map.put("model-scale", new Value((List<Value>) arrayList4));
        HashMap map2 = (HashMap) r6lVar.d;
        if (value8 == null) {
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList2));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList5.add(new Value(((Number) it5.next()).doubleValue()));
            }
            value4 = new Value((List<Value>) arrayList5);
        } else {
            value4 = value8;
        }
        map2.put("model-rotation", value4);
        HashMap map3 = (HashMap) r6lVar.d;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList3));
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            arrayList6.add(new Value(((Number) it6.next()).doubleValue()));
        }
        map3.put("model-translation", new Value((List<Value>) arrayList6));
        ((HashMap) r6lVar.d).put("model-cast-shadows", new Value(z));
        ((HashMap) r6lVar.d).put("model-receive-shadows", new Value(z2));
        ((HashMap) r6lVar.d).put("model-opacity", value10 == null ? new Value(d) : value10);
        ((HashMap) r6lVar.d).put("model-scale-mode", new Value(h7lVar.getValue()));
        ((HashMap) r6lVar.d).put("model-scale-transition", r6l.s());
        ((HashMap) r6lVar.d).put("model-rotation-transition", r6l.s());
        ((HashMap) r6lVar.d).put("model-emissive-strength", value12 == null ? new Value(d2) : value12);
        HashMap map4 = (HashMap) r6lVar.d;
        if (obj == null) {
            q05 q05Var = new q05(((double) ((i >> 24) & 255)) / 255.0d, i);
            y4c y4cVar = new y4c("rgba");
            q05Var.invoke(y4cVar);
            objC = y4cVar.c();
        } else {
            objC = obj;
        }
        map4.put("model-color", objC);
        ((HashMap) r6lVar.d).put("model-color-mix-intensity", obj3 == null ? new Value(d4) : obj3);
        ((HashMap) r6lVar.d).put("model-elevation-reference", new Value(p6lVar.getValue()));
        this.f = r6lVar;
        LocationPuck3D locationPuck3D2 = this.b;
        locationPuck3D2.getClass();
        String str6 = locationPuck3D2.b;
        if (str6.length() == 0) {
            k530.l("Model Url must not be empty!");
            throw th;
        }
        List list4 = locationPuck3D2.c;
        ArrayList arrayList7 = new ArrayList(jz4.q(10, list4));
        Iterator it7 = list4.iterator();
        while (it7.hasNext()) {
            arrayList7.add(Double.valueOf(((Number) it7.next()).floatValue()));
        }
        List list5 = locationPuck3D2.t;
        List list6 = locationPuck3D2.u;
        Double dValueOf = Double.valueOf(0.0d);
        str6.getClass();
        list5.getClass();
        list6.getClass();
        vge vgeVar = new vge((byte) 17);
        vgeVar.c = str6;
        vgeVar.d = new HashMap();
        HashMap map5 = new HashMap();
        map5.put("uri", new Value(str6));
        ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
        Iterator it8 = arrayList7.iterator();
        while (it8.hasNext()) {
            arrayList8.add(new Value(((Number) it8.next()).doubleValue()));
        }
        map5.put("position", new Value((List<Value>) arrayList8));
        List listJ = iz4.j(dValueOf, dValueOf, dValueOf);
        ArrayList arrayList9 = new ArrayList(jz4.q(10, listJ));
        Iterator it9 = listJ.iterator();
        while (it9.hasNext()) {
            arrayList9.add(new Value(((Number) it9.next()).doubleValue()));
        }
        map5.put("orientation", new Value((List<Value>) arrayList9));
        List list7 = list5;
        ArrayList arrayList10 = new ArrayList(jz4.q(10, list7));
        Iterator it10 = list7.iterator();
        while (it10.hasNext()) {
            arrayList10.add(new Value((String) it10.next()));
        }
        map5.put("materialOverrides", new Value((List<Value>) arrayList10));
        List list8 = list6;
        ArrayList arrayList11 = new ArrayList(jz4.q(10, list8));
        Iterator it11 = list8.iterator();
        while (it11.hasNext()) {
            arrayList11.add(new Value((String) it11.next()));
        }
        map5.put("nodeOverrides", new Value((List<Value>) arrayList11));
        HashMap map6 = new HashMap();
        map6.put("defaultModel", new Value((HashMap<String, Value>) map5));
        ((HashMap) vgeVar.d).put(LinkHeader.Parameters.Type, new Value("model"));
        ((HashMap) vgeVar.d).put("models", new Value((HashMap<String, Value>) map6));
        this.g = vgeVar;
    }

    @Override // defpackage.t9j
    public final void a() {
        this.f.r("visibility", new Value("visible"));
    }

    public final void b() {
        String error;
        Double dValueOf = Double.valueOf(0.0d);
        Point point = this.d;
        if (point != null) {
            List listJ = iz4.j(Double.valueOf(point.longitude()), Double.valueOf(point.latitude()));
            List listJ2 = iz4.j(dValueOf, dValueOf, Double.valueOf(this.e));
            listJ.getClass();
            listJ2.getClass();
            List list = listJ;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value(((Number) it.next()).doubleValue()));
            }
            Pair pair = new Pair("position", new Value((List<Value>) arrayList));
            List list2 = listJ2;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new Value(((Number) it2.next()).doubleValue()));
            }
            Pair pair2 = new Pair("orientation", new Value((List<Value>) arrayList2));
            vge vgeVar = this.g;
            Value value = new Value((HashMap<String, Value>) sjk.d(new Pair("defaultModel", new Value((HashMap<String, Value>) sjk.d(pair, pair2, new Pair("uri", new Value((String) vgeVar.c)))))));
            ((HashMap) vgeVar.d).put("models", value);
            MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) vgeVar.e;
            if (mapboxStyleManager == null || (error = mapboxStyleManager.setStyleSourceProperty("mapbox-location-model-source", "models", value).getError()) == null) {
                return;
            }
            MapboxLogger.logE("Mbgl-ModelSourceWrapper", "Set source property \"models\" failed:\nError: " + error + "\nValue set: " + value);
        }
    }

    @Override // defpackage.t9j
    public final void d() {
        this.f.r("visibility", new Value("none"));
    }

    @Override // defpackage.t9j
    public final boolean e() {
        MapboxStyleManager mapboxStyleManager = this.c;
        if (mapboxStyleManager != null ? mapboxStyleManager.styleLayerExists("mapbox-location-model-layer") : false) {
            MapboxStyleManager mapboxStyleManager2 = this.c;
            if (mapboxStyleManager2 != null ? mapboxStyleManager2.styleSourceExists("mapbox-location-model-source") : false) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.t9j
    public final void f(c9j c9jVar) {
        c9jVar.i(this.f);
    }

    @Override // defpackage.t9j
    public final void g(MapboxStyleManager mapboxStyleManager) {
        this.c = mapboxStyleManager;
        this.f.e = mapboxStyleManager;
        this.g.e = mapboxStyleManager;
    }

    @Override // defpackage.t9j
    public final void i(double d) {
        this.e = d;
        b();
    }

    @Override // defpackage.t9j
    public final void n(Value value) {
        this.f.r("model-scale", value);
    }

    @Override // defpackage.t9j
    public final void p(Point point) {
        this.d = point;
        b();
    }

    @Override // defpackage.t9j
    public final void q(String str) {
        if (str == null) {
            str = "";
        }
        this.f.r("slot", new Value(str));
    }

    @Override // defpackage.t9j
    public final void r() {
        MapboxStyleManager mapboxStyleManager = this.c;
        if (mapboxStyleManager != null) {
            mapboxStyleManager.removeStyleLayer((String) this.f.c);
        }
        MapboxStyleManager mapboxStyleManager2 = this.c;
        if (mapboxStyleManager2 != null) {
            mapboxStyleManager2.removeStyleSource("mapbox-location-model-source");
        }
    }

    @Override // defpackage.t9j
    public final void s(MapboxStyleManager mapboxStyleManager) {
        mapboxStyleManager.getClass();
        this.c = mapboxStyleManager;
        vge vgeVar = this.g;
        vgeVar.e = mapboxStyleManager;
        HashMap map = (HashMap) vgeVar.d;
        String error = mapboxStyleManager.addStyleSource("mapbox-location-model-source", new Value((HashMap<String, Value>) map)).getError();
        if (error == null) {
            return;
        }
        MapboxLogger.logW("Mbgl-ModelSourceWrapper", "Add source failed, " + map);
        throw new MapboxLocationComponentException("Add source failed: ".concat(error));
    }

    @Override // defpackage.t9j
    public final void t() {
    }

    @Override // defpackage.t9j
    public final void v(float f) {
    }

    @Override // defpackage.t9j
    public final void l(int i, int i2) {
    }

    @Override // defpackage.t9j
    public final void h(int i, float f, Float f2) {
    }
}
