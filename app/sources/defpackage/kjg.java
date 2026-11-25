package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kjg implements GestureDetector.OnGestureListener {
    public final /* synthetic */ zj3 b;

    public kjg(zj3 zj3Var) {
        this.b = zj3Var;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zj3 zj3Var = this.b;
        r31 r31Var = (r31) zj3Var.c;
        if (!zj3Var.b) {
            int i = zj3Var.a;
            if (i == 1) {
                if (Math.abs(f) > Math.abs(f2)) {
                    ((omd) r31Var.i.getFocusOwner()).h(f > 0.0f ? 1 : 2, false);
                    Unit unit = Unit.a;
                    return true;
                }
            } else if (i == 2 && Math.abs(f2) > Math.abs(f)) {
                ((omd) r31Var.i.getFocusOwner()).h(f2 > 0.0f ? 1 : 2, false);
                Unit unit2 = Unit.a;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
