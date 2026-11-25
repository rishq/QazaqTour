package defpackage;

import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.turf.TurfException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qjd implements u5o {
    public final /* synthetic */ FlyoverAnimationView a;

    public qjd(FlyoverAnimationView flyoverAnimationView) {
        this.a = flyoverAnimationView;
    }

    @Override // defpackage.u5o
    public final void a(hcl hclVar) {
        LineString lineStringFromLngLats;
        FlyoverAnimationView flyoverAnimationView = this.a;
        flyoverAnimationView.e = true;
        CameraState cameraState = flyoverAnimationView.getMapBoxMap().getCameraState();
        pjd pjdVar = flyoverAnimationView.k;
        if (pjdVar != null) {
            pjdVar.q5(cameraState.getBearing(), cameraState.getCenter().latitude(), cameraState.getCenter().longitude(), cameraState.getPitch(), cameraState.getZoom());
        }
        hjd hjdVar = flyoverAnimationView.j;
        sjd sjdVar = flyoverAnimationView.g;
        if (hjdVar == null || sjdVar == null) {
            return;
        }
        double zoom = cameraState.getZoom();
        double pitch = cameraState.getPitch();
        tjd tjdVar = hjdVar.d;
        tjdVar.f = tjdVar.e;
        double d = 1.0d / (((zoom / 22.0d) + 1.0d) * tjdVar.d);
        List<Point> listCoordinates = tjdVar.a.coordinates();
        listCoordinates.getClass();
        List<Point> list = listCoordinates;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (Point point : list) {
            point.getClass();
            arrayList.add(new l010(point.latitude(), point.longitude()));
        }
        ArrayList arrayListA = k010.a(arrayList, d);
        double dT = fti.T(k010.b(arrayListA), "meters");
        double d2 = tjdVar.e * dT;
        int i = 0;
        boolean z = d2 == dT;
        List<Point> listCoordinates2 = k010.b(arrayListA).coordinates();
        listCoordinates2.getClass();
        boolean z2 = listCoordinates2.size() < 2;
        if (!z && !z2) {
            List<Point> listCoordinates3 = k010.b(arrayListA).coordinates();
            if (listCoordinates3.size() < 2) {
                throw new TurfException("Turf lineSlice requires a LineString Geometry made up of at least 2 coordinates. The LineString passed in only contains " + listCoordinates3.size() + ".");
            }
            if (d2 == dT) {
                throw new TurfException("Start and stop distance in Turf lineSliceAlong cannot equal each other.");
            }
            ArrayList arrayList2 = new ArrayList(2);
            double d3 = 0.0d;
            double dN = 0.0d;
            while (true) {
                if (i >= listCoordinates3.size() || (d2 >= dN && i == listCoordinates3.size() - 1)) {
                    if (dN < d2) {
                        throw new TurfException("Start position is beyond line");
                    }
                    lineStringFromLngLats = LineString.fromLngLats(arrayList2);
                    break;
                }
                if (dN > d2 && arrayList2.size() == 0) {
                    double d4 = d2 - dN;
                    if (d4 == d3) {
                        arrayList2.add(listCoordinates3.get(i));
                        lineStringFromLngLats = LineString.fromLngLats(arrayList2);
                        break;
                    }
                    arrayList2.add(fti.L(listCoordinates3.get(i), d4, fti.J(listCoordinates3.get(i), listCoordinates3.get(i - 1)) - 180.0d, "meters"));
                }
                if (dN >= dT) {
                    double d5 = dT - dN;
                    if (d5 == d3) {
                        arrayList2.add(listCoordinates3.get(i));
                        lineStringFromLngLats = LineString.fromLngLats(arrayList2);
                        break;
                    } else {
                        arrayList2.add(fti.L(listCoordinates3.get(i), d5, fti.J(listCoordinates3.get(i), listCoordinates3.get(i - 1)) - 180.0d, "meters"));
                        lineStringFromLngLats = LineString.fromLngLats(arrayList2);
                        break;
                    }
                }
                if (dN >= d2) {
                    arrayList2.add(listCoordinates3.get(i));
                }
                if (i == listCoordinates3.size() - 1) {
                    lineStringFromLngLats = LineString.fromLngLats(arrayList2);
                    break;
                }
                Point point2 = listCoordinates3.get(i);
                i++;
                dN += fti.N(point2, listCoordinates3.get(i), "meters");
                d3 = d3;
            }
            lineStringFromLngLats.getClass();
            List<Point> listCoordinates4 = lineStringFromLngLats.coordinates();
            listCoordinates4.getClass();
            List<Point> list2 = listCoordinates4;
            arrayListA = new ArrayList(jz4.q(10, list2));
            for (Point point3 : list2) {
                point3.getClass();
                arrayListA.add(new l010(point3.latitude(), point3.longitude()));
            }
        }
        tjdVar.h = tjd.a(k010.b(arrayListA), tjdVar.f, pitch);
        tjdVar.i = new sjd(sjdVar.a, sjdVar.b, (Double) null, 12);
        tjdVar.k = tjdVar.e;
    }

    @Override // defpackage.u5o
    public final void c(hcl hclVar) {
        FlyoverAnimationView flyoverAnimationView = this.a;
        CameraState cameraState = flyoverAnimationView.getMapBoxMap().getCameraState();
        pjd pjdVar = flyoverAnimationView.k;
        if (pjdVar != null) {
            pjdVar.f4(cameraState.getBearing(), cameraState.getCenter().latitude(), cameraState.getCenter().longitude(), cameraState.getPitch(), cameraState.getZoom());
        }
    }

    @Override // defpackage.u5o
    public final void b(hcl hclVar) {
    }
}
