package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gwt extends mir {
    public static final HashSet y;
    public float v;
    public float w;
    public float x;

    static {
        HashSet hashSet = new HashSet();
        y = hashSet;
        hashSet.add(2);
    }

    @Override // defpackage.jel, defpackage.h33
    public final boolean b(int i) {
        return Math.abs(this.w) >= this.v && super.b(2);
    }

    @Override // defpackage.jel
    public final boolean c() {
        ArrayList arrayList = this.l;
        iel ielVar = (iel) this.m.get(new lsq((Integer) arrayList.get(0), (Integer) arrayList.get(1)));
        float degrees = (float) Math.toDegrees(Math.atan2(ielVar.e(), ielVar.d()) - Math.atan2(ielVar.c(), ielVar.a()));
        this.x = degrees;
        this.w += degrees;
        if (!this.q || degrees == 0.0f) {
            if (b(2)) {
                xke xkeVar = (xke) this.h;
                xkeVar.getClass();
                fle fleVar = xkeVar.a;
                if (fleVar.V.b) {
                    float fAbs = Math.abs(this.x);
                    double eventTime = this.d.getEventTime();
                    double eventTime2 = this.e.getEventTime();
                    if (eventTime != eventTime2) {
                        double d = ((double) fAbs) / (eventTime - eventTime2);
                        float fAbs2 = Math.abs(this.w);
                        if (d >= 0.04d && ((d <= 0.07d || fAbs2 >= 5.0f) && ((d <= 0.15d || fAbs2 >= 7.0f) && (d <= 0.5d || fAbs2 >= 15.0f)))) {
                            dr5 dr5Var = fleVar.d;
                            if (dr5Var == null) {
                                Intrinsics.l("gesturesManager");
                                throw null;
                            }
                            m2x m2xVar = (m2x) dr5Var.d;
                            boolean z = m2xVar.q;
                            if (!z || fAbs2 >= 16.0f) {
                                if (fleVar.V.p) {
                                    m2xVar.E = fleVar.I;
                                    if (z) {
                                        m2xVar.r = true;
                                    }
                                }
                                fleVar.e();
                                Iterator it = fleVar.r.iterator();
                                while (it.hasNext()) {
                                    ((l6o) it.next()).c(this);
                                }
                                h();
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        xke xkeVar2 = (xke) this.h;
        xkeVar2.getClass();
        fle fleVar2 = xkeVar2.a;
        MapboxMap mapboxMap = fleVar2.j;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        double bearing = mapboxMap.getCameraState().getBearing();
        m04 m04Var = fleVar2.l;
        if (m04Var == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        fleVar2.N = ((z04) m04Var).h();
        double d2 = bearing + ((double) degrees);
        ScreenCoordinate screenCoordinate = fleVar2.V.k;
        if (screenCoordinate == null) {
            PointF pointF = this.n;
            screenCoordinate = new ScreenCoordinate(pointF.x, pointF.y);
        }
        CoreGesturesHandler coreGesturesHandler = fleVar2.S;
        if (coreGesturesHandler == null) {
            Intrinsics.l("coreGesturesHandler");
            throw null;
        }
        coreGesturesHandler.notifyCoreGestureStarted();
        boolean z2 = fleVar2.V.e;
        m04 m04Var2 = fleVar2.l;
        if (z2) {
            if (m04Var2 == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(d2)}, 1);
            k14 k14VarA = bb20.A(m04Var2, new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), null, "Maps-Gestures"), zoa.u);
            if (fleVar2.l == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(new ScreenCoordinate[]{screenCoordinate}, 1);
            j04 j04Var = new j04(new f14(Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length), null, "Maps-Gestures"), zoa.t);
            m04 m04Var3 = fleVar2.l;
            if (m04Var3 == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            ((z04) m04Var3).j(j04Var, k14VarA);
        } else {
            if (m04Var2 == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(screenCoordinate).bearing(Double.valueOf(d2)).build();
            cameraOptionsBuild.getClass();
            ((z04) m04Var2).d(cameraOptionsBuild, fle.W, null);
        }
        m04 m04Var4 = fleVar2.l;
        if (m04Var4 == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        ((z04) m04Var4).l(fleVar2.N);
        Iterator it2 = fleVar2.r.iterator();
        while (it2.hasNext()) {
            ((l6o) it2.next()).b(this);
        }
        return true;
    }

    @Override // defpackage.jel
    public final void g() {
        this.w = 0.0f;
    }

    @Override // defpackage.mir
    public final void i() {
        super.i();
        if (this.x == 0.0f) {
            this.t = 0.0f;
            this.u = 0.0f;
        }
        float f = this.t;
        float f2 = this.u;
        PointF pointF = this.n;
        float f3 = pointF.x;
        float fAbs = Math.abs((float) (((double) ((pointF.y * f) + (f2 * f3))) / (Math.pow(this.n.y, 2.0d) + Math.pow(f3, 2.0d))));
        if (this.x < 0.0f) {
            fAbs = -fAbs;
        }
        xke xkeVar = (xke) this.h;
        float f4 = this.t;
        float f5 = this.u;
        xkeVar.getClass();
        fle fleVar = xkeVar.a;
        if (fleVar.V.p) {
            dr5 dr5Var = fleVar.d;
            if (dr5Var == null) {
                Intrinsics.l("gesturesManager");
                throw null;
            }
            ((m2x) dr5Var.d).E = fleVar.M;
        }
        Iterator it = fleVar.r.iterator();
        while (it.hasNext()) {
            ((l6o) it.next()).a(this);
        }
        float f6 = fAbs * fleVar.J;
        if (30.0f <= f6) {
            f6 = 30.0f;
        }
        if (-30.0f >= f6) {
            f6 = -30.0f;
        }
        double dAbs = Math.abs(this.x) / (Math.abs(f5) + Math.abs(f4));
        if (!fleVar.V.m || Math.abs(f6) < fleVar.K) {
            return;
        }
        dr5 dr5Var2 = fleVar.d;
        if (dr5Var2 == null) {
            Intrinsics.l("gesturesManager");
            throw null;
        }
        if (!((m2x) dr5Var2.d).q || dAbs >= fleVar.L) {
            long jLog = (long) ((Math.log((1.0d / Math.pow(2.718281828459045d, 2.0d)) + ((double) Math.abs(f6))) + 2.0d) * 150.0d);
            ScreenCoordinate screenCoordinate = fleVar.V.k;
            if (screenCoordinate == null) {
                PointF pointF2 = this.n;
                screenCoordinate = new ScreenCoordinate(pointF2.x, pointF2.y);
            }
            kbc kbcVar = fleVar.R;
            long j = (jLog / 16) + 1;
            if (1 <= j) {
                float interpolation = f6;
                long j2 = 1;
                while (true) {
                    interpolation += (1.0f - kbcVar.getInterpolation(j2 / j)) * f6;
                    if (j2 == j) {
                        break;
                    } else {
                        j2++;
                    }
                }
                f6 = interpolation;
            }
            MapboxMap mapboxMap = fleVar.j;
            if (mapboxMap == null) {
                Intrinsics.l("mapCameraManagerDelegate");
                throw null;
            }
            double bearing = mapboxMap.getCameraState().getBearing();
            double d = ((double) f6) + bearing;
            m04 m04Var = fleVar.l;
            if (m04Var == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(d)}, 1);
            k14 k14VarA = bb20.A(m04Var, new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), Double.valueOf(bearing), "Maps-Gestures"), new dle(kbcVar, jLog, (byte) 1));
            CoreGesturesHandler coreGesturesHandler = fleVar.S;
            if (coreGesturesHandler == null) {
                Intrinsics.l("coreGesturesHandler");
                throw null;
            }
            k14VarA.addListener(coreGesturesHandler.getCoreGestureAnimatorHandler());
            ScreenCoordinate screenCoordinate2 = new ScreenCoordinate(screenCoordinate.getX(), screenCoordinate.getY());
            if (fleVar.l == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(new ScreenCoordinate[]{screenCoordinate2}, 1);
            j04 j04Var = new j04(new f14(Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length), screenCoordinate2, "Maps-Gestures"), new dle(kbcVar, jLog, (byte) 0));
            j04Var.addListener(new cle(fleVar, (byte) 0));
            ValueAnimator[] valueAnimatorArr = {k14VarA, j04Var};
            fleVar.P = valueAnimatorArr;
            fleVar.n(valueAnimatorArr);
        }
    }

    @Override // defpackage.mir
    public final HashSet j() {
        return y;
    }
}
