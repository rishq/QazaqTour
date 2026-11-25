package defpackage;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b57 implements ScaleGestureDetector.OnScaleGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                if (scaleFactor >= 0.0f) {
                    ((c57) obj).j.O(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                }
                return true;
            default:
                scaleGestureDetector.getClass();
                guu guuVar = (guu) scaleGestureDetector;
                ijc ijcVar = (ijc) obj;
                if (guuVar.a == null) {
                    Intrinsics.l("event");
                    throw null;
                }
                lke lkeVar = (lke) ijcVar.c;
                Pair pair = (Pair) ijcVar.b;
                if (pair != null) {
                    MotionEvent motionEvent = (MotionEvent) pair.b;
                    l4n l4nVar = (l4n) pair.c;
                    if (l4nVar != null) {
                        l4nVar.s(guuVar, motionEvent);
                    }
                    jke jkeVar = lkeVar.a;
                    if (jkeVar != null) {
                        motionEvent.getClass();
                        ((xuu) jkeVar).r.invoke(guuVar, motionEvent, l4nVar);
                    }
                }
                return false;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        l4n l4nVar;
        switch (this.a) {
            case 0:
                return true;
            default:
                scaleGestureDetector.getClass();
                guu guuVar = (guu) scaleGestureDetector;
                ijc ijcVar = (ijc) this.b;
                MotionEvent motionEvent = guuVar.a;
                if (motionEvent == null) {
                    Intrinsics.l("event");
                    throw null;
                }
                lke lkeVar = (lke) ijcVar.c;
                l4n l4nVar2 = lkeVar.b;
                ijcVar.b = new Pair(motionEvent, l4nVar2);
                if (l4nVar2 != null && (l4nVar = l4nVar2.h) != null) {
                    l4nVar.t(guuVar, motionEvent);
                }
                jke jkeVar = lkeVar.a;
                if (jkeVar != null) {
                    ((xuu) jkeVar).q.invoke(guuVar, motionEvent, lkeVar.b);
                }
                return true;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                return;
            default:
                scaleGestureDetector.getClass();
                guu guuVar = (guu) scaleGestureDetector;
                ijc ijcVar = (ijc) this.b;
                if (guuVar.a == null) {
                    Intrinsics.l("event");
                    throw null;
                }
                Pair pair = (Pair) ijcVar.b;
                if (pair != null) {
                    lke lkeVar = (lke) ijcVar.c;
                    MotionEvent motionEvent = (MotionEvent) pair.b;
                    l4n l4nVar = (l4n) pair.c;
                    if (l4nVar != null) {
                        l4nVar.u(guuVar, motionEvent);
                    }
                    jke jkeVar = lkeVar.a;
                    if (jkeVar != null) {
                        motionEvent.getClass();
                        ((xuu) jkeVar).s.invoke(guuVar, motionEvent, l4nVar);
                    }
                }
                ijcVar.b = null;
                return;
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
