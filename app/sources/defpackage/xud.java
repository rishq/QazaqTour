package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xud implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float b;
    public final int c;
    public final int d;
    public final View e;
    public wud f;
    public wud g;
    public boolean h;
    public int i;
    public final int[] j = new int[2];

    public xud(View view) {
        this.e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.c = tapTimeout;
        this.d = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void b() {
        wud wudVar = this.g;
        View view = this.e;
        if (wudVar != null) {
            view.removeCallbacks(wudVar);
        }
        wud wudVar2 = this.f;
        if (wudVar2 != null) {
            view.removeCallbacks(wudVar2);
        }
    }

    public abstract caw c();

    public abstract boolean f();

    public boolean g() {
        caw cawVarC = c();
        if (cawVarC == null || !cawVarC.b()) {
            return true;
        }
        cawVarC.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        ut9 ut9VarO;
        boolean z2 = this.h;
        View view2 = this.e;
        if (z2) {
            caw cawVarC = c();
            if (cawVarC != null && cawVarC.b() && (ut9VarO = cawVarC.o()) != null && ut9VarO.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.j;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                ut9VarO.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = ut9VarO.b(motionEventObtainNoHistory, this.i);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z3 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z3) {
                    z = true;
                } else if (g()) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (g()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.i = motionEvent.getPointerId(0);
                    wud wudVar = this.f;
                    if (wudVar == null) {
                        wudVar = new wud(this, (byte) 0);
                        this.f = wudVar;
                    }
                    view2.postDelayed(wudVar, this.c);
                    wud wudVar2 = this.g;
                    if (wudVar2 == null) {
                        wudVar2 = new wud(this, (byte) 1);
                        this.g = wudVar2;
                    }
                    view2.postDelayed(wudVar2, this.d);
                } else if (actionMasked2 == 1) {
                    b();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.i);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.b;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            b();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (f()) {
                                z = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    b();
                }
                z = false;
            } else {
                z = false;
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.h = z;
        return z || z2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.h = false;
        this.i = -1;
        wud wudVar = this.f;
        if (wudVar != null) {
            this.e.removeCallbacks(wudVar);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
