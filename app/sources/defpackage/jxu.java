package defpackage;

import android.animation.ValueAnimator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jxu implements cbg {
    public float a;
    public ValueAnimator b;
    public final /* synthetic */ kxu c;

    public jxu(kxu kxuVar) {
        this.c = kxuVar;
    }

    @Override // defpackage.cbg
    public final void a(long j, qz3 qz3Var) {
        chj.D("ScreenFlashView", "ScreenFlash#apply");
        kxu kxuVar = this.c;
        this.a = kxuVar.getBrightness();
        kxuVar.setBrightness(1.0f);
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Objects.requireNonNull(qz3Var);
        vke vkeVar = new vke(qz3Var, (byte) 23);
        chj.D("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(kxuVar.getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new or8(kxuVar, (byte) 4));
        valueAnimatorOfFloat.addListener(new rjd(vkeVar, (byte) 5));
        valueAnimatorOfFloat.start();
        this.b = valueAnimatorOfFloat;
    }

    @Override // defpackage.cbg
    public final void clear() {
        chj.D("ScreenFlashView", "ScreenFlash#clear");
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b = null;
        }
        kxu kxuVar = this.c;
        kxuVar.setAlpha(0.0f);
        kxuVar.setBrightness(this.a);
    }
}
