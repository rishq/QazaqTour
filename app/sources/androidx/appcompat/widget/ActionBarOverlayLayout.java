package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import defpackage.awm;
import defpackage.bc;
import defpackage.cc;
import defpackage.cn1;
import defpackage.cur;
import defpackage.d430;
import defpackage.dc;
import defpackage.di8;
import defpackage.dzk;
import defpackage.e0l;
import defpackage.e1z;
import defpackage.ec;
import defpackage.f530;
import defpackage.fc;
import defpackage.i530;
import defpackage.jc;
import defpackage.k530;
import defpackage.lj20;
import defpackage.p430;
import defpackage.pvv;
import defpackage.q430;
import defpackage.r430;
import defpackage.s430;
import defpackage.t430;
import defpackage.tj20;
import defpackage.u430;
import defpackage.v0z;
import defpackage.v430;
import defpackage.w430;
import defpackage.zng;
import defpackage.zvm;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ActionBarOverlayLayout extends ViewGroup implements zvm, awm {
    public static final int[] D = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public static final i530 E;
    public static final Rect F;
    public final cc A;
    public final cur B;
    public final fc C;
    public int b;
    public int c;
    public ContentFrameLayout d;
    public ActionBarContainer e;
    public di8 f;
    public Drawable g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public final Rect n;
    public final Rect o;
    public final Rect p;
    public final Rect q;
    public i530 r;
    public i530 s;
    public i530 t;
    public i530 u;
    public dc v;
    public OverScroller w;
    public ViewPropertyAnimator x;
    public final bc y;
    public final cc z;

    static {
        w430 q430Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            q430Var = new v430();
        } else if (i >= 35) {
            q430Var = new u430();
        } else if (i >= 34) {
            q430Var = new t430();
        } else if (i >= 31) {
            q430Var = new s430();
        } else if (i >= 30) {
            q430Var = new r430();
        } else {
            q430Var = i >= 29 ? new q430() : new p430();
        }
        q430Var.h(zng.c(0, 1, 0, 1));
        E = q430Var.b();
        F = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0;
        this.n = new Rect();
        this.o = new Rect();
        this.p = new Rect();
        this.q = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        i530 i530Var = i530.b;
        this.r = i530Var;
        this.s = i530Var;
        this.t = i530Var;
        this.u = i530Var;
        this.y = new bc(this, (byte) 0);
        this.z = new cc(this, (byte) 0);
        this.A = new cc(this, (byte) 1);
        l(context);
        this.B = new cur();
        fc fcVar = new fc(context);
        fcVar.setWillNotDraw(true);
        this.C = fcVar;
        addView(fcVar);
    }

    public static boolean a(View view, Rect rect, boolean z) {
        boolean z2;
        ec ecVar = (ec) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) ecVar).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) ecVar).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) ecVar).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) ecVar).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) ecVar).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) ecVar).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) ecVar).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) ecVar).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.zvm
    public final void b(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.zvm
    public final void c(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ec;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.g != null) {
            if (this.e.getVisibility() == 0) {
                translationY = (int) (this.e.getTranslationY() + this.e.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.g.setBounds(0, translationY, getWidth(), this.g.getIntrinsicHeight() + translationY);
            this.g.draw(canvas);
        }
    }

    public final boolean e() {
        ActionMenuView actionMenuView;
        q();
        Toolbar toolbar = ((e1z) this.f).a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.b) != null && actionMenuView.t;
    }

    public final void f() {
        a aVar;
        q();
        ActionMenuView actionMenuView = ((e1z) this.f).a.b;
        if (actionMenuView == null || (aVar = actionMenuView.u) == null) {
            return;
        }
        aVar.b();
        jc jcVar = aVar.v;
        if (jcVar != null) {
            jcVar.a();
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.awm
    public final void g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        h(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ec(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ec(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        cur curVar = this.B;
        return curVar.c | curVar.b;
    }

    public CharSequence getTitle() {
        q();
        return ((e1z) this.f).a.getTitle();
    }

    @Override // defpackage.zvm
    public final void h(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // defpackage.zvm
    public final boolean i(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    public final void j() {
        removeCallbacks(this.z);
        removeCallbacks(this.A);
        ViewPropertyAnimator viewPropertyAnimator = this.x;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final boolean k() {
        a aVar;
        q();
        ActionMenuView actionMenuView = ((e1z) this.f).a.b;
        return (actionMenuView == null || (aVar = actionMenuView.u) == null || !aVar.b()) ? false : true;
    }

    public final void l(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(D);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.g = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.w = new OverScroller(context);
    }

    public final void m(int i) {
        q();
        if (i == 2) {
            ((e1z) this.f).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((e1z) this.f).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final boolean n() {
        return this.h;
    }

    public final boolean o() {
        a aVar;
        q();
        ActionMenuView actionMenuView = ((e1z) this.f).a.b;
        if (actionMenuView == null || (aVar = actionMenuView.u) == null) {
            return false;
        }
        return aVar.w != null || aVar.m();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        q();
        i530 i530VarH = i530.h(windowInsets, this);
        boolean zA = a(this.e, new Rect(i530VarH.b(), i530VarH.d(), i530VarH.c(), i530VarH.a()), false);
        WeakHashMap weakHashMap = tj20.a;
        Rect rect = this.n;
        lj20.b(this, i530VarH, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        f530 f530Var = i530VarH.a;
        i530 i530VarR = f530Var.r(i, i2, i3, i4);
        this.r = i530VarR;
        boolean z = true;
        if (!this.s.equals(i530VarR)) {
            this.s = this.r;
            zA = true;
        }
        Rect rect2 = this.o;
        if (rect2.equals(rect)) {
            z = zA;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return f530Var.a().a.c().a.b().g();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l(getContext());
        WeakHashMap weakHashMap = tj20.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                ec ecVar = (ec) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) ecVar).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) ecVar).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00da  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    /* JADX WARN: Code duplicated, block: B:40:0x0108  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        i530 i530Var;
        int i3;
        w430 p430Var;
        q();
        measureChildWithMargins(this.e, i, 0, i2, 0);
        ec ecVar = (ec) this.e.getLayoutParams();
        int iMax = Math.max(0, this.e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) ecVar).leftMargin + ((ViewGroup.MarginLayoutParams) ecVar).rightMargin);
        int iMax2 = Math.max(0, this.e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ecVar).topMargin + ((ViewGroup.MarginLayoutParams) ecVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.e.getMeasuredState());
        WeakHashMap weakHashMap = tj20.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.b;
            if (this.i && this.e.getTabContainer() != null) {
                measuredHeight += this.b;
            }
        } else {
            measuredHeight = this.e.getVisibility() != 8 ? this.e.getMeasuredHeight() : 0;
        }
        Rect rect = this.n;
        Rect rect2 = this.p;
        rect2.set(rect);
        this.t = this.r;
        if (this.h || z) {
            zng zngVarC = zng.c(this.t.b(), this.t.d() + measuredHeight, this.t.c(), this.t.a());
            i530Var = this.t;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                p430Var = new v430(i530Var);
            } else if (i3 >= 35) {
                p430Var = new u430(i530Var);
            } else if (i3 >= 34) {
                p430Var = new t430(i530Var);
            } else if (i3 >= 31) {
                p430Var = new s430(i530Var);
            } else if (i3 >= 30) {
                p430Var = new r430(i530Var);
            } else if (i3 >= 29) {
                p430Var = new q430(i530Var);
            } else {
                p430Var = new p430(i530Var);
            }
            p430Var.h(zngVarC);
            this.t = p430Var.b();
        } else {
            fc fcVar = this.C;
            i530 i530Var2 = E;
            Rect rect3 = this.q;
            lj20.b(fcVar, i530Var2, rect3);
            if (rect3.equals(F)) {
                zng zngVarC2 = zng.c(this.t.b(), this.t.d() + measuredHeight, this.t.c(), this.t.a());
                i530Var = this.t;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 36) {
                    p430Var = new v430(i530Var);
                } else if (i3 >= 35) {
                    p430Var = new u430(i530Var);
                } else if (i3 >= 34) {
                    p430Var = new t430(i530Var);
                } else if (i3 >= 31) {
                    p430Var = new s430(i530Var);
                } else if (i3 >= 30) {
                    p430Var = new r430(i530Var);
                } else if (i3 >= 29) {
                    p430Var = new q430(i530Var);
                } else {
                    p430Var = new p430(i530Var);
                }
                p430Var.h(zngVarC2);
                this.t = p430Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.t = this.t.a.r(0, measuredHeight, 0, 0);
            }
        }
        a(this.d, rect2, true);
        if (!this.u.equals(this.t)) {
            i530 i530Var3 = this.t;
            this.u = i530Var3;
            tj20.c(i530Var3, this.d);
        }
        measureChildWithMargins(this.d, i, 0, i2, 0);
        ec ecVar2 = (ec) this.d.getLayoutParams();
        int iMax3 = Math.max(iMax, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) ecVar2).leftMargin + ((ViewGroup.MarginLayoutParams) ecVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ecVar2).topMargin + ((ViewGroup.MarginLayoutParams) ecVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.j || !z) {
            return false;
        }
        this.w.fling(0, 0, 0, (int) f2, 0, 0, Level.ALL_INT, Integer.MAX_VALUE);
        if (this.w.getFinalY() > this.e.getHeight()) {
            j();
            this.A.run();
        } else {
            j();
            this.z.run();
        }
        this.k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.l + i2;
        this.l = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        d430 d430Var;
        pvv pvvVar;
        this.B.b = i;
        this.l = getActionBarHideOffset();
        j();
        dc dcVar = this.v;
        if (dcVar == null || (pvvVar = (d430Var = (d430) dcVar).t) == null) {
            return;
        }
        pvvVar.a();
        d430Var.t = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.e.getVisibility() != 0) {
            return false;
        }
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.j || this.k) {
            return;
        }
        if (this.l <= this.e.getHeight()) {
            j();
            postDelayed(this.z, 600L);
        } else {
            j();
            postDelayed(this.A, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        q();
        int i2 = this.m ^ i;
        this.m = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        dc dcVar = this.v;
        if (dcVar != null) {
            d430 d430Var = (d430) dcVar;
            d430Var.o = !z2;
            if (z || !z2) {
                if (d430Var.q) {
                    d430Var.q = false;
                    d430Var.G(true);
                }
            } else if (!d430Var.q) {
                d430Var.q = true;
                d430Var.G(true);
            }
        }
        if ((i2 & 256) == 0 || this.v == null) {
            return;
        }
        WeakHashMap weakHashMap = tj20.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.c = i;
        dc dcVar = this.v;
        if (dcVar != null) {
            ((d430) dcVar).n = i;
        }
    }

    public final boolean p() {
        q();
        return ((e1z) this.f).a.o();
    }

    public final void q() {
        di8 wrapper;
        if (this.d == null) {
            this.d = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.e = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof di8) {
                wrapper = (di8) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    k530.f("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.f = wrapper;
        }
    }

    public final void r(dzk dzkVar, e0l e0lVar) {
        q();
        e1z e1zVar = (e1z) this.f;
        Toolbar toolbar = e1zVar.a;
        a aVar = e1zVar.m;
        if (aVar == null) {
            aVar = new a(toolbar.getContext());
            e1zVar.m = aVar;
            aVar.j = R.id.action_menu_presenter;
        }
        aVar.f = e0lVar;
        if (dzkVar == null && toolbar.b == null) {
            return;
        }
        toolbar.f();
        dzk dzkVar2 = toolbar.b.q;
        if (dzkVar2 == dzkVar) {
            return;
        }
        if (dzkVar2 != null) {
            dzkVar2.t(toolbar.M);
            dzkVar2.t(toolbar.N);
        }
        if (toolbar.N == null) {
            toolbar.N = new v0z(toolbar);
        }
        aVar.s = true;
        Context context = toolbar.k;
        if (dzkVar != null) {
            dzkVar.b(aVar, context);
            dzkVar.b(toolbar.N, toolbar.k);
        } else {
            aVar.l(context, null);
            toolbar.N.l(toolbar.k, null);
            aVar.i(true);
            toolbar.N.i(true);
        }
        toolbar.b.setPopupTheme(toolbar.l);
        toolbar.b.setPresenter(aVar);
        toolbar.M = aVar;
        toolbar.v();
    }

    public final void s() {
        q();
        ((e1z) this.f).l = true;
    }

    public void setActionBarHideOffset(int i) {
        j();
        this.e.setTranslationY(-Math.max(0, Math.min(i, this.e.getHeight())));
    }

    public void setActionBarVisibilityCallback(dc dcVar) {
        this.v = dcVar;
        if (getWindowToken() != null) {
            ((d430) this.v).n = this.c;
            int i = this.m;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = tj20.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.i = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.j) {
            this.j = z;
            if (z) {
                return;
            }
            j();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        q();
        e1z e1zVar = (e1z) this.f;
        e1zVar.d = i != 0 ? cn1.Q(e1zVar.a.getContext(), i) : null;
        e1zVar.c();
    }

    public void setLogo(int i) {
        q();
        e1z e1zVar = (e1z) this.f;
        e1zVar.e = i != 0 ? cn1.Q(e1zVar.a.getContext(), i) : null;
        e1zVar.c();
    }

    public void setOverlayMode(boolean z) {
        this.h = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        q();
        ((e1z) this.f).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        q();
        e1z e1zVar = (e1z) this.f;
        if (e1zVar.g) {
            return;
        }
        Toolbar toolbar = e1zVar.a;
        e1zVar.h = charSequence;
        if ((e1zVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (e1zVar.g) {
                tj20.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t() {
        q();
        return ((e1z) this.f).a.u();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ec(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        q();
        e1z e1zVar = (e1z) this.f;
        e1zVar.d = drawable;
        e1zVar.c();
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.zvm
    public final void d(View view, int i, int i2, int[] iArr, int i3) {
    }
}
