package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d4h extends GestureDetector.SimpleOnGestureListener {
    public boolean b = true;
    public final /* synthetic */ f4h c;

    public d4h(f4h f4hVar) {
        this.c = f4hVar;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View viewJ;
        h hVarM;
        f4h f4hVar = this.c;
        c4h c4hVar = f4hVar.m;
        if (this.b && (viewJ = f4hVar.j(motionEvent)) != null && (hVarM = f4hVar.r.M(viewJ)) != null && c4hVar.hasDragFlag(f4hVar.r, hVarM)) {
            int pointerId = motionEvent.getPointerId(0);
            int i = f4hVar.l;
            if (pointerId == i) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                f4hVar.d = x;
                f4hVar.e = y;
                f4hVar.i = 0.0f;
                f4hVar.h = 0.0f;
                if (c4hVar.isLongPressDragEnabled()) {
                    f4hVar.n(hVarM, 2);
                }
            }
        }
    }
}
