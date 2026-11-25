package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import defpackage.bmk;
import defpackage.dm6;
import defpackage.fbu;
import defpackage.ga20;
import defpackage.gh3;
import defpackage.gk20;
import defpackage.gm6;
import defpackage.hh3;
import defpackage.hm1;
import defpackage.ih3;
import defpackage.j740;
import defpackage.jh3;
import defpackage.k530;
import defpackage.kh3;
import defpackage.l7;
import defpackage.m7;
import defpackage.swv;
import defpackage.tj20;
import defpackage.u;
import defpackage.uf3;
import defpackage.uvr;
import defpackage.v7;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends dm6 {
    public final int A;
    public int B;
    public int C;
    public final float D;
    public int E;
    public final float F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public gk20 K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public WeakReference R;
    public WeakReference S;
    public final ArrayList T;
    public VelocityTracker U;
    public int V;
    public int W;
    public boolean X;
    public HashMap Y;
    public int Z;
    public final int a;
    public final hh3 a0;
    public boolean b;
    public final float c;
    public int d;
    public boolean e;
    public int f;
    public final int g;
    public final bmk h;
    public final ColorStateList i;
    public final int j;
    public int k;
    public int l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final boolean t;
    public int u;
    public int v;
    public final swv w;
    public boolean x;
    public final kh3 y;
    public ValueAnimator z;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.a = 0;
        this.b = true;
        this.j = -1;
        this.k = -1;
        this.y = new kh3(this);
        this.D = 0.5f;
        this.F = -1.0f;
        this.I = true;
        this.J = 4;
        this.T = new ArrayList();
        this.Z = -1;
        this.a0 = new hh3(this);
        this.g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.e);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.i = j740.A(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            this.w = swv.c(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        swv swvVar = this.w;
        if (swvVar != null) {
            bmk bmkVar = new bmk(swvVar);
            this.h = bmkVar;
            bmkVar.j(context);
            ColorStateList colorStateList = this.i;
            if (colorStateList != null) {
                this.h.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.h.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.z = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.z.addUpdateListener(new gh3(this));
        this.F = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            E(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        } else {
            E(i);
        }
        D(typedArrayObtainStyledAttributes.getBoolean(8, false));
        this.m = typedArrayObtainStyledAttributes.getBoolean(12, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.b != z) {
            this.b = z;
            if (this.R != null) {
                v();
            }
            G((this.b && this.J == 6) ? 3 : this.J);
            J();
        }
        this.H = typedArrayObtainStyledAttributes.getBoolean(11, false);
        this.I = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            k530.l("ratio must be a float value between 0 and 1");
            throw null;
        }
        this.D = f;
        if (this.R != null) {
            this.C = (int) ((1.0f - f) * this.Q);
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
            if (dimensionPixelOffset < 0) {
                k530.l("offset must be greater than or equal to 0");
                throw null;
            }
            this.A = dimensionPixelOffset;
        } else {
            int i2 = typedValuePeekValue2.data;
            if (i2 < 0) {
                k530.l("offset must be greater than or equal to 0");
                throw null;
            }
            this.A = i2;
        }
        this.n = typedArrayObtainStyledAttributes.getBoolean(16, false);
        this.o = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.p = typedArrayObtainStyledAttributes.getBoolean(18, false);
        this.q = typedArrayObtainStyledAttributes.getBoolean(19, true);
        this.r = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.s = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.t = typedArrayObtainStyledAttributes.getBoolean(15, false);
        typedArrayObtainStyledAttributes.recycle();
        this.c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static int A(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), Pow2.MAX_POW2);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Level.ALL_INT);
    }

    public static View y(View view) {
        WeakHashMap weakHashMap = tj20.a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewY = y(viewGroup.getChildAt(i));
            if (viewY != null) {
                return viewY;
            }
        }
        return null;
    }

    public static BottomSheetBehavior z(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof gm6)) {
            k530.l("The view is not a child of CoordinatorLayout");
            return null;
        }
        dm6 dm6Var = ((gm6) layoutParams).a;
        if (dm6Var instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) dm6Var;
        }
        k530.l("The view is not associated with BottomSheetBehavior");
        return null;
    }

    public final int B() {
        if (this.b) {
            return this.B;
        }
        return Math.max(this.A, this.q ? 0 : this.v);
    }

    public final int C(int i) {
        if (i == 3) {
            return B();
        }
        if (i == 4) {
            return this.E;
        }
        if (i == 5) {
            return this.Q;
        }
        if (i == 6) {
            return this.C;
        }
        k530.l(fbu.f(i, "Invalid state to get top offset: "));
        return 0;
    }

    public final void D(boolean z) {
        if (this.G != z) {
            this.G = z;
            if (!z && this.J == 5) {
                F(4);
            }
            J();
        }
    }

    public final void E(int i) {
        boolean z = this.e;
        if (i == -1) {
            if (z) {
                return;
            } else {
                this.e = true;
            }
        } else {
            if (!z && this.d == i) {
                return;
            }
            this.e = false;
            this.d = Math.max(0, i);
        }
        M();
    }

    public final void F(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(u.p(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.G && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.b && C(i) <= this.B) ? 3 : i;
        WeakReference weakReference = this.R;
        if (weakReference == null || weakReference.get() == null) {
            G(i);
            return;
        }
        View view = (View) this.R.get();
        hm1 hm1Var = new hm1((Object) this, (Object) view, i2, (byte) 1, false);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = tj20.a;
            if (view.isAttachedToWindow()) {
                view.post(hm1Var);
                return;
            }
        }
        hm1Var.run();
    }

    public final void G(int i) {
        View view;
        if (this.J == i) {
            return;
        }
        this.J = i;
        if (i != 4 && i != 3 && i != 6) {
            boolean z = this.G;
        }
        WeakReference weakReference = this.R;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = 0;
        if (i == 3) {
            L(true);
        } else if (i == 6 || i == 5 || i == 4) {
            L(false);
        }
        K(i);
        while (true) {
            ArrayList arrayList = this.T;
            if (i2 >= arrayList.size()) {
                J();
                return;
            } else {
                ((jh3) arrayList.get(i2)).c(view, i);
                i2++;
            }
        }
    }

    public final boolean H(View view, float f) {
        if (this.H) {
            return true;
        }
        if (view.getTop() < this.E) {
            return false;
        }
        return Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.E)) / ((float) w()) > 0.5f;
    }

    public final void I(View view, int i, boolean z) {
        int iC = C(i);
        gk20 gk20Var = this.K;
        if (gk20Var == null || (!z ? gk20Var.s(view, view.getLeft(), iC) : gk20Var.q(view.getLeft(), iC))) {
            G(i);
            return;
        }
        G(2);
        K(i);
        this.y.a(i);
    }

    public final void J() {
        View view;
        int iA;
        WeakReference weakReference = this.R;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        tj20.l(view, 524288);
        tj20.h(view, 0);
        tj20.l(view, 262144);
        tj20.h(view, 0);
        tj20.l(view, ByteChannelKt.CHANNEL_MAX_SIZE);
        tj20.h(view, 0);
        int i = this.Z;
        if (i != -1) {
            tj20.l(view, i);
            tj20.h(view, 0);
        }
        int i2 = 6;
        if (!this.b && this.J != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            ih3 ih3Var = new ih3(i2, this);
            ArrayList arrayListE = tj20.e(view);
            int i3 = 0;
            while (true) {
                if (i3 >= arrayListE.size()) {
                    int i4 = 0;
                    int i5 = -1;
                    while (true) {
                        int[] iArr = tj20.d;
                        if (i4 >= 32 || i5 != -1) {
                            break;
                        }
                        int i6 = iArr[i4];
                        boolean z = true;
                        for (int i7 = 0; i7 < arrayListE.size(); i7++) {
                            z &= ((v7) arrayListE.get(i7)).a() != i6;
                        }
                        if (z) {
                            i5 = i6;
                        }
                        i4++;
                    }
                    iA = i5;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((v7) arrayListE.get(i3)).a).getLabel())) {
                    iA = ((v7) arrayListE.get(i3)).a();
                    break;
                }
                i3++;
            }
            if (iA != -1) {
                v7 v7Var = new v7(null, iA, string, ih3Var, null);
                View.AccessibilityDelegate accessibilityDelegateD = tj20.d(view);
                m7 m7Var = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof l7 ? ((l7) accessibilityDelegateD).a : new m7(accessibilityDelegateD);
                if (m7Var == null) {
                    m7Var = new m7();
                }
                tj20.o(view, m7Var);
                tj20.l(view, v7Var.a());
                tj20.e(view).add(v7Var);
                tj20.h(view, 0);
            }
            this.Z = iA;
        }
        if (this.G) {
            int i8 = 5;
            if (this.J != 5) {
                tj20.m(view, v7.o, null, new ih3(i8, this));
            }
        }
        int i9 = this.J;
        int i10 = 4;
        int i11 = 3;
        if (i9 == 3) {
            tj20.m(view, v7.n, null, new ih3(this.b ? 4 : 6, this));
            return;
        }
        if (i9 == 4) {
            tj20.m(view, v7.m, null, new ih3(this.b ? 3 : 6, this));
        } else {
            if (i9 != 6) {
                return;
            }
            tj20.m(view, v7.n, null, new ih3(i10, this));
            tj20.m(view, v7.m, null, new ih3(i11, this));
        }
    }

    public final void K(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.x != z) {
            this.x = z;
            if (this.h == null || (valueAnimator = this.z) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.z.reverse();
                return;
            }
            float f = z ? 0.0f : 1.0f;
            this.z.setFloatValues(1.0f - f, f);
            this.z.start();
        }
    }

    public final void L(boolean z) {
        WeakReference weakReference = this.R;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.Y != null) {
                    return;
                } else {
                    this.Y = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.R.get() && z) {
                    this.Y.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z) {
                return;
            }
            this.Y = null;
        }
    }

    public final void M() {
        View view;
        if (this.R != null) {
            v();
            if (this.J != 4 || (view = (View) this.R.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // defpackage.dm6
    public final void c(gm6 gm6Var) {
        this.R = null;
        this.K = null;
    }

    @Override // defpackage.dm6
    public final void f() {
        this.R = null;
        this.K = null;
    }

    @Override // defpackage.dm6
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        gk20 gk20Var;
        if (!view.isShown() || !this.I) {
            this.L = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.V = -1;
            VelocityTracker velocityTracker = this.U;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.U = null;
            }
        }
        VelocityTracker velocityTrackerObtain = this.U;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.U = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.W = (int) motionEvent.getY();
            if (this.J != 2) {
                WeakReference weakReference = this.S;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.o(view2, x, this.W)) {
                    this.V = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.X = true;
                }
            }
            this.L = this.V == -1 && !coordinatorLayout.o(view, x, this.W);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.X = false;
            this.V = -1;
            if (this.L) {
                this.L = false;
                return false;
            }
        }
        if (this.L || (gk20Var = this.K) == null || !gk20Var.r(motionEvent)) {
            WeakReference weakReference2 = this.S;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.L || this.J == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.K == null || Math.abs(this.W - motionEvent.getY()) <= this.K.b) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.dm6
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = tj20.a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i2 = 0;
        if (this.R == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = (Build.VERSION.SDK_INT < 29 || this.m || this.e) ? false : true;
            if (this.n || this.o || this.p || this.r || this.s || this.t || z) {
                uf3 uf3Var = new uf3();
                uf3Var.c = this;
                uf3Var.b = z;
                ga20.c(view, uf3Var);
            }
            this.R = new WeakReference(view);
            bmk bmkVar = this.h;
            if (bmkVar != null) {
                view.setBackground(bmkVar);
                float elevation = this.F;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                bmkVar.l(elevation);
                boolean z2 = this.J == 3;
                this.x = z2;
                bmkVar.n(z2 ? 0.0f : 1.0f);
            } else {
                ColorStateList colorStateList = this.i;
                if (colorStateList != null) {
                    view.setBackgroundTintList(colorStateList);
                }
            }
            J();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.K == null) {
            this.K = new gk20(coordinatorLayout.getContext(), coordinatorLayout, this.a0);
        }
        int top = view.getTop();
        coordinatorLayout.r(view, i);
        this.P = coordinatorLayout.getWidth();
        this.Q = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.O = height;
        int i3 = this.Q;
        int i4 = i3 - height;
        int i5 = this.v;
        if (i4 < i5) {
            if (this.q) {
                this.O = i3;
                height = i3;
            } else {
                height = i3 - i5;
                this.O = height;
            }
        }
        this.B = Math.max(0, i3 - height);
        this.C = (int) ((1.0f - this.D) * this.Q);
        v();
        int i6 = this.J;
        if (i6 == 3) {
            view.offsetTopAndBottom(B());
        } else if (i6 == 6) {
            view.offsetTopAndBottom(this.C);
        } else if (this.G && i6 == 5) {
            view.offsetTopAndBottom(this.Q);
        } else if (i6 == 4) {
            view.offsetTopAndBottom(this.E);
        } else if (i6 == 1 || i6 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        this.S = new WeakReference(y(view));
        while (true) {
            ArrayList arrayList = this.T;
            if (i2 >= arrayList.size()) {
                return true;
            }
            ((jh3) arrayList.get(i2)).a(view);
            i2++;
        }
    }

    @Override // defpackage.dm6
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(A(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.j, marginLayoutParams.width), A(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.k, marginLayoutParams.height));
        return true;
    }

    @Override // defpackage.dm6
    public final boolean j(View view) {
        WeakReference weakReference = this.S;
        return (weakReference == null || view != weakReference.get() || this.J == 3) ? false : true;
    }

    @Override // defpackage.dm6
    public final void l(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.S;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i4 = top - i2;
        if (i2 > 0) {
            if (i4 < B()) {
                int iB = top - B();
                iArr[1] = iB;
                int i5 = -iB;
                WeakHashMap weakHashMap = tj20.a;
                view.offsetTopAndBottom(i5);
                G(3);
            } else {
                if (!this.I) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap2 = tj20.a;
                view.offsetTopAndBottom(-i2);
                G(1);
            }
        } else if (i2 < 0 && !view2.canScrollVertically(-1)) {
            int i6 = this.E;
            if (i4 > i6 && !this.G) {
                int i7 = top - i6;
                iArr[1] = i7;
                int i8 = -i7;
                WeakHashMap weakHashMap3 = tj20.a;
                view.offsetTopAndBottom(i8);
                G(4);
            } else {
                if (!this.I) {
                    return;
                }
                iArr[1] = i2;
                WeakHashMap weakHashMap4 = tj20.a;
                view.offsetTopAndBottom(-i2);
                G(1);
            }
        }
        x(view.getTop());
        this.M = i2;
        this.N = true;
    }

    @Override // defpackage.dm6
    public final void o(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i = this.a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.d = savedState.e;
            }
            if (i == -1 || (i & 2) == 2) {
                this.b = savedState.f;
            }
            if (i == -1 || (i & 4) == 4) {
                this.G = savedState.g;
            }
            if (i == -1 || (i & 8) == 8) {
                this.H = savedState.h;
            }
        }
        int i2 = savedState.d;
        if (i2 == 1 || i2 == 2) {
            this.J = 4;
        } else {
            this.J = i2;
        }
    }

    @Override // defpackage.dm6
    public final Parcelable p(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // defpackage.dm6
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.M = 0;
        this.N = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // defpackage.dm6
    public final void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        int top;
        int top2;
        int i2;
        float yVelocity;
        int i3 = 3;
        if (view.getTop() == B()) {
            G(3);
            return;
        }
        WeakReference weakReference = this.S;
        if (weakReference != null && view2 == weakReference.get() && this.N) {
            if (this.M > 0) {
                if (!this.b && view.getTop() > this.C) {
                    i3 = 6;
                }
            } else if (this.G) {
                VelocityTracker velocityTracker = this.U;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.c);
                    yVelocity = this.U.getYVelocity(this.V);
                }
                if (H(view, yVelocity)) {
                    i3 = 5;
                } else if (this.M == 0) {
                    top2 = view.getTop();
                    if (this.b) {
                        i2 = this.C;
                        if (top2 < i2) {
                            if (top2 >= Math.abs(top2 - this.E)) {
                            }
                        } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.E)) {
                            i3 = 4;
                        }
                        i3 = 6;
                    } else if (Math.abs(top2 - this.B) >= Math.abs(top2 - this.E)) {
                        i3 = 4;
                    }
                } else {
                    if (!this.b) {
                        top = view.getTop();
                        if (Math.abs(top - this.C) < Math.abs(top - this.E)) {
                            i3 = 6;
                        }
                    }
                    i3 = 4;
                }
            } else if (this.M == 0) {
                top2 = view.getTop();
                if (this.b) {
                    i2 = this.C;
                    if (top2 < i2) {
                        if (top2 >= Math.abs(top2 - this.E)) {
                        }
                    } else if (Math.abs(top2 - i2) < Math.abs(top2 - this.E)) {
                        i3 = 4;
                    }
                    i3 = 6;
                } else if (Math.abs(top2 - this.B) >= Math.abs(top2 - this.E)) {
                    i3 = 4;
                }
            } else {
                if (!this.b) {
                    top = view.getTop();
                    if (Math.abs(top - this.C) < Math.abs(top - this.E)) {
                        i3 = 6;
                    }
                }
                i3 = 4;
            }
            I(view, i3, false);
            this.N = false;
        }
    }

    @Override // defpackage.dm6
    public final boolean u(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i = this.J;
        if (i == 1 && actionMasked == 0) {
            return true;
        }
        gk20 gk20Var = this.K;
        if (gk20Var != null && (this.I || i == 1)) {
            gk20Var.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.V = -1;
            VelocityTracker velocityTracker = this.U;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.U = null;
            }
        }
        VelocityTracker velocityTrackerObtain = this.U;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.U = velocityTrackerObtain;
        }
        velocityTrackerObtain.addMovement(motionEvent);
        if (this.K != null && ((this.I || this.J == 1) && actionMasked == 2 && !this.L)) {
            float fAbs = Math.abs(this.W - motionEvent.getY());
            gk20 gk20Var2 = this.K;
            if (fAbs > gk20Var2.b) {
                gk20Var2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.L;
    }

    public final void v() {
        int iW = w();
        boolean z = this.b;
        int i = this.Q;
        if (z) {
            this.E = Math.max(i - iW, this.B);
        } else {
            this.E = i - iW;
        }
    }

    public final int w() {
        int iMin;
        int i;
        int i2;
        if (this.e) {
            iMin = Math.min(Math.max(this.f, this.Q - ((this.P * 9) / 16)), this.O);
            i = this.u;
        } else {
            if (!this.m && !this.n && (i2 = this.l) > 0) {
                return Math.max(this.d, i2 + this.g);
            }
            iMin = this.d;
            i = this.u;
        }
        return iMin + i;
    }

    public final void x(int i) {
        View view = (View) this.R.get();
        if (view != null) {
            ArrayList arrayList = this.T;
            if (arrayList.isEmpty()) {
                return;
            }
            if (i <= this.E) {
                B();
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((jh3) arrayList.get(i2)).b(view);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int d;
        public final int e;
        public final boolean f;
        public final boolean g;
        public final boolean h;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readInt() == 1;
            this.g = parcel.readInt() == 1;
            this.h = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.g ? 1 : 0);
            parcel.writeInt(this.h ? 1 : 0);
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

        public SavedState(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.d = bottomSheetBehavior.J;
            this.e = bottomSheetBehavior.d;
            this.f = bottomSheetBehavior.b;
            this.g = bottomSheetBehavior.G;
            this.h = bottomSheetBehavior.H;
        }
    }

    public BottomSheetBehavior() {
        this.a = 0;
        this.b = true;
        this.j = -1;
        this.k = -1;
        this.y = new kh3(this);
        this.D = 0.5f;
        this.F = -1.0f;
        this.I = true;
        this.J = 4;
        this.T = new ArrayList();
        this.Z = -1;
        this.a0 = new hh3(this);
    }

    @Override // defpackage.dm6
    public final void m(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }
}
