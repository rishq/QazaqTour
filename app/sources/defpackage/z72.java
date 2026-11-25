package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z72 implements Runnable {
    public static Handler h;
    public boolean f;
    public final /* synthetic */ a82 g;
    public volatile k7l c = k7l.PENDING;
    public final AtomicBoolean d = new AtomicBoolean();
    public final AtomicBoolean e = new AtomicBoolean();
    public final i7l b = new i7l(this, new mh9(this, 2));

    public z72(a82 a82Var) {
        this.g = a82Var;
    }

    public final void a(Object obj) {
        Handler handler;
        synchronized (z72.class) {
            try {
                handler = h;
                if (handler == null) {
                    handler = new Handler(Looper.getMainLooper());
                    h = handler;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        handler.post(new d660(this, obj, false, (byte) 8));
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f = false;
        this.g.executePendingTask();
    }
}
