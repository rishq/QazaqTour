package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xid implements Runnable {
    public final wid b;
    public final long c;

    public xid(long j, wid widVar) {
        this.c = j;
        this.b = widVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.c;
        wid widVar = this.b;
        if (widVar.compareAndSet(j, Long.MAX_VALUE)) {
            zjx.cancel(widVar.e);
            widVar.b.onError(new TimeoutException(jza.c(2000L, TimeUnit.MILLISECONDS)));
            widVar.c.dispose();
        }
    }
}
