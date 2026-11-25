package defpackage;

import android.view.animation.Animation;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qp00 implements Animation.AnimationListener {
    public final /* synthetic */ yx5 b;
    public final /* synthetic */ ConstraintLayout c;
    public final /* synthetic */ Animation d;

    public qp00(yx5 yx5Var, ConstraintLayout constraintLayout, Animation animation) {
        this.b = yx5Var;
        this.c = constraintLayout;
        this.d = animation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.b.invoke();
        this.c.startAnimation(this.d);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
