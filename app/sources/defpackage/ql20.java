package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ql20 implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final HashMap e = new HashMap();
    public final WeakReference b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final AtomicBoolean d = new AtomicBoolean(false);

    public ql20(Activity activity) {
        this.b = new WeakReference(activity);
    }

    public final void a() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            ovx ovxVar = new ovx(this, (byte) 8);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                ovxVar.run();
            } else {
                this.c.post(ovxVar);
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            a();
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
