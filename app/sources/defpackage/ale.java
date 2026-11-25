package defpackage;

import android.view.MotionEvent;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.PlatformEventInfo;
import com.mapbox.maps.PlatformEventType;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ale implements e2x {
    public final float b;
    public final /* synthetic */ fle c;

    public ale(fle fleVar, float f) {
        this.c = fleVar;
        this.b = f;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        fle fleVar = this.c;
        if (actionMasked == 0) {
            fleVar.u = cb60.s(motionEvent);
            z930 z930Var = fleVar.f;
            if (z930Var == null) {
                Intrinsics.l("gestureState");
                throw null;
            }
            z930Var.y(oke.DoubleTap);
            fleVar.U = true;
        }
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        double dAbs = Math.abs(((double) motionEvent.getX()) - fleVar.u.getX());
        double dAbs2 = Math.abs(((double) motionEvent.getY()) - fleVar.u.getY());
        double d = this.b;
        if (dAbs > d || dAbs2 > d) {
            return false;
        }
        GesturesSettings gesturesSettings = fleVar.V;
        if (!gesturesSettings.h) {
            return false;
        }
        ScreenCoordinate screenCoordinate = gesturesSettings.k;
        if (screenCoordinate != null) {
            fleVar.u = screenCoordinate;
        }
        fleVar.l(true, fleVar.u);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        double dExp;
        if (motionEvent == null || motionEvent2 == null) {
            return false;
        }
        fle fleVar = this.c;
        if (!fleVar.V.d || fleVar.m(cb60.s(motionEvent2))) {
            return false;
        }
        Iterator it = fleVar.p.iterator();
        if (it.hasNext()) {
            fbu.u(it.next());
            throw null;
        }
        if (!fleVar.V.n) {
            return false;
        }
        float f3 = fleVar.c;
        double dHypot = Math.hypot(f / f3, f2 / f3);
        if (dHypot < 1000.0d) {
            return false;
        }
        MapboxMap mapboxMap = fleVar.j;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        double pitch = mapboxMap.getCameraState().getPitch();
        if (pitch < 60.0d) {
            dExp = pitch / 10.0d;
        } else if (60.0d > pitch || pitch > 85.0d) {
            dExp = 0.0d;
        } else {
            double dLog = Math.log(6.0d);
            dExp = Math.exp((((pitch - 60.0d) * (Math.log(300.0d) - dLog)) / 25.0d) + dLog);
        }
        double d = (dExp / ((double) f3)) + 10.0d;
        GesturesSettings gesturesSettings = fleVar.V;
        gesturesSettings.getClass();
        double d2 = gesturesSettings.g == lyu.VERTICAL ? 0.0d : ((double) f) / d;
        GesturesSettings gesturesSettings2 = fleVar.V;
        gesturesSettings2.getClass();
        double d3 = gesturesSettings2.g != lyu.HORIZONTAL ? ((double) f2) / d : 0.0d;
        m04 m04Var = fleVar.l;
        if (m04Var == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        ((z04) m04Var).a(CollectionsKt.M0(fleVar.m));
        long j = (long) (dHypot / d);
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(fleVar.v.getX(), fleVar.v.getY() * 2.0d);
        m04 m04Var2 = fleVar.l;
        if (m04Var2 == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        MapboxMap mapboxMap2 = fleVar.j;
        if (mapboxMap2 == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        CameraOptions cameraOptionsCameraForDrag = mapboxMap2.cameraForDrag(screenCoordinate, new ScreenCoordinate(screenCoordinate.getX() + d2, screenCoordinate.getY() + d3));
        Long lValueOf = Long.valueOf(j);
        kbc kbcVar = fleVar.R;
        kbcVar.getClass();
        Unit unit = Unit.a;
        soj sojVar = new soj("Maps-Gestures", lValueOf, null, kbcVar);
        CoreGesturesHandler coreGesturesHandler = fleVar.S;
        if (coreGesturesHandler != null) {
            ((z04) m04Var2).d(cameraOptionsCameraForDrag, sojVar, coreGesturesHandler.getCoreGestureAnimatorHandler());
            return true;
        }
        Intrinsics.l("coreGesturesHandler");
        throw null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.c.k().dispatch(new PlatformEventInfo(PlatformEventType.LONG_CLICK, cb60.s(motionEvent)));
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        this.c.k().dispatch(new PlatformEventInfo(PlatformEventType.CLICK, cb60.s(motionEvent)));
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fle fleVar = this.c;
        m04 m04Var = fleVar.l;
        if (m04Var == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        ((z04) m04Var).a(CollectionsKt.M0(fleVar.m));
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
