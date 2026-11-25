package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class niq extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ piq b;

    public /* synthetic */ niq(piq piqVar, byte b) {
        this.a = b;
        this.b = piqVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        byte b = this.a;
        piq piqVar = this.b;
        switch (b) {
            case 0:
                View view = piqVar.b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = piqVar.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = piqVar.d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                }
                ViewGroup viewGroup3 = piqVar.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                }
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                piqVar.i(0);
                break;
            case 3:
                piqVar.i(0);
                break;
            case 4:
                ViewGroup viewGroup4 = piqVar.g;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                }
                break;
            case 5:
                ViewGroup viewGroup5 = piqVar.i;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(4);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        piq piqVar = this.b;
        switch (b) {
            case 0:
                View view = piqVar.k;
                if ((view instanceof pr8) && !piqVar.B) {
                    pr8 pr8Var = (pr8) view;
                    ValueAnimator valueAnimator = pr8Var.F;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(pr8Var.G, 0.0f);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                    break;
                }
                break;
            case 1:
                View view2 = piqVar.b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = piqVar.c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = piqVar.d;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                ViewGroup viewGroup3 = piqVar.f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(piqVar.B ? 0 : 4);
                }
                View view3 = piqVar.k;
                if ((view3 instanceof pr8) && !piqVar.B) {
                    pr8 pr8Var2 = (pr8) view3;
                    ValueAnimator valueAnimator2 = pr8Var2.F;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    pr8Var2.H = false;
                    valueAnimator2.setFloatValues(pr8Var2.G, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                    break;
                }
                break;
            case 2:
                piqVar.i(4);
                break;
            case 3:
                piqVar.i(4);
                break;
            case 4:
                ViewGroup viewGroup4 = piqVar.i;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                    viewGroup4.setTranslationX(viewGroup4.getWidth());
                    viewGroup4.scrollTo(viewGroup4.getWidth(), 0);
                }
                break;
            default:
                ViewGroup viewGroup5 = piqVar.g;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                }
                break;
        }
    }
}
