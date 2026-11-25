package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cgw extends pvu {
    public final ScheduledExecutorService b;
    public final al5 c = new al5();
    public volatile boolean d;

    public cgw(ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
    }

    @Override // defpackage.pvu
    public final cj9 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.d) {
            return v9a.INSTANCE;
        }
        lvu lvuVar = new lvu(runnable, this.c);
        this.c.a(lvuVar);
        ScheduledExecutorService scheduledExecutorService = this.b;
        try {
            lvuVar.a(j <= 0 ? scheduledExecutorService.submit((Callable) lvuVar) : scheduledExecutorService.schedule((Callable) lvuVar, j, timeUnit));
            return lvuVar;
        } catch (RejectedExecutionException e) {
            dispose();
            eo1.E(e);
            return v9a.INSTANCE;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c.dispose();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d;
    }
}
