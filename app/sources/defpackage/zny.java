package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zny extends lp00 {
    @Override // defpackage.lp00
    public final void d(fq00 fq00Var) {
        View view = fq00Var.b;
        if (view instanceof TextView) {
            fq00Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // defpackage.lp00
    public final void g(fq00 fq00Var) {
        View view = fq00Var.b;
        if (view instanceof TextView) {
            fq00Var.a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // defpackage.lp00
    public final Animator k(ViewGroup viewGroup, fq00 fq00Var, fq00 fq00Var2) {
        if (fq00Var == null || fq00Var2 == null || !(fq00Var.b instanceof TextView)) {
            return null;
        }
        View view = fq00Var2.b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = fq00Var.a;
        HashMap map2 = fq00Var2.a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new hr4(textView, (byte) 8));
        return valueAnimatorOfFloat;
    }
}
