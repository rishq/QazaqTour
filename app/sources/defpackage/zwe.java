package defpackage;

import com.mapbox.geojson.Feature;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zwe {
    public static Integer a(ArrayList arrayList) {
        Object next;
        Number numberProperty;
        o1d o1dVar = new o1d(new p1d(new rz4(arrayList, (byte) 0), true, new m1e((byte) 29)));
        do {
            if (!o1dVar.hasNext()) {
                next = null;
                break;
            }
            next = o1dVar.next();
        } while (!((Feature) next).hasProperty("route_index"));
        Feature feature = (Feature) next;
        if (feature == null || (numberProperty = feature.getNumberProperty("route_index")) == null) {
            return null;
        }
        return Integer.valueOf(numberProperty.intValue());
    }
}
