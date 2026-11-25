package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.location.GoogleDeviceLocationProvider;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.FeatureExtensionValue;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.QueryFeatureExtensionCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mqe implements x3e, QueryFeatureExtensionCallback, b5o, l7o, Expected.Action, d72 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mqe(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                obj.getClass();
                return (m5k) ((lqe) obj2).invoke(obj);
            case 1:
                obj.getClass();
                return (m5k) ((lqe) obj2).invoke(obj);
            case 2:
            case 13:
            case 14:
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                obj.getClass();
                return (njn) ((oni) obj2).invoke(obj);
            case 3:
                return (Boolean) ((m1e) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (lgw) ((jc8) obj2).invoke(obj);
            case 5:
                obj.getClass();
                return (List) ((m1e) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (String) ((m1e) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (Pair) ((ojd) obj2).invoke(obj);
            case 8:
                obj.getClass();
                return (njn) ((ojd) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (List) ((uxd) obj2).invoke(obj);
            case 10:
                obj.getClass();
                return (njn) ((ojd) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (njn) ((ojd) obj2).invoke(obj);
            case 12:
                obj.getClass();
                return (njn) ((ojd) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (f36) ((hyf) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (f36) ((hyf) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (g36) ((phg) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (lgw) ((ojd) obj2).invoke(obj);
            case 19:
                obj.getClass();
                return (dpd) ((hyf) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (List) ((hyf) obj2).invoke(obj);
            case 21:
                obj.getClass();
                return (List) ((hyf) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return (List) ((gd8) obj2).invoke(obj);
        }
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        ((hyf) this.c).invoke(obj);
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        GoogleDeviceLocationProvider.doStop$lambda$3((GoogleDeviceLocationProvider) this.c, exc);
    }

    @Override // com.mapbox.maps.QueryFeatureExtensionCallback
    public void run(Expected expected) {
        List<Feature> featureCollection;
        k5a k5aVar = (k5a) this.c;
        expected.getClass();
        FeatureExtensionValue featureExtensionValue = (FeatureExtensionValue) expected.getValue();
        if (featureExtensionValue == null || (featureCollection = featureExtensionValue.getFeatureCollection()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = featureCollection.iterator();
        while (it.hasNext()) {
            Geometry geometry = ((Feature) it.next()).geometry();
            Point point = geometry instanceof Point ? (Point) geometry : null;
            vie vieVarQ = point != null ? tsi.Q(point) : null;
            if (vieVarQ != null) {
                arrayList.add(vieVarQ);
            }
        }
        k5aVar.invoke(arrayList);
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        uex uexVar = (uex) this.c;
        String str = (String) obj;
        uexVar.getClass();
        str.getClass();
        MapboxLogger.logW("LayerNode", "Failed to add style image " + uexVar + ": " + str);
    }

    @Override // defpackage.x3e
    public lpi apply(Object obj) {
        return (lpi) ((gzh) this.c).invoke(obj);
    }
}
