package defpackage;

import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class mbz {
    public static final CoordinateBounds getExtendedBounds(List<? extends lbz> list) {
        list.getClass();
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            return null;
        }
        List<? extends lbz> list2 = list;
        CoordinateBounds coordinateBoundsSingleton = CoordinateBounds.singleton(toPoint((lbz) CollectionsKt.U(list)));
        Iterator<T> it = list2.iterator();
        return it.hasNext() ? hzg.Y(coordinateBoundsSingleton, toPoint((lbz) it.next())) : coordinateBoundsSingleton;
    }

    public static final LineString toLineString(List<? extends lbz> list) {
        list.getClass();
        List<? extends lbz> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toPoint((lbz) it.next()));
        }
        return s7j.Q(arrayList);
    }

    public static final Point toPoint(lbz lbzVar) {
        lbzVar.getClass();
        Point pointFromLngLat = Point.fromLngLat(lbzVar.getLongitude(), lbzVar.getLatitude());
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }
}
