package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.alltrails.seemoreview.ExpandableTextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class or8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ or8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pr8 pr8Var = (pr8) obj;
                pr8Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pr8Var.invalidate(pr8Var.b);
                break;
            case 1:
                ExpandableTextView expandableTextView = (ExpandableTextView) obj;
                int i = ExpandableTextView.o;
                valueAnimator.getClass();
                ViewGroup.LayoutParams layoutParams = expandableTextView.getLayoutParams();
                ViewGroup.LayoutParams layoutParams2 = expandableTextView.getLayoutParams();
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                layoutParams2.height = ((Integer) animatedValue).intValue();
                expandableTextView.setLayoutParams(layoutParams);
                break;
            case 2:
                View view = (View) obj;
                valueAnimator.getClass();
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                animatedValue2.getClass();
                int iIntValue = ((Integer) animatedValue2).intValue();
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                layoutParams3.getClass();
                layoutParams3.height = iIntValue;
                view.setLayoutParams(layoutParams3);
                break;
            case 3:
                valueAnimator.getClass();
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                animatedValue3.getClass();
                ((uhl) obj).setValue(Double.valueOf(((Float) animatedValue3).floatValue()));
                break;
            default:
                chj.D("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ((kxu) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
