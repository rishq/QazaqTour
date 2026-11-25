package defpackage;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class guu extends ScaleGestureDetector {
    public MotionEvent a;

    @Override // android.view.ScaleGestureDetector
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        motionEvent.getClass();
        this.a = motionEvent;
        return super.onTouchEvent(motionEvent);
    }
}
