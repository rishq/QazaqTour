package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.mapbox.maps.ScreenCoordinate;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ws8 implements Animator.AnimatorListener {
    public boolean a;
    public final /* synthetic */ zks b;
    public final /* synthetic */ zks c;
    public final /* synthetic */ do20 d;
    public final /* synthetic */ g7 e;
    public final /* synthetic */ AnimatorSet f;

    public ws8(zks zksVar, zks zksVar2, do20 do20Var, g7 g7Var, AnimatorSet animatorSet) {
        this.b = zksVar;
        this.c = zksVar2;
        this.d = do20Var;
        this.e = g7Var;
        this.f = animatorSet;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.getClass();
        this.a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        this.b.b = false;
        if (!this.c.b) {
            this.d.a(!this.a);
        }
        g7 g7Var = this.e;
        m04 m04Var = (m04) g7Var.c;
        AnimatorSet animatorSet = this.f;
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        if (childAnimations != null) {
            for (Animator animator2 : childAnimations) {
                animator2.getClass();
                bb20.M0(m04Var, new ValueAnimator[]{(ValueAnimator) animator2});
            }
        }
        if (Intrinsics.f((AnimatorSet) g7Var.e, animatorSet)) {
            g7Var.e = null;
        }
        ((z04) m04Var).l((ScreenCoordinate) g7Var.f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        animator.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        animator.getClass();
    }
}
