package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m2x extends mir {
    public static final HashSet H;
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public boolean F;
    public float G;
    public final GestureDetector v;
    public boolean w;
    public PointF x;
    public float y;
    public float z;

    static {
        HashSet hashSet = new HashSet();
        H = hashSet;
        hashSet.add(1);
        hashSet.add(15);
    }

    public m2x(Context context, dr5 dr5Var) {
        super(context, dr5Var);
        this.v = new GestureDetector(context, new l2x(this));
    }

    @Override // defpackage.mir, defpackage.jel, defpackage.h33
    public final boolean a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.w) {
            if (actionMasked == 5 || actionMasked == 3) {
                boolean z = this.q;
                if (!z) {
                    this.w = false;
                } else if (z) {
                    this.r = true;
                }
            } else if (!this.q && actionMasked == 1) {
                this.w = false;
            }
        }
        return this.v.onTouchEvent(motionEvent) | super.a(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0369  */
    /* JADX WARN: Code duplicated, block: B:176:0x0382 A[LOOP:2: B:174:0x037c->B:176:0x0382, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:178:0x0399  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    @Override // defpackage.jel
    public final boolean c() {
        float f;
        float f2;
        MapboxMap mapboxMap;
        Iterator it;
        boolean z = this.q;
        ArrayList arrayList = this.l;
        boolean z2 = false;
        if (z && this.w && arrayList.size() > 1) {
            i();
            return false;
        }
        PointF pointF = this.w ? this.x : this.n;
        this.A = 0.0f;
        this.B = 0.0f;
        int i = 0;
        while (true) {
            int size = arrayList.size();
            f = this.A;
            if (i >= size) {
                break;
            }
            this.A = Math.abs(this.d.getX(i) - pointF.x) + f;
            this.B = Math.abs(this.d.getY(i) - pointF.y) + this.B;
            i++;
        }
        float f3 = f * 2.0f;
        this.A = f3;
        float fHypot = this.B * 2.0f;
        this.B = fHypot;
        if (this.w) {
            this.z = fHypot;
        } else {
            fHypot = (float) Math.hypot(f3, fHypot);
            this.z = fHypot;
        }
        float f4 = this.y;
        if (f4 == 0.0f) {
            this.y = fHypot;
            f4 = fHypot;
        }
        this.D = Math.abs(f4 - fHypot);
        if (this.w) {
            boolean z3 = (this.d.getY() < this.x.y && this.z < this.C) || (this.d.getY() > this.x.y && this.z > this.C);
            float fAbs = Math.abs(1.0f - (this.z / this.C)) * 0.5f;
            if (this.C <= 0.0f) {
                f2 = 1.0f;
            } else {
                f2 = z3 ? fAbs + 1.0f : 1.0f - fAbs;
            }
        } else {
            float f5 = this.C;
            if (f5 > 0.0f) {
                f2 = this.z / f5;
            } else {
                f2 = 1.0f;
            }
        }
        this.G = f2;
        this.F = f2 < 1.0f;
        if (!this.q || this.z <= 0.0f) {
            if (b(this.w ? 15 : 1) && this.D >= this.E) {
                yke ykeVar = (yke) this.h;
                ykeVar.getClass();
                fle fleVar = ykeVar.a;
                boolean z4 = arrayList.size() == 1;
                fleVar.D = z4;
                GesturesSettings gesturesSettings = fleVar.V;
                if (z4) {
                    if (gesturesSettings.j) {
                        z930 z930Var = fleVar.f;
                        if (z930Var == null) {
                            Intrinsics.l("gestureState");
                            throw null;
                        }
                        z930Var.y(oke.ScaleQuickZoom);
                        fleVar.F = fleVar.b.getResources().getDisplayMetrics().heightPixels;
                        mapboxMap = fleVar.j;
                        if (mapboxMap == null) {
                            Intrinsics.l("mapCameraManagerDelegate");
                            throw null;
                        }
                        fleVar.G = mapboxMap.getCameraState().getZoom();
                        fleVar.e();
                        it = fleVar.s.iterator();
                        while (it.hasNext()) {
                            ((n6o) it.next()).b(this);
                        }
                        fleVar.E = Math.abs(this.z - this.C);
                        z2 = true;
                    }
                } else if (gesturesSettings.c) {
                    float f6 = this.C;
                    if (f6 > 0.0f) {
                        float f7 = this.z;
                        double eventTime = this.d.getEventTime();
                        double eventTime2 = this.e.getEventTime();
                        if (eventTime != eventTime2) {
                            double dAbs = ((double) Math.abs(f7 - f6)) / (eventTime - eventTime2);
                            if (dAbs >= fleVar.z) {
                                dr5 dr5Var = fleVar.d;
                                if (dr5Var == null) {
                                    Intrinsics.l("gesturesManager");
                                    throw null;
                                }
                                gwt gwtVar = (gwt) dr5Var.e;
                                if (gwtVar.q) {
                                    fleVar.F = fleVar.b.getResources().getDisplayMetrics().heightPixels;
                                    mapboxMap = fleVar.j;
                                    if (mapboxMap == null) {
                                        Intrinsics.l("mapCameraManagerDelegate");
                                        throw null;
                                    }
                                    fleVar.G = mapboxMap.getCameraState().getZoom();
                                    fleVar.e();
                                    it = fleVar.s.iterator();
                                    while (it.hasNext()) {
                                        ((n6o) it.next()).b(this);
                                    }
                                    fleVar.E = Math.abs(this.z - this.C);
                                    z2 = true;
                                } else if (Math.abs(gwtVar.x) <= 0.4d || dAbs >= fleVar.A) {
                                    if (!fleVar.V.e) {
                                        z930 z930Var2 = fleVar.f;
                                        if (z930Var2 == null) {
                                            Intrinsics.l("gestureState");
                                            throw null;
                                        }
                                        z930Var2.y(oke.Scale);
                                    }
                                    fleVar.F = fleVar.b.getResources().getDisplayMetrics().heightPixels;
                                    mapboxMap = fleVar.j;
                                    if (mapboxMap == null) {
                                        Intrinsics.l("mapCameraManagerDelegate");
                                        throw null;
                                    }
                                    fleVar.G = mapboxMap.getCameraState().getZoom();
                                    fleVar.e();
                                    it = fleVar.s.iterator();
                                    while (it.hasNext()) {
                                        ((n6o) it.next()).b(this);
                                    }
                                    fleVar.E = Math.abs(this.z - this.C);
                                    z2 = true;
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    h();
                }
            }
        } else {
            yke ykeVar2 = (yke) this.h;
            ykeVar2.getClass();
            fle fleVar2 = ykeVar2.a;
            ScreenCoordinate screenCoordinate = fleVar2.V.k;
            if (screenCoordinate == null) {
                if (fleVar2.D) {
                    screenCoordinate = fleVar2.u;
                } else {
                    PointF pointF2 = this.n;
                    screenCoordinate = new ScreenCoordinate(pointF2.x, pointF2.y);
                }
            }
            m04 m04Var = fleVar2.l;
            if (m04Var == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            fleVar2.H = ((z04) m04Var).h();
            CoreGesturesHandler coreGesturesHandler = fleVar2.S;
            if (coreGesturesHandler == null) {
                Intrinsics.l("coreGesturesHandler");
                throw null;
            }
            coreGesturesHandler.notifyCoreGestureStarted();
            boolean z5 = fleVar2.D;
            soj sojVar = fle.W;
            if (z5) {
                double dAbs2 = Math.abs(((double) this.d.getY()) - fleVar2.u.getY());
                z2 = ((double) this.d.getY()) < fleVar2.u.getY();
                double d = (((dAbs2 - 0.0d) / (fleVar2.F - 0.0d)) * 4.0d) + 0.0d;
                double d2 = fleVar2.G;
                double d3 = (z2 ? d2 - d : d2 + d) * ((double) fleVar2.V.q);
                m04 m04Var2 = fleVar2.l;
                if (m04Var2 == null) {
                    Intrinsics.l("cameraAnimationsPlugin");
                    throw null;
                }
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(d3)).anchor(screenCoordinate).build();
                cameraOptionsBuild.getClass();
                ((z04) m04Var2).d(cameraOptionsBuild, sojVar, null);
            } else {
                double dLog = (Math.log(this.G) / Math.log(1.5707963267948966d)) * 0.6499999761581421d;
                GesturesSettings gesturesSettings2 = fleVar2.V;
                double d4 = dLog * ((double) gesturesSettings2.q);
                boolean z6 = gesturesSettings2.e;
                m04 m04Var3 = fleVar2.l;
                if (z6) {
                    if (m04Var3 == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    MapboxMap mapboxMap2 = fleVar2.j;
                    if (mapboxMap2 == null) {
                        Intrinsics.l("mapCameraManagerDelegate");
                        throw null;
                    }
                    Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(mapboxMap2.getCameraState().getZoom() + d4)}, 1);
                    MapboxMap mapboxMap3 = fleVar2.j;
                    if (mapboxMap3 == null) {
                        Intrinsics.l("mapCameraManagerDelegate");
                        throw null;
                    }
                    r54 r54Var = new r54(new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), Double.valueOf(mapboxMap3.getCameraState().getZoom()), "Maps-Gestures"), zoa.w);
                    if (fleVar2.l == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    Object[] objArrCopyOf2 = Arrays.copyOf(new ScreenCoordinate[]{screenCoordinate}, 1);
                    j04 j04Var = new j04(new f14(Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length), null, "Maps-Gestures"), zoa.v);
                    m04 m04Var4 = fleVar2.l;
                    if (m04Var4 == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    ((z04) m04Var4).j(j04Var, r54Var);
                } else {
                    if (m04Var3 == null) {
                        Intrinsics.l("cameraAnimationsPlugin");
                        throw null;
                    }
                    CameraOptions.Builder builder = new CameraOptions.Builder();
                    MapboxMap mapboxMap4 = fleVar2.j;
                    if (mapboxMap4 == null) {
                        Intrinsics.l("mapCameraManagerDelegate");
                        throw null;
                    }
                    CameraOptions cameraOptionsBuild2 = builder.zoom(Double.valueOf(mapboxMap4.getCameraState().getZoom() + d4)).anchor(screenCoordinate).build();
                    cameraOptionsBuild2.getClass();
                    ((z04) m04Var3).d(cameraOptionsBuild2, sojVar, null);
                }
            }
            m04 m04Var5 = fleVar2.l;
            if (m04Var5 == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            ((z04) m04Var5).l(fleVar2.H);
            Iterator it2 = fleVar2.s.iterator();
            while (it2.hasNext()) {
                ((n6o) it2.next()).c(this);
            }
            fleVar2.E = Math.abs(this.z - this.C);
            z2 = true;
        }
        this.C = this.z;
        return z2;
    }

    @Override // defpackage.jel
    public final int d() {
        return (!this.q || this.w) ? 1 : 2;
    }

    @Override // defpackage.jel
    public final boolean e() {
        if (super.e()) {
            return true;
        }
        return !this.w && this.l.size() < 2;
    }

    @Override // defpackage.jel
    public final void g() {
        this.y = 0.0f;
        this.D = 0.0f;
        this.z = 0.0f;
        this.C = 0.0f;
        this.G = 1.0f;
    }

    @Override // defpackage.mir
    public final void i() {
        ScreenCoordinate screenCoordinate;
        super.i();
        yke ykeVar = (yke) this.h;
        float f = this.t;
        float f2 = this.u;
        ykeVar.getClass();
        fle fleVar = ykeVar.a;
        z930 z930Var = fleVar.f;
        if (z930Var == null) {
            Intrinsics.l("gestureState");
            throw null;
        }
        z930Var.x(fleVar.D ? oke.ScaleQuickZoom : oke.Scale);
        Iterator it = fleVar.s.iterator();
        while (it.hasNext()) {
            ((n6o) it.next()).a(this);
        }
        float fAbs = Math.abs(f2) + Math.abs(f);
        if (fleVar.V.l && fAbs >= fleVar.B && fleVar.E / fAbs >= fleVar.C) {
            boolean z = this.F;
            double d = ((double) fAbs) * 2.5d * 1.0E-4d;
            double d2 = 2.5d > d ? d : 2.5d;
            if (0.0d >= d2) {
                d2 = 0.0d;
            }
            if (z) {
                d2 = -d2;
            }
            double d3 = d2;
            MapboxMap mapboxMap = fleVar.j;
            if (mapboxMap == null) {
                Intrinsics.l("mapCameraManagerDelegate");
                throw null;
            }
            double zoom = mapboxMap.getCameraState().getZoom();
            ScreenCoordinate screenCoordinate2 = fleVar.V.k;
            if (screenCoordinate2 != null) {
                screenCoordinate = screenCoordinate2;
            } else if (fleVar.D) {
                screenCoordinate2 = fleVar.u;
                screenCoordinate = screenCoordinate2;
            } else {
                PointF pointF = this.n;
                screenCoordinate = new ScreenCoordinate(pointF.x, pointF.y);
            }
            ValueAnimator[] valueAnimatorArrH = fleVar.h(zoom, d3, screenCoordinate, (long) ((Math.log((1.0d / Math.pow(2.718281828459045d, 2.0d)) + Math.abs(d3)) + 2.0d) * 150.0d));
            fleVar.O = valueAnimatorArrH;
            fleVar.n(valueAnimatorArrH);
        }
        this.w = false;
    }

    @Override // defpackage.mir
    public final HashSet j() {
        return H;
    }
}
