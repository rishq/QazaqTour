package androidx.fragment.app;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import defpackage.iww;
import defpackage.k530;
import defpackage.mww;
import defpackage.ovd;
import defpackage.s39;
import defpackage.tq8;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends iww {
    public final c c;

    public b(c cVar) {
        this.c = cVar;
    }

    @Override // defpackage.iww
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        f0 f0Var = this.c.a;
        View view = f0Var.c.mView;
        view.clearAnimation();
        viewGroup.endViewTransition(view);
        f0Var.c(this);
        if (y.P(2)) {
            Log.v("FragmentManager", "Animation from operation " + f0Var + " has been cancelled.");
        }
    }

    @Override // defpackage.iww
    public final void d(ViewGroup viewGroup) {
        viewGroup.getClass();
        c cVar = this.c;
        f0 f0Var = cVar.a;
        if (cVar.a()) {
            f0Var.c(this);
            return;
        }
        Context context = viewGroup.getContext();
        View view = f0Var.c.mView;
        context.getClass();
        s39 s39VarB = cVar.b(context);
        if (s39VarB == null) {
            k530.f("Required value was null.");
            return;
        }
        Animation animation = (Animation) s39VarB.c;
        if (animation == null) {
            k530.f("Required value was null.");
            return;
        }
        if (f0Var.a != mww.REMOVED) {
            view.startAnimation(animation);
            f0Var.c(this);
            return;
        }
        viewGroup.startViewTransition(view);
        ovd ovdVar = new ovd(animation, viewGroup, view);
        ovdVar.setAnimationListener(new tq8(f0Var, viewGroup, view, this));
        view.startAnimation(ovdVar);
        if (y.P(2)) {
            Log.v("FragmentManager", "Animation from operation " + f0Var + " has started.");
        }
    }
}
