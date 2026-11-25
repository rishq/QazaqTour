package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qcd {
    public swv a;
    public rcd b;
    public RippleDrawable c;
    public og3 d;
    public RippleDrawable e;
    public boolean f;
    public float h;
    public float i;
    public float j;
    public int k;
    public Animator l;
    public sbl m;
    public sbl n;
    public int p;
    public final FloatingActionButton r;
    public final pxm s;
    public static final kbc x = ve1.c;
    public static final int[] y = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] z = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] A = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] B = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] C = {R.attr.state_enabled};
    public static final int[] D = new int[0];
    public boolean g = true;
    public float o = 1.0f;
    public byte q = 0;
    public final Rect t = new Rect();
    public final RectF u = new RectF();
    public final RectF v = new RectF();
    public final Matrix w = new Matrix();

    public qcd(FloatingActionButton floatingActionButton, pxm pxmVar) {
        byte b = 0;
        this.r = floatingActionButton;
        this.s = pxmVar;
        zxm zxmVar = new zxm((byte) 22);
        scd scdVar = (scd) this;
        zxmVar.a(d(new ocd(scdVar, (byte) 1)));
        zxmVar.a(d(new ocd(scdVar, b)));
        zxmVar.a(d(new ocd(scdVar, b)));
        zxmVar.a(d(new ocd(scdVar, b)));
        zxmVar.a(d(new ocd(scdVar, (byte) 2)));
        zxmVar.a(d(new ncd(scdVar)));
        floatingActionButton.getRotation();
    }

    public static ValueAnimator d(pcd pcdVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(x);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(pcdVar);
        valueAnimator.addUpdateListener(pcdVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.r.getDrawable();
        if (drawable == null || this.p == 0) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        RectF rectF = this.u;
        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        float f2 = this.p;
        RectF rectF2 = this.v;
        rectF2.set(0.0f, 0.0f, f2, f2);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f3 = this.p / 2.0f;
        matrix.postScale(f, f, f3, f3);
    }

    public final AnimatorSet b(sbl sblVar, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.r;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        sblVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f2);
        sblVar.f("scale").a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f2);
        sblVar.f("scale").a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.w;
        a(f3, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new e53(), new lcd(this), new Matrix(matrix));
        sblVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        c5q.H(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f, float f2, float f3) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.r;
        valueAnimatorOfFloat.addUpdateListener(new mcd(this, floatingActionButton.getAlpha(), f, floatingActionButton.getScaleX(), f2, floatingActionButton.getScaleY(), this.o, f3, new Matrix(this.w)));
        arrayList.add(valueAnimatorOfFloat);
        c5q.H(animatorSet, arrayList);
        Context context = floatingActionButton.getContext();
        int integer = floatingActionButton.getContext().getResources().getInteger(com.alltrails.alltrails.R.integer.material_motion_duration_long_1);
        TypedValue typedValueV0 = bb20.v0(com.alltrails.alltrails.R.attr.motionDurationLong1, context);
        if (typedValueV0 != null && typedValueV0.type == 16) {
            integer = typedValueV0.data;
        }
        animatorSet.setDuration(integer);
        animatorSet.setInterpolator(hzg.S(floatingActionButton.getContext(), ve1.b));
        return animatorSet;
    }

    public abstract void e(float f, float f2, float f3);

    public final void g(swv swvVar) {
        this.a = swvVar;
        rcd rcdVar = this.b;
        if (rcdVar != null) {
            rcdVar.setShapeAppearanceModel(swvVar);
        }
        Drawable.Callback callback = this.c;
        if (callback instanceof uxv) {
            ((uxv) callback).setShapeAppearanceModel(swvVar);
        }
        og3 og3Var = this.d;
        if (og3Var != null) {
            og3Var.o = swvVar;
            og3Var.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005d  */
    public final void h() {
        scd scdVar = (scd) this;
        pxm pxmVar = scdVar.s;
        boolean z2 = ((FloatingActionButton) pxmVar.b).l;
        boolean z3 = scdVar.f;
        Rect rect = this.t;
        FloatingActionButton floatingActionButton = scdVar.r;
        if (z2) {
            int sizeDimension = z3 ? (scdVar.k - floatingActionButton.getSizeDimension()) / 2 : 0;
            float elevation = scdVar.g ? floatingActionButton.getElevation() + scdVar.j : 0.0f;
            int iMax = Math.max(sizeDimension, (int) Math.ceil(elevation));
            int iMax2 = Math.max(sizeDimension, (int) Math.ceil(elevation * 1.5f));
            rect.set(iMax, iMax2, iMax, iMax2);
        } else if (z3) {
            int sizeDimension2 = floatingActionButton.getSizeDimension();
            int i = scdVar.k;
            if (sizeDimension2 >= i) {
                rect.set(0, 0, 0, 0);
            } else {
                int sizeDimension3 = (i - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension3, sizeDimension3, sizeDimension3, sizeDimension3);
            }
        } else {
            rect.set(0, 0, 0, 0);
        }
        oo3.C(this.e, "Didn't initialize content background");
        boolean z4 = ((FloatingActionButton) pxmVar.b).l;
        pxm pxmVar2 = this.s;
        if (z4 || (scdVar.f && floatingActionButton.getSizeDimension() < scdVar.k)) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            RippleDrawable rippleDrawable = this.e;
            if (rippleDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(rippleDrawable);
            } else {
                pxmVar2.getClass();
            }
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int i4 = rect.right;
        int i5 = rect.bottom;
        FloatingActionButton floatingActionButton2 = (FloatingActionButton) pxmVar2.b;
        floatingActionButton2.m.set(i2, i3, i4, i5);
        int i6 = floatingActionButton2.j;
        floatingActionButton2.setPadding(i2 + i6, i3 + i6, i4 + i6, i5 + i6);
    }

    public final void f() {
    }
}
