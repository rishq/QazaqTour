package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class f53 {
    public final Context a;
    public final ExtendedFloatingActionButton b;
    public final ArrayList c = new ArrayList();
    public final s0f d;
    public sbl e;
    public sbl f;

    public f53(ExtendedFloatingActionButton extendedFloatingActionButton, s0f s0fVar) {
        this.b = extendedFloatingActionButton;
        this.a = extendedFloatingActionButton.getContext();
        this.d = s0fVar;
    }

    public AnimatorSet a() {
        sbl sblVarB = this.f;
        if (sblVarB == null) {
            sblVarB = this.e;
            if (sblVarB == null) {
                sblVarB = sbl.b(c(), this.a);
                this.e = sblVarB;
            }
            sblVarB.getClass();
        }
        return b(sblVarB);
    }

    public final AnimatorSet b(sbl sblVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = sblVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.b;
        if (zG) {
            arrayList.add(sblVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (sblVar.g("scale")) {
            arrayList.add(sblVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(sblVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (sblVar.g("width")) {
            arrayList.add(sblVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.G));
        }
        if (sblVar.g("height")) {
            arrayList.add(sblVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.H));
        }
        if (sblVar.g("paddingStart")) {
            arrayList.add(sblVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.I));
        }
        if (sblVar.g("paddingEnd")) {
            arrayList.add(sblVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.J));
        }
        if (sblVar.g("labelOpacity")) {
            arrayList.add(sblVar.d("labelOpacity", extendedFloatingActionButton, new e53(this)));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        c5q.H(animatorSet, arrayList);
        return animatorSet;
    }

    public int c() {
        return R.animator.mtrl_extended_fab_hide_motion_spec;
    }

    public void d() {
        this.d.c = null;
    }

    public abstract void e();

    public abstract void f(Animator animator);

    public abstract void g();

    public abstract boolean h();
}
