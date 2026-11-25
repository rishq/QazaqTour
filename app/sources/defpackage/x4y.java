package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliTabLayout;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x4y extends HorizontalScrollView {
    public static final tvq R = new tvq(16);
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public onu F;
    public p4y G;
    public final ArrayList H;
    public dod I;
    public ValueAnimator J;
    public lm20 K;
    public wyo L;
    public i47 M;
    public u4y N;
    public o4y O;
    public boolean P;
    public final svq Q;
    public final ArrayList b;
    public t4y c;
    public final s4y d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public int n;
    public final float o;
    public final float p;
    public final int q;
    public int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public int w;
    public final int x;
    public int y;
    public int z;

    public x4y(Context context, AttributeSet attributeSet) {
        super(j740.f0(context, attributeSet, R.attr.denaliTabStyle, R.style.Widget_Design_TabLayout), attributeSet, R.attr.denaliTabStyle);
        this.b = new ArrayList();
        this.m = new GradientDrawable();
        this.n = 0;
        this.r = Integer.MAX_VALUE;
        this.C = -1;
        this.H = new ArrayList();
        this.Q = new svq(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        s4y s4yVar = new s4y((DenaliTabLayout) this, context2);
        this.d = s4yVar;
        super.addView(s4yVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayO = isg.O(context2, attributeSet, uvr.M, R.attr.denaliTabStyle, R.style.Widget_Design_TabLayout, 23);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            bmk bmkVar = new bmk();
            bmkVar.m(ColorStateList.valueOf(colorDrawable.getColor()));
            bmkVar.j(context2);
            WeakHashMap weakHashMap = tj20.a;
            bmkVar.l(getElevation());
            setBackground(bmkVar);
        }
        setSelectedTabIndicator(j740.C(context2, typedArrayO, 5));
        setSelectedTabIndicatorColor(typedArrayO.getColor(8, 0));
        s4yVar.b(typedArrayO.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(typedArrayO.getInt(10, 0));
        setTabIndicatorAnimationMode(typedArrayO.getInt(7, 0));
        setTabIndicatorFullWidth(typedArrayO.getBoolean(9, true));
        int dimensionPixelSize = typedArrayO.getDimensionPixelSize(16, 0);
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.f = dimensionPixelSize;
        this.e = dimensionPixelSize;
        this.e = typedArrayO.getDimensionPixelSize(19, dimensionPixelSize);
        this.f = typedArrayO.getDimensionPixelSize(20, dimensionPixelSize);
        this.g = typedArrayO.getDimensionPixelSize(18, dimensionPixelSize);
        this.h = typedArrayO.getDimensionPixelSize(17, dimensionPixelSize);
        int resourceId = typedArrayO.getResourceId(23, R.style.TextAppearance_Design_Tab);
        this.i = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, kwr.x);
        try {
            this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.j = j740.A(context2, typedArrayObtainStyledAttributes, 3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayO.hasValue(24)) {
                this.j = j740.A(context2, typedArrayO, 24);
            }
            if (typedArrayO.hasValue(22)) {
                this.j = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{typedArrayO.getColor(22, 0), this.j.getDefaultColor()});
            }
            this.k = j740.A(context2, typedArrayO, 3);
            ga20.i(typedArrayO.getInt(4, -1), null);
            this.l = j740.A(context2, typedArrayO, 21);
            this.x = typedArrayO.getInt(6, 300);
            this.s = typedArrayO.getDimensionPixelSize(14, -1);
            this.t = typedArrayO.getDimensionPixelSize(13, -1);
            this.q = typedArrayO.getResourceId(0, 0);
            this.v = typedArrayO.getDimensionPixelSize(1, 0);
            this.z = typedArrayO.getInt(15, 1);
            this.w = typedArrayO.getInt(2, 0);
            this.A = typedArrayO.getBoolean(12, false);
            this.E = typedArrayO.getBoolean(25, false);
            typedArrayO.recycle();
            Resources resources = getResources();
            this.p = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.u = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            d();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.s;
        if (i != -1) {
            return i;
        }
        int i2 = this.z;
        if (i2 == 0 || i2 == 2) {
            return this.u;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        s4y s4yVar = this.d;
        int childCount = s4yVar.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = s4yVar.getChildAt(i2);
                boolean z = true;
                childAt.setSelected(i2 == i);
                if (i2 != i) {
                    z = false;
                }
                childAt.setActivated(z);
                i2++;
            }
        }
    }

    public final void a(p4y p4yVar) {
        ArrayList arrayList = this.H;
        if (arrayList.contains(p4yVar)) {
            return;
        }
        arrayList.add(p4yVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b(t4y t4yVar, boolean z) {
        int size = this.b.size();
        DenaliTabLayout denaliTabLayout = (DenaliTabLayout) this;
        if (t4yVar.d != denaliTabLayout) {
            k530.l("Tab belongs to a different TabLayout.");
            return;
        }
        t4yVar.b = size;
        ArrayList arrayList = denaliTabLayout.b;
        arrayList.add(size, t4yVar);
        int size2 = arrayList.size();
        for (int i = size + 1; i < size2; i++) {
            ((t4y) arrayList.get(i)).b = i;
        }
        w4y w4yVar = t4yVar.e;
        w4yVar.setSelected(false);
        w4yVar.setActivated(false);
        int i2 = t4yVar.b;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        if (denaliTabLayout.z == 1 && denaliTabLayout.w == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
        denaliTabLayout.d.addView(w4yVar, i2, layoutParams);
        if (z) {
            x4y x4yVar = t4yVar.d;
            if (x4yVar == null) {
                k530.l("Tab not attached to a TabLayout");
                return;
            }
            x4yVar.k(t4yVar, true);
        }
        denaliTabLayout.p();
    }

    public final void c(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = tj20.a;
            if (isLaidOut()) {
                s4y s4yVar = this.d;
                int childCount = s4yVar.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (s4yVar.getChildAt(i2).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int iE = e(i, 0.0f);
                if (scrollX != iE) {
                    f();
                    this.J.setIntValues(scrollX, iE);
                    this.J.start();
                }
                ValueAnimator valueAnimator = s4yVar.b;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    s4yVar.b.cancel();
                }
                s4yVar.d(i, this.x, true);
                return;
            }
        }
        m(i, 0.0f, true, true);
    }

    public final void d() {
        int i = this.z;
        int iMax = (i == 0 || i == 2) ? Math.max(0, this.v - this.e) : 0;
        WeakHashMap weakHashMap = tj20.a;
        s4y s4yVar = this.d;
        s4yVar.setPaddingRelative(iMax, 0, 0, 0);
        int i2 = this.z;
        if (i2 == 0) {
            int i3 = this.w;
            if (i3 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i3 == 1) {
                s4yVar.setGravity(1);
            } else if (i3 == 2) {
            }
            s4yVar.setGravity(8388611);
        } else if (i2 == 1 || i2 == 2) {
            if (this.w == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            s4yVar.setGravity(1);
        }
        o(true);
    }

    public final int e(int i, float f) {
        s4y s4yVar;
        View childAt;
        int i2 = this.z;
        if ((i2 != 0 && i2 != 2) || (childAt = (s4yVar = this.d).getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < s4yVar.getChildCount() ? s4yVar.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap = tj20.a;
        return getLayoutDirection() == 0 ? left + i4 : left - i4;
    }

    public final void f() {
        if (this.J == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.J = valueAnimator;
            valueAnimator.setInterpolator(ve1.b);
            this.J.setDuration(this.x);
            this.J.addUpdateListener(new hr4(this, (byte) 6));
        }
    }

    public final t4y g(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return (t4y) this.b.get(i);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        t4y t4yVar = this.c;
        if (t4yVar != null) {
            return t4yVar.b;
        }
        return -1;
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabGravity() {
        return this.w;
    }

    public ColorStateList getTabIconTint() {
        return this.k;
    }

    public int getTabIndicatorAnimationMode() {
        return this.D;
    }

    public int getTabIndicatorGravity() {
        return this.y;
    }

    public int getTabMaxWidth() {
        return this.r;
    }

    public int getTabMode() {
        return this.z;
    }

    public ColorStateList getTabRippleColor() {
        return this.l;
    }

    public Drawable getTabSelectedIndicator() {
        return this.m;
    }

    public ColorStateList getTabTextColors() {
        return this.j;
    }

    public final t4y h() {
        t4y t4yVar = (t4y) R.acquire();
        if (t4yVar == null) {
            t4yVar = new t4y();
            t4yVar.b = -1;
        }
        t4yVar.d = this;
        svq svqVar = this.Q;
        w4y w4yVar = svqVar != null ? (w4y) svqVar.acquire() : null;
        if (w4yVar == null) {
            w4yVar = new w4y(this, getContext());
        }
        w4yVar.setTab(t4yVar);
        w4yVar.setFocusable(true);
        w4yVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(null)) {
            w4yVar.setContentDescription(t4yVar.a);
        } else {
            w4yVar.setContentDescription(null);
        }
        t4yVar.e = w4yVar;
        return t4yVar;
    }

    public final void i() {
        int currentItem;
        j();
        wyo wyoVar = this.L;
        if (wyoVar != null) {
            int iD = wyoVar.d();
            for (int i = 0; i < iD; i++) {
                t4y t4yVarH = h();
                this.L.getClass();
                t4yVarH.a(null);
                b(t4yVarH, false);
            }
            lm20 lm20Var = this.K;
            if (lm20Var == null || iD <= 0 || (currentItem = lm20Var.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            k(g(currentItem), true);
        }
    }

    public final void j() {
        s4y s4yVar = this.d;
        int childCount = s4yVar.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            w4y w4yVar = (w4y) s4yVar.getChildAt(childCount);
            s4yVar.removeViewAt(childCount);
            if (w4yVar != null) {
                w4yVar.setTab(null);
                w4yVar.setSelected(false);
                this.Q.a(w4yVar);
            }
            requestLayout();
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            t4y t4yVar = (t4y) it.next();
            it.remove();
            t4yVar.d = null;
            t4yVar.e = null;
            t4yVar.a = null;
            t4yVar.b = -1;
            t4yVar.c = null;
            R.a(t4yVar);
        }
        this.c = null;
    }

    public final void k(t4y t4yVar, boolean z) {
        t4y t4yVar2 = this.c;
        ArrayList arrayList = this.H;
        if (t4yVar2 == t4yVar) {
            if (t4yVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((p4y) arrayList.get(size)).b();
                }
                c(t4yVar.b);
                return;
            }
            return;
        }
        int i = t4yVar != null ? t4yVar.b : -1;
        if (z) {
            if ((t4yVar2 == null || t4yVar2.b == -1) && i != -1) {
                m(i, 0.0f, true, true);
            } else {
                c(i);
            }
            if (i != -1) {
                setSelectedTabView(i);
            }
        }
        this.c = t4yVar;
        if (t4yVar2 != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((p4y) arrayList.get(size2)).getClass();
            }
        }
        if (t4yVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                ((p4y) arrayList.get(size3)).a(t4yVar);
            }
        }
    }

    public final void l(wyo wyoVar, boolean z) {
        i47 i47Var;
        wyo wyoVar2 = this.L;
        if (wyoVar2 != null && (i47Var = this.M) != null) {
            wyoVar2.a.unregisterObserver(i47Var);
        }
        this.L = wyoVar;
        if (z && wyoVar != null) {
            i47 i47Var2 = this.M;
            if (i47Var2 == null) {
                i47Var2 = new i47(this, (byte) 2);
                this.M = i47Var2;
            }
            wyoVar.a.registerObserver(i47Var2);
        }
        i();
    }

    public final void m(int i, float f, boolean z, boolean z2) {
        int iRound = Math.round(i + f);
        if (iRound >= 0) {
            s4y s4yVar = this.d;
            if (iRound >= s4yVar.getChildCount()) {
                return;
            }
            if (z2) {
                ValueAnimator valueAnimator = s4yVar.b;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    s4yVar.b.cancel();
                }
                s4yVar.c = i;
                s4yVar.d = f;
                s4yVar.c(s4yVar.getChildAt(i), s4yVar.getChildAt(s4yVar.c + 1), s4yVar.d);
            }
            ValueAnimator valueAnimator2 = this.J;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.J.cancel();
            }
            scrollTo(i < 0 ? 0 : e(i, f), 0);
            if (z) {
                setSelectedTabView(iRound);
            }
        }
    }

    public final void n(lm20 lm20Var, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        lm20 lm20Var2 = this.K;
        if (lm20Var2 != null) {
            u4y u4yVar = this.N;
            if (u4yVar != null && (arrayList2 = lm20Var2.R) != null) {
                arrayList2.remove(u4yVar);
            }
            o4y o4yVar = this.O;
            if (o4yVar != null && (arrayList = this.K.T) != null) {
                arrayList.remove(o4yVar);
            }
        }
        dod dodVar = this.I;
        if (dodVar != null) {
            this.H.remove(dodVar);
            this.I = null;
        }
        if (lm20Var != null) {
            this.K = lm20Var;
            u4y u4yVar2 = this.N;
            if (u4yVar2 == null) {
                u4yVar2 = new u4y(this);
                this.N = u4yVar2;
            }
            u4yVar2.c = 0;
            u4yVar2.b = 0;
            ArrayList arrayList3 = lm20Var.R;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                lm20Var.R = arrayList3;
            }
            arrayList3.add(u4yVar2);
            dod dodVar2 = new dod(lm20Var, (byte) 1);
            this.I = dodVar2;
            a(dodVar2);
            wyo adapter = lm20Var.getAdapter();
            if (adapter != null) {
                l(adapter, true);
            }
            o4y o4yVar2 = this.O;
            if (o4yVar2 == null) {
                o4yVar2 = new o4y(this);
                this.O = o4yVar2;
            }
            o4yVar2.a = true;
            ArrayList arrayList4 = lm20Var.T;
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                lm20Var.T = arrayList4;
            }
            arrayList4.add(o4yVar2);
            m(lm20Var.getCurrentItem(), 0.0f, true, true);
        } else {
            this.K = null;
            l(null, false);
        }
        this.P = z;
    }

    public final void o(boolean z) {
        int i = 0;
        while (true) {
            s4y s4yVar = this.d;
            if (i >= s4yVar.getChildCount()) {
                return;
            }
            View childAt = s4yVar.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.z == 1 && this.w == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z) {
                childAt.requestLayout();
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq50.Y(this);
        if (this.K == null) {
            ViewParent parent = getParent();
            if (parent instanceof lm20) {
                n((lm20) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P) {
            setupWithViewPager(null);
            this.P = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i = 0;
        while (true) {
            s4y s4yVar = this.d;
            if (i >= s4yVar.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = s4yVar.getChildAt(i);
            if (childAt instanceof w4y) {
                w4y w4yVar = (w4y) childAt;
                int i2 = w4y.m;
                Drawable drawable = w4yVar.j;
                if (drawable != null) {
                    drawable.setBounds(w4yVar.getLeft(), w4yVar.getTop(), w4yVar.getRight(), w4yVar.getBottom());
                    w4yVar.j.draw(canvas);
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a8.a(1, getTabCount(), 1).a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iRound = Math.round(ga20.d(getDefaultHeight(), getContext()));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, Pow2.MAX_POW2);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iD = this.t;
            if (iD <= 0) {
                iD = (int) (size - ga20.d(56, getContext()));
            }
            this.r = iD;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i3 = this.z;
            if (i3 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i3 != 1) {
                if (i3 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Pow2.MAX_POW2), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        uq50.W(this, f);
    }

    public void setInlineLabel(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        int i = 0;
        while (true) {
            s4y s4yVar = this.d;
            if (i >= s4yVar.getChildCount()) {
                d();
                return;
            }
            View childAt = s4yVar.getChildAt(i);
            if (childAt instanceof w4y) {
                w4y w4yVar = (w4y) childAt;
                w4yVar.setOrientation(!w4yVar.l.A ? 1 : 0);
                TextView textView = w4yVar.h;
                if (textView == null && w4yVar.i == null) {
                    w4yVar.f(w4yVar.c, w4yVar.d);
                } else {
                    w4yVar.f(textView, w4yVar.i);
                }
            }
            i++;
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(p4y p4yVar) {
        p4y p4yVar2 = this.G;
        if (p4yVar2 != null) {
            this.H.remove(p4yVar2);
        }
        this.G = p4yVar;
        if (p4yVar != null) {
            a(p4yVar);
        }
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        f();
        this.J.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.m != drawable) {
            if (drawable == null) {
                drawable = new GradientDrawable();
            }
            this.m = drawable;
            int intrinsicHeight = this.C;
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable.getIntrinsicHeight();
            }
            this.d.b(intrinsicHeight);
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.n = i;
        o(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.y != i) {
            this.y = i;
            WeakHashMap weakHashMap = tj20.a;
            this.d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.C = i;
        this.d.b(i);
    }

    public void setTabGravity(int i) {
        if (this.w != i) {
            this.w = i;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                w4y w4yVar = ((t4y) arrayList.get(i)).e;
                if (w4yVar != null) {
                    w4yVar.d();
                }
            }
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(szr.v(i, getContext()));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.D = i;
        if (i == 0) {
            this.F = new onu((byte) 4);
            return;
        }
        if (i == 1) {
            this.F = new b0a((byte) 0);
        } else if (i == 2) {
            this.F = new b0a((byte) 1);
        } else {
            k530.l(rr4.h(i, " is not a valid TabIndicatorAnimationMode"));
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.B = z;
        int i = s4y.f;
        s4y s4yVar = this.d;
        s4yVar.a();
        WeakHashMap weakHashMap = tj20.a;
        s4yVar.postInvalidateOnAnimation();
    }

    public void setTabMode(int i) {
        if (i != this.z) {
            this.z = i;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.l == colorStateList) {
            return;
        }
        this.l = colorStateList;
        int i = 0;
        while (true) {
            s4y s4yVar = this.d;
            if (i >= s4yVar.getChildCount()) {
                return;
            }
            View childAt = s4yVar.getChildAt(i);
            if (childAt instanceof w4y) {
                Context context = getContext();
                int i2 = w4y.m;
                ((w4y) childAt).e(context);
            }
            i++;
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(szr.v(i, getContext()));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                w4y w4yVar = ((t4y) arrayList.get(i)).e;
                if (w4yVar != null) {
                    w4yVar.d();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(wyo wyoVar) {
        l(wyoVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        int i = 0;
        while (true) {
            s4y s4yVar = this.d;
            if (i >= s4yVar.getChildCount()) {
                return;
            }
            View childAt = s4yVar.getChildAt(i);
            if (childAt instanceof w4y) {
                Context context = getContext();
                int i2 = w4y.m;
                ((w4y) childAt).e(context);
            }
            i++;
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(lm20 lm20Var) {
        n(lm20Var, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Deprecated
    public void setOnTabSelectedListener(q4y q4yVar) {
        setOnTabSelectedListener((p4y) q4yVar);
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(cn1.Q(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
