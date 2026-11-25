package defpackage;

import android.app.Activity;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.Window;
import androidx.appcompat.view.WindowCallbackWrapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yf30 extends WindowCallbackWrapper {
    public final Function1 b;
    public final Function2 c;
    public final int d;
    public Point e;
    public final GestureDetector f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf30(Window.Callback callback, Activity activity, Function1 function1, Function2 function2) {
        super(callback);
        activity.getClass();
        function1.getClass();
        function2.getClass();
        this.b = function1;
        this.c = function2;
        this.d = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.f = new GestureDetector(activity, new kke(this, (byte) 3));
    }

    @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        this.f.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.e = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        } else if (actionMasked == 1) {
            Point point = this.e;
            if (point != null) {
                Point point2 = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                float f = point2.x - point.x;
                float f2 = point2.y - point.y;
                if (Math.sqrt((f2 * f2) + (f * f)) > this.d) {
                    this.c.invoke(point, point2);
                }
            }
            this.e = null;
        } else if (actionMasked == 3) {
            this.e = null;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
