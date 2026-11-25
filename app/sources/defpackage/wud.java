package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wud implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xud c;

    public /* synthetic */ wud(xud xudVar, byte b) {
        this.b = b;
        this.c = xudVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        xud xudVar = this.c;
        switch (b) {
            case 0:
                ViewParent parent = xudVar.e.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                xudVar.b();
                View view = xudVar.e;
                if (view.isEnabled() && !view.isLongClickable() && xudVar.f()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    xudVar.h = true;
                    break;
                }
                break;
        }
    }
}
