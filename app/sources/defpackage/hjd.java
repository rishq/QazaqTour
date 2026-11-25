package defpackage;

import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hjd {
    public final LineString a;
    public final List b;
    public final double c;
    public final tjd d;
    public final double e;
    public final List f;
    public final double g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final double k;
    public final v2y l;
    public final v2y m;
    public final v2y n;
    public final v2y o;
    public final double p;
    public final double q;

    public hjd(LineString lineString, List list, double d, tjd tjdVar, double d2, List list2, double d3, boolean z, boolean z2, boolean z3) {
        list.getClass();
        list2.getClass();
        this.a = lineString;
        this.b = list;
        this.c = d;
        this.d = tjdVar;
        this.e = d2;
        this.f = list2;
        this.g = d3;
        this.h = z;
        this.i = z2;
        this.j = z3;
        xjd xjdVar = z2 ? vjd.a : wjd.a;
        Double dA = xjdVar.a();
        this.k = dA != null ? dA.doubleValue() : d2;
        final byte b = 0;
        this.l = myh.b(new Function0(this) { // from class: fjd
            public final /* synthetic */ hjd c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                hjd hjdVar = this.c;
                switch (b2) {
                    case 0:
                        return new gjd(hjdVar.g, hjdVar.p, hjdVar.q);
                    case 1:
                        return new gjd(iz4.i(hjdVar.f), hjdVar.p, hjdVar.q);
                    case 2:
                        List<Point> listCoordinates = hjdVar.a.coordinates();
                        listCoordinates.getClass();
                        List<Point> list3 = listCoordinates;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                        for (Point point : list3) {
                            point.getClass();
                            arrayList.add(new l010(point.latitude(), point.longitude()));
                        }
                        o010 o010Var = o010.METERS;
                        o010Var.getClass();
                        return new gjd(fti.T(k010.b(arrayList), o010Var.resolve()), hjdVar.p, hjdVar.q);
                    default:
                        return new gjd(1.0d, hjdVar.p, hjdVar.q);
                }
            }
        });
        final byte b2 = 1;
        this.m = myh.b(new Function0(this) { // from class: fjd
            public final /* synthetic */ hjd c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                hjd hjdVar = this.c;
                switch (b3) {
                    case 0:
                        return new gjd(hjdVar.g, hjdVar.p, hjdVar.q);
                    case 1:
                        return new gjd(iz4.i(hjdVar.f), hjdVar.p, hjdVar.q);
                    case 2:
                        List<Point> listCoordinates = hjdVar.a.coordinates();
                        listCoordinates.getClass();
                        List<Point> list3 = listCoordinates;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                        for (Point point : list3) {
                            point.getClass();
                            arrayList.add(new l010(point.latitude(), point.longitude()));
                        }
                        o010 o010Var = o010.METERS;
                        o010Var.getClass();
                        return new gjd(fti.T(k010.b(arrayList), o010Var.resolve()), hjdVar.p, hjdVar.q);
                    default:
                        return new gjd(1.0d, hjdVar.p, hjdVar.q);
                }
            }
        });
        final byte b3 = 2;
        this.n = myh.b(new Function0(this) { // from class: fjd
            public final /* synthetic */ hjd c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                hjd hjdVar = this.c;
                switch (b4) {
                    case 0:
                        return new gjd(hjdVar.g, hjdVar.p, hjdVar.q);
                    case 1:
                        return new gjd(iz4.i(hjdVar.f), hjdVar.p, hjdVar.q);
                    case 2:
                        List<Point> listCoordinates = hjdVar.a.coordinates();
                        listCoordinates.getClass();
                        List<Point> list3 = listCoordinates;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                        for (Point point : list3) {
                            point.getClass();
                            arrayList.add(new l010(point.latitude(), point.longitude()));
                        }
                        o010 o010Var = o010.METERS;
                        o010Var.getClass();
                        return new gjd(fti.T(k010.b(arrayList), o010Var.resolve()), hjdVar.p, hjdVar.q);
                    default:
                        return new gjd(1.0d, hjdVar.p, hjdVar.q);
                }
            }
        });
        final byte b4 = 3;
        this.o = myh.b(new Function0(this) { // from class: fjd
            public final /* synthetic */ hjd c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                hjd hjdVar = this.c;
                switch (b5) {
                    case 0:
                        return new gjd(hjdVar.g, hjdVar.p, hjdVar.q);
                    case 1:
                        return new gjd(iz4.i(hjdVar.f), hjdVar.p, hjdVar.q);
                    case 2:
                        List<Point> listCoordinates = hjdVar.a.coordinates();
                        listCoordinates.getClass();
                        List<Point> list3 = listCoordinates;
                        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
                        for (Point point : list3) {
                            point.getClass();
                            arrayList.add(new l010(point.latitude(), point.longitude()));
                        }
                        o010 o010Var = o010.METERS;
                        o010Var.getClass();
                        return new gjd(fti.T(k010.b(arrayList), o010Var.resolve()), hjdVar.p, hjdVar.q);
                    default:
                        return new gjd(1.0d, hjdVar.p, hjdVar.q);
                }
            }
        });
        this.p = 0.0d;
        this.q = xjdVar.b(d2);
    }

    public static hjd a(hjd hjdVar, int i) {
        LineString lineString = hjdVar.a;
        List list = hjdVar.b;
        double d = hjdVar.c;
        tjd tjdVar = hjdVar.d;
        double d2 = hjdVar.e;
        List list2 = hjdVar.f;
        double d3 = hjdVar.g;
        boolean z = (i & 128) != 0 ? hjdVar.h : true;
        boolean z2 = (i & 256) != 0 ? hjdVar.i : true;
        boolean z3 = (i & 512) != 0 ? hjdVar.j : true;
        list.getClass();
        list2.getClass();
        return new hjd(lineString, list, d, tjdVar, d2, list2, d3, z, z2, z3);
    }

    public final sjd b(double d) {
        Pair pair;
        gjd gjdVar = (gjd) this.o.getValue();
        double dB = ixr.b((gjdVar.b * d) + gjdVar.a, 0.0d, 1.0d);
        tjd tjdVar = this.d;
        List list = tjdVar.g;
        List list2 = tjdVar.h;
        if (list2 == null) {
            list2 = list;
        }
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((sjd) obj).c != null) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        double dDoubleValue = 0.0d;
        while (true) {
            if (!it.hasNext()) {
                pair = new Pair(CollectionsKt.f0(list2), Integer.valueOf(list2.size() - 1));
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            sjd sjdVar = (sjd) next;
            Double d2 = sjdVar.c;
            dDoubleValue += d2 != null ? d2.doubleValue() : 0.0d;
            if (dDoubleValue > dB) {
                pair = new Pair(sjdVar, Integer.valueOf(i));
                break;
            }
            i = i2;
        }
        sjd sjdVar2 = (sjd) pair.b;
        int iIntValue = ((Number) pair.c).intValue();
        if (sjdVar2 == null) {
            ArrayList arrayList2 = tjdVar.h;
            if (arrayList2 != null) {
                list = arrayList2;
            }
            sjd sjdVar3 = (sjd) CollectionsKt.firstOrNull(list);
            return sjdVar3 == null ? new sjd((lcw) null, (Double) null, (Double) null, 15) : sjdVar3;
        }
        Double d3 = sjdVar2.c;
        lcw lcwVar = sjdVar2.a;
        tjdVar.e = dB;
        sjd sjdVar4 = tjdVar.i;
        if (!Intrinsics.f(lcwVar, sjdVar4 != null ? sjdVar4.a : null)) {
            tjdVar.j = tjdVar.i;
            tjdVar.i = sjdVar2;
            tjdVar.k = dB;
        }
        int i3 = iIntValue - 1;
        List list3 = tjdVar.h;
        if (list3 == null) {
            list3 = list;
        }
        int iD = ixr.d(i3, 0, iz4.i(list3));
        sjd sjdVar5 = tjdVar.j;
        if (sjdVar5 == null) {
            ArrayList arrayList3 = tjdVar.h;
            if (arrayList3 != null) {
                list = arrayList3;
            }
            sjdVar5 = (sjd) CollectionsKt.W(iD, list);
        }
        if (sjdVar5 == null || d3 == null) {
            return sjdVar2;
        }
        double dDoubleValue2 = (dB - tjdVar.k) / d3.doubleValue();
        double d4 = tjdVar.c;
        double dMin = Math.min(1.0d, Math.max(0.0d, dDoubleValue2));
        double d5 = 1.0d - dMin;
        lcw lcwVar2 = sjdVar5.a;
        double dMin2 = Math.min(1.0d, Math.max(0.0d, dMin));
        double d6 = 1.0d - dMin2;
        new lcw((lcwVar.getLatitude() * dMin2) + (lcwVar2.getLatitude() * d6), (lcwVar.getLongitude() * dMin2) + (lcwVar2.getLongitude() * d6));
        Double d7 = sjdVar5.b;
        double dDoubleValue3 = d7 != null ? d7.doubleValue() : 0.0d;
        Double d8 = sjdVar2.b;
        double dDoubleValue4 = d8 != null ? d8.doubleValue() : 0.0d;
        double dDoubleValue5 = d3.doubleValue();
        if (d4 > 0.0d && dDoubleValue5 > 0.0d) {
            double dRint = (((double) ((int) Math.rint((dDoubleValue4 - dDoubleValue3) + 180.0d))) % 360.0d) - 180.0d;
            if (dRint < -180.0d) {
                dRint += 360.0d;
            }
            double d9 = dDoubleValue3 + dRint;
            double d10 = -((Math.abs(dRint) / ((d4 * 25.0d) * dDoubleValue5)) - 1.0d);
            if (dMin >= d10) {
                double dMax = Math.max(0.0d, d10);
                double dMin3 = Math.min(1.0d, Math.max(0.0d, (1.0d - Math.cos(((dMin - dMax) / (1.0d - dMax)) * 3.141592653589793d)) * 0.5d));
                dDoubleValue3 = (d9 * dMin3) + ((1.0d - dMin3) * dDoubleValue3);
            }
        }
        Double d11 = sjdVar5.d;
        double dDoubleValue6 = (d11 != null ? d11.doubleValue() : 60.0d) * d5;
        Double d12 = sjdVar2.d;
        double dDoubleValue7 = d12 != null ? d12.doubleValue() : 60.0d;
        Double dValueOf = Double.valueOf(dDoubleValue3);
        Double dValueOf2 = Double.valueOf((dDoubleValue7 * dMin) + dDoubleValue6);
        LineString lineString = tjdVar.b;
        lineString.getClass();
        List<Point> listCoordinates = lineString.coordinates();
        listCoordinates.getClass();
        List<Point> list4 = listCoordinates;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
        for (Point point : list4) {
            point.getClass();
            arrayList4.add(new l010(point.latitude(), point.longitude()));
        }
        Point pointI = fti.I(k010.b(arrayList4), fti.T(k010.b(arrayList4), "meters") * dB, "meters");
        pointI.getClass();
        return new sjd(new lcw(pointI.latitude(), pointI.longitude()), dValueOf, dValueOf2, 4);
    }

    public final void c() {
        tjd tjdVar = this.d;
        tjdVar.i = null;
        tjdVar.j = null;
        tjdVar.e = 0.0d;
        tjdVar.f = 0.0d;
        tjdVar.k = 0.0d;
        tjdVar.h = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hjd) {
            hjd hjdVar = (hjd) obj;
            if (this.a.equals(hjdVar.a) && Intrinsics.f(this.b, hjdVar.b) && Double.compare(this.c, hjdVar.c) == 0 && this.d == hjdVar.d && Double.compare(this.e, hjdVar.e) == 0 && Intrinsics.f(this.f, hjdVar.f) && n3l.g(this.g, hjdVar.g) && this.h == hjdVar.h && this.i == hjdVar.i && this.j == hjdVar.j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + jg3.b(jg3.b(jg3.a(this.g, fbu.b(jg3.a(this.e, (this.d.hashCode() + jg3.a(this.c, fbu.b(this.a.hashCode() * 31, 31, this.b), 31)) * 31, 31), 31, this.f), 31), 31, this.h), 31, this.i);
    }

    public final String toString() {
        String strK = n3l.k(this.g);
        StringBuilder sb = new StringBuilder("FlyoverAnimationUiModel(animationSegment=");
        sb.append(this.a);
        sb.append(", allSegments=");
        sb.append(this.b);
        sb.append(", animationDefaultZoom=");
        sb.append(this.c);
        sb.append(", cameraPath=");
        sb.append(this.d);
        jg3.o(sb, ", fullAnimationDurationMs=", this.e, ", elevationGainsInMeters=");
        sb.append(this.f);
        sb.append(", trailLength=");
        sb.append(strK);
        sb.append(", autoReplayEnabled=");
        cy3.r(", clipDuration=", ", skipFullRouteViews=", sb, this.h, this.i);
        return u.m(")", sb, this.j);
    }
}
