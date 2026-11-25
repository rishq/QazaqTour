package defpackage;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxCameraAnimationException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.threading.AnimationThreadController;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s04 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ t04 i;
    public final /* synthetic */ Animator j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s04(t04 t04Var, Animator animator, byte b) {
        super(0);
        this.h = b;
        this.i = t04Var;
        this.j = animator;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Serializable center;
        byte b = this.h;
        Animator animator = this.j;
        t04 t04Var = this.i;
        switch (b) {
            case 0:
                t04Var.a(animator, p04.CANCELED);
                return Unit.a;
            case 1:
                t04Var.a(animator, p04.ENDED);
                return Unit.a;
            default:
                Unit unit = null;
                e14 e14Var = animator instanceof e14 ? (e14) animator : null;
                if (e14Var != null) {
                    z04 z04Var = (z04) t04Var.b;
                    if (!e14Var.k) {
                        hw hwVar = z04Var.w;
                        CopyOnWriteArraySet<eo20> copyOnWriteArraySet = z04Var.k;
                        hwVar.getClass();
                        byte b2 = 1;
                        if (!e14Var.m) {
                            if (e14Var.e.length == 0) {
                                MapboxLogger.logE("Mbgl-CameraManager", "Skipped animation " + e14Var.k().name() + " with no targets!");
                                e14Var.m = true;
                            } else {
                                switch (a14.a[e14Var.k().ordinal()]) {
                                    case 1:
                                        center = ((CameraState) hwVar.invoke()).getCenter();
                                        center.getClass();
                                        break;
                                    case 2:
                                        center = Double.valueOf(((CameraState) hwVar.invoke()).getZoom());
                                        break;
                                    case 3:
                                        center = e14.n;
                                        break;
                                    case 4:
                                        center = ((CameraState) hwVar.invoke()).getPadding();
                                        center.getClass();
                                        break;
                                    case 5:
                                        center = Double.valueOf(((CameraState) hwVar.invoke()).getBearing());
                                        break;
                                    case 6:
                                        center = Double.valueOf(((CameraState) hwVar.invoke()).getPitch());
                                        break;
                                    default:
                                        k530.a();
                                        return null;
                                }
                                Object obj = e14Var.d;
                                if (obj == null) {
                                    obj = center;
                                }
                                Object[] objArrN = e14Var.n(obj);
                                TypeEvaluator typeEvaluator = e14Var.b;
                                if ((typeEvaluator instanceof f54) && ((f54) typeEvaluator).a(center, obj, objArrN)) {
                                    e14Var.m = true;
                                } else {
                                    e14Var.setObjectValues(Arrays.copyOf(objArrN, objArrN.length));
                                }
                            }
                        }
                        if (!e14Var.m) {
                            for (eo20 eo20Var : copyOnWriteArraySet) {
                                g14 g14VarK = e14Var.k();
                                String str = e14Var.c;
                                fo20 fo20Var = eo20Var.a;
                                g14VarK.getClass();
                                if (!Intrinsics.f(str, "VIEWPORT_CAMERA_OWNER") && Intrinsics.f(str, "Maps-Gestures")) {
                                    fo20Var.i.getClass();
                                    Cancelable cancelable = fo20Var.d;
                                    if (cancelable != null) {
                                        cancelable.cancel();
                                    }
                                    fo20Var.d = null;
                                    fo20Var.a(go20.b, jo20.f);
                                }
                            }
                            MapboxMap mapboxMap = z04Var.v;
                            if (mapboxMap == null) {
                                Intrinsics.l("mapTransformDelegate");
                                throw null;
                            }
                            mapboxMap.setUserAnimationInProgress(true);
                            for (e14 e14Var2 : new HashSet(z04Var.b)) {
                                if (e14Var2.k() == e14Var.k() && e14Var2.isRunning() && !e14Var2.equals(e14Var)) {
                                    for (eo20 eo20Var2 : copyOnWriteArraySet) {
                                        g14 g14VarK2 = e14Var.k();
                                        eo20Var2.getClass();
                                        g14VarK2.getClass();
                                    }
                                    AnimationThreadController.INSTANCE.postOnAnimatorThread(new q04(e14Var2, b2));
                                }
                            }
                            if (!AnimationThreadController.INSTANCE.getUsingBackgroundThread() || e14Var.getDuration() != 0) {
                                e14Var.j(new n04(new ge(z04Var, e14Var, (byte) 7), (byte) 0));
                            }
                            unit = Unit.a;
                            if (unit == null) {
                                throw new MapboxCameraAnimationException("Could not start animation as it must be an instance of CameraAnimator and not null!");
                            }
                        }
                    }
                } else if (unit == null) {
                    throw new MapboxCameraAnimationException("Could not start animation as it must be an instance of CameraAnimator and not null!");
                }
                return Unit.a;
        }
    }
}
