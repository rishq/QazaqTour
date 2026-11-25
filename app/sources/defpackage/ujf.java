package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ch.qos.logback.classic.Level;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ujf extends rl20 {
    public c86 c;
    public OverScroller d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public VelocityTracker i;

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    @Override // defpackage.dm6
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y;
        boolean z;
        OverScroller overScroller;
        View view2;
        int iFindPointerIndex;
        if (this.h < 0) {
            this.h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.e) {
            int i = this.f;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y2 - this.g) > this.h) {
                    this.g = y2;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f = -1;
                    int x = (int) motionEvent.getX();
                    y = (int) motionEvent.getY();
                    WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).n;
                    if (weakReference == null) {
                    }
                    this.e = z;
                    if (z) {
                        this.g = y;
                        this.f = motionEvent.getPointerId(0);
                        if (this.i == null) {
                            this.i = VelocityTracker.obtain();
                        }
                        overScroller = this.d;
                        if (overScroller != null) {
                            this.d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.i;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f = -1;
                int x2 = (int) motionEvent.getX();
                y = (int) motionEvent.getY();
                WeakReference weakReference2 = ((AppBarLayout.BaseBehavior) this).n;
                z = !(weakReference2 == null && ((view2 = (View) weakReference2.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.o(view, x2, y);
                this.e = z;
                if (z) {
                    this.g = y;
                    this.f = motionEvent.getPointerId(0);
                    if (this.i == null) {
                        this.i = VelocityTracker.obtain();
                    }
                    overScroller = this.d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.i;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:45:0x0100 A[ADDED_TO_REGION] */
    @Override // defpackage.dm6
    public final boolean u(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        ujf ujfVar = this;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(ujfVar.f);
                if (iFindPointerIndex != -1) {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = ujfVar.g - y;
                    ujfVar.g = y;
                    ujfVar.y(coordinatorLayout, view, ujfVar.x() - i, -((AppBarLayout) view).getDownNestedScrollRange(), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    ujfVar.f = motionEvent.getPointerId(i2);
                    ujfVar.g = (int) (motionEvent.getY(i2) + 0.5f);
                }
            }
            z = false;
            velocityTracker2 = ujfVar.i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !ujfVar.e || z;
        }
        VelocityTracker velocityTracker3 = ujfVar.i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            ujfVar.i.computeCurrentVelocity(1000);
            float yVelocity = ujfVar.i.getYVelocity(ujfVar.f);
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i3 = -appBarLayout.getTotalScrollRange();
            Runnable runnable = ujfVar.c;
            if (runnable != null) {
                view.removeCallbacks(runnable);
                ujfVar.c = null;
            }
            OverScroller overScroller = ujfVar.d;
            if (overScroller == null) {
                overScroller = new OverScroller(view.getContext());
                ujfVar.d = overScroller;
            }
            overScroller.fling(0, ujfVar.v(), 0, Math.round(yVelocity), 0, 0, i3, 0);
            if (ujfVar.d.computeScrollOffset()) {
                c86 c86Var = new c86(this, coordinatorLayout, view, false, (byte) 2);
                ujfVar = this;
                ujfVar.c = c86Var;
                WeakHashMap weakHashMap = tj20.a;
                view.postOnAnimation(c86Var);
            } else {
                ((AppBarLayout.BaseBehavior) ujfVar).H(coordinatorLayout, appBarLayout);
                if (appBarLayout.m) {
                    appBarLayout.g(appBarLayout.h(AppBarLayout.BaseBehavior.B(coordinatorLayout)));
                }
            }
            z = true;
        }
        ujfVar.e = false;
        ujfVar.f = -1;
        velocityTracker = ujfVar.i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            ujfVar.i = null;
        }
        velocityTracker2 = ujfVar.i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (ujfVar.e) {
        }
        z = false;
        ujfVar.e = false;
        ujfVar.f = -1;
        velocityTracker = ujfVar.i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            ujfVar.i = null;
        }
        velocityTracker2 = ujfVar.i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (ujfVar.e) {
        }
    }

    public abstract int x();

    public abstract int y(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3);

    public final void z(CoordinatorLayout coordinatorLayout, View view, int i) {
        y(coordinatorLayout, view, i, Level.ALL_INT, Integer.MAX_VALUE);
    }
}
