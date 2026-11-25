package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a4h implements Animator.AnimatorListener {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final h e;
    public final byte f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public float j;
    public boolean k = false;
    public boolean l = false;
    public float m;
    public final /* synthetic */ int n;
    public final /* synthetic */ h o;
    public final /* synthetic */ f4h p;

    /* JADX WARN: Multi-variable type inference failed */
    public a4h(f4h f4hVar, h hVar, int i, float f, float f2, float f3, float f4, int i2, h hVar2) {
        this.p = f4hVar;
        this.n = i2;
        this.o = hVar2;
        this.f = i;
        this.e = hVar;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new hr4(this, (byte) 4));
        valueAnimatorOfFloat.setTarget(hVar.itemView);
        valueAnimatorOfFloat.addListener(this);
        this.m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.l) {
            this.e.setIsRecyclable(true);
        }
        this.l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i = this.n;
        h hVar = this.o;
        f4h f4hVar = this.p;
        if (i <= 0) {
            f4hVar.m.clearView(f4hVar.r, hVar);
        } else {
            f4hVar.a.add(hVar.itemView);
            this.h = true;
            if (i > 0) {
                f4hVar.r.post(new hm1((Object) f4hVar, (Object) this, i, (byte) 3, false));
            }
        }
        View view = f4hVar.w;
        View view2 = hVar.itemView;
        if (view == view2 && view2 == view) {
            f4hVar.w = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
