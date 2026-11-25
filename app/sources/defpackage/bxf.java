package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bxf extends fp20 {
    public static final DecelerateInterpolator K = new DecelerateInterpolator();
    public static final AccelerateInterpolator L = new AccelerateInterpolator();
    public static final kiw M = new kiw();
    public liw I = M;
    public final /* synthetic */ Function0 J;

    public bxf(Function0 function0) {
        this.J = function0;
        this.w = new evg();
    }

    @Override // defpackage.fp20
    public final Animator R(ViewGroup viewGroup, fq00 fq00Var, int i, fq00 fq00Var2, int i2) {
        this.J.invoke();
        return super.R(viewGroup, fq00Var, i, fq00Var2, i2);
    }

    @Override // defpackage.fp20
    public final ObjectAnimator S(ViewGroup viewGroup, View view, fq00 fq00Var, fq00 fq00Var2) {
        if (fq00Var2 == null) {
            return null;
        }
        int[] iArr = (int[]) fq00Var2.a.get("android:slide:screenPosition");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        return c8j.H(view, fq00Var2, iArr[0], iArr[1], this.I.a(view, viewGroup), this.I.b(view, viewGroup), translationX, translationY, K, this);
    }

    @Override // defpackage.fp20
    public final ObjectAnimator T(ViewGroup viewGroup, View view, fq00 fq00Var, fq00 fq00Var2) {
        if (fq00Var == null) {
            return null;
        }
        int[] iArr = (int[]) fq00Var.a.get("android:slide:screenPosition");
        return c8j.H(view, fq00Var, iArr[0], iArr[1], view.getTranslationX(), view.getTranslationY(), this.I.a(view, viewGroup), this.I.b(view, viewGroup), L, this);
    }

    @Override // defpackage.fp20, defpackage.lp00
    public final void d(fq00 fq00Var) {
        fp20.P(fq00Var);
        int[] iArr = new int[2];
        fq00Var.b.getLocationOnScreen(iArr);
        fq00Var.a.put("android:slide:screenPosition", iArr);
    }

    @Override // defpackage.lp00
    public final void g(fq00 fq00Var) {
        fp20.P(fq00Var);
        int[] iArr = new int[2];
        fq00Var.b.getLocationOnScreen(iArr);
        fq00Var.a.put("android:slide:screenPosition", iArr);
    }

    @Override // defpackage.lp00
    public final long n() {
        return wu9.f(HomepageActivity.N1);
    }

    @Override // defpackage.lp00
    public final long r() {
        return 0L;
    }

    @Override // defpackage.lp00
    public final boolean v() {
        return true;
    }
}
