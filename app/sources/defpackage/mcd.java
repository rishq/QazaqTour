package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mcd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;
    public final /* synthetic */ Matrix h;
    public final /* synthetic */ qcd i;

    public mcd(qcd qcdVar, float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
        this.i = qcdVar;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        qcd qcdVar = this.i;
        FloatingActionButton floatingActionButton = qcdVar.r;
        floatingActionButton.setAlpha(ve1.b(this.a, this.b, 0.0f, 0.2f, fFloatValue));
        float f = this.c;
        float f2 = this.d;
        floatingActionButton.setScaleX(ve1.a(f, f2, fFloatValue));
        floatingActionButton.setScaleY(ve1.a(this.e, f2, fFloatValue));
        float f3 = this.f;
        float f4 = this.g;
        qcdVar.o = ve1.a(f3, f4, fFloatValue);
        float fA = ve1.a(f3, f4, fFloatValue);
        Matrix matrix = this.h;
        qcdVar.a(fA, matrix);
        floatingActionButton.setImageMatrix(matrix);
    }
}
