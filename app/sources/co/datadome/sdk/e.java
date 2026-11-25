package co.datadome.sdk;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public final WeakReference a;
    public Date b;
    public Date c;
    public Date d;
    public VelocityTracker e = null;

    public e(DataDomeSDK.Builder builder) {
        this.a = new WeakReference(builder);
    }

    public final void a(float f, float f2) {
        DataDomeEvent event = DataDomeSDK.Events.TOUCH_DOWN.getEvent(String.format(Locale.getDefault(), "{\"x\":%.3f, \"y\":%.3f}", Float.valueOf(f), Float.valueOf(f2)));
        WeakReference weakReference = this.a;
        if (weakReference.get() != null) {
            ((DataDomeSDK.Builder) weakReference.get()).logEvent(event);
        }
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (actionMasked == 0) {
            VelocityTracker velocityTracker = this.e;
            if (velocityTracker == null) {
                this.e = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.e.addMovement(motionEvent);
            if (this.c == null || new Date().getTime() - this.c.getTime() > 100) {
                a(motionEvent.getX(), motionEvent.getY());
                this.c = new Date();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.e == null) {
                this.e = VelocityTracker.obtain();
            }
            if (this.b == null || new Date().getTime() - this.b.getTime() > 100) {
                d(motionEvent.getX(), motionEvent.getY());
                this.b = new Date();
                return;
            }
            return;
        }
        if (actionMasked == 2) {
            VelocityTracker velocityTrackerObtain = this.e;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                this.e = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            if (this.d == null || new Date().getTime() - this.d.getTime() > 100) {
                this.e.computeCurrentVelocity(1000);
                a(this.e.getXVelocity(pointerId), this.e.getYVelocity(pointerId));
                this.d = new Date();
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            VelocityTracker velocityTracker2 = this.e;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.e = null;
            return;
        }
        WeakReference weakReference = this.a;
        if (weakReference.get() != null) {
            ((DataDomeSDK.Builder) weakReference.get()).logEvent(DataDomeSDK.Events.UNKNOWN_TOUCH_EVENT.getEvent("" + actionMasked));
        }
    }

    public final void c(float f, float f2) {
        DataDomeEvent event = DataDomeSDK.Events.TOUCH_MOVE.getEvent(String.format(Locale.getDefault(), "{\"x\":%.3f, \"y\":%.3f}", Float.valueOf(f), Float.valueOf(f2)));
        WeakReference weakReference = this.a;
        if (weakReference.get() != null) {
            ((DataDomeSDK.Builder) weakReference.get()).logEvent(event);
        }
    }

    public final void d(float f, float f2) {
        DataDomeEvent event = DataDomeSDK.Events.TOUCH_UP.getEvent(String.format(Locale.getDefault(), "{\"x\":%.3f, \"y\":%.3f}", Float.valueOf(f), Float.valueOf(f2)));
        WeakReference weakReference = this.a;
        if (weakReference.get() != null) {
            ((DataDomeSDK.Builder) weakReference.get()).logEvent(event);
        }
    }
}
