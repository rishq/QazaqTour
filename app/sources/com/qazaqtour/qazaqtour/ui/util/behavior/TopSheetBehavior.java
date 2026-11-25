package com.qazaqtour.qazaqtour.ui.util.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.dm6;
import defpackage.gk20;
import defpackage.hm1;
import defpackage.le20;
import defpackage.m6z;
import defpackage.tj20;
import defpackage.uvr;
import defpackage.wv7;
import defpackage.xvm;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TopSheetBehavior<V extends View> extends dm6 {
    public final float a;
    public final int b;
    public int c;
    public final boolean d;
    public gk20 f;
    public boolean g;
    public int h;
    public boolean i;
    public WeakReference j;
    public WeakReference k;
    public VelocityTracker l;
    public int m;
    public int n;
    public boolean o;
    public int e = 4;
    public final m6z p = new m6z(this);

    public TopSheetBehavior(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvr.e);
        this.b = Math.max(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0));
        WeakReference weakReference = this.j;
        if (weakReference != null && weakReference.get() != null) {
            this.c = Math.max(-((View) this.j.get()).getHeight(), -(((View) this.j.get()).getHeight() - this.b));
        }
        this.d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        this.a = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public static View v(View view) {
        if (view instanceof xvm) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewV = v(viewGroup.getChildAt(i));
            if (viewV != null) {
                return viewV;
            }
        }
        return null;
    }

    @Override // defpackage.dm6
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (view.isShown()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.m = -1;
                VelocityTracker velocityTracker = this.l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.l = null;
                }
            }
            VelocityTracker velocityTrackerObtain = this.l;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                this.l = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (actionMasked == 0) {
                int x = (int) motionEvent.getX();
                this.n = (int) motionEvent.getY();
                View view2 = (View) this.k.get();
                if (view2 != null && coordinatorLayout.o(view2, x, this.n)) {
                    this.m = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.o = true;
                }
                this.g = this.m == -1 && !coordinatorLayout.o(view, x, this.n);
            } else if (actionMasked == 1 || actionMasked == 3) {
                this.o = false;
                this.m = -1;
                if (this.g) {
                    this.g = false;
                    return false;
                }
            }
            if (this.g || !this.f.r(motionEvent)) {
                View view3 = (View) this.k.get();
                if (actionMasked != 2 || view3 == null || this.g || this.e == 1 || coordinatorLayout.o(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || Math.abs(this.n - motionEvent.getY()) <= this.f.b) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.dm6
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = tj20.a;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int top = view.getTop();
        coordinatorLayout.r(view, i);
        coordinatorLayout.getHeight();
        int iMax = Math.max(-view.getHeight(), -(view.getHeight() - this.b));
        this.c = iMax;
        int i2 = this.e;
        if (i2 == 3) {
            view.offsetTopAndBottom(0);
        } else if (this.d && i2 == 5) {
            view.offsetTopAndBottom(-view.getHeight());
        } else if (i2 == 4) {
            view.offsetTopAndBottom(iMax);
        } else if (i2 == 1 || i2 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        if (this.f == null) {
            this.f = new gk20(coordinatorLayout.getContext(), coordinatorLayout, this.p);
        }
        this.j = new WeakReference(view);
        this.k = new WeakReference(v(view));
        return true;
    }

    @Override // defpackage.dm6
    public final boolean j(View view) {
        return view == this.k.get() && this.e != 3;
    }

    @Override // defpackage.dm6
    public final void k(View view, View view2, int i, int[] iArr) {
        if (view2 != ((View) this.k.get())) {
            return;
        }
        int top = view.getTop();
        int i2 = top - i;
        if (i > 0) {
            WeakHashMap weakHashMap = tj20.a;
            if (!view2.canScrollVertically(1)) {
                int i3 = this.c;
                if (i2 >= i3 || this.d) {
                    iArr[1] = i;
                    view.offsetTopAndBottom(-i);
                    w(1);
                } else {
                    int i4 = top - i3;
                    iArr[1] = i4;
                    view.offsetTopAndBottom(-i4);
                    w(4);
                }
            }
        } else if (i < 0) {
            if (i2 < 0) {
                iArr[1] = i;
                WeakHashMap weakHashMap2 = tj20.a;
                view.offsetTopAndBottom(-i);
                w(1);
            } else {
                iArr[1] = top;
                WeakHashMap weakHashMap3 = tj20.a;
                view.offsetTopAndBottom(-top);
                w(3);
            }
        }
        view.getTop();
        this.h = i;
        this.i = true;
    }

    @Override // defpackage.dm6
    public final void o(View view, Parcelable parcelable) {
        int i = ((SavedState) parcelable).d;
        if (i == 1 || i == 2) {
            this.e = 4;
        } else {
            this.e = i;
        }
    }

    @Override // defpackage.dm6
    public final Parcelable p(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this.e);
    }

    @Override // defpackage.dm6
    public final boolean q(int i) {
        this.h = 0;
        this.i = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    @Override // defpackage.dm6
    public final void s(View view, View view2) {
        int i;
        int i2;
        int top;
        TopSheetBehavior<V> topSheetBehavior;
        int i3 = 3;
        if (view.getTop() == 0) {
            w(3);
            return;
        }
        if (view2 == this.k.get() && this.i) {
            if (this.h < 0) {
                i = 0;
                i2 = i3;
            } else if (this.d) {
                this.l.computeCurrentVelocity(1000, this.a);
                VelocityTracker velocityTracker = this.l;
                int i4 = this.m;
                Map map = le20.a;
                if (x(view, velocityTracker.getYVelocity(i4))) {
                    i = -view.getHeight();
                    i3 = 5;
                } else if (this.h == 0) {
                    top = view.getTop();
                    if (Math.abs(top - this.c) > Math.abs(top)) {
                        i = 0;
                    } else {
                        i = this.c;
                        i3 = 4;
                    }
                } else {
                    i = this.c;
                    i2 = 4;
                }
                i2 = i3;
            } else if (this.h == 0) {
                top = view.getTop();
                if (Math.abs(top - this.c) > Math.abs(top)) {
                    i = 0;
                } else {
                    i = this.c;
                    i3 = 4;
                }
                i2 = i3;
            } else {
                i = this.c;
                i2 = 4;
            }
            if (this.f.s(view, view.getLeft(), i)) {
                w(2);
                topSheetBehavior = this;
                hm1 hm1Var = new hm1((Object) topSheetBehavior, (Object) view, i2, (byte) 8, false);
                WeakHashMap weakHashMap = tj20.a;
                view.postOnAnimation(hm1Var);
            } else {
                topSheetBehavior = this;
                topSheetBehavior.w(i2);
            }
            topSheetBehavior.i = false;
        }
    }

    @Override // defpackage.dm6
    public final boolean u(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.e == 1 && actionMasked == 0) {
            return true;
        }
        gk20 gk20Var = this.f;
        if (gk20Var != null) {
            gk20Var.k(motionEvent);
            if (actionMasked == 0) {
                this.m = -1;
                VelocityTracker velocityTracker = this.l;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.l = null;
                }
            }
            VelocityTracker velocityTrackerObtain = this.l;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                this.l = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (actionMasked == 2 && !this.g) {
                float fAbs = Math.abs(this.n - motionEvent.getY());
                gk20 gk20Var2 = this.f;
                if (fAbs > gk20Var2.b) {
                    gk20Var2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
                }
            }
        }
        return !this.g;
    }

    public final void w(int i) {
        if (i != 4) {
        }
        if (this.e == i) {
            return;
        }
        this.e = i;
    }

    public final boolean x(View view, float f) {
        if (view.getTop() > this.c) {
            return false;
        }
        return Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.c)) / ((float) this.b) > 0.5f;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = wv7.B(new a());
        public final int d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.d = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.d);
        }

        public SavedState(int i) {
            super(AbsSavedState.EMPTY_STATE);
            this.d = i;
        }
    }

    public TopSheetBehavior() {
    }
}
