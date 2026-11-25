package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dg4 extends lp00 {
    public static final String[] G = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final zf4 H;
    public static final zf4 I;
    public static final zf4 J;
    public static final zf4 K;
    public static final zf4 L;

    static {
        Class<PointF> cls = PointF.class;
        String str = "topLeft";
        H = new zf4(cls, str, (byte) 0);
        String str2 = "bottomRight";
        I = new zf4(cls, str2, (byte) 1);
        J = new zf4(cls, str2, (byte) 2);
        K = new zf4(cls, str, (byte) 3);
        L = new zf4(cls, "position", (byte) 4);
    }

    public static void P(fq00 fq00Var) {
        View view = fq00Var.b;
        HashMap map = fq00Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // defpackage.lp00
    public final Animator k(ViewGroup viewGroup, fq00 fq00Var, fq00 fq00Var2) {
        int i;
        dg4 dg4Var;
        Animator animatorK;
        if (fq00Var == null) {
            return null;
        }
        HashMap map = fq00Var.a;
        if (fq00Var2 == null) {
            return null;
        }
        HashMap map2 = fq00Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = fq00Var2.b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        tn20.c(view, i2, i4, i6, i8);
        if (i14 != 2) {
            dg4Var = this;
            if (i2 == i3 && i4 == i5) {
                dg4Var.y.getClass();
                animatorK = s7j.K(view, J, dwx.c(i6, i8, i7, i9));
            } else {
                dg4Var.y.getClass();
                animatorK = s7j.K(view, K, dwx.c(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            dg4Var = this;
            dg4Var.y.getClass();
            animatorK = s7j.K(view, L, dwx.c(i2, i4, i3, i5));
        } else {
            dg4Var = this;
            cg4 cg4Var = new cg4(view);
            dg4Var.y.getClass();
            ObjectAnimator objectAnimatorK = s7j.K(cg4Var, H, dwx.c(i2, i4, i3, i5));
            dg4Var.y.getClass();
            ObjectAnimator objectAnimatorK2 = s7j.K(cg4Var, I, dwx.c(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorK, objectAnimatorK2);
            animatorSet.addListener(new ag4(cg4Var));
            animatorK = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            e9j.N(viewGroup4, true);
            dg4Var.p().a(new bg4(viewGroup4));
        }
        return animatorK;
    }

    @Override // defpackage.lp00
    public final String[] s() {
        return G;
    }
}
