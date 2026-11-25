package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tv2 implements GestureDetector.OnGestureListener {
    public final String b;
    public final y61 c;
    public final zgj d;
    public final List e;
    public final u61 f;
    public gp g;
    public final WeakReference h;

    public tv2(View view, String str, y61 y61Var, zgj zgjVar, List list, u61 u61Var) {
        zgjVar.getClass();
        list.getClass();
        this.b = str;
        this.c = y61Var;
        this.d = zgjVar;
        this.e = list;
        this.f = u61Var;
        this.g = null;
        this.h = new WeakReference(view);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        u61 u61Var = this.f;
        if (!u61Var.i.h().e.isEmpty()) {
            View view = (View) this.h.get();
            zgj zgjVar = this.d;
            if (view == null) {
                zgjVar.error("DecorView is null in onSingleTapUp()");
                Unit unit = Unit.a;
                return false;
            }
            Pair pair = new Pair(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()));
            fn20 fn20VarS = f9j.s(zgjVar, en20.Clickable, view, this.e, pair);
            if (fn20VarS == null) {
                zgjVar.warn("Unable to find click target. No event captured.");
                Unit unit2 = Unit.a;
                return false;
            }
            gp gpVar = this.g;
            if (gpVar != null) {
                gpVar.invoke(fn20VarS);
            }
            if (u61Var.i.h().e.contains(hvg.a)) {
                this.c.invoke("[Amplitude] Element Interacted", qej.I(fn20VarS, this.b));
            }
        }
        return false;
    }
}
