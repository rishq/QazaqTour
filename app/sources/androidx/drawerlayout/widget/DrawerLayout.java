package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.customview.view.AbsSavedState;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.gk20;
import defpackage.gwr;
import defpackage.h73;
import defpackage.i1f;
import defpackage.i530;
import defpackage.k530;
import defpackage.pxm;
import defpackage.rbc;
import defpackage.tj20;
import defpackage.ts9;
import defpackage.u;
import defpackage.us9;
import defpackage.v7;
import defpackage.vs9;
import defpackage.ws9;
import defpackage.xs9;
import defpackage.zng;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class DrawerLayout extends ViewGroup {
    public static final int[] C = {R.attr.colorPrimaryDark};
    public static final int[] D = {R.attr.layout_gravity};
    public static final boolean E;
    public Matrix A;
    public final pxm B;
    public float b;
    public final int c;
    public int d;
    public float e;
    public final Paint f;
    public final gk20 g;
    public final gk20 h;
    public final xs9 i;
    public final xs9 j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public ArrayList s;
    public float t;
    public float u;
    public Drawable v;
    public WindowInsets w;
    public boolean x;
    public final ArrayList y;
    public Rect z;

    static {
        E = Build.VERSION.SDK_INT >= 29;
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.qazaqtour.qazaqtour.R.attr.drawerLayoutStyle);
        new us9((byte) 0);
        this.d = -1728053248;
        this.f = new Paint();
        this.m = true;
        this.n = 3;
        this.o = 3;
        this.p = 3;
        this.q = 3;
        this.B = new pxm(this);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.c = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        xs9 xs9Var = new xs9(this, 3);
        this.i = xs9Var;
        xs9 xs9Var2 = new xs9(this, 5);
        this.j = xs9Var2;
        gk20 gk20Var = new gk20(getContext(), this, xs9Var);
        gk20Var.b = (int) (gk20Var.b * 1.0f);
        this.g = gk20Var;
        gk20Var.q = (byte) 1;
        gk20Var.n = f2;
        xs9Var.b = gk20Var;
        gk20 gk20Var2 = new gk20(getContext(), this, xs9Var2);
        gk20Var2.b = (int) (1.0f * gk20Var2.b);
        this.h = gk20Var2;
        gk20Var2.q = (byte) 2;
        gk20Var2.n = f2;
        xs9Var2.b = gk20Var2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = tj20.a;
        setImportantForAccessibility(1);
        tj20.o(this, new h73(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new ts9());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C);
            try {
                this.v = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, gwr.a, com.qazaqtour.qazaqtour.R.attr.drawerLayoutStyle, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.b = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.b = getResources().getDimension(com.qazaqtour.qazaqtour.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.y = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public static boolean h(View view) {
        return ((ws9) view.getLayoutParams()).a == 0;
    }

    public static boolean i(View view) {
        if (j(view)) {
            return (((ws9) view.getLayoutParams()).d & 1) == 1;
        }
        i1f.w("View ", view, " is not a drawer");
        return false;
    }

    public static boolean j(View view) {
        int i = ((ws9) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = tj20.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public final boolean a(View view, int i) {
        return (g(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        boolean z = false;
        while (true) {
            arrayList2 = this.y;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (!j(childAt)) {
                arrayList2.add(childAt);
            } else if (i(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
            i3++;
        }
        if (!z) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList2.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        View childAt;
        super.addView(view, i, layoutParams);
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i2);
            if ((((ws9) childAt.getLayoutParams()).d & 1) == 1) {
                break;
            } else {
                i2++;
            }
        }
        if (childAt != null || j(view)) {
            WeakHashMap weakHashMap = tj20.a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = tj20.a;
            view.setImportantForAccessibility(1);
        }
    }

    public final void b(View view) {
        if (!j(view)) {
            i1f.w("View ", view, " is not a sliding drawer");
            return;
        }
        ws9 ws9Var = (ws9) view.getLayoutParams();
        if (this.m) {
            ws9Var.b = 0.0f;
            ws9Var.d = 0;
        } else {
            ws9Var.d |= 4;
            if (a(view, 3)) {
                this.g.s(view, -view.getWidth(), view.getTop());
            } else {
                this.h.s(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void c(boolean z) {
        int childCount = getChildCount();
        boolean zS = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            ws9 ws9Var = (ws9) childAt.getLayoutParams();
            if (j(childAt) && (!z || ws9Var.c)) {
                zS |= a(childAt, 3) ? this.g.s(childAt, -childAt.getWidth(), childAt.getTop()) : this.h.s(childAt, getWidth(), childAt.getTop());
                ws9Var.c = false;
            }
        }
        xs9 xs9Var = this.i;
        xs9Var.d.removeCallbacks(xs9Var.c);
        xs9 xs9Var2 = this.j;
        xs9Var2.d.removeCallbacks(xs9Var2.c);
        if (zS) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ws9) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((ws9) getChildAt(i).getLayoutParams()).b);
        }
        this.e = fMax;
        boolean zG = this.g.g();
        boolean zG2 = this.h.g();
        if (zG || zG2) {
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    public final View d(int i) {
        WeakHashMap weakHashMap = tj20.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((g(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            Rect rect = this.z;
            if (rect == null) {
                rect = new Rect();
                this.z = rect;
            }
            childAt.getHitRect(rect);
            if (this.z.contains((int) x, (int) y) && !h(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        Matrix matrix2 = this.A;
                        if (matrix2 == null) {
                            matrix2 = new Matrix();
                            this.A = matrix2;
                        }
                        matrix.invert(matrix2);
                        motionEventObtain.transform(this.A);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean zH = h(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zH) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && j(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.e;
        if (f > 0.0f && zH) {
            int i4 = this.d;
            Paint paint = this.f;
            paint.setColor((((int) ((((-16777216) & i4) >>> 24) * f)) << 24) | (i4 & 16777215));
            canvas.drawRect(i, 0.0f, width, getHeight(), paint);
        }
        return zDrawChild;
    }

    public final View e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (j(childAt)) {
                if (!j(childAt)) {
                    i1f.w("View ", childAt, " is not a drawer");
                    return null;
                }
                if (((ws9) childAt.getLayoutParams()).b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int f(View view) {
        if (!j(view)) {
            i1f.w("View ", view, " is not a drawer");
            return 0;
        }
        int i = ((ws9) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = tj20.a;
        int layoutDirection = getLayoutDirection();
        if (i == 3) {
            int i2 = this.n;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.p : this.q;
            if (i3 != 3) {
                return i3;
            }
        } else if (i == 5) {
            int i4 = this.o;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.q : this.p;
            if (i5 != 3) {
                return i5;
            }
        } else if (i == 8388611) {
            int i6 = this.p;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.n : this.o;
            if (i7 != 3) {
                return i7;
            }
        } else if (i == 8388613) {
            int i8 = this.q;
            if (i8 != 3) {
                return i8;
            }
            int i9 = layoutDirection == 0 ? this.o : this.n;
            if (i9 != 3) {
                return i9;
            }
        }
        return 0;
    }

    public final int g(View view) {
        int i = ((ws9) view.getLayoutParams()).a;
        WeakHashMap weakHashMap = tj20.a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ws9 ws9Var = new ws9(-1, -1);
        ws9Var.a = 0;
        return ws9Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ws9) {
            ws9 ws9Var = (ws9) layoutParams;
            ws9 ws9Var2 = new ws9(ws9Var);
            ws9Var2.a = 0;
            ws9Var2.a = ws9Var.a;
            return ws9Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ws9 ws9Var3 = new ws9((ViewGroup.MarginLayoutParams) layoutParams);
            ws9Var3.a = 0;
            return ws9Var3;
        }
        ws9 ws9Var4 = new ws9(layoutParams);
        ws9Var4.a = 0;
        return ws9Var4;
    }

    public float getDrawerElevation() {
        return this.b;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.v;
    }

    public final void k(View view) {
        if (!j(view)) {
            i1f.w("View ", view, " is not a sliding drawer");
            return;
        }
        ws9 ws9Var = (ws9) view.getLayoutParams();
        if (this.m) {
            ws9Var.b = 1.0f;
            ws9Var.d = 1;
            o(view, true);
            n(view);
        } else {
            ws9Var.d |= 2;
            if (a(view, 3)) {
                this.g.s(view, 0, view.getTop());
            } else {
                this.h.s(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    public final void l(int i, int i2) {
        View viewD;
        WeakHashMap weakHashMap = tj20.a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.n = i;
        } else if (i2 == 5) {
            this.o = i;
        } else if (i2 == 8388611) {
            this.p = i;
        } else if (i2 == 8388613) {
            this.q = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.g : this.h).a();
        }
        if (i != 1) {
            if (i == 2 && (viewD = d(absoluteGravity)) != null) {
                k(viewD);
                return;
            }
            return;
        }
        View viewD2 = d(absoluteGravity);
        if (viewD2 != null) {
            b(viewD2);
        }
    }

    public final void m(View view, float f) {
        int size;
        ws9 ws9Var = (ws9) view.getLayoutParams();
        if (f == ws9Var.b) {
            return;
        }
        ws9Var.b = f;
        ArrayList arrayList = this.s;
        if (arrayList == null || (size = arrayList.size() - 1) < 0) {
            return;
        }
        this.s.get(size).getClass();
        rbc.f();
    }

    public final void n(View view) {
        v7 v7Var = v7.o;
        tj20.k(view, v7Var.a());
        if (!i(view) || f(view) == 2) {
            return;
        }
        tj20.m(view, v7Var, null, this.B);
    }

    public final void o(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || j(childAt)) && !(z && childAt == view)) {
                WeakHashMap weakHashMap = tj20.a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = tj20.a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.m = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.x || this.v == null) {
            return;
        }
        WindowInsets windowInsets = this.w;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.v.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.v.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        gk20 gk20Var = this.g;
        boolean zR = gk20Var.r(motionEvent) | this.h.r(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.r = false;
            } else if (actionMasked == 2) {
                int length = gk20Var.d.length;
                for (int i = 0; i < length; i++) {
                    if ((gk20Var.k & (1 << i)) != 0) {
                        float f = gk20Var.f[i] - gk20Var.d[i];
                        float f2 = gk20Var.g[i] - gk20Var.e[i];
                        float f3 = (f2 * f2) + (f * f);
                        int i2 = gk20Var.b;
                        if (f3 > i2 * i2) {
                            xs9 xs9Var = this.i;
                            xs9Var.d.removeCallbacks(xs9Var.c);
                            xs9 xs9Var2 = this.j;
                            xs9Var2.d.removeCallbacks(xs9Var2.c);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                c(true);
                this.r = false;
            }
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.t = x;
            this.u = y;
            z = this.e > 0.0f && (viewH = gk20Var.h((int) x, (int) y)) != null && h(viewH);
            this.r = false;
        }
        if (!zR && !z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (!((ws9) getChildAt(i3).getLayoutParams()).c) {
                }
            }
            if (!this.r) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || e() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewE = e();
        if (viewE != null && f(viewE) == 0) {
            c(false);
        }
        return viewE != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        float f2;
        int i5;
        boolean z2 = true;
        this.l = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                ws9 ws9Var = (ws9) childAt.getLayoutParams();
                if (h(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) ws9Var).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) ws9Var).topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ws9Var).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f3 = measuredWidth;
                        f = ws9Var.b;
                        i5 = (-measuredWidth) + ((int) (f3 * f));
                        f2 = (measuredWidth + i5) / f3;
                    } else {
                        float f4 = measuredWidth;
                        f = ws9Var.b;
                        int i9 = i6 - ((int) (f4 * f));
                        f2 = (i6 - i9) / f4;
                        i5 = i9;
                    }
                    boolean z3 = f2 != f ? z2 : false;
                    int i10 = ws9Var.a & SyslogConstants.LOG_ALERT;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) ws9Var).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = i11 - ((ViewGroup.MarginLayoutParams) ws9Var).bottomMargin;
                            if (i14 > i15) {
                                i12 = i15 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) ws9Var).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) ws9Var).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) ws9Var).bottomMargin);
                    }
                    if (z3) {
                        m(childAt, f2);
                    }
                    int i18 = ws9Var.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (E && (rootWindowInsets = getRootWindowInsets()) != null) {
            zng zngVarM = i530.h(rootWindowInsets, null).a.m();
            gk20 gk20Var = this.g;
            gk20Var.o = Math.max(gk20Var.p, zngVarM.a);
            gk20 gk20Var2 = this.h;
            gk20Var2.o = Math.max(gk20Var2.p, zngVarM.c);
        }
        this.l = false;
        this.m = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                k530.l("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
                return;
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.w != null) {
            WeakHashMap weakHashMap = tj20.a;
            if (getFitsSystemWindows()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        WeakHashMap weakHashMap2 = tj20.a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                ws9 ws9Var = (ws9) childAt.getLayoutParams();
                if (z) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(ws9Var.a, layoutDirection);
                    boolean fitsSystemWindows = childAt.getFitsSystemWindows();
                    WindowInsets windowInsetsReplaceSystemWindowInsets = this.w;
                    if (fitsSystemWindows) {
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) ws9Var).leftMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) ws9Var).topMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) ws9Var).rightMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) ws9Var).bottomMargin = windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom();
                    }
                }
                if (h(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) ws9Var).leftMargin) - ((ViewGroup.MarginLayoutParams) ws9Var).rightMargin, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) ws9Var).topMargin) - ((ViewGroup.MarginLayoutParams) ws9Var).bottomMargin, Pow2.MAX_POW2));
                } else {
                    if (!j(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    float elevation = childAt.getElevation();
                    float f = this.b;
                    if (elevation != f) {
                        childAt.setElevation(f);
                    }
                    int iG = g(childAt);
                    int i4 = iG & 7;
                    boolean z4 = i4 == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException(u.p(new StringBuilder("Child drawer has absolute gravity "), (iG & 3) != 3 ? (iG & 5) == 5 ? "RIGHT" : Integer.toHexString(i4) : "LEFT", " but this DrawerLayout already has a drawer view along that edge"));
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.c + ((ViewGroup.MarginLayoutParams) ws9Var).leftMargin + ((ViewGroup.MarginLayoutParams) ws9Var).rightMargin, ((ViewGroup.MarginLayoutParams) ws9Var).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) ws9Var).topMargin + ((ViewGroup.MarginLayoutParams) ws9Var).bottomMargin, ((ViewGroup.MarginLayoutParams) ws9Var).height));
                }
            }
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewD;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        int i = savedState.d;
        if (i != 0 && (viewD = d(i)) != null) {
            k(viewD);
        }
        int i2 = savedState.e;
        if (i2 != 3) {
            l(i2, 3);
        }
        int i3 = savedState.f;
        if (i3 != 3) {
            l(i3, 5);
        }
        int i4 = savedState.g;
        if (i4 != 3) {
            l(i4, 8388611);
        }
        int i5 = savedState.h;
        if (i5 != 3) {
            l(i5, 8388613);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.d = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ws9 ws9Var = (ws9) getChildAt(i).getLayoutParams();
            int i2 = ws9Var.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                savedState.d = ws9Var.a;
                break;
            }
        }
        savedState.e = this.n;
        savedState.f = this.o;
        savedState.g = this.p;
        savedState.h = this.q;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        gk20 gk20Var = this.g;
        gk20Var.k(motionEvent);
        this.h.k(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.t = x;
            this.u = y;
            this.r = false;
            return true;
        }
        if (action != 1) {
            if (action != 3) {
                return true;
            }
            c(true);
            this.r = false;
            return true;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        View viewH = gk20Var.h((int) x2, (int) y2);
        if (viewH != null && h(viewH)) {
            float f = x2 - this.t;
            float f2 = y2 - this.u;
            int i = gk20Var.b;
            if ((f2 * f2) + (f * f) < i * i) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        childAt = null;
                        break;
                    }
                    childAt = getChildAt(i2);
                    if ((((ws9) childAt.getLayoutParams()).d & 1) == 1) {
                        break;
                    }
                    i2++;
                }
                z = childAt == null || f(childAt) == 2;
            }
        }
        c(z);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.l) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.b = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (j(childAt)) {
                float f2 = this.b;
                WeakHashMap weakHashMap = tj20.a;
                childAt.setElevation(f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(vs9 vs9Var) {
        if (vs9Var != null) {
            ArrayList arrayList = this.s;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.s = arrayList;
            }
            arrayList.add(vs9Var);
        }
    }

    public void setDrawerLockMode(int i) {
        l(i, 3);
        l(i, 5);
    }

    public void setScrimColor(int i) {
        this.d = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.v = i != 0 ? getContext().getDrawable(i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.v = new ColorDrawable(i);
        invalidate();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = 0;
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.v = drawable;
        invalidate();
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ws9 ws9Var = new ws9(context, attributeSet);
        ws9Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, D);
        ws9Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return ws9Var;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }
}
