package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p660 extends z560 {
    public lpi i;
    public ScheduledFuture j;

    @Override // defpackage.x460
    public final String b() {
        lpi lpiVar = this.i;
        ScheduledFuture scheduledFuture = this.j;
        if (lpiVar == null) {
            return null;
        }
        String strB = d6e.B("inputFuture=[", lpiVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strB + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strB;
    }

    @Override // defpackage.x460
    public final void c() {
        i(this.i);
        ScheduledFuture scheduledFuture = this.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.i = null;
        this.j = null;
    }
}
