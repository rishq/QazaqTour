package com.qazaqtour.qazaqtour.ui.user.detail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.detail.HeaderScrollingConstraintLayout;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.dm6;
import defpackage.fkf;
import defpackage.gm6;
import defpackage.gmk;
import defpackage.myh;
import defpackage.v2y;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class HeaderScrollingConstraintLayout extends ConstraintLayout {
    public static final /* synthetic */ int E = 0;
    public final v2y A;
    public final v2y B;
    public final OverScroller C;
    public fkf D;
    public final int r;
    public final float s;
    public final float t;
    public float u;
    public float v;
    public float w;
    public boolean x;
    public VelocityTracker y;
    public final v2y z;

    /* JADX WARN: Illegal instructions before constructor call */
    public HeaderScrollingConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        final byte b = 2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        context.getClass();
        final byte b2 = 0;
        super(context, attributeSet, 0);
        this.r = ViewConfiguration.get(context).getScaledTouchSlop();
        this.s = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.t = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.z = myh.b(new Function0(this) { // from class: ekf
            public final /* synthetic */ HeaderScrollingConstraintLayout c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                HeaderScrollingConstraintLayout headerScrollingConstraintLayout = this.c;
                switch (b3) {
                    case 0:
                        int i2 = HeaderScrollingConstraintLayout.E;
                        return (AppBarLayout) headerScrollingConstraintLayout.getRootView().findViewById(R.id.profileAppBarLayout);
                    case 1:
                        return HeaderScrollingConstraintLayout.r(headerScrollingConstraintLayout);
                    default:
                        int i3 = HeaderScrollingConstraintLayout.E;
                        return (CoordinatorLayout) headerScrollingConstraintLayout.getRootView().findViewById(R.id.profileTabLayout);
                }
            }
        });
        final byte b3 = 1;
        this.A = myh.b(new Function0(this) { // from class: ekf
            public final /* synthetic */ HeaderScrollingConstraintLayout c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                HeaderScrollingConstraintLayout headerScrollingConstraintLayout = this.c;
                switch (b4) {
                    case 0:
                        int i2 = HeaderScrollingConstraintLayout.E;
                        return (AppBarLayout) headerScrollingConstraintLayout.getRootView().findViewById(R.id.profileAppBarLayout);
                    case 1:
                        return HeaderScrollingConstraintLayout.r(headerScrollingConstraintLayout);
                    default:
                        int i3 = HeaderScrollingConstraintLayout.E;
                        return (CoordinatorLayout) headerScrollingConstraintLayout.getRootView().findViewById(R.id.profileTabLayout);
                }
            }
        });
        this.B = myh.b(new Function0(this) { // from class: ekf
            public final /* synthetic */ HeaderScrollingConstraintLayout c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b;
                HeaderScrollingConstraintLayout headerScrollingConstraintLayout = this.c;
                switch (b4) {
                    case 0:
                        int i2 = HeaderScrollingConstraintLayout.E;
                        return (AppBarLayout) headerScrollingConstraintLayout.getRootView().findViewById(R.id.profileAppBarLayout);
                    case 1:
                        return HeaderScrollingConstraintLayout.r(headerScrollingConstraintLayout);
                    default:
                        int i3 = HeaderScrollingConstraintLayout.E;
                        return (CoordinatorLayout) headerScrollingConstraintLayout.getRootView().findViewById(R.id.profileTabLayout);
                }
            }
        });
        this.C = new OverScroller(context);
    }

    private final AppBarLayout.Behavior getAppBarBehavior() {
        return (AppBarLayout.Behavior) this.A.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppBarLayout getAppBarLayout() {
        Object value = this.z.getValue();
        value.getClass();
        return (AppBarLayout) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoordinatorLayout getCoordinator() {
        Object value = this.B.getValue();
        value.getClass();
        return (CoordinatorLayout) value;
    }

    public static final AppBarLayout.Behavior r(HeaderScrollingConstraintLayout headerScrollingConstraintLayout) {
        ViewGroup.LayoutParams layoutParams = headerScrollingConstraintLayout.getAppBarLayout().getLayoutParams();
        gm6 gm6Var = layoutParams instanceof gm6 ? (gm6) layoutParams : null;
        dm6 dm6Var = gm6Var != null ? gm6Var.a : null;
        if (dm6Var instanceof AppBarLayout.Behavior) {
            return (AppBarLayout.Behavior) dm6Var;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r0 != 3) goto L44;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            r11.getClass()
            int r0 = r11.getAction()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L7b
            r3 = 1
            if (r0 == r3) goto L6b
            r4 = 2
            if (r0 == r4) goto L16
            r11 = 3
            if (r0 == r11) goto L6b
            goto Lb3
        L16:
            android.view.VelocityTracker r0 = r10.y
            if (r0 == 0) goto L1d
            r0.addMovement(r11)
        L1d:
            boolean r0 = r10.x
            if (r0 != 0) goto Lb3
            float r0 = r11.getX()
            float r1 = r10.u
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            float r1 = r11.getY()
            float r4 = r10.v
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            int r4 = r10.r
            float r4 = (float) r4
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 <= 0) goto Lb3
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb3
            r10.x = r3
            float r11 = r11.getY()
            r10.w = r11
            com.google.android.material.appbar.AppBarLayout$Behavior r4 = r10.getAppBarBehavior()
            if (r4 == 0) goto L61
            androidx.coordinatorlayout.widget.CoordinatorLayout r5 = r10.getCoordinator()
            com.google.android.material.appbar.AppBarLayout r6 = r10.getAppBarLayout()
            com.google.android.material.appbar.AppBarLayout r7 = r10.getAppBarLayout()
            r8 = 2
            r9 = 0
            r4.E(r5, r6, r7, r8, r9)
        L61:
            android.view.ViewParent r10 = r10.getParent()
            if (r10 == 0) goto L6a
            r10.requestDisallowInterceptTouchEvent(r3)
        L6a:
            return r3
        L6b:
            boolean r11 = r10.x
            if (r11 != 0) goto L78
            android.view.VelocityTracker r11 = r10.y
            if (r11 == 0) goto L76
            r11.recycle()
        L76:
            r10.y = r1
        L78:
            r10.x = r2
            return r2
        L7b:
            fkf r0 = r10.D
            if (r0 == 0) goto L86
            com.google.android.material.appbar.AppBarLayout r3 = r10.getAppBarLayout()
            r3.removeCallbacks(r0)
        L86:
            r10.D = r1
            android.widget.OverScroller r0 = r10.C
            r0.abortAnimation()
            float r0 = r11.getX()
            r10.u = r0
            float r0 = r11.getY()
            r10.v = r0
            float r0 = r11.getY()
            r10.w = r0
            r10.x = r2
            android.view.VelocityTracker r0 = r10.y
            if (r0 == 0) goto La8
            r0.recycle()
        La8:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r10.y = r0
            if (r0 == 0) goto Lb3
            r0.addMovement(r11)
        Lb3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.qazaqtour.ui.user.detail.HeaderScrollingConstraintLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        motionEvent.getClass();
        int action = motionEvent.getAction();
        OverScroller overScroller = this.C;
        if (action == 0) {
            fkf fkfVar = this.D;
            if (fkfVar != null) {
                getAppBarLayout().removeCallbacks(fkfVar);
            }
            this.D = null;
            overScroller.abortAnimation();
            return true;
        }
        if (action == 1) {
            VelocityTracker velocityTracker2 = this.y;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.x && (velocityTracker = this.y) != null) {
                velocityTracker.computeCurrentVelocity(1000, this.t);
                float yVelocity = velocityTracker.getYVelocity();
                if (getAppBarBehavior() != null) {
                    getCoordinator();
                    getAppBarLayout();
                }
                if (Math.abs(yVelocity) > this.s) {
                    AppBarLayout.Behavior appBarBehavior = getAppBarBehavior();
                    if (appBarBehavior != null) {
                        overScroller.fling(0, appBarBehavior.v(), 0, gmk.b(yVelocity), 0, 0, -getAppBarLayout().getTotalScrollRange(), 0);
                        if (overScroller.computeScrollOffset()) {
                            this.D = new fkf(this, appBarBehavior);
                            AppBarLayout appBarLayout = getAppBarLayout();
                            fkf fkfVar2 = this.D;
                            fkfVar2.getClass();
                            appBarLayout.postOnAnimation(fkfVar2);
                        } else {
                            s();
                        }
                    }
                } else {
                    s();
                }
            }
            this.x = false;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            VelocityTracker velocityTracker3 = this.y;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
            }
            this.y = null;
            return true;
        }
        if (action == 2) {
            VelocityTracker velocityTracker4 = this.y;
            if (velocityTracker4 != null) {
                velocityTracker4.addMovement(motionEvent);
            }
            if (!this.x) {
                float fAbs = Math.abs(motionEvent.getX() - this.u);
                float fAbs2 = Math.abs(motionEvent.getY() - this.v);
                if (fAbs2 > this.r && fAbs2 > fAbs) {
                    this.x = true;
                    this.w = motionEvent.getY();
                    AppBarLayout.Behavior appBarBehavior2 = getAppBarBehavior();
                    if (appBarBehavior2 != null) {
                        appBarBehavior2.E(getCoordinator(), getAppBarLayout(), getAppBarLayout(), 2, 0);
                    }
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            if (this.x) {
                int y = (int) (this.w - motionEvent.getY());
                this.w = motionEvent.getY();
                AppBarLayout.Behavior appBarBehavior3 = getAppBarBehavior();
                if (appBarBehavior3 != null) {
                    int[] iArr = new int[2];
                    appBarBehavior3.C(getCoordinator(), getAppBarLayout(), this, y, iArr);
                    int i = y - iArr[1];
                    if (i != 0) {
                        appBarBehavior3.D(getCoordinator(), getAppBarLayout(), i, new int[2]);
                    }
                }
            }
        } else if (action == 3) {
            if (this.x) {
                s();
            }
            this.x = false;
            ViewParent parent3 = getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(false);
            }
            VelocityTracker velocityTracker5 = this.y;
            if (velocityTracker5 != null) {
                velocityTracker5.recycle();
            }
            this.y = null;
            return true;
        }
        return true;
    }

    public final void s() {
        AppBarLayout.Behavior appBarBehavior = getAppBarBehavior();
        if (appBarBehavior != null) {
            appBarBehavior.t(getCoordinator(), getAppBarLayout(), this, 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderScrollingConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeaderScrollingConstraintLayout(Context context) {
        this(context, null, 6);
        context.getClass();
    }
}
