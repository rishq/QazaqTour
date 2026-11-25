package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import defpackage.iww;
import defpackage.mww;
import defpackage.ox2;
import defpackage.s39;
import defpackage.uq8;
import defpackage.vq8;
import defpackage.wq8;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends iww {
    public final c c;
    public AnimatorSet d;

    public d(c cVar) {
        this.c = cVar;
    }

    @Override // defpackage.iww
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        AnimatorSet animatorSet = this.d;
        f0 f0Var = this.c.a;
        if (animatorSet == null) {
            f0Var.c(this);
            return;
        }
        if (f0Var.g) {
            wq8.a.a(animatorSet);
        } else {
            animatorSet.end();
        }
        if (y.P(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(f0Var);
            sb.append(" has been canceled");
            sb.append(f0Var.g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // defpackage.iww
    public final void d(ViewGroup viewGroup) {
        viewGroup.getClass();
        f0 f0Var = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            f0Var.c(this);
            return;
        }
        animatorSet.start();
        if (y.P(2)) {
            Log.v("FragmentManager", "Animator from operation " + f0Var + " has started.");
        }
    }

    @Override // defpackage.iww
    public final void e(ox2 ox2Var, ViewGroup viewGroup) {
        viewGroup.getClass();
        f0 f0Var = this.c.a;
        AnimatorSet animatorSet = this.d;
        if (animatorSet == null) {
            f0Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !f0Var.c.mTransitioning) {
            return;
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + f0Var);
        }
        long jA = vq8.a.a(animatorSet);
        long j = (long) (ox2Var.c * jA);
        if (j == 0) {
            j = 1;
        }
        if (j == jA) {
            j = jA - 1;
        }
        if (y.P(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + f0Var);
        }
        wq8.a.b(animatorSet, j);
    }

    @Override // defpackage.iww
    public final void f(ViewGroup viewGroup) {
        d dVar;
        viewGroup.getClass();
        c cVar = this.c;
        if (cVar.a()) {
            return;
        }
        Context context = viewGroup.getContext();
        context.getClass();
        s39 s39VarB = cVar.b(context);
        this.d = s39VarB != null ? (AnimatorSet) s39VarB.d : null;
        f0 f0Var = cVar.a;
        Fragment fragment = f0Var.c;
        boolean z = f0Var.a == mww.GONE;
        View view = fragment.mView;
        viewGroup.startViewTransition(view);
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            dVar = this;
            animatorSet.addListener(new uq8(viewGroup, view, z, f0Var, dVar));
        } else {
            dVar = this;
        }
        AnimatorSet animatorSet2 = dVar.d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
