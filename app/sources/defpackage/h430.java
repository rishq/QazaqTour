package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h430 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ o430 a;
    public final /* synthetic */ i530 b;
    public final /* synthetic */ i530 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public h430(o430 o430Var, i530 i530Var, i530 i530Var2, int i, View view) {
        this.a = o430Var;
        this.b = i530Var;
        this.c = i530Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        w430 q430Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        o430 o430Var = this.a;
        n430 n430Var = o430Var.a;
        n430Var.e(animatedFraction);
        float fC = n430Var.c();
        PathInterpolator pathInterpolator = j430.e;
        int i = Build.VERSION.SDK_INT;
        i530 i530Var = this.b;
        if (i >= 36) {
            q430Var = new v430(i530Var);
        } else if (i >= 35) {
            q430Var = new u430(i530Var);
        } else if (i >= 34) {
            q430Var = new t430(i530Var);
        } else if (i >= 31) {
            q430Var = new s430(i530Var);
        } else if (i >= 30) {
            q430Var = new r430(i530Var);
        } else {
            q430Var = i >= 29 ? new q430(i530Var) : new p430(i530Var);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            f530 f530Var = i530Var.a;
            if (i3 == 0) {
                q430Var.d(i2, f530Var.i(i2));
            } else {
                zng zngVarI = f530Var.i(i2);
                zng zngVarI2 = this.c.a.i(i2);
                float f = 1.0f - fC;
                q430Var.d(i2, i530.e(zngVarI, (int) (((double) ((zngVarI.a - zngVarI2.a) * f)) + 0.5d), (int) (((double) ((zngVarI.b - zngVarI2.b) * f)) + 0.5d), (int) (((double) ((zngVarI.c - zngVarI2.c) * f)) + 0.5d), (int) (((double) ((zngVarI.d - zngVarI2.d) * f)) + 0.5d)));
            }
        }
        j430.h(this.e, q430Var.b(), Collections.singletonList(o430Var));
    }
}
