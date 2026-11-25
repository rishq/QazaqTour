package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.viewpager.widget.ViewPager$SavedState;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.ui.util.HackyViewPager;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lm20 extends ViewGroup {
    public static final int[] W = {R.attr.layout_gravity};
    public static final lsw i1 = new lsw(23);
    public static final b4h y1 = new b4h((byte) 2);
    public int A;
    public int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public VelocityTracker H;
    public int I;
    public int J;
    public int K;
    public int L;
    public EdgeEffect M;
    public EdgeEffect N;
    public boolean O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public cm20 S;
    public ArrayList T;
    public final vd U;
    public int V;
    public int b;
    public final ArrayList c;
    public final am20 d;
    public final Rect e;
    public wyo f;
    public int g;
    public int h;
    public Parcelable i;
    public Scroller j;
    public boolean k;
    public i47 l;
    public int m;
    public Drawable n;
    public int o;
    public int p;
    public float q;
    public float r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public int z;

    public lm20(Context context) {
        super(context);
        this.c = new ArrayList();
        this.d = new am20();
        this.e = new Rect();
        this.h = -1;
        this.i = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.O = true;
        this.U = new vd((HackyViewPager) this, (byte) 24);
        this.V = 0;
        k();
    }

    public static boolean c(int i, int i2, int i3, View view, boolean z) {
        int i4;
        if (!(view instanceof ViewGroup)) {
            return z ? false : false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int scrollX = view.getScrollX();
        int scrollY = view.getScrollY();
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            int i5 = i2 + scrollX;
            if (i5 < childAt.getLeft() || i5 >= childAt.getRight() || (i4 = i3 + scrollY) < childAt.getTop() || i4 >= childAt.getBottom() || !c(i, i5 - childAt.getLeft(), i4 - childAt.getTop(), childAt, true)) {
            }
        }
        if (z || !view.canScrollHorizontally(-i)) {
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.u != z) {
            this.u = z;
        }
    }

    public final am20 a(int i, int i2) {
        am20 am20Var = new am20();
        am20Var.b = i;
        am20Var.a = this.f.f(this, i);
        this.f.getClass();
        am20Var.d = 1.0f;
        ArrayList arrayList = this.c;
        if (i2 < 0 || i2 >= arrayList.size()) {
            arrayList.add(am20Var);
            return am20Var;
        }
        arrayList.add(i2, am20Var);
        return am20Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        am20 am20VarH;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (am20VarH = h(childAt)) != null && am20VarH.b == this.g) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        am20 am20VarH;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (am20VarH = h(childAt)) != null && am20VarH.b == this.g) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        bm20 bm20Var = (bm20) layoutParams;
        boolean z = bm20Var.a | (view.getClass().getAnnotation(zl20.class) != null);
        bm20Var.a = z;
        if (!this.t) {
            super.addView(view, i, layoutParams);
        } else if (z) {
            k530.f("Cannot add pager decor view during layout");
        } else {
            bm20Var.d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    public final boolean b(int i) {
        boolean zRequestFocus;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view ".concat(sb.toString()));
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        boolean z = true;
        boolean zN = false;
        if (viewFindNextFocus != null && viewFindNextFocus != viewFindFocus) {
            Rect rect = this.e;
            if (i == 17) {
                int i2 = g(rect, viewFindNextFocus).left;
                int i3 = g(rect, viewFindFocus).left;
                if (viewFindFocus == null || i2 < i3) {
                    zRequestFocus = viewFindNextFocus.requestFocus();
                } else {
                    int i4 = this.g;
                    if (i4 > 0) {
                        this.v = false;
                        v(i4 - 1, 0, true, false);
                    } else {
                        z = false;
                    }
                    zN = z;
                }
            } else if (i == 66) {
                zRequestFocus = (viewFindFocus == null || g(rect, viewFindNextFocus).left > g(rect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : n();
            }
            zN = zRequestFocus;
        } else if (i == 17 || i == 1) {
            int i5 = this.g;
            if (i5 > 0) {
                this.v = false;
                v(i5 - 1, 0, true, false);
            } else {
                z = false;
            }
            zN = z;
        } else if (i == 66 || i == 2) {
            zN = n();
        }
        if (zN) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zN;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.f == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.q));
        }
        return i > 0 && scrollX < ((int) (((float) clientWidth) * this.r));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof bm20) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.k = true;
        if (this.j.isFinished() || !this.j.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.j.getCurrX();
        int currY = this.j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!o(currX)) {
                this.j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = tj20.a;
        postInvalidateOnAnimation();
    }

    public final void d(boolean z) {
        boolean z2 = this.V == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.j.isFinished()) {
                this.j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.j.getCurrX();
                int currY = this.j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.v = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            am20 am20Var = (am20) arrayList.get(i);
            if (am20Var.c) {
                am20Var.c = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            vd vdVar = this.U;
            if (!z) {
                vdVar.run();
            } else {
                WeakHashMap weakHashMap = tj20.a;
                postOnAnimation(vdVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zB;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zB = false;
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 21) {
                    if (keyCode == 22) {
                        zB = keyEvent.hasModifiers(2) ? n() : b(66);
                    } else if (keyCode != 61) {
                        zB = false;
                    } else if (keyEvent.hasNoModifiers()) {
                        zB = b(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zB = b(1);
                    } else {
                        zB = false;
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    int i = this.g;
                    if (i > 0) {
                        this.v = false;
                        v(i - 1, 0, true, false);
                        zB = true;
                    } else {
                        zB = false;
                    }
                } else {
                    zB = b(17);
                }
            }
            if (!zB) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        am20 am20VarH;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (am20VarH = h(childAt)) != null && am20VarH.b == this.g && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        wyo wyoVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (wyoVar = this.f) != null && wyoVar.d() > 1)) {
            if (!this.M.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.q * width);
                this.M.setSize(height, width);
                zDraw = this.M.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.N.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
                this.N.setSize(height2, width2);
                zDraw |= this.N.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.M.finish();
            this.N.finish();
        }
        if (zDraw) {
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e() {
        int iD = this.f.d();
        this.b = iD;
        ArrayList arrayList = this.c;
        boolean z = arrayList.size() < (this.w * 2) + 1 && arrayList.size() < iD;
        int iMax = this.g;
        int i = 0;
        boolean z2 = false;
        while (i < arrayList.size()) {
            am20 am20Var = (am20) arrayList.get(i);
            wyo wyoVar = this.f;
            Object obj = am20Var.a;
            int iE = wyoVar.e();
            if (iE != -1) {
                if (iE == -2) {
                    arrayList.remove(i);
                    i--;
                    if (!z2) {
                        this.f.getClass();
                        z2 = true;
                    }
                    this.f.b(this, am20Var.b, am20Var.a);
                    int i2 = this.g;
                    if (i2 == am20Var.b) {
                        iMax = Math.max(0, Math.min(i2, iD - 1));
                    }
                } else {
                    int i3 = am20Var.b;
                    if (i3 != iE) {
                        if (i3 == this.g) {
                            iMax = iE;
                        }
                        am20Var.b = iE;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f.getClass();
        }
        Collections.sort(arrayList, i1);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                bm20 bm20Var = (bm20) getChildAt(i4).getLayoutParams();
                if (!bm20Var.a) {
                    bm20Var.c = 0.0f;
                }
            }
            v(iMax, 0, false, true);
            requestLayout();
        }
    }

    public final void f(int i) {
        cm20 cm20Var = this.S;
        if (cm20Var != null) {
            cm20Var.c(i);
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cm20 cm20Var2 = (cm20) this.R.get(i2);
                if (cm20Var2 != null) {
                    cm20Var2.c(i);
                }
            }
        }
    }

    public final Rect g(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        bm20 bm20Var = new bm20(-1, -1);
        bm20Var.c = 0.0f;
        return bm20Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        bm20 bm20Var = new bm20(context, attributeSet);
        bm20Var.c = 0.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, W);
        bm20Var.b = typedArrayObtainStyledAttributes.getInteger(0, 48);
        typedArrayObtainStyledAttributes.recycle();
        return bm20Var;
    }

    public wyo getAdapter() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public int getCurrentItem() {
        return this.g;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.m;
    }

    public final am20 h(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                return null;
            }
            am20 am20Var = (am20) arrayList.get(i);
            if (this.f.g(view, am20Var.a)) {
                return am20Var;
            }
            i++;
        }
    }

    public final am20 i() {
        am20 am20Var;
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.m / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        am20 am20Var2 = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 >= arrayList.size()) {
                break;
            }
            am20 am20Var3 = (am20) arrayList.get(i2);
            if (z || am20Var3.b == (i = i3 + 1)) {
                am20Var = am20Var3;
            } else {
                float f4 = f + f3 + f2;
                am20 am20Var4 = this.d;
                am20Var4.e = f4;
                am20Var4.b = i;
                this.f.getClass();
                am20Var4.d = 1.0f;
                i2--;
                am20Var = am20Var4;
            }
            f = am20Var.e;
            float f5 = am20Var.d + f + f2;
            if (!z && scrollX < f) {
                break;
            }
            if (scrollX < f5 || i2 == arrayList.size() - 1) {
                return am20Var;
            }
            int i4 = am20Var.b;
            float f6 = am20Var.d;
            i2++;
            am20 am20Var5 = am20Var;
            i3 = i4;
            f3 = f6;
            am20Var2 = am20Var5;
            z = false;
        }
        return am20Var2;
    }

    public final am20 j(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i2 >= arrayList.size()) {
                return null;
            }
            am20 am20Var = (am20) arrayList.get(i2);
            if (am20Var.b == i) {
                return am20Var;
            }
            i2++;
        }
    }

    public final void k() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.j = new Scroller(context, y1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.B = viewConfiguration.getScaledPagingTouchSlop();
        this.I = (int) (400.0f * f);
        this.J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.M = new EdgeEffect(context);
        this.N = new EdgeEffect(context);
        this.K = (int) (25.0f * f);
        this.L = (int) (2.0f * f);
        this.z = (int) (f * 16.0f);
        tj20.o(this, new h73(this, (byte) 9));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        lj20.c(this, new dgn(this));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public final void l(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.Q > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                bm20 bm20Var = (bm20) childAt.getLayoutParams();
                if (bm20Var.a) {
                    int i4 = bm20Var.b & 7;
                    if (i4 != 1) {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i5 = iMax;
                    width = paddingLeft;
                    paddingLeft = i5;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        cm20 cm20Var = this.S;
        if (cm20Var != null) {
            cm20Var.a(i, f);
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                cm20 cm20Var2 = (cm20) this.R.get(i6);
                if (cm20Var2 != null) {
                    cm20Var2.a(i, f);
                }
            }
        }
        this.P = true;
    }

    public final void m(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.G) {
            int i = actionIndex == 0 ? 1 : 0;
            this.C = motionEvent.getX(i);
            this.G = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean n() {
        wyo wyoVar = this.f;
        if (wyoVar == null || this.g >= wyoVar.d() - 1) {
            return false;
        }
        int i = this.g + 1;
        this.v = false;
        v(i, 0, true, false);
        return true;
    }

    public final boolean o(int i) {
        if (this.c.size() == 0) {
            if (!this.O) {
                this.P = false;
                l(0, 0.0f, 0);
                if (!this.P) {
                    k530.f("onPageScrolled did not call superclass implementation");
                    return false;
                }
            }
            return false;
        }
        am20 am20VarI = i();
        int clientWidth = getClientWidth();
        int i2 = this.m;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = am20VarI.b;
        float f2 = ((i / f) - am20VarI.e) / (am20VarI.d + (i2 / f));
        this.P = false;
        l(i4, f2, (int) (i3 * f2));
        if (this.P) {
            return true;
        }
        k530.f("onPageScrolled did not call superclass implementation");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.U);
        Scroller scroller = this.j;
        if (scroller != null && !scroller.isFinished()) {
            this.j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.m <= 0 || this.n == null) {
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList.size() <= 0 || this.f == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f2 = width;
        float f3 = this.m / f2;
        int i2 = 0;
        am20 am20Var = (am20) arrayList.get(0);
        float f4 = am20Var.e;
        int size = arrayList.size();
        int i3 = am20Var.b;
        int i4 = ((am20) arrayList.get(size - 1)).b;
        while (i3 < i4) {
            while (true) {
                i = am20Var.b;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                am20Var = (am20) arrayList.get(i2);
            }
            if (i3 == i) {
                float f5 = am20Var.e;
                float f6 = am20Var.d;
                f = (f5 + f6) * f2;
                f4 = f5 + f6 + f3;
            } else {
                this.f.getClass();
                f = (f4 + 1.0f) * f2;
                f4 = 1.0f + f3 + f4;
            }
            if (this.m + f > scrollX) {
                this.n.setBounds(Math.round(f), this.o, Math.round(this.m + f), this.p);
                this.n.draw(canvas);
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            arrayList = arrayList;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            t();
            return false;
        }
        if (action != 0) {
            if (this.x) {
                return true;
            }
            if (this.y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.E = x;
            this.C = x;
            float y = motionEvent.getY();
            this.F = y;
            this.D = y;
            this.G = motionEvent.getPointerId(0);
            this.y = false;
            this.k = true;
            this.j.computeScrollOffset();
            if (this.V != 2 || Math.abs(this.j.getFinalX() - this.j.getCurrX()) <= this.L) {
                d(false);
                this.x = false;
            } else {
                this.j.abortAnimation();
                this.v = false;
                q();
                this.x = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.G;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.C;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.F);
                if (f != 0.0f) {
                    float f2 = this.C;
                    if ((f2 >= this.A || f <= 0.0f) && ((f2 <= getWidth() - this.A || f >= 0.0f) && c((int) f, (int) x2, (int) y2, this, false))) {
                        this.C = x2;
                        this.D = y2;
                        this.y = true;
                        return false;
                    }
                }
                float f3 = this.B;
                if (fAbs > f3 && fAbs * 0.5f > fAbs2) {
                    this.x = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f4 = this.E;
                    float f5 = this.B;
                    this.C = f > 0.0f ? f4 + f5 : f4 - f5;
                    this.D = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > f3) {
                    this.y = true;
                }
                if (this.x && p(x2)) {
                    WeakHashMap weakHashMap = tj20.a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            m(motionEvent);
        }
        VelocityTracker velocityTrackerObtain = this.H;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.H = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        return this.x;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        am20 am20VarH;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                bm20 bm20Var = (bm20) childAt.getLayoutParams();
                if (bm20Var.a) {
                    int i9 = bm20Var.b;
                    int i10 = i9 & 7;
                    int i11 = i9 & SyslogConstants.LOG_ALERT;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 != 16) {
                            if (i11 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + paddingTop);
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i14 = paddingLeft + scrollX;
                        childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + paddingTop);
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i15;
                    if (i11 != 16) {
                        if (i11 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i11 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, childAt.getMeasuredHeight() + paddingTop);
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i17 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i17;
                    int i18 = paddingLeft + scrollX;
                    childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, childAt.getMeasuredHeight() + paddingTop);
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i19 = (i5 - paddingLeft) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                bm20 bm20Var2 = (bm20) childAt2.getLayoutParams();
                if (!bm20Var2.a && (am20VarH = h(childAt2)) != null) {
                    float f = i19;
                    int i21 = ((int) (am20VarH.e * f)) + paddingLeft;
                    if (bm20Var2.d) {
                        bm20Var2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * bm20Var2.c), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, Pow2.MAX_POW2));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.o = paddingTop;
        this.p = i6 - paddingBottom;
        this.Q = i7;
        if (this.O) {
            z2 = false;
            u(this.g, 0, false, false);
        } else {
            z2 = false;
        }
        this.O = z2;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        bm20 bm20Var;
        bm20 bm20Var2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.A = Math.min(measuredWidth / 10, this.z);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = Pow2.MAX_POW2;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (bm20Var2 = (bm20) childAt.getLayoutParams()) != null && bm20Var2.a) {
                int i6 = bm20Var2.b;
                int i7 = i6 & 7;
                int i8 = i6 & SyslogConstants.LOG_ALERT;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Level.ALL_INT;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) bm20Var2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) bm20Var2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, Pow2.MAX_POW2);
        this.s = View.MeasureSpec.makeMeasureSpec(measuredHeight, Pow2.MAX_POW2);
        this.t = true;
        q();
        this.t = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((bm20Var = (bm20) childAt2.getLayoutParams()) == null || !bm20Var.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * bm20Var.c), Pow2.MAX_POW2), this.s);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        am20 am20VarH;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (am20VarH = h(childAt)) != null && am20VarH.b == this.g && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ViewPager$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ViewPager$SavedState viewPager$SavedState = (ViewPager$SavedState) parcelable;
        super.onRestoreInstanceState(viewPager$SavedState.b);
        wyo wyoVar = this.f;
        int i = viewPager$SavedState.d;
        if (wyoVar != null) {
            v(i, 0, false, true);
        } else {
            this.h = i;
            this.i = viewPager$SavedState.e;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ViewPager$SavedState viewPager$SavedState = new ViewPager$SavedState(super.onSaveInstanceState());
        viewPager$SavedState.d = this.g;
        wyo wyoVar = this.f;
        if (wyoVar != null) {
            wyoVar.getClass();
            viewPager$SavedState.e = null;
        }
        return viewPager$SavedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.m;
            s(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        wyo wyoVar;
        boolean zT = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (wyoVar = this.f) == null || wyoVar.d() == 0) {
            return false;
        }
        VelocityTracker velocityTrackerObtain = this.H;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.H = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.j.abortAnimation();
            this.v = false;
            q();
            float x = motionEvent.getX();
            this.E = x;
            this.C = x;
            float y = motionEvent.getY();
            this.F = y;
            this.D = y;
            this.G = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.C = motionEvent.getX(actionIndex);
                        this.G = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m(motionEvent);
                        this.C = motionEvent.getX(motionEvent.findPointerIndex(this.G));
                    }
                } else if (this.x) {
                    u(this.g, 0, true, false);
                    zT = t();
                }
            } else if (!this.x) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.G);
                if (iFindPointerIndex == -1) {
                    zT = t();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.C);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y2 - this.D);
                    if (fAbs > this.B && fAbs > fAbs2) {
                        this.x = true;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                        float f = this.E;
                        float f2 = x2 - f;
                        int i = this.B;
                        this.C = f2 > 0.0f ? f + i : f - i;
                        this.D = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.x) {
                        zT = p(motionEvent.getX(motionEvent.findPointerIndex(this.G)));
                    }
                }
            } else if (this.x) {
                zT = p(motionEvent.getX(motionEvent.findPointerIndex(this.G)));
            }
        } else if (this.x) {
            VelocityTracker velocityTracker = this.H;
            velocityTracker.computeCurrentVelocity(1000, this.J);
            int xVelocity = (int) velocityTracker.getXVelocity(this.G);
            this.v = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            am20 am20VarI = i();
            float f3 = clientWidth;
            float f4 = this.m / f3;
            int iMax = am20VarI.b;
            float f5 = ((scrollX / f3) - am20VarI.e) / (am20VarI.d + f4);
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.G)) - this.E)) <= this.K || Math.abs(xVelocity) <= this.I) {
                iMax += (int) (f5 + (iMax >= this.g ? 0.4f : 0.6f));
            } else if (xVelocity <= 0) {
                iMax++;
            }
            ArrayList arrayList = this.c;
            if (arrayList.size() > 0) {
                iMax = Math.max(((am20) arrayList.get(0)).b, Math.min(iMax, ((am20) u.f(1, arrayList)).b));
            }
            v(iMax, xVelocity, true, true);
            zT = t();
        }
        if (zT) {
            WeakHashMap weakHashMap = tj20.a;
            postInvalidateOnAnimation();
        }
        return true;
    }

    public final boolean p(float f) {
        boolean z;
        boolean z2;
        float f2 = this.C - f;
        this.C = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.q * clientWidth;
        float f4 = this.r * clientWidth;
        ArrayList arrayList = this.c;
        boolean z3 = false;
        am20 am20Var = (am20) arrayList.get(0);
        am20 am20Var2 = (am20) u.f(1, arrayList);
        if (am20Var.b != 0) {
            f3 = am20Var.e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (am20Var2.b != this.f.d() - 1) {
            f4 = am20Var2.e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.M.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.N.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.C = (scrollX - i) + this.C;
        scrollTo(i, getScrollY());
        o(i);
        return z3;
    }

    public final void q() {
        r(this.g);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c3 A[PHI: r7 r11 r15
  0x00c3: PHI (r7v15 int) = (r7v14 int), (r7v4 int), (r7v18 int) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r11v32 int) = (r11v1 int), (r11v31 int), (r11v35 int) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c3: PHI (r15v6 float) = (r15v4 float), (r15v5 float), (r15v3 float) binds: [B:62:0x00e7, B:59:0x00d3, B:50:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0145 A[PHI: r3 r12
  0x0145: PHI (r3v21 float) = (r3v19 float), (r3v20 float), (r3v18 float) binds: [B:96:0x016c, B:93:0x0156, B:86:0x013c] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r12v25 int) = (r12v23 int), (r12v24 int), (r12v22 int) binds: [B:96:0x016c, B:93:0x0156, B:86:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    public final void r(int i) {
        am20 am20VarJ;
        String hexString;
        ArrayList arrayList;
        am20 am20VarA;
        float f;
        am20 am20VarH;
        am20 am20VarH2;
        int i2;
        int i3;
        am20 am20Var;
        am20 am20Var2;
        am20 am20Var3;
        int i4 = this.g;
        if (i4 != i) {
            am20VarJ = j(i4);
            this.g = i;
        } else {
            am20VarJ = null;
        }
        if (this.f == null || this.v || getWindowToken() == null) {
            return;
        }
        this.f.getClass();
        int i5 = this.w;
        int iMax = Math.max(0, this.g - i5);
        int iD = this.f.d();
        int iMin = Math.min(iD - 1, this.g + i5);
        if (iD != this.b) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            h18.o(this.b, iD, ", found: ", " Pager id: ", sb);
            sb.append(hexString);
            sb.append(" Pager class: ");
            sb.append(getClass());
            sb.append(" Problematic adapter: ");
            ea20.l(sb, this.f.getClass());
            return;
        }
        int i6 = 0;
        while (true) {
            arrayList = this.c;
            if (i6 < arrayList.size()) {
                am20VarA = (am20) arrayList.get(i6);
                int i7 = am20VarA.b;
                int i8 = this.g;
                if (i7 >= i8) {
                    if (i7 != i8) {
                        break;
                    } else {
                        break;
                    }
                }
                i6++;
            }
            am20VarA = null;
            break;
        }
        if (am20VarA == null && iD > 0) {
            am20VarA = a(this.g, i6);
        }
        if (am20VarA != null) {
            int i9 = i6 - 1;
            am20 am20Var4 = i9 >= 0 ? (am20) arrayList.get(i9) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - am20VarA.d);
            float f2 = 0.0f;
            for (int i10 = this.g - 1; i10 >= 0; i10--) {
                if (f2 < paddingLeft || i10 >= iMax) {
                    if (am20Var4 == null || i10 != am20Var4.b) {
                        f2 += a(i10, i9 + 1).d;
                        i6++;
                        if (i9 >= 0) {
                            am20Var3 = (am20) arrayList.get(i9);
                        } else {
                            am20Var3 = null;
                        }
                    } else {
                        f2 += am20Var4.d;
                        i9--;
                        if (i9 >= 0) {
                            am20Var3 = (am20) arrayList.get(i9);
                        } else {
                            am20Var3 = null;
                        }
                    }
                    am20Var4 = am20Var3;
                } else {
                    if (am20Var4 == null) {
                        break;
                    }
                    if (i10 == am20Var4.b && !am20Var4.c) {
                        arrayList.remove(i9);
                        this.f.b(this, i10, am20Var4.a);
                        i9--;
                        i6--;
                        if (i9 >= 0) {
                            am20Var3 = (am20) arrayList.get(i9);
                        } else {
                            am20Var3 = null;
                        }
                        am20Var4 = am20Var3;
                    }
                }
            }
            f = 0.0f;
            float f3 = am20VarA.d;
            int i11 = i6 + 1;
            if (f3 < 2.0f) {
                am20 am20Var5 = i11 < arrayList.size() ? (am20) arrayList.get(i11) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i12 = i11;
                for (int i13 = this.g + 1; i13 < iD; i13++) {
                    if (f3 >= paddingRight && i13 > iMin) {
                        if (am20Var5 == null) {
                            break;
                        }
                        if (i13 == am20Var5.b && !am20Var5.c) {
                            arrayList.remove(i12);
                            this.f.b(this, i13, am20Var5.a);
                            if (i12 < arrayList.size()) {
                                am20Var5 = (am20) arrayList.get(i12);
                            } else {
                                am20Var5 = null;
                            }
                        }
                    } else if (am20Var5 == null || i13 != am20Var5.b) {
                        am20 am20VarA2 = a(i13, i12);
                        i12++;
                        f3 += am20VarA2.d;
                        if (i12 < arrayList.size()) {
                            am20Var5 = (am20) arrayList.get(i12);
                        } else {
                            am20Var5 = null;
                        }
                    } else {
                        f3 += am20Var5.d;
                        i12++;
                        if (i12 < arrayList.size()) {
                            am20Var5 = (am20) arrayList.get(i12);
                        } else {
                            am20Var5 = null;
                        }
                    }
                }
            }
            int iD2 = this.f.d();
            int clientWidth2 = getClientWidth();
            float f4 = clientWidth2 > 0 ? this.m / clientWidth2 : 0.0f;
            if (am20VarJ != null) {
                int i14 = am20VarJ.b;
                int i15 = am20VarA.b;
                if (i14 < i15) {
                    float f5 = am20VarJ.e + am20VarJ.d + f4;
                    int i16 = i14 + 1;
                    int i17 = 0;
                    while (i16 <= am20VarA.b && i17 < arrayList.size()) {
                        Object obj = arrayList.get(i17);
                        while (true) {
                            am20Var2 = (am20) obj;
                            if (i16 <= am20Var2.b || i17 >= arrayList.size() - 1) {
                                break;
                            }
                            i17++;
                            obj = arrayList.get(i17);
                        }
                        while (i16 < am20Var2.b) {
                            this.f.getClass();
                            f5 += 1.0f + f4;
                            i16++;
                        }
                        am20Var2.e = f5;
                        f5 += am20Var2.d + f4;
                        i16++;
                    }
                } else if (i14 > i15) {
                    int size = arrayList.size() - 1;
                    float f6 = am20VarJ.e;
                    while (true) {
                        i14--;
                        if (i14 < am20VarA.b || size < 0) {
                            break;
                        }
                        Object obj2 = arrayList.get(size);
                        while (true) {
                            am20Var = (am20) obj2;
                            if (i14 >= am20Var.b || size <= 0) {
                                break;
                            }
                            size--;
                            obj2 = arrayList.get(size);
                        }
                        while (i14 > am20Var.b) {
                            this.f.getClass();
                            f6 -= 1.0f + f4;
                            i14--;
                        }
                        f6 -= am20Var.d + f4;
                        am20Var.e = f6;
                    }
                }
            }
            int size2 = arrayList.size();
            float f7 = am20VarA.e;
            int i18 = am20VarA.b;
            int i19 = i18 - 1;
            this.q = i18 == 0 ? f7 : -3.4028235E38f;
            int i20 = iD2 - 1;
            this.r = i18 == i20 ? (am20VarA.d + f7) - 1.0f : Float.MAX_VALUE;
            int i21 = i6 - 1;
            while (i21 >= 0) {
                am20 am20Var6 = (am20) arrayList.get(i21);
                while (true) {
                    i3 = am20Var6.b;
                    if (i19 <= i3) {
                        break;
                    }
                    i19--;
                    this.f.getClass();
                    f7 -= 1.0f + f4;
                }
                f7 -= am20Var6.d + f4;
                am20Var6.e = f7;
                if (i3 == 0) {
                    this.q = f7;
                }
                i21--;
                i19--;
            }
            float f8 = am20VarA.e + am20VarA.d + f4;
            int i22 = am20VarA.b;
            while (true) {
                i22++;
                if (i11 >= size2) {
                    break;
                }
                am20 am20Var7 = (am20) arrayList.get(i11);
                while (true) {
                    i2 = am20Var7.b;
                    if (i22 >= i2) {
                        break;
                    }
                    i22++;
                    this.f.getClass();
                    f8 += 1.0f + f4;
                }
                if (i2 == i20) {
                    this.r = (am20Var7.d + f8) - 1.0f;
                }
                am20Var7.e = f8;
                f8 += am20Var7.d + f4;
                i11++;
            }
            this.f.h(am20VarA.a);
        } else {
            f = 0.0f;
        }
        this.f.getClass();
        int childCount = getChildCount();
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt = getChildAt(i23);
            bm20 bm20Var = (bm20) childAt.getLayoutParams();
            bm20Var.getClass();
            if (!bm20Var.a && bm20Var.c == f && (am20VarH2 = h(childAt)) != null) {
                bm20Var.c = am20VarH2.d;
            }
        }
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == null) {
                am20VarH = null;
                break;
            }
            while (true) {
                Object parent = viewFindFocus.getParent();
                if (parent == this) {
                    am20VarH = h(viewFindFocus);
                    break;
                } else {
                    if (parent == null || !(parent instanceof View)) {
                        am20VarH = null;
                        break;
                    }
                    viewFindFocus = (View) parent;
                }
            }
            if (am20VarH == null || am20VarH.b != this.g) {
                for (int i24 = 0; i24 < getChildCount(); i24++) {
                    View childAt2 = getChildAt(i24);
                    am20 am20VarH3 = h(childAt2);
                    if (am20VarH3 != null && am20VarH3.b == this.g && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.c.isEmpty()) {
            if (!this.j.isFinished()) {
                this.j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        am20 am20VarJ = j(this.g);
        int iMin = (int) ((am20VarJ != null ? Math.min(am20VarJ.e, this.r) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            d(false);
            scrollTo(iMin, getScrollY());
        }
    }

    public void setAdapter(wyo wyoVar) {
        ArrayList arrayList = this.c;
        wyo wyoVar2 = this.f;
        if (wyoVar2 != null) {
            synchronized (wyoVar2) {
                wyoVar2.b = null;
            }
            this.f.getClass();
            for (int i = 0; i < arrayList.size(); i++) {
                am20 am20Var = (am20) arrayList.get(i);
                this.f.b(this, am20Var.b, am20Var.a);
            }
            this.f.getClass();
            arrayList.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((bm20) getChildAt(i2).getLayoutParams()).a) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.g = 0;
            scrollTo(0, 0);
        }
        this.f = wyoVar;
        this.b = 0;
        if (wyoVar != null) {
            i47 i47Var = this.l;
            if (i47Var == null) {
                i47Var = new i47(this, (byte) 3);
                this.l = i47Var;
            }
            wyo wyoVar3 = this.f;
            synchronized (wyoVar3) {
                wyoVar3.b = i47Var;
            }
            this.v = false;
            boolean z = this.O;
            this.O = true;
            this.b = this.f.d();
            if (this.h >= 0) {
                this.f.getClass();
                v(this.h, 0, false, true);
                this.h = -1;
                this.i = null;
            } else if (z) {
                requestLayout();
            } else {
                q();
            }
        }
        ArrayList arrayList2 = this.T;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.T.size();
        for (int i3 = 0; i3 < size; i3++) {
            o4y o4yVar = (o4y) this.T.get(i3);
            x4y x4yVar = o4yVar.b;
            if (x4yVar.K == this) {
                x4yVar.l(wyoVar, o4yVar.a);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.v = false;
        v(i, 0, !this.O, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.w) {
            this.w = i;
            q();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(cm20 cm20Var) {
        this.S = cm20Var;
    }

    public void setPageMargin(int i) {
        int i2 = this.m;
        this.m = i;
        int width = getWidth();
        s(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.V == i) {
            return;
        }
        this.V = i;
        cm20 cm20Var = this.S;
        if (cm20Var != null) {
            cm20Var.b(i);
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cm20 cm20Var2 = (cm20) this.R.get(i2);
                if (cm20Var2 != null) {
                    cm20Var2.b(i);
                }
            }
        }
    }

    public final boolean t() {
        this.G = -1;
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.H = null;
        }
        this.M.onRelease();
        this.N.onRelease();
        return this.M.isFinished() || this.N.isFinished();
    }

    public final void u(int i, int i2, boolean z, boolean z2) {
        int iMax;
        int scrollX;
        int iAbs;
        am20 am20VarJ = j(i);
        if (am20VarJ != null) {
            iMax = (int) (Math.max(this.q, Math.min(am20VarJ.e, this.r)) * getClientWidth());
        } else {
            iMax = 0;
        }
        if (!z) {
            if (z2) {
                f(i);
            }
            d(false);
            scrollTo(iMax, 0);
            o(iMax);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.j;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                boolean z3 = this.k;
                Scroller scroller2 = this.j;
                scrollX = z3 ? scroller2.getCurrX() : scroller2.getStartX();
                this.j.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i3 = scrollX;
            int scrollY = getScrollY();
            int i4 = iMax - i3;
            int i5 = 0 - scrollY;
            if (i4 == 0 && i5 == 0) {
                d(false);
                q();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i6 = clientWidth / 2;
                float f = clientWidth;
                float f2 = i6;
                float fSin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                int iAbs2 = Math.abs(i2);
                if (iAbs2 > 0) {
                    iAbs = Math.round(Math.abs(fSin / iAbs2) * 1000.0f) * 4;
                } else {
                    this.f.getClass();
                    iAbs = (int) (((Math.abs(i4) / ((f * 1.0f) + this.m)) + 1.0f) * 100.0f);
                }
                int iMin = Math.min(iAbs, 600);
                this.k = false;
                this.j.startScroll(i3, scrollY, i4, i5, iMin);
                WeakHashMap weakHashMap = tj20.a;
                postInvalidateOnAnimation();
            }
        }
        if (z2) {
            f(i);
        }
    }

    public final void v(int i, int i2, boolean z, boolean z2) {
        wyo wyoVar = this.f;
        if (wyoVar == null || wyoVar.d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.c;
        if (!z2 && this.g == i && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f.d()) {
            i = this.f.d() - 1;
        }
        int i3 = this.w;
        int i4 = this.g;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((am20) arrayList.get(i5)).c = true;
            }
        }
        boolean z3 = this.g != i;
        if (!this.O) {
            r(i);
            u(i, i2, z, z3);
        } else {
            this.g = i;
            if (z3) {
                f(i);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n;
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getDrawable(i));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public lm20(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new ArrayList();
        this.d = new am20();
        this.e = new Rect();
        this.h = -1;
        this.i = null;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.O = true;
        this.U = new vd((HackyViewPager) this, (byte) 24);
        this.V = 0;
        k();
    }
}
