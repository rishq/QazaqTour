package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import com.qazaqtour.qazaqtour.R;
import com.userleap.internal.ui.SprigNestedScrollView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xk30 extends unh implements Function0 {
    public final /* synthetic */ Double h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk30(int i, Double d) {
        super(0);
        this.h = d;
        this.i = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ai3 ai3Var;
        Window window;
        View viewFindViewById;
        SprigNestedScrollView sprigNestedScrollView;
        oi30 oi30Var = zk30.q;
        if (oi30Var != null) {
            double dDoubleValue = this.h.doubleValue();
            zk30.b.getClass();
            String str = (String) zk30.r.get(Integer.valueOf(this.i));
            Activity activityH = oi30Var.h();
            if (activityH != null) {
                int iCeil = (int) Math.ceil(((double) activityH.getResources().getDisplayMetrics().density) * dDoubleValue);
                int iCeil2 = (int) Math.ceil(dDoubleValue);
                Activity activityH2 = oi30Var.h();
                if (activityH2 != null && (ai3Var = oi30Var.c) != null && (window = ai3Var.getWindow()) != null && (viewFindViewById = window.findViewById(R.id.design_bottom_sheet)) != null) {
                    DisplayMetrics displayMetrics = activityH2.getResources().getDisplayMetrics();
                    int iE = (int) ((k.m(activityH2) ? k.e(activityH2) : displayMetrics.heightPixels - oi30Var.g()) * (k.m(activityH2) ? 1.0f : 0.95f));
                    final SprigNestedScrollView sprigNestedScrollView2 = oi30Var.f;
                    final byte b = 1;
                    ViewGroup.LayoutParams layoutParams = null;
                    if (sprigNestedScrollView2 != null) {
                        if (iCeil > iE) {
                            iCeil = iE;
                        }
                        Object[] objArr = 0;
                        if (Intrinsics.f(str, "conversational")) {
                            sprigNestedScrollView2.setMaxHeight(iE);
                            sprigNestedScrollView2.setFixedHeight(null);
                            sprigNestedScrollView2.setBackgroundColor(zk30.q(activityH2) ? -16777216 : -1);
                            sprigNestedScrollView2.requestLayout();
                            int iCeil3 = (int) Math.ceil(iE / displayMetrics.density);
                            int i = oi30Var.r;
                            if (i > 0) {
                                int i2 = iCeil2 - i;
                                if (i2 < 0) {
                                    i2 = 0;
                                }
                                int i3 = iCeil3 - i2;
                                int i4 = i3 >= 0 ? i3 : 0;
                                oi30Var.r = i4;
                                oi30.d(Integer.valueOf(iCeil3));
                                zk30.u().c(i4);
                            } else {
                                oi30.d(Integer.valueOf(iCeil2));
                            }
                        } else {
                            zh30 zh30Var = new zh30(oi30Var, iCeil2);
                            int i5 = SprigNestedScrollView.K;
                            ValueAnimator valueAnimator = sprigNestedScrollView2.J;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            int height = sprigNestedScrollView2.getHeight();
                            Integer numValueOf = Integer.valueOf(height);
                            if (height <= 0) {
                                numValueOf = null;
                            }
                            int iIntValue = numValueOf != null ? numValueOf.intValue() : iCeil;
                            if (Math.abs(iIntValue - iCeil) < 8) {
                                sprigNestedScrollView2.I = Integer.valueOf(iCeil);
                                sprigNestedScrollView2.H = iCeil;
                                sprigNestedScrollView2.requestLayout();
                                zh30Var.invoke();
                            } else if (iCeil < iIntValue) {
                                els elsVar = new els();
                                elsVar.b = zh30Var;
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iIntValue, iCeil);
                                valueAnimatorOfInt.setDuration(200L);
                                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator(1.5f));
                                final Object[] objArr2 = objArr == true ? 1 : 0;
                                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fzw
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = objArr2;
                                        SprigNestedScrollView sprigNestedScrollView3 = sprigNestedScrollView2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = SprigNestedScrollView.K;
                                                sprigNestedScrollView3.getClass();
                                                valueAnimator2.getClass();
                                                Object animatedValue = valueAnimator2.getAnimatedValue();
                                                animatedValue.getClass();
                                                sprigNestedScrollView3.I = (Integer) animatedValue;
                                                sprigNestedScrollView3.requestLayout();
                                                break;
                                            default:
                                                int i7 = SprigNestedScrollView.K;
                                                sprigNestedScrollView3.getClass();
                                                valueAnimator2.getClass();
                                                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                                                animatedValue2.getClass();
                                                sprigNestedScrollView3.I = (Integer) animatedValue2;
                                                sprigNestedScrollView3.requestLayout();
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfInt.addListener(new gzw(elsVar, sprigNestedScrollView2, iCeil, (byte) 0));
                                valueAnimatorOfInt.start();
                                sprigNestedScrollView2.J = valueAnimatorOfInt;
                            } else if (iIntValue == iCeil) {
                                sprigNestedScrollView2.I = null;
                                sprigNestedScrollView2.H = iCeil;
                                sprigNestedScrollView2.requestLayout();
                                zh30Var.invoke();
                            } else {
                                els elsVar2 = new els();
                                elsVar2.b = zh30Var;
                                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iIntValue, iCeil);
                                valueAnimatorOfInt2.setDuration(300L);
                                valueAnimatorOfInt2.setInterpolator(new DecelerateInterpolator(1.5f));
                                valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fzw
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                        byte b2 = b;
                                        SprigNestedScrollView sprigNestedScrollView3 = sprigNestedScrollView2;
                                        switch (b2) {
                                            case 0:
                                                int i6 = SprigNestedScrollView.K;
                                                sprigNestedScrollView3.getClass();
                                                valueAnimator2.getClass();
                                                Object animatedValue = valueAnimator2.getAnimatedValue();
                                                animatedValue.getClass();
                                                sprigNestedScrollView3.I = (Integer) animatedValue;
                                                sprigNestedScrollView3.requestLayout();
                                                break;
                                            default:
                                                int i7 = SprigNestedScrollView.K;
                                                sprigNestedScrollView3.getClass();
                                                valueAnimator2.getClass();
                                                Object animatedValue2 = valueAnimator2.getAnimatedValue();
                                                animatedValue2.getClass();
                                                sprigNestedScrollView3.I = (Integer) animatedValue2;
                                                sprigNestedScrollView3.requestLayout();
                                                break;
                                        }
                                    }
                                });
                                valueAnimatorOfInt2.addListener(new gzw(elsVar2, sprigNestedScrollView2, iCeil, (byte) 1));
                                valueAnimatorOfInt2.start();
                                sprigNestedScrollView2.J = valueAnimatorOfInt2;
                            }
                        }
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = -2;
                        layoutParams = layoutParams2;
                    }
                    viewFindViewById.setLayoutParams(layoutParams);
                    viewFindViewById.requestLayout();
                    View view = oi30Var.e;
                    if (view != null) {
                        view.requestLayout();
                    }
                    if (Intrinsics.f(str, "conversational") && (sprigNestedScrollView = oi30Var.f) != null) {
                        sprigNestedScrollView.postDelayed(new lh30(oi30Var, (byte) 1), 1000L);
                    }
                }
            }
        }
        return Unit.a;
    }
}
