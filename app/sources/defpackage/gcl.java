package defpackage;

import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gcl {
    public final p9b a;
    public boolean b;
    public boolean c;
    public Float d;
    public Float e;
    public MotionEvent f;
    public MotionEvent g;

    public gcl(Context context, p9b p9bVar) {
        this.a = p9bVar;
    }

    public final void a() {
        Float fValueOf = Float.valueOf(0.0f);
        MotionEvent motionEvent = this.g;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.g = null;
        MotionEvent motionEvent2 = this.f;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f = null;
        this.d = fValueOf;
        this.e = fValueOf;
        this.b = false;
        this.c = false;
    }

    public final void b(MotionEvent motionEvent) {
        if (this.f == null) {
            this.f = MotionEvent.obtain(motionEvent);
        }
        MotionEvent motionEvent2 = this.g;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        this.g = motionEventObtain;
        MotionEvent motionEvent3 = this.f;
        if (motionEvent3 == null || motionEventObtain == null) {
            return;
        }
        this.d = Float.valueOf(motionEventObtain.getX() - motionEvent3.getX());
        this.e = Float.valueOf(motionEventObtain.getY() - motionEvent3.getY());
    }
}
