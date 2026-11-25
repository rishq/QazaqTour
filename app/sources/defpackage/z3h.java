package defpackage;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z3h implements yjs {
    public final /* synthetic */ f4h a;

    public z3h(f4h f4hVar) {
        this.a = f4hVar;
    }

    @Override // defpackage.yjs
    public final void c(boolean z) {
        if (z) {
            this.a.n(null, 0);
        }
    }

    @Override // defpackage.yjs
    public final boolean d(MotionEvent motionEvent) {
        int iFindPointerIndex;
        f4h f4hVar = this.a;
        f4hVar.x.a.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        a4h a4hVar = null;
        if (actionMasked == 0) {
            f4hVar.l = motionEvent.getPointerId(0);
            f4hVar.d = motionEvent.getX();
            f4hVar.e = motionEvent.getY();
            VelocityTracker velocityTracker = f4hVar.t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            f4hVar.t = VelocityTracker.obtain();
            if (f4hVar.c == null) {
                ArrayList arrayList = f4hVar.p;
                if (!arrayList.isEmpty()) {
                    View viewJ = f4hVar.j(motionEvent);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        a4h a4hVar2 = (a4h) arrayList.get(size);
                        if (a4hVar2.e.itemView == viewJ) {
                            a4hVar = a4hVar2;
                            break;
                        }
                    }
                }
                if (a4hVar != null) {
                    h hVar = a4hVar.e;
                    f4hVar.d -= a4hVar.i;
                    f4hVar.e -= a4hVar.j;
                    f4hVar.i(hVar, true);
                    if (f4hVar.a.remove(hVar.itemView)) {
                        f4hVar.m.clearView(f4hVar.r, hVar);
                    }
                    f4hVar.n(hVar, a4hVar.f);
                    f4hVar.o(f4hVar.o, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            f4hVar.l = -1;
            f4hVar.n(null, 0);
        } else {
            int i = f4hVar.l;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) >= 0) {
                f4hVar.g(actionMasked, iFindPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = f4hVar.t;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return f4hVar.c != null;
    }

    @Override // defpackage.yjs
    public final void onTouchEvent(MotionEvent motionEvent) {
        f4h f4hVar = this.a;
        vd vdVar = f4hVar.s;
        f4hVar.x.a.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = f4hVar.t;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (f4hVar.l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int iFindPointerIndex = motionEvent.findPointerIndex(f4hVar.l);
        if (iFindPointerIndex >= 0) {
            f4hVar.g(actionMasked, iFindPointerIndex, motionEvent);
        }
        h hVar = f4hVar.c;
        if (hVar == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (iFindPointerIndex >= 0) {
                    f4hVar.o(f4hVar.o, iFindPointerIndex, motionEvent);
                    f4hVar.m(hVar);
                    f4hVar.r.removeCallbacks(vdVar);
                    vdVar.run();
                    f4hVar.r.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == f4hVar.l) {
                    f4hVar.l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    f4hVar.o(f4hVar.o, actionIndex, motionEvent);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = f4hVar.t;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        f4hVar.n(null, 0);
        f4hVar.l = -1;
    }
}
