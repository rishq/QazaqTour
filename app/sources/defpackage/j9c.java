package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j9c extends fp20 {
    /* JADX WARN: Multi-variable type inference failed */
    public j9c(int i) {
        this.G = i;
    }

    public static float V(fq00 fq00Var, float f) {
        Float f2;
        return (fq00Var == null || (f2 = (Float) fq00Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // defpackage.fp20
    public final ObjectAnimator S(ViewGroup viewGroup, View view, fq00 fq00Var, fq00 fq00Var2) {
        tn20.b();
        return U(view, V(fq00Var, 0.0f), 1.0f);
    }

    @Override // defpackage.fp20
    public final ObjectAnimator T(ViewGroup viewGroup, View view, fq00 fq00Var, fq00 fq00Var2) {
        tn20.b();
        ObjectAnimator objectAnimatorU = U(view, V(fq00Var, 1.0f), 0.0f);
        if (objectAnimatorU == null) {
            tn20.d(view, V(fq00Var2, 1.0f));
        }
        return objectAnimatorU;
    }

    public final ObjectAnimator U(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        tn20.d(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, tn20.b, f2);
        i9c i9cVar = new i9c(view);
        objectAnimatorOfFloat.addListener(i9cVar);
        p().a(i9cVar);
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.lp00
    public final void g(fq00 fq00Var) {
        fp20.P(fq00Var);
        View view = fq00Var.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(tn20.a(view)) : Float.valueOf(0.0f);
        }
        fq00Var.a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // defpackage.lp00
    public final boolean v() {
        return true;
    }
}
