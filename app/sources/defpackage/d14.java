package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d14 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ e14 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d14(e14 e14Var, byte b) {
        super(0);
        this.h = b;
        this.i = e14Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        e14 e14Var = this.i;
        switch (b) {
            case 0:
                e14Var.k = true;
                super/*android.animation.ValueAnimator*/.cancel();
                break;
            default:
                if (e14Var.f) {
                    e14Var.k = false;
                    if (e14Var.getDuration() == 0 && e14Var.getStartDelay() == 0) {
                        ArrayList<Animator.AnimatorListener> listeners = e14Var.getListeners();
                        listeners.getClass();
                        List listM0 = CollectionsKt.M0(listeners);
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            ((Animator.AnimatorListener) it.next()).onAnimationStart(e14Var);
                        }
                        n04 n04Var = e14Var.g;
                        if (n04Var != null) {
                            n04Var.onAnimationUpdate(e14Var);
                        }
                        for (ValueAnimator.AnimatorUpdateListener animatorUpdateListener : e14Var.i) {
                            if (animatorUpdateListener != null) {
                                animatorUpdateListener.onAnimationUpdate(e14Var);
                            }
                        }
                        Iterator it2 = listM0.iterator();
                        while (it2.hasNext()) {
                            ((Animator.AnimatorListener) it2.next()).onAnimationEnd(e14Var);
                        }
                    } else {
                        super/*android.animation.ValueAnimator*/.start();
                    }
                } else {
                    MapboxLogger.logW("Mbgl-CameraAnimator", "Animation " + e14Var.k() + " was not registered and will not run. Register it with registerAnimation() method.");
                }
                break;
        }
        return Unit.a;
    }
}
