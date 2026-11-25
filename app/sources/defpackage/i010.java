package defpackage;

import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class i010 {
    public static final h010 Companion = new h010();
    public static final xvh[] b = {myh.a(f2i.PUBLICATION, new ux00(6))};
    public final List a;

    public /* synthetic */ i010(List list) {
        this.a = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25, types: [y9a] */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.util.ArrayList] */
    public static final rie a(List list) {
        Iterable iterableR;
        ?? arrayList;
        if (list != null) {
            List<List> list2 = list;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            for (List list3 : list2) {
                if (list3 != null) {
                    List<Collection> list4 = list3;
                    arrayList = new ArrayList(jz4.q(10, list4));
                    for (Collection collection : list4) {
                        if (collection == null) {
                            collection = y9a.b;
                        }
                        arrayList.add(collection);
                    }
                } else {
                    arrayList = y9a.b;
                }
                arrayList2.add(arrayList);
            }
            iterableR = jz4.r(arrayList2);
        } else {
            iterableR = y9a.b;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = iterableR.iterator();
        while (true) {
            Point pointFromLngLat = null;
            if (!it.hasNext()) {
                break;
            }
            List list5 = (List) it.next();
            Double d = (Double) list5.get(0);
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                Double d2 = (Double) list5.get(1);
                if (d2 != null) {
                    pointFromLngLat = Point.fromLngLat(dDoubleValue, d2.doubleValue());
                }
            }
            if (pointFromLngLat != null) {
                arrayList3.add(pointFromLngLat);
            }
        }
        Iterator it2 = arrayList3.iterator();
        if (!it2.hasNext()) {
            ea20.f();
            return null;
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            double dLatitude = ((Point) next).latitude();
            do {
                Object next2 = it2.next();
                double dLatitude2 = ((Point) next2).latitude();
                if (Double.compare(dLatitude, dLatitude2) > 0) {
                    next = next2;
                    dLatitude = dLatitude2;
                }
            } while (it2.hasNext());
        }
        double dLatitude3 = ((Point) next).latitude();
        Iterator it3 = arrayList3.iterator();
        if (!it3.hasNext()) {
            ea20.f();
            return null;
        }
        Object next3 = it3.next();
        if (it3.hasNext()) {
            double dLatitude4 = ((Point) next3).latitude();
            do {
                Object next4 = it3.next();
                double dLatitude5 = ((Point) next4).latitude();
                if (Double.compare(dLatitude4, dLatitude5) < 0) {
                    next3 = next4;
                    dLatitude4 = dLatitude5;
                }
            } while (it3.hasNext());
        }
        double dLatitude6 = ((Point) next3).latitude();
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            ea20.f();
            return null;
        }
        Object next5 = it4.next();
        if (it4.hasNext()) {
            double dLongitude = ((Point) next5).longitude();
            do {
                Object next6 = it4.next();
                double dLongitude2 = ((Point) next6).longitude();
                if (Double.compare(dLongitude, dLongitude2) > 0) {
                    next5 = next6;
                    dLongitude = dLongitude2;
                }
            } while (it4.hasNext());
        }
        double dLongitude3 = ((Point) next5).longitude();
        Iterator it5 = arrayList3.iterator();
        if (!it5.hasNext()) {
            ea20.f();
            return null;
        }
        Object next7 = it5.next();
        if (it5.hasNext()) {
            double dLongitude4 = ((Point) next7).longitude();
            do {
                Object next8 = it5.next();
                double dLongitude5 = ((Point) next8).longitude();
                if (Double.compare(dLongitude4, dLongitude5) < 0) {
                    next7 = next8;
                    dLongitude4 = dLongitude5;
                }
            } while (it5.hasNext());
        }
        double dLongitude6 = ((Point) next7).longitude();
        return new rie(new vie(dLatitude6, dLongitude3, (n3l) null), new vie(dLatitude6, dLongitude6, (n3l) null), new vie(dLatitude3, dLongitude3, (n3l) null), new vie(dLatitude3, dLongitude6, (n3l) null));
    }

    public static String b(List list) {
        return yjx.j("AreaBoundary(bounds=", ")", list);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i010) {
            return Intrinsics.f(this.a, ((i010) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        List list = this.a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return b(this.a);
    }
}
