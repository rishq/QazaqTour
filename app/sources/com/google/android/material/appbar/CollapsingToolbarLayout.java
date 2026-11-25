package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.alltrails.alltrails.R;
import defpackage.az4;
import defpackage.bz4;
import defpackage.cz4;
import defpackage.hr4;
import defpackage.i530;
import defpackage.isg;
import defpackage.j740;
import defpackage.lj20;
import defpackage.m49;
import defpackage.o2a;
import defpackage.sl20;
import defpackage.tj20;
import defpackage.uvr;
import defpackage.ve1;
import defpackage.xp30;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public int A;
    public boolean B;
    public int C;
    public boolean D;
    public boolean b;
    public final int c;
    public ViewGroup d;
    public View e;
    public View f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final Rect k;
    public final az4 l;
    public final o2a m;
    public boolean n;
    public boolean o;
    public Drawable p;
    public Drawable q;
    public int r;
    public boolean s;
    public ValueAnimator t;
    public long u;
    public int v;
    public cz4 w;
    public int x;
    public int y;
    public i530 z;

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        int i;
        ColorStateList colorStateListA;
        super(j740.f0(context, attributeSet, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar), attributeSet, R.attr.collapsingToolbarLayoutStyle);
        this.b = true;
        this.k = new Rect();
        this.v = -1;
        this.A = 0;
        this.C = 0;
        Context context2 = getContext();
        az4 az4Var = new az4(this);
        this.l = az4Var;
        az4Var.W = ve1.e;
        az4Var.j(false);
        az4Var.J = false;
        this.m = new o2a(context2);
        isg.s(context2, attributeSet, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar);
        int[] iArr = uvr.j;
        isg.t(context2, attributeSet, iArr, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.collapsingToolbarLayoutStyle, R.style.Widget_Design_CollapsingToolbar);
        int i2 = typedArrayObtainStyledAttributes.getInt(4, 8388691);
        if (az4Var.k != i2) {
            az4Var.k = i2;
            az4Var.j(false);
        }
        az4Var.m(typedArrayObtainStyledAttributes.getInt(0, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.j = dimensionPixelSize;
        this.i = dimensionPixelSize;
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(8)) {
            this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        }
        this.n = typedArrayObtainStyledAttributes.getBoolean(20, true);
        setTitle(typedArrayObtainStyledAttributes.getText(18));
        az4Var.o(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        az4Var.k(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            az4Var.o(typedArrayObtainStyledAttributes.getResourceId(10, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            az4Var.k(typedArrayObtainStyledAttributes.getResourceId(1, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(11) && az4Var.o != (colorStateListA = j740.A(context2, typedArrayObtainStyledAttributes, 11))) {
            az4Var.o = colorStateListA;
            az4Var.j(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            az4Var.l(j740.A(context2, typedArrayObtainStyledAttributes, 2));
        }
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, -1);
        if (typedArrayObtainStyledAttributes.hasValue(14) && (i = typedArrayObtainStyledAttributes.getInt(14, 1)) != az4Var.n0) {
            az4Var.n0 = i;
            Bitmap bitmap = az4Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                az4Var.K = null;
            }
            az4Var.j(false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            az4Var.V = AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(21, 0));
            az4Var.j(false);
        }
        this.u = typedArrayObtainStyledAttributes.getInt(15, 600);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(3));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(17));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(19, 0));
        this.c = typedArrayObtainStyledAttributes.getResourceId(22, -1);
        this.B = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.D = typedArrayObtainStyledAttributes.getBoolean(12, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        xp30 xp30Var = new xp30(this);
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(this, xp30Var);
    }

    public static sl20 b(View view) {
        sl20 sl20Var = (sl20) view.getTag(R.id.view_offset_helper);
        if (sl20Var != null) {
            return sl20Var;
        }
        sl20 sl20Var2 = new sl20(view);
        view.setTag(R.id.view_offset_helper, sl20Var2);
        return sl20Var2;
    }

    public final void a() {
        if (this.b) {
            ViewGroup viewGroup = null;
            this.d = null;
            this.e = null;
            int i = this.c;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.d = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.e = view;
                }
            }
            if (this.d == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.d = viewGroup;
            }
            c();
            this.b = false;
        }
    }

    public final void c() {
        View view;
        if (!this.n && (view = this.f) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f);
            }
        }
        if (!this.n || this.d == null) {
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            view2 = new View(getContext());
            this.f = view2;
        }
        if (view2.getParent() == null) {
            this.d.addView(this.f, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof bz4;
    }

    public final void d() {
        if (this.p == null && this.q == null) {
            return;
        }
        setScrimsShown(getHeight() + this.x < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.d == null && (drawable = this.p) != null && this.r > 0) {
            drawable.mutate().setAlpha(this.r);
            this.p.draw(canvas);
        }
        if (this.n && this.o) {
            ViewGroup viewGroup = this.d;
            az4 az4Var = this.l;
            if (viewGroup == null || this.p == null || this.r <= 0 || this.y != 1 || az4Var.c >= az4Var.f) {
                az4Var.d(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.p.getBounds(), Region.Op.DIFFERENCE);
                az4Var.d(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.q == null || this.r <= 0) {
            return;
        }
        i530 i530Var = this.z;
        int iD = i530Var != null ? i530Var.d() : 0;
        if (iD > 0) {
            this.q.setBounds(0, -this.x, getWidth(), iD - this.x);
            this.q.mutate().setAlpha(this.r);
            this.q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.p;
        if (drawable == null || this.r <= 0 || ((view2 = this.e) == null || view2 == this ? view != this.d : view != view2)) {
            z = false;
        } else {
            int width = getWidth();
            int height = getHeight();
            if (this.y == 1 && view != null && this.n) {
                height = view.getBottom();
            }
            drawable.setBounds(0, 0, width, height);
            this.p.mutate().setAlpha(this.r);
            this.p.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.q;
        boolean z = false;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.p;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        az4 az4Var = this.l;
        if (az4Var != null) {
            az4Var.R = drawableState;
            ColorStateList colorStateList2 = az4Var.p;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = az4Var.o) != null && colorStateList.isStateful())) {
                az4Var.j(false);
                z = true;
            }
            state |= z;
        }
        if (state) {
            invalidate();
        }
    }

    public final void e(int i, int i2, int i3, int i4, boolean z) {
        View view;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.n || (view = this.f) == null) {
            return;
        }
        WeakHashMap weakHashMap = tj20.a;
        int titleMarginStart = 0;
        boolean z2 = view.isAttachedToWindow() && this.f.getVisibility() == 0;
        this.o = z2;
        if (z2 || z) {
            boolean z3 = getLayoutDirection() == 1;
            View view2 = this.e;
            if (view2 == null) {
                view2 = this.d;
            }
            int height = ((getHeight() - b(view2).b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((bz4) view2.getLayoutParams())).bottomMargin;
            View view3 = this.f;
            Rect rect = this.k;
            m49.a(this, view3, rect);
            ViewGroup viewGroup = this.d;
            if (viewGroup instanceof Toolbar) {
                Toolbar toolbar = (Toolbar) viewGroup;
                titleMarginStart = toolbar.getTitleMarginStart();
                titleMarginEnd = toolbar.getTitleMarginEnd();
                titleMarginTop = toolbar.getTitleMarginTop();
                titleMarginBottom = toolbar.getTitleMarginBottom();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                titleMarginStart = toolbar2.getTitleMarginStart();
                titleMarginEnd = toolbar2.getTitleMarginEnd();
                titleMarginTop = toolbar2.getTitleMarginTop();
                titleMarginBottom = toolbar2.getTitleMarginBottom();
            } else {
                titleMarginBottom = 0;
                titleMarginEnd = 0;
                titleMarginTop = 0;
            }
            int i5 = rect.left + (z3 ? titleMarginEnd : titleMarginStart);
            int i6 = rect.top + height + titleMarginTop;
            int i7 = rect.right;
            if (!z3) {
                titleMarginStart = titleMarginEnd;
            }
            int i8 = i7 - titleMarginStart;
            int i9 = (rect.bottom + height) - titleMarginBottom;
            az4 az4Var = this.l;
            Rect rect2 = az4Var.i;
            if (rect2.left != i5 || rect2.top != i6 || rect2.right != i8 || rect2.bottom != i9) {
                rect2.set(i5, i6, i8, i9);
                az4Var.S = true;
                az4Var.i();
            }
            int i10 = z3 ? this.i : this.g;
            int i11 = rect.top + this.h;
            int i12 = (i3 - i) - (z3 ? this.g : this.i);
            int i13 = (i4 - i2) - this.j;
            Rect rect3 = az4Var.h;
            if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                rect3.set(i10, i11, i12, i13);
                az4Var.S = true;
                az4Var.i();
            }
            az4Var.j(z);
        }
    }

    public final void f() {
        CharSequence title;
        if (this.d != null && this.n && TextUtils.isEmpty(this.l.G)) {
            ViewGroup viewGroup = this.d;
            if (viewGroup instanceof Toolbar) {
                title = ((Toolbar) viewGroup).getTitle();
            } else {
                title = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
            }
            setTitle(title);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        bz4 bz4Var = new bz4(-1, -1);
        bz4Var.a = 0;
        bz4Var.b = 0.5f;
        return bz4Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        bz4 bz4Var = new bz4(context, attributeSet);
        bz4Var.a = 0;
        bz4Var.b = 0.5f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.k);
        bz4Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        bz4Var.b = typedArrayObtainStyledAttributes.getFloat(1, 0.5f);
        typedArrayObtainStyledAttributes.recycle();
        return bz4Var;
    }

    public int getCollapsedTitleGravity() {
        return this.l.l;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.l.x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.p;
    }

    public int getExpandedTitleGravity() {
        return this.l.k;
    }

    public int getExpandedTitleMarginBottom() {
        return this.j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.i;
    }

    public int getExpandedTitleMarginStart() {
        return this.g;
    }

    public int getExpandedTitleMarginTop() {
        return this.h;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.l.A;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.l.q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.l.i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.l.i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.l.i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.l.n0;
    }

    public int getScrimAlpha() {
        return this.r;
    }

    public long getScrimAnimationDuration() {
        return this.u;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.v;
        if (i >= 0) {
            return i + this.A + this.C;
        }
        i530 i530Var = this.z;
        int iD = i530Var != null ? i530Var.d() : 0;
        WeakHashMap weakHashMap = tj20.a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.q;
    }

    public CharSequence getTitle() {
        if (this.n) {
            return this.l.G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.y;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.l.V;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.y == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap weakHashMap = tj20.a;
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            cz4 cz4Var = this.w;
            if (cz4Var == null) {
                cz4Var = new cz4(this);
                this.w = cz4Var;
            }
            appBarLayout.a(cz4Var);
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.l.h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        cz4 cz4Var = this.w;
        if (cz4Var != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).i) != null) {
            arrayList.remove(cz4Var);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        i530 i530Var = this.z;
        if (i530Var != null) {
            int iD = i530Var.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                WeakHashMap weakHashMap = tj20.a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            sl20 sl20VarB = b(getChildAt(i6));
            View view = sl20VarB.a;
            sl20VarB.b = view.getTop();
            sl20VarB.c = view.getLeft();
        }
        e(i, i2, i3, i4, false);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            b(getChildAt(i7)).a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007f  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        i530 i530Var = this.z;
        int iD = i530Var != null ? i530Var.d() : 0;
        if ((mode == 0 || this.B) && iD > 0) {
            this.A = iD;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, Pow2.MAX_POW2));
        }
        if (this.D) {
            az4 az4Var = this.l;
            if (az4Var.n0 > 1) {
                f();
                collapsingToolbarLayout = this;
                collapsingToolbarLayout.e(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
                int i3 = az4Var.q;
                if (i3 > 1) {
                    TextPaint textPaint = az4Var.U;
                    textPaint.setTextSize(az4Var.m);
                    textPaint.setTypeface(az4Var.A);
                    textPaint.setLetterSpacing(az4Var.g0);
                    collapsingToolbarLayout.C = (i3 - 1) * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(collapsingToolbarLayout.getMeasuredHeight() + collapsingToolbarLayout.C, Pow2.MAX_POW2));
                }
            } else {
                collapsingToolbarLayout = this;
            }
        } else {
            collapsingToolbarLayout = this;
        }
        ViewGroup viewGroup = collapsingToolbarLayout.d;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.e;
            if (view == null || view == collapsingToolbarLayout) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                collapsingToolbarLayout.setMinimumHeight(measuredHeight);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight2 = view.getMeasuredHeight();
            }
            collapsingToolbarLayout.setMinimumHeight(measuredHeight2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.p;
        if (drawable != null) {
            ViewGroup viewGroup = this.d;
            if (this.y == 1 && viewGroup != null && this.n) {
                i2 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.l.m(i);
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.l.k(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        az4 az4Var = this.l;
        if (az4Var.n(typeface)) {
            az4Var.j(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.p = drawableMutate;
            if (drawableMutate != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.d;
                if (this.y == 1 && viewGroup != null && this.n) {
                    height = viewGroup.getBottom();
                }
                drawableMutate.setBounds(0, 0, width, height);
                this.p.setCallback(this);
                this.p.setAlpha(this.r);
            }
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(getContext().getDrawable(i));
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        az4 az4Var = this.l;
        if (az4Var.k != i) {
            az4Var.k = i;
            az4Var.j(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.j = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.g = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.h = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.l.o(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        az4 az4Var = this.l;
        if (az4Var.o != colorStateList) {
            az4Var.o = colorStateList;
            az4Var.j(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        az4 az4Var = this.l;
        if (az4Var.p(typeface)) {
            az4Var.j(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.D = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.B = z;
    }

    public void setHyphenationFrequency(int i) {
        this.l.q0 = i;
    }

    public void setLineSpacingAdd(float f) {
        this.l.o0 = f;
    }

    public void setLineSpacingMultiplier(float f) {
        this.l.p0 = f;
    }

    public void setMaxLines(int i) {
        az4 az4Var = this.l;
        if (i != az4Var.n0) {
            az4Var.n0 = i;
            Bitmap bitmap = az4Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                az4Var.K = null;
            }
            az4Var.j(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.l.J = z;
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.r) {
            if (this.p != null && (viewGroup = this.d) != null) {
                WeakHashMap weakHashMap = tj20.a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.r = i;
            WeakHashMap weakHashMap2 = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.u = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.v != i) {
            this.v = i;
            d();
        }
    }

    public void setScrimsShown(boolean z) {
        WeakHashMap weakHashMap = tj20.a;
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.s != z) {
            if (z2) {
                int i = z ? 255 : 0;
                a();
                ValueAnimator valueAnimator = this.t;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.t = valueAnimator2;
                    valueAnimator2.setInterpolator(i > this.r ? ve1.c : ve1.d);
                    this.t.addUpdateListener(new hr4(this, (byte) 1));
                } else if (valueAnimator.isRunning()) {
                    this.t.cancel();
                }
                this.t.setDuration(this.u);
                this.t.setIntValues(this.r, i);
                this.t.start();
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.s = z;
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.q.setState(getDrawableState());
                }
                Drawable drawable3 = this.q;
                WeakHashMap weakHashMap = tj20.a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.q.setVisible(getVisibility() == 0, false);
                this.q.setCallback(this);
                this.q.setAlpha(this.r);
            }
            WeakHashMap weakHashMap2 = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(getContext().getDrawable(i));
    }

    public void setTitle(CharSequence charSequence) {
        az4 az4Var = this.l;
        if (charSequence == null || !TextUtils.equals(az4Var.G, charSequence)) {
            az4Var.G = charSequence;
            az4Var.H = null;
            Bitmap bitmap = az4Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                az4Var.K = null;
            }
            az4Var.j(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i) {
        this.y = i;
        boolean z = i == 1;
        this.l.d = z;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.y == 1) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z && this.p == null) {
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            o2a o2aVar = this.m;
            setContentScrimColor(o2aVar.a(o2aVar.d, dimension));
        }
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.n) {
            this.n = z;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        az4 az4Var = this.l;
        az4Var.V = timeInterpolator;
        az4Var.j(false);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.q;
        if (drawable != null && drawable.isVisible() != z) {
            this.q.setVisible(z, false);
        }
        Drawable drawable2 = this.p;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.p.setVisible(z, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.p || drawable == this.q;
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.l.l(colorStateList);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        bz4 bz4Var = new bz4(-1, -1);
        bz4Var.a = 0;
        bz4Var.b = 0.5f;
        return bz4Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        bz4 bz4Var = new bz4(layoutParams);
        bz4Var.a = 0;
        bz4Var.b = 0.5f;
        return bz4Var;
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }
}
