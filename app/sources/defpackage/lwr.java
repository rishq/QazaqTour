package defpackage;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lwr implements View.OnTouchListener {
    public final axa b;
    public final WeakReference c;
    public final WeakReference d;
    public final View.OnTouchListener e;

    public lwr(axa axaVar, View view, View view2) {
        this.b = axaVar;
        this.c = new WeakReference(view2);
        this.d = new WeakReference(view);
        this.e = nk20.g(view2);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        View view2 = (View) this.d.get();
        View view3 = (View) this.c.get();
        if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
            ss4.L(this.b, view2, view3);
        }
        View.OnTouchListener onTouchListener = this.e;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }
}
