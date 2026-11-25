package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class pcd extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
    public boolean a;
    public float b;
    public float c;
    public final /* synthetic */ scd d;

    public pcd(scd scdVar) {
        this.d = scdVar;
    }

    public float a() {
        return 0.0f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f = (int) this.c;
        rcd rcdVar = this.d.b;
        if (rcdVar != null) {
            rcdVar.l(f);
        }
        this.a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z = this.a;
        scd scdVar = this.d;
        if (!z) {
            rcd rcdVar = scdVar.b;
            this.b = rcdVar == null ? 0.0f : rcdVar.b.m;
            this.c = a();
            this.a = true;
        }
        float f = this.b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.c - f)) + f);
        rcd rcdVar2 = scdVar.b;
        if (rcdVar2 != null) {
            rcdVar2.l(animatedFraction);
        }
    }
}
