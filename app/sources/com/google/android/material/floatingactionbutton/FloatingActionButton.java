package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.stateful.ExtendableSavedState;
import defpackage.an5;
import defpackage.cm6;
import defpackage.dm6;
import defpackage.ga20;
import defpackage.gm6;
import defpackage.gp20;
import defpackage.isg;
import defpackage.j740;
import defpackage.k530;
import defpackage.k7c;
import defpackage.kcd;
import defpackage.ll1;
import defpackage.m49;
import defpackage.og3;
import defpackage.pl1;
import defpackage.pxm;
import defpackage.qcd;
import defpackage.qfu;
import defpackage.r3b;
import defpackage.rcd;
import defpackage.sbl;
import defpackage.scd;
import defpackage.swv;
import defpackage.tj20;
import defpackage.uq50;
import defpackage.uvr;
import defpackage.uxv;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class FloatingActionButton extends gp20 implements r3b, uxv, cm6 {
    public ColorStateList c;
    public PorterDuff.Mode d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public ColorStateList g;
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public final Rect m;
    public final Rect n;
    public final pl1 o;
    public final an5 p;
    public scd q;

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        Drawable layerDrawable;
        super(j740.f0(context, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton), attributeSet, R.attr.floatingActionButtonStyle);
        this.b = getVisibility();
        this.m = new Rect();
        this.n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayO = isg.O(context2, attributeSet, uvr.n, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.c = j740.A(context2, typedArrayO, 1);
        this.d = ga20.i(typedArrayO.getInt(2, -1), null);
        this.g = j740.A(context2, typedArrayO, 12);
        this.h = typedArrayO.getInt(7, -1);
        this.i = typedArrayO.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayO.getDimensionPixelSize(3, 0);
        float dimension = typedArrayO.getDimension(4, 0.0f);
        float dimension2 = typedArrayO.getDimension(9, 0.0f);
        float dimension3 = typedArrayO.getDimension(11, 0.0f);
        this.l = typedArrayO.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayO.getDimensionPixelSize(10, 0));
        sbl sblVarA = sbl.a(context2, typedArrayO, 15);
        sbl sblVarA2 = sbl.a(context2, typedArrayO, 8);
        swv swvVarA = swv.d(context2, attributeSet, R.attr.floatingActionButtonStyle, R.style.Widget_Design_FloatingActionButton, swv.m).a();
        boolean z = typedArrayO.getBoolean(5, false);
        setEnabled(typedArrayO.getBoolean(0, true));
        typedArrayO.recycle();
        pl1 pl1Var = new pl1(this);
        this.o = pl1Var;
        pl1Var.f(attributeSet, R.attr.floatingActionButtonStyle);
        an5 an5Var = new an5();
        an5Var.a = false;
        an5Var.b = 0;
        an5Var.c = this;
        this.p = an5Var;
        getImpl().g(swvVarA);
        qcd impl = getImpl();
        ColorStateList colorStateList = this.c;
        PorterDuff.Mode mode = this.d;
        ColorStateList colorStateList2 = this.g;
        scd scdVar = (scd) impl;
        FloatingActionButton floatingActionButton = scdVar.r;
        swv swvVar = scdVar.a;
        swvVar.getClass();
        rcd rcdVar = new rcd(swvVar);
        scdVar.b = rcdVar;
        rcdVar.setTintList(colorStateList);
        if (mode != null) {
            scdVar.b.setTintMode(mode);
        }
        scdVar.b.j(floatingActionButton.getContext());
        if (dimensionPixelSize > 0) {
            Context context3 = floatingActionButton.getContext();
            swv swvVar2 = scdVar.a;
            swvVar2.getClass();
            og3 og3Var = new og3(swvVar2);
            int color = context3.getColor(R.color.design_fab_stroke_top_outer_color);
            int color2 = context3.getColor(R.color.design_fab_stroke_top_inner_color);
            int color3 = context3.getColor(R.color.design_fab_stroke_end_inner_color);
            int color4 = context3.getColor(R.color.design_fab_stroke_end_outer_color);
            og3Var.i = color;
            og3Var.j = color2;
            og3Var.k = color3;
            og3Var.l = color4;
            float f = dimensionPixelSize;
            if (og3Var.h != f) {
                og3Var.h = f;
                og3Var.b.setStrokeWidth(f * 1.3333f);
                og3Var.n = true;
                og3Var.invalidateSelf();
            }
            if (colorStateList != null) {
                og3Var.m = colorStateList.getColorForState(og3Var.getState(), og3Var.m);
            }
            og3Var.p = colorStateList;
            og3Var.n = true;
            og3Var.invalidateSelf();
            scdVar.d = og3Var;
            og3 og3Var2 = scdVar.d;
            og3Var2.getClass();
            rcd rcdVar2 = scdVar.b;
            rcdVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{og3Var2, rcdVar2});
            drawable = null;
        } else {
            drawable = null;
            scdVar.d = null;
            layerDrawable = scdVar.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(j740.T(colorStateList2), layerDrawable, drawable);
        scdVar.c = rippleDrawable;
        scdVar.e = rippleDrawable;
        getImpl().k = dimensionPixelSize2;
        qcd impl2 = getImpl();
        if (impl2.h != dimension) {
            impl2.h = dimension;
            impl2.e(dimension, impl2.i, impl2.j);
        }
        qcd impl3 = getImpl();
        if (impl3.i != dimension2) {
            impl3.i = dimension2;
            impl3.e(impl3.h, dimension2, impl3.j);
        }
        qcd impl4 = getImpl();
        if (impl4.j != dimension3) {
            impl4.j = dimension3;
            impl4.e(impl4.h, impl4.i, dimension3);
        }
        getImpl().m = sblVarA;
        getImpl().n = sblVarA2;
        getImpl().f = z;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private qcd getImpl() {
        scd scdVar = this.q;
        if (scdVar != null) {
            return scdVar;
        }
        scd scdVar2 = new scd(this, new pxm(this));
        this.q = scdVar2;
        return scdVar2;
    }

    public final int c(int i) {
        int i2 = this.i;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return i != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? c(1) : c(0);
    }

    public final void d() {
        e(true);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        qcd impl = getImpl();
        getDrawableState();
        impl.getClass();
    }

    public final void e(boolean z) {
        qcd impl = getImpl();
        FloatingActionButton floatingActionButton = impl.r;
        int visibility = floatingActionButton.getVisibility();
        byte b = impl.q;
        if (visibility == 0) {
            if (b == 1) {
                return;
            }
        } else if (b != 2) {
            return;
        }
        Animator animator = impl.l;
        if (animator != null) {
            animator.cancel();
        }
        FloatingActionButton floatingActionButton2 = impl.r;
        WeakHashMap weakHashMap = tj20.a;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(z ? 8 : 4, z);
            return;
        }
        sbl sblVar = impl.n;
        AnimatorSet animatorSetB = sblVar != null ? impl.b(sblVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f);
        animatorSetB.addListener(new kcd(impl, z));
        animatorSetB.start();
    }

    public final void f() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.e;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(ll1.c(colorForState, mode));
    }

    public final void g(boolean z) {
        qcd impl = getImpl();
        FloatingActionButton floatingActionButton = impl.r;
        Matrix matrix = impl.w;
        FloatingActionButton floatingActionButton2 = impl.r;
        int visibility = floatingActionButton.getVisibility();
        byte b = impl.q;
        if (visibility != 0) {
            if (b == 2) {
                return;
            }
        } else if (b != 1) {
            return;
        }
        Animator animator = impl.l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z2 = impl.m == null;
        WeakHashMap weakHashMap = tj20.a;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(0, z);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.o = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z2 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z2 ? 0.4f : 0.0f);
            float f = z2 ? 0.4f : 0.0f;
            impl.o = f;
            impl.a(f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
        }
        sbl sblVar = impl.m;
        AnimatorSet animatorSetB = sblVar != null ? impl.b(sblVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f);
        animatorSetB.addListener(new k7c(impl, z));
        animatorSetB.start();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.c;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.d;
    }

    @Override // defpackage.cm6
    public dm6 getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return ((scd) getImpl()).r.getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().j;
    }

    public Drawable getContentBackground() {
        return getImpl().e;
    }

    public int getCustomSize() {
        return this.i;
    }

    public int getExpandedComponentIdHint() {
        return this.p.b;
    }

    public sbl getHideMotionSpec() {
        return getImpl().n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.g;
    }

    public swv getShapeAppearanceModel() {
        swv swvVar = getImpl().a;
        swvVar.getClass();
        return swvVar;
    }

    public sbl getShowMotionSpec() {
        return getImpl().m;
    }

    public int getSize() {
        return this.h;
    }

    public int getSizeDimension() {
        return c(this.h);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.e;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f;
    }

    public boolean getUseCompatPadding() {
        return this.l;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().getClass();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qcd impl = getImpl();
        rcd rcdVar = impl.b;
        if (rcdVar != null) {
            uq50.X(impl.r, rcdVar);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().r.getViewTreeObserver();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.j = (sizeDimension - this.k) / 2;
        getImpl().h();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(sizeDimension, size);
        } else if (mode == 0) {
            size = sizeDimension;
        } else if (mode != 1073741824) {
            qfu.e();
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            sizeDimension = Math.min(sizeDimension, size2);
        } else if (mode2 != 0) {
            if (mode2 != 1073741824) {
                qfu.e();
                return;
            }
            sizeDimension = size2;
        }
        int iMin = Math.min(size, sizeDimension);
        Rect rect = this.m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.b);
        Object obj = extendableSavedState.d.get("expandableWidgetHelper");
        obj.getClass();
        Bundle bundle = (Bundle) obj;
        an5 an5Var = this.p;
        an5Var.getClass();
        an5Var.a = bundle.getBoolean("expanded", false);
        an5Var.b = bundle.getInt("expandedComponentIdHint", 0);
        if (an5Var.a) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) an5Var.c;
            ViewParent parent = floatingActionButton.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).f(floatingActionButton);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        an5 an5Var = this.p;
        an5Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", an5Var.a);
        bundle.putInt("expandedComponentIdHint", an5Var.b);
        extendableSavedState.d.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            WeakHashMap weakHashMap = tj20.a;
            if (isLaidOut()) {
                int width = getWidth();
                int height = getHeight();
                Rect rect = this.n;
                rect.set(0, 0, width, height);
                int i = rect.left;
                Rect rect2 = this.m;
                rect.left = i + rect2.left;
                rect.top += rect2.top;
                rect.right -= rect2.right;
                rect.bottom -= rect2.bottom;
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.c != colorStateList) {
            this.c = colorStateList;
            qcd impl = getImpl();
            rcd rcdVar = impl.b;
            if (rcdVar != null) {
                rcdVar.setTintList(colorStateList);
            }
            og3 og3Var = impl.d;
            if (og3Var != null) {
                if (colorStateList != null) {
                    og3Var.m = colorStateList.getColorForState(og3Var.getState(), og3Var.m);
                }
                og3Var.p = colorStateList;
                og3Var.n = true;
                og3Var.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.d != mode) {
            this.d = mode;
            rcd rcdVar = getImpl().b;
            if (rcdVar != null) {
                rcdVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        qcd impl = getImpl();
        if (impl.h != f) {
            impl.h = f;
            impl.e(f, impl.i, impl.j);
        }
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        qcd impl = getImpl();
        if (impl.i != f) {
            impl.i = f;
            impl.e(impl.h, f, impl.j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        qcd impl = getImpl();
        if (impl.j != f) {
            impl.j = f;
            impl.e(impl.h, impl.i, f);
        }
    }

    public void setCompatPressedTranslationZResource(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i < 0) {
            k530.l("Custom size must be non-negative");
        } else if (i != this.i) {
            this.i = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        rcd rcdVar = getImpl().b;
        if (rcdVar != null) {
            rcdVar.l(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().f) {
            getImpl().f = z;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        this.p.b = i;
    }

    public void setHideMotionSpec(sbl sblVar) {
        getImpl().n = sblVar;
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(sbl.b(i, getContext()));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            qcd impl = getImpl();
            float f = impl.o;
            impl.o = f;
            Matrix matrix = impl.w;
            impl.a(f, matrix);
            impl.r.setImageMatrix(matrix);
            if (this.e != null) {
                f();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.o.i(i);
        f();
    }

    public void setMaxImageSize(int i) {
        this.k = i;
        qcd impl = getImpl();
        if (impl.p != i) {
            impl.p = i;
            float f = impl.o;
            impl.o = f;
            Matrix matrix = impl.w;
            impl.a(f, matrix);
            impl.r.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.g != colorStateList) {
            this.g = colorStateList;
            qcd impl = getImpl();
            ColorStateList colorStateList2 = this.g;
            RippleDrawable rippleDrawable = ((scd) impl).c;
            if (rippleDrawable != null) {
                rippleDrawable.setColor(j740.T(colorStateList2));
            } else if (rippleDrawable != null) {
                rippleDrawable.setTintList(j740.T(colorStateList2));
            }
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().getClass();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().getClass();
    }

    public void setShadowPaddingEnabled(boolean z) {
        qcd impl = getImpl();
        impl.g = z;
        impl.h();
    }

    @Override // defpackage.uxv
    public void setShapeAppearanceModel(swv swvVar) {
        getImpl().g(swvVar);
    }

    public void setShowMotionSpec(sbl sblVar) {
        getImpl().m = sblVar;
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(sbl.b(i, getContext()));
    }

    public void setSize(int i) {
        this.i = 0;
        if (i != this.h) {
            this.h = i;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.e != colorStateList) {
            this.e = colorStateList;
            f();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f != mode) {
            this.f = mode;
            f();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().f();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().f();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().f();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.l != z) {
            this.l = z;
            ((scd) getImpl()).h();
        }
    }

    @Override // defpackage.gp20, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class BaseBehavior<T extends FloatingActionButton> extends dm6 {
        public Rect a;
        public final boolean b;

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.o);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // defpackage.dm6
        public final boolean a(Rect rect, View view) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // defpackage.dm6
        public final void c(gm6 gm6Var) {
            if (gm6Var.h == 0) {
                gm6Var.h = 80;
            }
        }

        @Override // defpackage.dm6
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                v(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof gm6 ? ((gm6) layoutParams).a instanceof BottomSheetBehavior : false) {
                    w(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // defpackage.dm6
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List listK = coordinatorLayout.k(floatingActionButton);
            int size = listK.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = (View) listK.get(i3);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof gm6 ? ((gm6) layoutParams).a instanceof BottomSheetBehavior : false) && w(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (v(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(floatingActionButton, i);
            Rect rect = floatingActionButton.m;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                gm6 gm6Var = (gm6) floatingActionButton.getLayoutParams();
                int i4 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) gm6Var).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) gm6Var).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) gm6Var).bottomMargin) {
                    i2 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) gm6Var).topMargin) {
                    i2 = -rect.top;
                }
                if (i2 != 0) {
                    WeakHashMap weakHashMap = tj20.a;
                    floatingActionButton.offsetTopAndBottom(i2);
                }
                if (i4 != 0) {
                    WeakHashMap weakHashMap2 = tj20.a;
                    floatingActionButton.offsetLeftAndRight(i4);
                }
            }
            return true;
        }

        public final boolean v(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            gm6 gm6Var = (gm6) floatingActionButton.getLayoutParams();
            if (!this.b || gm6Var.f != appBarLayout.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            Rect rect = this.a;
            if (rect == null) {
                rect = new Rect();
                this.a = rect;
            }
            m49.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.e(false);
                return true;
            }
            floatingActionButton.g(false);
            return true;
        }

        public final boolean w(View view, FloatingActionButton floatingActionButton) {
            gm6 gm6Var = (gm6) floatingActionButton.getLayoutParams();
            if (!this.b || gm6Var.f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((gm6) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.e(false);
                return true;
            }
            floatingActionButton.g(false);
            return true;
        }

        public BaseBehavior() {
            this.b = true;
        }
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }
}
