package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.maps.plugin.LocationPuck2D;
import com.mapbox.maps.plugin.LocationPuck3D;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;
import com.mapbox.maps.util.MathUtils;
import io.ktor.http.LinkHeader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class saj {
    public LocationComponentSettings a;
    public final WeakReference b;
    public final xs2 c;
    public final c9j d;
    public final q3y e;
    public boolean f;
    public Point g;
    public final raj h;
    public double i;
    public final raj j;
    public final bc k;
    public double l;
    public final raj m;
    public t9j n;

    public saj(LocationComponentSettings locationComponentSettings, WeakReference weakReference, xs2 xs2Var, c9j c9jVar, q3y q3yVar) {
        weakReference.getClass();
        xs2Var.getClass();
        this.a = locationComponentSettings;
        this.b = weakReference;
        this.c = xs2Var;
        this.d = c9jVar;
        this.e = q3yVar;
        this.f = true;
        this.h = new raj(this, (byte) 2);
        this.i = ((MapboxMap) xs2Var.c).getCameraState().getBearing();
        this.j = new raj(this, (byte) 1);
        this.k = new bc(this, (byte) 8);
        this.m = new raj(this, (byte) 0);
        this.n = b(this.a);
    }

    public static void d(saj sajVar, double[] dArr, int i) {
        boolean z = (i & 4) == 0;
        sajVar.getClass();
        boolean z2 = sajVar.a.k;
        ppr pprVar = (ppr) sajVar.e.b;
        if (z2) {
            pprVar.h = true;
            sajVar.a(dArr, null, z);
        } else if (pprVar.h) {
            sajVar.a(new double[]{0.0d}, new mng(sajVar, (byte) 5), z);
        }
    }

    public final void a(double[] dArr, Function1 function1, boolean z) {
        if (z || Math.abs(w52.I(dArr) - this.i) >= 1.0d) {
            pl1 pl1Var = new pl1((byte) 2);
            double d = this.i;
            double[] dArr2 = (double[]) pl1Var.d;
            int i = pl1Var.b;
            pl1Var.b = i + 1;
            dArr2[i] = d;
            pl1Var.b(dArr);
            double[] dArrJ = pl1Var.j();
            double[] dArrCopyOf = Arrays.copyOf(dArrJ, dArrJ.length);
            ppr pprVar = (ppr) this.e.b;
            Double[] dArrQ = t52.q(MathUtils.INSTANCE.prepareOptimalBearingPath(dArrCopyOf));
            pprVar.a(Arrays.copyOf(dArrQ, dArrQ.length), function1);
        }
    }

    public final t9j b(LocationComponentSettings locationComponentSettings) {
        LocationPuck locationPuck = locationComponentSettings.n;
        if (!(locationPuck instanceof LocationPuck2D)) {
            if (locationPuck instanceof LocationPuck3D) {
                return new q6l((LocationPuck3D) locationPuck);
            }
            k530.a();
            return null;
        }
        LocationPuck2D locationPuck2D = (LocationPuck2D) locationPuck;
        WeakReference weakReference = this.b;
        weakReference.getClass();
        p9j p9jVar = new p9j("mapbox-location-indicator-layer");
        ((HashMap) p9jVar.d).put("id", new Value("mapbox-location-indicator-layer"));
        ((HashMap) p9jVar.d).put(LinkHeader.Parameters.Type, new Value("location-indicator"));
        ((HashMap) p9jVar.d).put("location-transition", p9j.s());
        ((HashMap) p9jVar.d).put("bearing-transition", p9j.s());
        ((HashMap) p9jVar.d).put("perspective-compensation", new Value(0.9d));
        ((HashMap) p9jVar.d).put("image-pitch-displacement", new Value(4.0d));
        locationPuck2D.getClass();
        weakReference.getClass();
        q3y q3yVar = new q3y();
        q3yVar.b = locationPuck2D;
        q3yVar.c = weakReference;
        q3yVar.d = p9jVar;
        return q3yVar;
    }

    public final void c(MapboxMap mapboxMap) {
        String f;
        q3y q3yVar = this.e;
        rpr rprVar = (rpr) q3yVar.e;
        ppr pprVar = (ppr) q3yVar.b;
        qpr qprVar = (qpr) q3yVar.c;
        lpr lprVar = (lpr) q3yVar.d;
        mapboxMap.getClass();
        if (this.n.e()) {
            return;
        }
        raj rajVar = this.j;
        rajVar.getClass();
        raj rajVar2 = this.m;
        rajVar2.getClass();
        qprVar.getClass();
        Function1 function1 = qprVar.b;
        raj rajVar3 = this.h;
        if (!Intrinsics.f(function1, rajVar3)) {
            qprVar.b = rajVar3;
        }
        pprVar.getClass();
        if (!Intrinsics.f(pprVar.b, rajVar)) {
            pprVar.b = rajVar;
        }
        lprVar.getClass();
        if (!Intrinsics.f(lprVar.b, rajVar2)) {
            lprVar.b = rajVar2;
        }
        t9j t9jVar = this.n;
        t9jVar.getClass();
        pprVar.getClass();
        pprVar.d = t9jVar;
        qprVar.getClass();
        qprVar.d = t9jVar;
        rprVar.getClass();
        rprVar.d = t9jVar;
        lprVar.getClass();
        lprVar.d = t9jVar;
        LocationComponentSettings locationComponentSettings = this.a;
        boolean z = locationComponentSettings.c;
        rprVar.e = z;
        rprVar.h = locationComponentSettings.e;
        rprVar.i = locationComponentSettings.d;
        if (z) {
            rprVar.d();
        } else {
            rprVar.b();
        }
        lprVar.e = locationComponentSettings.f;
        lprVar.h = locationComponentSettings.g;
        lprVar.i = locationComponentSettings.h;
        Point point = this.g;
        if (point != null) {
            e(new Point[]{point}, null);
        }
        d(this, new double[]{this.i}, 2);
        this.n.f(this.d);
        this.n.s(mapboxMap);
        LocationPuck locationPuck = this.a.n;
        if (locationPuck instanceof LocationPuck2D) {
            f = ((LocationPuck2D) locationPuck).e;
        } else {
            if (!(locationPuck instanceof LocationPuck3D)) {
                k530.a();
                return;
            }
            f = ((LocationPuck3D) locationPuck).getF();
        }
        if (f != null) {
            t9j t9jVar2 = this.n;
            Expected<String, Value> expectedFromJson = Value.fromJson(f);
            expectedFromJson.getClass();
            String error = expectedFromJson.getError();
            if (error != null) {
                throw new MapboxLocationComponentException(error);
            }
            Value value = expectedFromJson.getValue();
            if (value == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            t9jVar2.n(value);
        }
        if (this.g == null || !this.a.b) {
            this.f = true;
            this.n.d();
        } else {
            this.f = false;
            this.n.a();
        }
        if (this.a.f) {
            f(new double[]{this.l});
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    public final void e(Point[] pointArr, Function1 function1) {
        Point[] pointArr2;
        if (this.a.b && this.f) {
            this.f = false;
            this.n.a();
        }
        Point point = this.g;
        if (point != null) {
            lb1 lb1Var = new lb1(2);
            lb1Var.c(point);
            lb1Var.g(pointArr);
            ArrayList arrayList = lb1Var.b;
            pointArr2 = (Point[]) arrayList.toArray(new Point[arrayList.size()]);
            if (pointArr2 == null) {
                lb1 lb1Var2 = new lb1(2);
                lb1Var2.g(pointArr);
                lb1Var2.g(pointArr);
                ArrayList arrayList2 = lb1Var2.b;
                pointArr2 = (Point[]) arrayList2.toArray(new Point[arrayList2.size()]);
            }
        } else {
            lb1 lb1Var3 = new lb1(2);
            lb1Var3.g(pointArr);
            lb1Var3.g(pointArr);
            ArrayList arrayList3 = lb1Var3.b;
            pointArr2 = (Point[]) arrayList3.toArray(new Point[arrayList3.size()]);
        }
        Point[] pointArr3 = (Point[]) Arrays.copyOf(pointArr2, pointArr2.length);
        ((qpr) this.e.c).a(Arrays.copyOf(pointArr3, pointArr3.length), function1);
    }

    public final void f(double[] dArr) {
        pl1 pl1Var = new pl1((byte) 2);
        double d = this.l;
        double[] dArr2 = (double[]) pl1Var.d;
        int i = pl1Var.b;
        pl1Var.b = i + 1;
        dArr2[i] = d;
        pl1Var.b(dArr);
        double[] dArrJ = pl1Var.j();
        double[] dArrCopyOf = Arrays.copyOf(dArrJ, dArrJ.length);
        q3y q3yVar = this.e;
        lpr lprVar = (lpr) q3yVar.d;
        Double[] dArrQ = t52.q(dArrCopyOf);
        lprVar.a(Arrays.copyOf(dArrQ, dArrQ.length), null);
        double dI = w52.I(dArr);
        if (((int) this.a.e) == -1) {
            xs2 xs2Var = this.c;
            MapboxMap mapboxMap = (MapboxMap) xs2Var.d;
            MapboxMap mapboxMap2 = (MapboxMap) xs2Var.c;
            double metersPerPixelAtLatitude = dI / mapboxMap.getMetersPerPixelAtLatitude(mapboxMap2.getCameraState().getCenter().latitude(), mapboxMap2.getCameraState().getZoom());
            LocationComponentSettings locationComponentSettings = this.a;
            rpr rprVar = (rpr) q3yVar.e;
            boolean z = locationComponentSettings.c;
            rprVar.e = z;
            if (!z) {
                rprVar.b();
            } else {
                rprVar.h = metersPerPixelAtLatitude;
                rprVar.d();
            }
        }
    }
}
