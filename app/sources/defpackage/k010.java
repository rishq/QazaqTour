package defpackage;

import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k010 {
    public final ArrayList a;

    public /* synthetic */ k010(ArrayList arrayList) {
        this.a = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static final ArrayList a(ArrayList arrayList, double d) {
        ?? arrayList2;
        List<Point> listCoordinates = b(arrayList).coordinates();
        int size = listCoordinates.size();
        ?? r13 = listCoordinates;
        if (size > 2) {
            double d2 = d * d;
            if (listCoordinates.size() <= 2) {
                arrayList2 = listCoordinates;
            } else {
                Point point = listCoordinates.get(0);
                arrayList2 = new ArrayList();
                arrayList2.add(point);
                Point point2 = listCoordinates.get(1);
                for (int i = 1; i < listCoordinates.size(); i++) {
                    point2 = listCoordinates.get(i);
                    double dLongitude = point.longitude() - point2.longitude();
                    double dLatitude = point.latitude() - point2.latitude();
                    if ((dLatitude * dLatitude) + (dLongitude * dLongitude) > d2) {
                        arrayList2.add(point2);
                        point = point2;
                    }
                }
                if (point != point2) {
                    arrayList2.add(point2);
                }
            }
            if (arrayList2.size() <= 2) {
                r13 = arrayList2;
            } else {
                int size2 = arrayList2.size() - 1;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add((Point) arrayList2.get(0));
                zti.R(arrayList2, 0, size2, d2, arrayList3);
                arrayList3.add((Point) arrayList2.get(size2));
                r13 = arrayList3;
            }
        }
        LineString lineStringFromLngLats = LineString.fromLngLats((List<Point>) r13);
        lineStringFromLngLats.getClass();
        List<Point> listCoordinates2 = lineStringFromLngLats.coordinates();
        listCoordinates2.getClass();
        List<Point> list = listCoordinates2;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list));
        for (Point point3 : list) {
            point3.getClass();
            arrayList4.add(new l010(point3.latitude(), point3.longitude()));
        }
        return arrayList4;
    }

    public static final LineString b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((l010) it.next()).c());
        }
        LineString lineStringFromLngLats = LineString.fromLngLats(arrayList2);
        lineStringFromLngLats.getClass();
        return lineStringFromLngLats;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k010) {
            return this.a.equals(((k010) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return coi.j("TurfLine(points=", ")", this.a);
    }
}
