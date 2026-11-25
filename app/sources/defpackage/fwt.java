package defpackage;

import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fwt {
    public final tab a;
    public MotionEvent b;
    public MotionEvent c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public float k;
    public float l;
    public float m;

    public fwt(Context context, tab tabVar) {
        this.a = tabVar;
    }

    public final void a() {
        MotionEvent motionEvent = this.b;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.b = null;
        MotionEvent motionEvent2 = this.c;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.c = null;
        this.j = false;
    }

    public final void b(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.b;
        if (motionEvent2 == null) {
            return;
        }
        MotionEvent motionEvent3 = this.c;
        if (motionEvent3 != null) {
            motionEvent3.recycle();
        }
        this.c = MotionEvent.obtain(motionEvent);
        this.d = motionEvent2.getX(1) - motionEvent2.getX(0);
        this.e = motionEvent2.getY(1) - motionEvent2.getY(0);
        this.f = motionEvent.getX(1) - motionEvent.getX(0);
        this.g = motionEvent.getY(1) - motionEvent.getY(0);
        motionEvent.getX(0);
        motionEvent.getY(0);
        float f = this.f;
        float f2 = this.g;
        Math.sqrt((f2 * f2) + (f * f));
        float f3 = this.d;
        float f4 = this.g;
        Math.sqrt((f4 * f4) + (f3 * f3));
        this.l = (float) Math.atan2(this.e, this.f);
        float fAtan2 = (float) Math.atan2(this.g, this.f);
        this.k = fAtan2;
        this.m = (fAtan2 - this.l) * 57.295776f;
        this.i = motionEvent.getPressure(motionEvent.getActionIndex());
        this.h = motionEvent2.getPressure(motionEvent2.getActionIndex());
        motionEvent.getEventTime();
        motionEvent2.getEventTime();
    }
}
