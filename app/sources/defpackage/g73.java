package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g73 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ m73 c;

    public /* synthetic */ g73(m73 m73Var, byte b) {
        this.b = b;
        this.c = m73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        byte b = this.b;
        m73 m73Var = this.c;
        switch (b) {
            case 0:
                l73 l73Var = m73Var.c;
                if (l73Var != null && (context = m73Var.b) != null) {
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                    int i = displayMetrics.heightPixels;
                    int[] iArr = new int[2];
                    l73Var.getLocationOnScreen(iArr);
                    int height = (i - (l73Var.getHeight() + iArr[1])) + ((int) l73Var.getTranslationY());
                    if (height < m73Var.k) {
                        ViewGroup.LayoutParams layoutParams = l73Var.getLayoutParams();
                        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                            Log.w(m73.s, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                        } else {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.bottomMargin = (m73Var.k - height) + marginLayoutParams.bottomMargin;
                            l73Var.requestLayout();
                        }
                        break;
                    }
                }
                break;
            case 1:
                m73Var.h(3);
                break;
            default:
                l73 l73Var2 = m73Var.c;
                if (l73Var2 != null) {
                    if (l73Var2.getParent() != null) {
                        l73Var2.setVisibility(0);
                    }
                    if (l73Var2.getAnimationMode() != 1) {
                        int height2 = l73Var2.getHeight();
                        ViewGroup.LayoutParams layoutParams2 = l73Var2.getLayoutParams();
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            height2 += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        }
                        l73Var2.setTranslationY(height2);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setIntValues(height2, 0);
                        valueAnimator.setInterpolator(ve1.b);
                        valueAnimator.setDuration(250L);
                        valueAnimator.addListener(new e73(m73Var, (byte) 0));
                        valueAnimator.addUpdateListener(new d73(m73Var, height2));
                        valueAnimator.start();
                    } else {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setInterpolator(ve1.a);
                        valueAnimatorOfFloat.addUpdateListener(new d73(m73Var, (byte) 0));
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(ve1.d);
                        valueAnimatorOfFloat2.addUpdateListener(new d73(m73Var, (byte) 1));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        animatorSet.setDuration(150L);
                        animatorSet.addListener(new e73(m73Var, (byte) 1));
                        animatorSet.start();
                    }
                    break;
                }
                break;
        }
    }
}
