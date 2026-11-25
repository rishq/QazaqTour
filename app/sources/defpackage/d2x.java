package defpackage;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d2x implements e2x {
    public final /* synthetic */ f2x b;

    public d2x(f2x f2xVar) {
        this.b = f2xVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        return f2xVar.b(10) && ((e2x) f2xVar.h).onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        return f2xVar.b(11) && ((e2x) f2xVar.h).onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        return f2xVar.b(9) && ((e2x) f2xVar.h).onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f2x f2xVar = this.b;
        return f2xVar.b(7) && ((e2x) f2xVar.h).onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        if (f2xVar.b(6)) {
            ((e2x) f2xVar.h).onLongPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f2x f2xVar = this.b;
        return f2xVar.b(0) && ((e2x) f2xVar.h).onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        if (f2xVar.b(8)) {
            ((e2x) f2xVar.h).onShowPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        return f2xVar.b(12) && ((e2x) f2xVar.h).onSingleTapConfirmed(motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        f2x f2xVar = this.b;
        return f2xVar.b(5) && ((e2x) f2xVar.h).onSingleTapUp(motionEvent);
    }
}
