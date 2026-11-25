package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.mapbox.maps.MapView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n64 {
    public boolean a;

    public static void b(aaj aajVar) {
        aajVar.invoke(Boolean.FALSE);
    }

    public final void a(boolean z, MapView mapView, aaj aajVar) {
        if (!z) {
            aajVar.invoke(Boolean.TRUE);
            return;
        }
        if (this.a) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            if (mapView != null) {
                mapView.dispatchTouchEvent(motionEventObtain);
            }
            motionEventObtain.recycle();
        }
    }

    public final void c() {
        this.a = true;
    }

    public final void d() {
        this.a = false;
    }
}
