package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.mapbox.maps.MapboxCameraAnimationException;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t04 implements Animator.AnimatorListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ grj b;

    public /* synthetic */ t04(grj grjVar, byte b) {
        this.a = b;
        this.b = grjVar;
    }

    public void a(Animator animator, p04 p04Var) {
        e14 e14Var = animator instanceof e14 ? (e14) animator : null;
        if (e14Var == null) {
            throw new MapboxCameraAnimationException("Could not finish animation as it must be an instance of CameraAnimator and not null!");
        }
        z04 z04Var = (z04) this.b;
        LinkedHashSet linkedHashSet = z04Var.c;
        if (e14Var.l) {
            AnimationThreadController.INSTANCE.postOnMainThread(new y04(new ValueAnimator[]{e14Var}, z04Var, false));
        }
        if (e14Var.m) {
            return;
        }
        linkedHashSet.remove(animator);
        if (linkedHashSet.isEmpty()) {
            MapboxMap mapboxMap = z04Var.v;
            if (mapboxMap == null) {
                Intrinsics.l("mapTransformDelegate");
                throw null;
            }
            mapboxMap.setUserAnimationInProgress(false);
        }
        for (eo20 eo20Var : z04Var.k) {
            int i = r04.a[p04Var.ordinal()];
            if (i == 1) {
                g14 g14VarK = e14Var.k();
                eo20Var.getClass();
                g14VarK.getClass();
            } else if (i == 2) {
                g14 g14VarK2 = e14Var.k();
                eo20Var.getClass();
                g14VarK2.getClass();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        animator.getClass();
        switch (b) {
            case 0:
                AnimationThreadController.INSTANCE.postOnMainThread(new s04(this, animator, (byte) 0));
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        animator.getClass();
        switch (b) {
            case 0:
                AnimationThreadController.INSTANCE.postOnMainThread(new s04(this, animator, (byte) 1));
                return;
            default:
                jd5 jd5Var = ((kd5) this.b).d;
                if (jd5Var != null) {
                    jd5Var.setCompassVisible(false);
                    return;
                } else {
                    Intrinsics.l("compassView");
                    throw null;
                }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        byte b = this.a;
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        animator.getClass();
        switch (b) {
            case 0:
                AnimationThreadController animationThreadController = AnimationThreadController.INSTANCE;
                if (animationThreadController.getUsingBackgroundThread() && animator.getDuration() == 0) {
                    z04 z04Var = (z04) this.b;
                    e14 e14Var = (e14) animator;
                    dgh[] dghVarArr = z04.z;
                    e14Var.j(new n04(new ge(z04Var, e14Var, (byte) 7), (byte) 0));
                }
                animationThreadController.postOnMainThread(new s04(this, animator, (byte) 2));
                break;
        }
    }
}
