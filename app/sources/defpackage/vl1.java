package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.AbsSeekBar;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vl1 extends lng {
    public final ul1 g;
    public Drawable h;
    public ColorStateList i;
    public PorterDuff.Mode j;
    public boolean k;
    public boolean l;

    public vl1(ul1 ul1Var) {
        super((AbsSeekBar) ul1Var);
        this.i = null;
        this.j = null;
        this.k = false;
        this.l = false;
        this.g = ul1Var;
    }

    public final void H() {
        Drawable drawable = this.h;
        if (drawable != null) {
            if (this.k || this.l) {
                Drawable drawableMutate = drawable.mutate();
                this.h = drawableMutate;
                if (this.k) {
                    drawableMutate.setTintList(this.i);
                }
                if (this.l) {
                    this.h.setTintMode(this.j);
                }
                if (this.h.isStateful()) {
                    this.h.setState(this.g.getDrawableState());
                }
            }
        }
    }

    public final void I(Canvas canvas) {
        if (this.h != null) {
            ul1 ul1Var = this.g;
            int max = ul1Var.getMax();
            if (max > 1) {
                int intrinsicWidth = this.h.getIntrinsicWidth();
                int intrinsicHeight = this.h.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.h.setBounds(-i, -i2, i, i2);
                float width = ((ul1Var.getWidth() - ul1Var.getPaddingLeft()) - ul1Var.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(ul1Var.getPaddingLeft(), ul1Var.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.h.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // defpackage.lng
    public final void z(AttributeSet attributeSet, int i) {
        super.z(attributeSet, R.attr.seekBarStyle);
        ul1 ul1Var = this.g;
        Context context = ul1Var.getContext();
        int[] iArr = kwr.g;
        c9j c9jVarQ = c9j.q(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) c9jVarQ.d;
        tj20.n(ul1Var, ul1Var.getContext(), iArr, attributeSet, (TypedArray) c9jVarQ.d, R.attr.seekBarStyle, 0);
        Drawable drawableO = c9jVarQ.o(0);
        if (drawableO != null) {
            ul1Var.setThumb(drawableO);
        }
        Drawable drawableM = c9jVarQ.m(1);
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.h = drawableM;
        if (drawableM != null) {
            drawableM.setCallback(ul1Var);
            drawableM.setLayoutDirection(ul1Var.getLayoutDirection());
            if (drawableM.isStateful()) {
                drawableM.setState(ul1Var.getDrawableState());
            }
            H();
        }
        ul1Var.invalidate();
        if (typedArray.hasValue(3)) {
            this.j = ps9.c(typedArray.getInt(3, -1), this.j);
            this.l = true;
        }
        if (typedArray.hasValue(2)) {
            this.i = c9jVarQ.l(2);
            this.k = true;
        }
        c9jVarQ.u();
        H();
    }
}
