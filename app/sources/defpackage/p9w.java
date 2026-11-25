package defpackage;

import android.view.MotionEvent;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p9w extends mir {
    public static final HashSet y;
    public float v;
    public float w;
    public float x;

    static {
        HashSet hashSet = new HashSet();
        y = hashSet;
        hashSet.add(3);
    }

    @Override // defpackage.jel, defpackage.h33
    public final boolean b(int i) {
        return Math.abs(this.x) >= this.w && super.b(3);
    }

    @Override // defpackage.jel
    public final boolean c() {
        MotionEvent motionEvent = this.e;
        ArrayList arrayList = this.l;
        float y2 = motionEvent.getY(motionEvent.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent2 = this.e;
        float y3 = (motionEvent2.getY(motionEvent2.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + y2) / 2.0f;
        MotionEvent motionEvent3 = this.d;
        float y4 = motionEvent3.getY(motionEvent3.findPointerIndex(((Integer) arrayList.get(0)).intValue()));
        MotionEvent motionEvent4 = this.d;
        float y5 = ((motionEvent4.getY(motionEvent4.findPointerIndex(((Integer) arrayList.get(1)).intValue())) + y4) / 2.0f) - y3;
        this.x += y5;
        if (!this.q || y5 == 0.0f) {
            if (b(3)) {
                zke zkeVar = (zke) this.h;
                zkeVar.getClass();
                fle fleVar = zkeVar.a;
                if (fleVar.V.f) {
                    fleVar.e();
                    z930 z930Var = fleVar.f;
                    if (z930Var == null) {
                        Intrinsics.l("gestureState");
                        throw null;
                    }
                    z930Var.y(oke.Shove);
                    Iterator it = fleVar.t.iterator();
                    while (it.hasNext()) {
                        ((p6o) it.next()).c(this);
                    }
                    h();
                    return true;
                }
            }
            return false;
        }
        zke zkeVar2 = (zke) this.h;
        zkeVar2.getClass();
        fle fleVar2 = zkeVar2.a;
        MapboxMap mapboxMap = fleVar2.j;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        double pitch = mapboxMap.getCameraState().getPitch() - ((double) (y5 * 0.1f));
        if (85.0d <= pitch) {
            pitch = 85.0d;
        }
        if (0.0d >= pitch) {
            pitch = 0.0d;
        }
        if (fleVar2.y || fleVar2.x) {
            MapboxMap mapboxMap2 = fleVar2.j;
            if (mapboxMap2 == null) {
                Intrinsics.l("mapCameraManagerDelegate");
                throw null;
            }
            Point center = mapboxMap2.getCameraState().getCenter();
            center.getClass();
            fleVar2.w = mapboxMap2.pixelForCoordinate(center);
            fleVar2.y = false;
            fleVar2.x = false;
        }
        CoreGesturesHandler coreGesturesHandler = fleVar2.S;
        if (coreGesturesHandler == null) {
            Intrinsics.l("coreGesturesHandler");
            throw null;
        }
        coreGesturesHandler.notifyCoreGestureStarted();
        m04 m04Var = fleVar2.l;
        if (m04Var == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(fleVar2.w).pitch(Double.valueOf(pitch)).build();
        cameraOptionsBuild.getClass();
        ((z04) m04Var).d(cameraOptionsBuild, fle.W, null);
        Iterator it2 = fleVar2.t.iterator();
        while (it2.hasNext()) {
            ((p6o) it2.next()).b(this);
        }
        return true;
    }

    @Override // defpackage.jel
    public final boolean e() {
        if (!super.e()) {
            ArrayList arrayList = this.l;
            iel ielVar = (iel) this.m.get(new lsq((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
            double degrees = Math.toDegrees(Math.abs(Math.atan2(ielVar.c(), ielVar.a())));
            double d = this.v;
            if (degrees <= d || 180.0d - degrees <= d) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.jel
    public final void g() {
        this.x = 0.0f;
    }

    @Override // defpackage.mir
    public final void i() {
        super.i();
        zke zkeVar = (zke) this.h;
        zkeVar.getClass();
        fle fleVar = zkeVar.a;
        z930 z930Var = fleVar.f;
        if (z930Var == null) {
            Intrinsics.l("gestureState");
            throw null;
        }
        z930Var.x(oke.Shove);
        Iterator it = fleVar.t.iterator();
        while (it.hasNext()) {
            ((p6o) it.next()).a(this);
        }
    }

    @Override // defpackage.mir
    public final HashSet j() {
        return y;
    }
}
