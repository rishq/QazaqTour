package defpackage;

import android.animation.Animator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tm4 implements Animator.AnimatorListener {
    public final /* synthetic */ um4 a;
    public final /* synthetic */ vm4 b;

    public tm4(vm4 vm4Var, um4 um4Var) {
        this.b = vm4Var;
        this.a = um4Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        vm4 vm4Var = this.b;
        um4 um4Var = this.a;
        vm4Var.a(1.0f, um4Var, true);
        um4Var.k = um4Var.e;
        um4Var.l = um4Var.f;
        um4Var.m = um4Var.g;
        um4Var.a((um4Var.j + 1) % um4Var.i.length);
        if (!vm4Var.g) {
            vm4Var.f += 1.0f;
            return;
        }
        vm4Var.g = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (um4Var.n) {
            um4Var.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.f = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }
}
