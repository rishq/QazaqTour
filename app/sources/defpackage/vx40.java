package defpackage;

import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vx40 implements b640 {
    public final ScheduledExecutorService a;
    public ScheduledFuture b;
    public long c = -1;
    public long d = -1;
    public un50 e = null;
    public boolean f = false;

    public vx40(ScheduledExecutorService scheduledExecutorService) {
        this.a = scheduledExecutorService;
        g470.A.f.z(this);
    }

    @Override // defpackage.b640
    public final void x(boolean z) {
        ScheduledFuture scheduledFuture;
        if (z) {
            synchronized (this) {
                try {
                    if (this.f) {
                        if (this.d > 0 && (scheduledFuture = this.b) != null && scheduledFuture.isCancelled()) {
                            this.b = this.a.schedule(this.e, this.d, TimeUnit.MILLISECONDS);
                        }
                        this.f = false;
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        synchronized (this) {
            try {
                if (this.f) {
                    return;
                }
                ScheduledFuture scheduledFuture2 = this.b;
                if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
                    this.d = -1L;
                } else {
                    this.b.cancel(true);
                    this.d = this.c - SystemClock.elapsedRealtime();
                }
                this.f = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
