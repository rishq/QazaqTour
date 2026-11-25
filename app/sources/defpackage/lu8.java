package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lu8 extends q5 implements ScheduledFuture {
    public final ScheduledFuture i;

    public lu8(ku8 ku8Var) {
        this.i = ku8Var.a(new ox50((Object) this, (byte) 18));
    }

    @Override // defpackage.q5
    public final void b() {
        ScheduledFuture scheduledFuture = this.i;
        Object obj = this.b;
        scheduledFuture.cancel((obj instanceof j5) && ((j5) obj).a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.i.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.i.getDelay(timeUnit);
    }
}
