package defpackage;

import android.animation.ValueAnimator;
import com.mapbox.maps.threading.AnimationThreadController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n04 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                valueAnimator.getClass();
                AnimationThreadController.INSTANCE.postOnMainThread((ge) obj);
                return;
            case 1:
                kd5 kd5Var = (kd5) obj;
                valueAnimator.getClass();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                float fFloatValue = ((Float) animatedValue).floatValue();
                if (fFloatValue < kd5Var.i.h) {
                    jd5 jd5Var = kd5Var.d;
                    if (jd5Var != null) {
                        jd5Var.setCompassAlpha(fFloatValue);
                        return;
                    } else {
                        Intrinsics.l("compassView");
                        throw null;
                    }
                }
                return;
            case 2:
                ylj yljVar = (ylj) obj;
                h82 h82Var = yljVar.N;
                if (h82Var == null) {
                    h82Var = fnh.a;
                }
                if (h82Var == h82.ENABLED) {
                    yljVar.invalidateSelf();
                    return;
                }
                em5 em5Var = yljVar.q;
                if (em5Var != null) {
                    em5Var.p(yljVar.c.a());
                    return;
                }
                return;
            default:
                valueAnimator.getClass();
                AnimationThreadController.INSTANCE.postOnMainThread(new nc0(valueAnimator, (npr) obj, (byte) 11));
                return;
        }
    }
}
