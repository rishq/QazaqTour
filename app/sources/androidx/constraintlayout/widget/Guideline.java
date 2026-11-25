package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.r76;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public boolean b;

    public Guideline(Context context) {
        super(context);
        this.b = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.b = z;
    }

    public void setGuidelineBegin(int i) {
        r76 r76Var = (r76) getLayoutParams();
        if (this.b && r76Var.a == i) {
            return;
        }
        r76Var.a = i;
        setLayoutParams(r76Var);
    }

    public void setGuidelineEnd(int i) {
        r76 r76Var = (r76) getLayoutParams();
        if (this.b && r76Var.b == i) {
            return;
        }
        r76Var.b = i;
        setLayoutParams(r76Var);
    }

    public void setGuidelinePercent(float f) {
        r76 r76Var = (r76) getLayoutParams();
        if (this.b && r76Var.c == f) {
            return;
        }
        r76Var.c = f;
        setLayoutParams(r76Var);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
