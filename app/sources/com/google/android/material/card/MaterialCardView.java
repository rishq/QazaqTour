package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import defpackage.amk;
import defpackage.bb20;
import defpackage.bmk;
import defpackage.cn1;
import defpackage.ilk;
import defpackage.isg;
import defpackage.j740;
import defpackage.klk;
import defpackage.q6s;
import defpackage.swv;
import defpackage.szr;
import defpackage.uq50;
import defpackage.uvr;
import defpackage.uxv;
import defpackage.v0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class MaterialCardView extends CardView implements Checkable, uxv {
    public static final int[] l = {R.attr.state_checkable};
    public static final int[] m = {R.attr.state_checked};
    public static final int[] n = {com.alltrails.alltrails.R.attr.state_dragged};
    public final klk h;
    public final boolean i;
    public boolean j;
    public boolean k;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public MaterialCardView(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, com.alltrails.alltrails.R.attr.materialCardViewStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_CardView), attributeSet, com.alltrails.alltrails.R.attr.materialCardViewStyle);
        this.j = false;
        this.k = false;
        this.i = true;
        TypedArray typedArrayO = isg.O(getContext(), attributeSet, uvr.w, com.alltrails.alltrails.R.attr.materialCardViewStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_CardView, new int[0]);
        klk klkVar = new klk(this, attributeSet);
        this.h = klkVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        bmk bmkVar = klkVar.c;
        bmkVar.m(cardBackgroundColor);
        klkVar.b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        klkVar.i();
        MaterialCardView materialCardView = klkVar.a;
        ColorStateList colorStateListA = j740.A(materialCardView.getContext(), typedArrayO, 11);
        klkVar.n = colorStateListA;
        if (colorStateListA == null) {
            klkVar.n = ColorStateList.valueOf(-1);
        }
        klkVar.h = typedArrayO.getDimensionPixelSize(12, 0);
        boolean z = typedArrayO.getBoolean(0, false);
        klkVar.s = z;
        materialCardView.setLongClickable(z);
        klkVar.l = j740.A(materialCardView.getContext(), typedArrayO, 6);
        klkVar.f(j740.C(materialCardView.getContext(), typedArrayO, 2));
        klkVar.f = typedArrayO.getDimensionPixelSize(5, 0);
        klkVar.e = typedArrayO.getDimensionPixelSize(4, 0);
        klkVar.g = typedArrayO.getInteger(3, 8388661);
        ColorStateList colorStateListA2 = j740.A(materialCardView.getContext(), typedArrayO, 7);
        klkVar.k = colorStateListA2;
        if (colorStateListA2 == null) {
            klkVar.k = ColorStateList.valueOf(bb20.y0(materialCardView, com.alltrails.alltrails.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListA3 = j740.A(materialCardView.getContext(), typedArrayO, 1);
        colorStateListA3 = colorStateListA3 == null ? ColorStateList.valueOf(0) : colorStateListA3;
        bmk bmkVar2 = klkVar.d;
        bmkVar2.m(colorStateListA3);
        RippleDrawable rippleDrawable = klkVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(klkVar.k);
        }
        bmkVar.l(materialCardView.getCardElevation());
        float f = klkVar.h;
        ColorStateList colorStateList = klkVar.n;
        bmkVar2.b.j = f;
        bmkVar2.invalidateSelf();
        amk amkVar = bmkVar2.b;
        if (amkVar.d != colorStateList) {
            amkVar.d = colorStateList;
            bmkVar2.onStateChange(bmkVar2.getState());
        }
        materialCardView.setBackgroundInternal(klkVar.d(bmkVar));
        Drawable drawableC = materialCardView.isClickable() ? klkVar.c() : bmkVar2;
        klkVar.i = drawableC;
        materialCardView.setForeground(klkVar.d(drawableC));
        typedArrayO.recycle();
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.h.c.getBounds());
        return rectF;
    }

    public final void b() {
        klk klkVar = this.h;
        RippleDrawable rippleDrawable = klkVar.o;
        if (rippleDrawable != null) {
            Rect bounds = rippleDrawable.getBounds();
            int i = bounds.bottom;
            klkVar.o.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            klkVar.o.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.h.c.b.c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.h.d.b.c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.h.j;
    }

    public int getCheckedIconGravity() {
        return this.h.g;
    }

    public int getCheckedIconMargin() {
        return this.h.e;
    }

    public int getCheckedIconSize() {
        return this.h.f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.h.l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.h.b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.h.b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.h.b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.h.b.top;
    }

    public float getProgress() {
        return this.h.c.b.i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.h.c.h();
    }

    public ColorStateList getRippleColor() {
        return this.h.k;
    }

    public swv getShapeAppearanceModel() {
        return this.h.m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.h.n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.h.n;
    }

    public int getStrokeWidth() {
        return this.h.h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq50.X(this, this.h.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        klk klkVar = this.h;
        if (klkVar != null && klkVar.s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        if (this.j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m);
        }
        if (this.k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, n);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.j);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        klk klkVar = this.h;
        accessibilityNodeInfo.setCheckable(klkVar != null && klkVar.s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.j);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.h.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.i) {
            klk klkVar = this.h;
            if (!klkVar.r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                klkVar.r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.h.c.m(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        klk klkVar = this.h;
        klkVar.c.l(klkVar.a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        bmk bmkVar = this.h.d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        bmkVar.m(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.h.s = z;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.j != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.h.f(drawable);
    }

    public void setCheckedIconGravity(int i) {
        klk klkVar = this.h;
        if (klkVar.g != i) {
            klkVar.g = i;
            MaterialCardView materialCardView = klkVar.a;
            klkVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i) {
        this.h.e = i;
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.h.e = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconResource(int i) {
        this.h.f(cn1.Q(getContext(), i));
    }

    public void setCheckedIconSize(int i) {
        this.h.f = i;
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.h.f = getResources().getDimensionPixelSize(i);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        klk klkVar = this.h;
        klkVar.l = colorStateList;
        Drawable drawable = klkVar.j;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        klk klkVar = this.h;
        if (klkVar != null) {
            Drawable drawable = klkVar.i;
            MaterialCardView materialCardView = klkVar.a;
            Drawable drawableC = materialCardView.isClickable() ? klkVar.c() : klkVar.d;
            klkVar.i = drawableC;
            if (drawable != drawableC) {
                if (materialCardView.getForeground() instanceof InsetDrawable) {
                    ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
                } else {
                    materialCardView.setForeground(klkVar.d(drawableC));
                }
            }
        }
    }

    public void setDragged(boolean z) {
        if (this.k != z) {
            this.k = z;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.h.j();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        klk klkVar = this.h;
        klkVar.j();
        klkVar.i();
    }

    public void setProgress(float f) {
        klk klkVar = this.h;
        klkVar.c.n(f);
        bmk bmkVar = klkVar.d;
        if (bmkVar != null) {
            bmkVar.n(f);
        }
        bmk bmkVar2 = klkVar.q;
        if (bmkVar2 != null) {
            bmkVar2.n(f);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        klk klkVar = this.h;
        q6s q6sVarG = klkVar.m.g();
        q6sVarG.e = new v0(f);
        q6sVarG.f = new v0(f);
        q6sVarG.g = new v0(f);
        q6sVarG.h = new v0(f);
        klkVar.g(q6sVarG.a());
        klkVar.i.invalidateSelf();
        if (klkVar.h() || (klkVar.a.getPreventCornerOverlap() && !klkVar.c.k())) {
            klkVar.i();
        }
        if (klkVar.h()) {
            klkVar.j();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        klk klkVar = this.h;
        klkVar.k = colorStateList;
        RippleDrawable rippleDrawable = klkVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i) {
        ColorStateList colorStateListV = szr.v(i, getContext());
        klk klkVar = this.h;
        klkVar.k = colorStateListV;
        RippleDrawable rippleDrawable = klkVar.o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListV);
        }
    }

    @Override // defpackage.uxv
    public void setShapeAppearanceModel(swv swvVar) {
        setClipToOutline(swvVar.f(getBoundsAsRectF()));
        this.h.g(swvVar);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        klk klkVar = this.h;
        if (klkVar.n != colorStateList) {
            klkVar.n = colorStateList;
            bmk bmkVar = klkVar.d;
            bmkVar.b.j = klkVar.h;
            bmkVar.invalidateSelf();
            amk amkVar = bmkVar.b;
            if (amkVar.d != colorStateList) {
                amkVar.d = colorStateList;
                bmkVar.onStateChange(bmkVar.getState());
            }
        }
        invalidate();
    }

    public void setStrokeWidth(int i) {
        klk klkVar = this.h;
        if (i != klkVar.h) {
            klkVar.h = i;
            bmk bmkVar = klkVar.d;
            ColorStateList colorStateList = klkVar.n;
            bmkVar.b.j = i;
            bmkVar.invalidateSelf();
            amk amkVar = bmkVar.b;
            if (amkVar.d != colorStateList) {
                amkVar.d = colorStateList;
                bmkVar.onStateChange(bmkVar.getState());
            }
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        klk klkVar = this.h;
        klkVar.j();
        klkVar.i();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        klk klkVar = this.h;
        if (klkVar != null && klkVar.s && isEnabled()) {
            this.j = !this.j;
            refreshDrawableState();
            b();
            boolean z = this.j;
            Drawable drawable = klkVar.j;
            if (drawable != null) {
                drawable.setAlpha(z ? 255 : 0);
            }
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.h.c.m(colorStateList);
    }

    public void setOnCheckedChangeListener(ilk ilkVar) {
    }

    public void setStrokeColor(int i) {
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }
}
