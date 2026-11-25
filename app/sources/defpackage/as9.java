package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class as9 extends View {
    public View b;
    public final vqp c;
    public final qyn d;
    public final Function1 e;
    public final Handler f;
    public final float g;
    public final long h;
    public float i;
    public float j;
    public long k;
    public float l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final ArrayList q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as9(Context context, View view, vqp vqpVar, qyn qynVar, Function1 function1) {
        super(context);
        function1.getClass();
        this.b = view;
        this.c = vqpVar;
        this.d = qynVar;
        this.e = function1;
        this.f = new Handler(Looper.getMainLooper());
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.h = ViewConfiguration.getLongPressTimeout();
        this.q = new ArrayList();
    }

    public final void a() {
        this.q.clear();
        this.d.invoke();
    }

    public final void b(MotionEvent motionEvent) {
        View view = this.b;
        if (view != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            motionEventObtain.setLocation(this.i, this.j);
            view.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            view.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View view;
        View view2;
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        Handler handler = this.f;
        if (actionMasked == 0) {
            this.i = motionEvent.getX();
            this.j = motionEvent.getY();
            this.k = motionEvent.getDownTime();
            this.l = this.i;
            this.m = this.j;
            this.n = false;
            this.o = false;
            this.p = false;
            handler.postDelayed(new ig5(this, (byte) 19), this.h);
            return true;
        }
        ArrayList arrayList = this.q;
        if (actionMasked == 1) {
            handler.removeCallbacksAndMessages(null);
            if (this.o || this.p) {
                View view3 = this.b;
                if (view3 != null) {
                    view3.dispatchTouchEvent(motionEvent);
                }
                this.o = false;
                this.p = false;
                return false;
            }
            if (!this.n) {
                b(motionEvent);
                a();
                return false;
            }
            if (arrayList.size() >= 3) {
                this.e.invoke(isg.c0(arrayList));
                a();
                return true;
            }
            b(motionEvent);
            a();
            return false;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                handler.removeCallbacksAndMessages(null);
                if ((this.o || this.p) && (view = this.b) != null) {
                    view.dispatchTouchEvent(motionEvent);
                }
                a();
                this.o = false;
                this.p = false;
                return false;
            }
            if (actionMasked == 5) {
                handler.removeCallbacksAndMessages(null);
                this.o = true;
                a();
                b(motionEvent);
                return false;
            }
            if (actionMasked == 6 && (view2 = this.b) != null) {
                view2.dispatchTouchEvent(motionEvent);
                return false;
            }
        } else {
            if (!this.o && !this.p) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L);
                if (z1o.e(z1o.h(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(this.i)) << 32) | (((long) Float.floatToRawIntBits(this.j)) & 4294967295L))) > this.g && !this.n) {
                    this.n = true;
                    handler.removeCallbacksAndMessages(null);
                }
                if (this.n) {
                    float f = this.l;
                    uqp uqpVar = new uqp((((long) Float.floatToRawIntBits(this.m)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32), jFloatToRawIntBits);
                    arrayList.add(uqpVar);
                    this.c.invoke(uqpVar);
                    this.l = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    this.m = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                }
                return true;
            }
            View view4 = this.b;
            if (view4 != null) {
                view4.dispatchTouchEvent(motionEvent);
            }
        }
        return false;
    }
}
