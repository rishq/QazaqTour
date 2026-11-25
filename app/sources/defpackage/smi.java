package defpackage;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class smi implements View.OnTouchListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ smi(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.b) {
            case 0:
                tmi tmiVar = (tmi) this.c;
                qmi qmiVar = tmiVar.r;
                Handler handler = tmiVar.v;
                rl1 rl1Var = tmiVar.z;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && rl1Var != null && rl1Var.isShowing() && x >= 0 && x < rl1Var.getWidth() && y >= 0 && y < rl1Var.getHeight()) {
                    handler.postDelayed(qmiVar, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(qmiVar);
                }
                return false;
            case 1:
                if (((Checkable) view).isChecked()) {
                    return ((GestureDetector) this.c).onTouchEvent(motionEvent);
                }
                return false;
            case 2:
                h950 h950Var = (h950) this.c;
                if (((Boolean) qb40.d.c.a(xa40.H9)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
                    h950Var.r.a = motionEvent;
                }
                h950Var.j.b = true;
                if (view != 0) {
                    view.performClick();
                }
                return false;
            default:
                x340 x340Var = ((k370) this.c).i;
                if (x340Var != null) {
                    x340Var.b.e(motionEvent);
                }
                return false;
        }
    }
}
