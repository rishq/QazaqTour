package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ListView;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.awm;
import defpackage.axx;
import defpackage.bxx;
import defpackage.cur;
import defpackage.cvr;
import defpackage.cxx;
import defpackage.dm6;
import defpackage.du10;
import defpackage.dxx;
import defpackage.fm4;
import defpackage.gm6;
import defpackage.kmu;
import defpackage.ovx;
import defpackage.tj20;
import defpackage.um4;
import defpackage.vm4;
import defpackage.xvm;
import defpackage.yvm;
import defpackage.zvm;
import defpackage.zwx;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class SwipeRefreshLayout extends ViewGroup implements awm, zvm, xvm {
    public static final int[] M = {R.attr.enabled};
    public final vm4 A;
    public axx B;
    public axx C;
    public bxx D;
    public bxx E;
    public boolean F;
    public int G;
    public cxx H;
    public boolean I;
    public final zwx J;
    public final axx K;
    public final axx L;
    public View b;
    public dxx c;
    public boolean d;
    public final int e;
    public float f;
    public float g;
    public final cur h;
    public final yvm i;
    public final int[] j;
    public final int[] k;
    public final int[] l;
    public boolean m;
    public final int n;
    public int o;
    public float p;
    public float q;
    public boolean r;
    public int s;
    public final DecelerateInterpolator t;
    public final fm4 u;
    public int v;
    public int w;
    public final int x;
    public final int y;
    public int z;

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.f = -1.0f;
        this.j = new int[2];
        this.k = new int[2];
        this.l = new int[2];
        this.s = -1;
        this.v = -1;
        this.J = new zwx(this, (byte) 0);
        this.K = new axx(this, (byte) 2);
        this.L = new axx(this, (byte) 3);
        this.e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.n = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.G = (int) (displayMetrics.density * 40.0f);
        fm4 fm4Var = new fm4(getContext());
        float f = fm4Var.getContext().getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = fm4Var.getContext().obtainStyledAttributes(cvr.a);
        fm4Var.c = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = tj20.a;
        fm4Var.setElevation(f * 4.0f);
        shapeDrawable.getPaint().setColor(fm4Var.c);
        fm4Var.setBackground(shapeDrawable);
        this.u = fm4Var;
        vm4 vm4Var = new vm4(getContext());
        this.A = vm4Var;
        vm4Var.c(1);
        this.u.setImageDrawable(this.A);
        this.u.setVisibility(8);
        addView(this.u);
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.y = i;
        this.f = i;
        this.h = new cur();
        this.i = new yvm(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.G;
        this.o = i2;
        this.x = i2;
        k(1.0f);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, M);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i) {
        this.u.getBackground().setAlpha(i);
        this.A.setAlpha(i);
    }

    public final boolean a() {
        cxx cxxVar = this.H;
        View view = this.b;
        if (cxxVar == null) {
            return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
        }
        UserDetailsFragment userDetailsFragment = ((du10) cxxVar).b;
        kmu kmuVar = UserDetailsFragment.z;
        ViewGroup.LayoutParams layoutParams = userDetailsFragment.V().u.i.getLayoutParams();
        gm6 gm6Var = layoutParams instanceof gm6 ? (gm6) layoutParams : null;
        dm6 dm6Var = gm6Var != null ? gm6Var.a : null;
        AppBarLayout.Behavior behavior = dm6Var instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) dm6Var : null;
        return (behavior != null ? behavior.v() : 0) < 0;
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

    @Override // defpackage.zvm
    public final void d(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 285) {
            return super.dispatchKeyEvent(keyEvent);
        }
        n(true, true);
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.i.a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.i.b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.i.c(iArr, i, i2, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.i.d(i, i2, i3, i4, iArr, 0, null);
    }

    public final void e() {
        if (this.b == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.u)) {
                    this.b = childAt;
                    return;
                }
            }
        }
    }

    public final void f(float f) {
        if (f > this.f) {
            m(true, true);
            return;
        }
        this.d = false;
        vm4 vm4Var = this.A;
        um4 um4Var = vm4Var.b;
        um4Var.e = 0.0f;
        um4Var.f = 0.0f;
        vm4Var.invalidateSelf();
        zwx zwxVar = new zwx(this, (byte) 1);
        this.w = this.o;
        axx axxVar = this.L;
        axxVar.reset();
        axxVar.setDuration(200L);
        axxVar.setInterpolator(this.t);
        fm4 fm4Var = this.u;
        fm4Var.b = zwxVar;
        fm4Var.clearAnimation();
        fm4Var.startAnimation(axxVar);
        um4 um4Var2 = vm4Var.b;
        if (um4Var2.n) {
            um4Var2.n = false;
        }
        vm4Var.invalidateSelf();
    }

    @Override // defpackage.awm
    public final void g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 != 0) {
            return;
        }
        int i6 = iArr[1];
        if (i5 == 0) {
            this.i.d(i, i2, i3, i4, this.k, i5, iArr);
        }
        int i7 = i4 - (iArr[1] - i6);
        int i8 = i7 == 0 ? this.k[1] + i4 : i7;
        if (i8 >= 0 || a()) {
            return;
        }
        float fAbs = this.g + Math.abs(i8);
        this.g = fAbs;
        j(fAbs);
        iArr[1] = iArr[1] + i7;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.v;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        return i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        cur curVar = this.h;
        return curVar.c | curVar.b;
    }

    public int getProgressCircleDiameter() {
        return this.G;
    }

    public int getProgressViewEndOffset() {
        return this.y;
    }

    public int getProgressViewStartOffset() {
        return this.x;
    }

    @Override // defpackage.zvm
    public final void h(View view, int i, int i2, int i3, int i4, int i5) {
        g(view, i, i2, i3, i4, i5, this.l);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.i.f(0);
    }

    @Override // defpackage.zvm
    public final boolean i(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            return onStartNestedScroll(view, view2, i);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.i.d;
    }

    public final void j(float f) {
        bxx bxxVar;
        bxx bxxVar2;
        vm4 vm4Var = this.A;
        um4 um4Var = vm4Var.b;
        if (!um4Var.n) {
            um4Var.n = true;
        }
        vm4Var.invalidateSelf();
        float fMin = Math.min(1.0f, Math.abs(f / this.f));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.f;
        int i = this.z;
        if (i <= 0) {
            i = this.y;
        }
        float f2 = i;
        double dMax = Math.max(0.0f, Math.min(fAbs, f2 * 2.0f) / f2) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i2 = this.x + ((int) ((f2 * fMin) + (f2 * fPow * 2.0f)));
        fm4 fm4Var = this.u;
        if (fm4Var.getVisibility() != 0) {
            fm4Var.setVisibility(0);
        }
        fm4Var.setScaleX(1.0f);
        fm4Var.setScaleY(1.0f);
        if (f < this.f) {
            if (vm4Var.b.t > 76 && ((bxxVar2 = this.D) == null || !bxxVar2.hasStarted() || bxxVar2.hasEnded())) {
                bxx bxxVar3 = new bxx(this, vm4Var.b.t, 76);
                bxxVar3.setDuration(300L);
                fm4Var.b = null;
                fm4Var.clearAnimation();
                fm4Var.startAnimation(bxxVar3);
                this.D = bxxVar3;
            }
        } else if (vm4Var.b.t < 255 && ((bxxVar = this.E) == null || !bxxVar.hasStarted() || bxxVar.hasEnded())) {
            bxx bxxVar4 = new bxx(this, vm4Var.b.t, 255);
            bxxVar4.setDuration(300L);
            fm4Var.b = null;
            fm4Var.clearAnimation();
            fm4Var.startAnimation(bxxVar4);
            this.E = bxxVar4;
        }
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        um4 um4Var2 = vm4Var.b;
        um4Var2.e = 0.0f;
        um4Var2.f = fMin2;
        vm4Var.invalidateSelf();
        float fMin3 = Math.min(1.0f, fMax);
        um4 um4Var3 = vm4Var.b;
        if (fMin3 != um4Var3.p) {
            um4Var3.p = fMin3;
        }
        vm4Var.invalidateSelf();
        vm4Var.b.g = ((fPow * 2.0f) + ((fMax * 0.4f) - 0.25f)) * 0.5f;
        vm4Var.invalidateSelf();
        setTargetOffsetTopAndBottom(i2 - this.o);
    }

    public final void k(float f) {
        int i = this.w;
        setTargetOffsetTopAndBottom((i + ((int) ((this.x - i) * f))) - this.u.getTop());
    }

    public final void l() {
        this.u.clearAnimation();
        this.A.stop();
        this.u.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.x - this.o);
        this.o = this.u.getTop();
    }

    public final void m(boolean z, boolean z2) {
        if (this.d != z) {
            this.F = z2;
            e();
            this.d = z;
            fm4 fm4Var = this.u;
            zwx zwxVar = this.J;
            if (!z) {
                axx axxVar = new axx(this, (byte) 1);
                this.C = axxVar;
                axxVar.setDuration(150L);
                fm4Var.b = zwxVar;
                fm4Var.clearAnimation();
                fm4Var.startAnimation(this.C);
                return;
            }
            this.w = this.o;
            axx axxVar2 = this.K;
            axxVar2.reset();
            axxVar2.setDuration(200L);
            axxVar2.setInterpolator(this.t);
            if (zwxVar != null) {
                fm4Var.b = zwxVar;
            }
            fm4Var.clearAnimation();
            fm4Var.startAnimation(axxVar2);
        }
    }

    public final void n(boolean z, boolean z2) {
        if (!z || this.d == z) {
            m(z, false);
            return;
        }
        this.d = z;
        setTargetOffsetTopAndBottom((this.y + this.x) - this.o);
        this.F = z2;
        fm4 fm4Var = this.u;
        fm4Var.setVisibility(0);
        this.A.setAlpha(255);
        axx axxVar = new axx(this, (byte) 0);
        this.B = axxVar;
        axxVar.setDuration(this.n);
        zwx zwxVar = this.J;
        if (zwxVar != null) {
            fm4Var.b = zwxVar;
        }
        fm4Var.clearAnimation();
        fm4Var.startAnimation(this.B);
    }

    public final void o(float f) {
        float f2 = this.q;
        float f3 = f - f2;
        float f4 = this.e;
        if (f3 <= f4 || this.r) {
            return;
        }
        this.p = f2 + f4;
        this.r = true;
        this.A.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.d && !this.m) {
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.r = false;
                    this.s = -1;
                } else if (actionMasked == 2) {
                    int i = this.s;
                    if (i == -1) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    if (iFindPointerIndex >= 0) {
                        o(motionEvent.getY(iFindPointerIndex));
                    }
                } else if (actionMasked == 3) {
                    this.r = false;
                    this.s = -1;
                } else if (actionMasked == 6) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (motionEvent.getPointerId(actionIndex) == this.s) {
                        this.s = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
                return this.r;
            }
            setTargetOffsetTopAndBottom(this.x - this.u.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.s = pointerId;
            this.r = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 >= 0) {
                this.q = motionEvent.getY(iFindPointerIndex2);
                return this.r;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.b == null) {
            e();
        }
        View view = this.b;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.u.getMeasuredWidth();
        int measuredHeight2 = this.u.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.o;
        this.u.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.b == null) {
            e();
        }
        View view = this.b;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), Pow2.MAX_POW2));
        this.u.measure(View.MeasureSpec.makeMeasureSpec(this.G, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(this.G, Pow2.MAX_POW2));
        this.v = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.u) {
                this.v = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.i.a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.i.b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.g;
            float f2 = 0.0f;
            if (f > 0.0f) {
                float f3 = i2;
                if (f3 > f) {
                    iArr[1] = (int) f;
                    this.g = 0.0f;
                } else {
                    f2 = f - f3;
                    this.g = f2;
                    iArr[1] = i2;
                }
                j(f2);
            }
        }
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        int[] iArr2 = this.j;
        if (dispatchNestedPreScroll(i3, i4, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        g(view, i, i2, i3, i4, 0, this.l);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.h.b = i;
        startNestedScroll(i & 2);
        this.g = 0.0f;
        this.m = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.b);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.d);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.d || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.h.b = 0;
        this.m = false;
        float f = this.g;
        if (f > 0.0f) {
            f(f);
            this.g = 0.0f;
        } else {
            post(new ovx(this, (byte) 1));
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !a() && !this.d && !this.m) {
            if (actionMasked == 0) {
                this.s = motionEvent.getPointerId(0);
                this.r = false;
                return true;
            }
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.s);
                if (iFindPointerIndex < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.r) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.p) * 0.5f;
                    this.r = false;
                    f(y);
                }
                this.s = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.s);
                if (iFindPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                o(y2);
                if (this.r) {
                    float f = (y2 - this.p) * 0.5f;
                    if (f > 0.0f) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        j(f);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.s) {
                            this.s = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.s = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        View view;
        if (this.I && (view = this.b) != null) {
            WeakHashMap weakHashMap = tj20.a;
            if (!view.isNestedScrollingEnabled()) {
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void setAnimationProgress(float f) {
        this.u.setScaleX(f);
        this.u.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        e();
        vm4 vm4Var = this.A;
        um4 um4Var = vm4Var.b;
        um4Var.i = iArr;
        um4Var.a(0);
        um4Var.a(0);
        vm4Var.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = context.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        l();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
        this.I = z;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.i.g(z);
    }

    public void setOnChildScrollUpCallback(cxx cxxVar) {
        this.H = cxxVar;
    }

    public void setOnRefreshListener(dxx dxxVar) {
        this.c = dxxVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.u.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i));
    }

    public void setRefreshing(boolean z) {
        n(z, false);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.G = (int) (displayMetrics.density * 56.0f);
            } else {
                this.G = (int) (displayMetrics.density * 40.0f);
            }
            this.u.setImageDrawable(null);
            this.A.c(i);
            this.u.setImageDrawable(this.A);
        }
    }

    public void setSlingshotDistance(int i) {
        this.z = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        fm4 fm4Var = this.u;
        fm4Var.bringToFront();
        WeakHashMap weakHashMap = tj20.a;
        fm4Var.offsetTopAndBottom(i);
        this.o = fm4Var.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.i.h(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.i.i(0);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final boolean b;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.b = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable, boolean z) {
            super(parcelable);
            this.b = z;
        }
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }
}
