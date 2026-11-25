package defpackage;

import android.animation.ValueAnimator;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d73 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m73 b;

    public d73(m73 m73Var, int i) {
        this.a = (byte) 2;
        this.b = m73Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        m73 m73Var = this.b;
        switch (b) {
            case 0:
                m73Var.c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l73 l73Var = m73Var.c;
                l73Var.setScaleX(fFloatValue);
                l73Var.setScaleY(fFloatValue);
                break;
            case 2:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Handler handler = m73.q;
                m73Var.c.setTranslationY(iIntValue);
                break;
            default:
                int iIntValue2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Handler handler2 = m73.q;
                m73Var.c.setTranslationY(iIntValue2);
                break;
        }
    }

    public /* synthetic */ d73(m73 m73Var, byte b) {
        this.a = b;
        this.b = m73Var;
    }
}
