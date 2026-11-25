package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gk1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((bmk) obj).l(fFloatValue);
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                Drawable drawable = appBarLayout.s;
                if (drawable instanceof bmk) {
                    ((bmk) drawable).l(fFloatValue);
                }
                Iterator it = appBarLayout.q.iterator();
                if (it.hasNext()) {
                    throw u.e(it);
                }
                return;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm4 vm4Var = (vm4) obj2;
                um4 um4Var = (um4) obj;
                vm4.d(fFloatValue2, um4Var);
                vm4Var.a(fFloatValue2, um4Var, false);
                vm4Var.invalidateSelf();
                return;
        }
    }
}
