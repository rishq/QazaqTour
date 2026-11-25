package defpackage;

import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tjd {
    public final LineString a;
    public final LineString b;
    public final double c;
    public final double d;
    public double e;
    public double f;
    public final List g;
    public ArrayList h;
    public sjd i;
    public sjd j;
    public double k;

    public tjd(LineString lineString, LineString lineString2, double d, double d2, double d3) {
        lineString2.getClass();
        this.a = lineString;
        this.b = lineString2;
        this.c = d;
        this.d = d2;
        List list = y9a.b;
        this.g = list;
        double d4 = 1.0d / (((d3 / 22.0d) + 1.0d) * d2);
        List<Point> listCoordinates = lineString.coordinates();
        listCoordinates.getClass();
        List<Point> list2 = listCoordinates;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (Point point : list2) {
            point.getClass();
            arrayList.add(new l010(point.latitude(), point.longitude()));
        }
        ArrayList arrayListA = a(k010.b(k010.a(arrayList, d4)), this.f, 45.0d);
        this.g = arrayListA != null ? arrayListA : list;
    }

    public static ArrayList a(LineString lineString, double d, double d2) {
        Double d3;
        lineString.getClass();
        List<Point> listCoordinates = lineString.coordinates();
        listCoordinates.getClass();
        List<Point> list = listCoordinates;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (Point point : list) {
            point.getClass();
            arrayList.add(new l010(point.latitude(), point.longitude()));
        }
        double dT = fti.T(k010.b(arrayList), "meters");
        ArrayList arrayList2 = new ArrayList();
        List<Point> listCoordinates2 = lineString.coordinates();
        listCoordinates2.getClass();
        List<Point> list2 = listCoordinates2;
        Iterator it = ixr.l(0, list2.size() - 1).iterator();
        double d4 = d;
        while (((oug) it).d) {
            int iNextInt = ((hug) it).nextInt();
            Point point2 = listCoordinates2.get(iNextInt);
            point2.getClass();
            Point point3 = point2;
            double dLatitude = point3.latitude();
            double dLongitude = point3.longitude();
            Point point4 = listCoordinates2.get(iNextInt + 1);
            point4.getClass();
            Point point5 = point4;
            double dLatitude2 = point5.latitude();
            double d5 = dT;
            double dLongitude2 = point5.longitude();
            Point pointFromLngLat = Point.fromLngLat(dLongitude, dLatitude);
            pointFromLngLat.getClass();
            Point pointFromLngLat2 = Point.fromLngLat(dLongitude2, dLatitude2);
            pointFromLngLat2.getClass();
            List<Point> list3 = listCoordinates2;
            sjd sjdVar = new sjd(new lcw(dLatitude, dLongitude), Double.valueOf(fti.J(pointFromLngLat, pointFromLngLat2)), Double.valueOf(d4), Double.valueOf(d2));
            o010 o010Var = o010.METERS;
            o010Var.getClass();
            Point pointFromLngLat3 = Point.fromLngLat(dLongitude, dLatitude);
            pointFromLngLat3.getClass();
            Point pointFromLngLat4 = Point.fromLngLat(dLongitude2, dLatitude2);
            pointFromLngLat4.getClass();
            double dN = fti.N(pointFromLngLat3, pointFromLngLat4, o010Var.resolve());
            d4 = 1.0d;
            double d6 = d5 / (1.0d - d);
            if (d5 != 0.0d) {
                d4 = dN / d6;
            }
            arrayList2.add(sjdVar);
            listCoordinates2 = list3;
            dT = d5;
        }
        Point point6 = (Point) CollectionsKt.f0(listCoordinates2);
        if (point6 != null) {
            lcw lcwVarC0 = j740.c0(point6);
            sjd sjdVar2 = (sjd) CollectionsKt.f0(arrayList2);
            arrayList2.add(new sjd(lcwVarC0, Double.valueOf((sjdVar2 == null || (d3 = sjdVar2.b) == null) ? 0.0d : d3.doubleValue()), Double.valueOf(d4), Double.valueOf(d2)));
        }
        if (arrayList2.isEmpty() || arrayList2.size() != list2.size()) {
            return null;
        }
        return arrayList2;
    }
}
