package defpackage;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l2x extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ m2x b;

    public l2x(m2x m2xVar) {
        this.b = m2xVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            m2x m2xVar = this.b;
            m2xVar.w = true;
            m2xVar.x = new PointF(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }
}
