package defpackage;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xl50 implements om50 {
    public final om50 a;
    public final long b;
    public final ScheduledExecutorService c;

    public xl50(om50 om50Var, long j, ScheduledExecutorService scheduledExecutorService) {
        this.a = om50Var;
        this.b = j;
        this.c = scheduledExecutorService;
    }

    @Override // defpackage.om50
    public final int b() {
        return this.a.b();
    }

    @Override // defpackage.om50
    public final lpi g() {
        lpi lpiVarG = this.a.g();
        TimeUnit timeUnit = ((Boolean) qb40.d.c.a(xa40.i2)).booleanValue() ? TimeUnit.MICROSECONDS : TimeUnit.MILLISECONDS;
        long j = this.b;
        if (j > 0) {
            lpiVarG = ha50.i(lpiVarG, j, timeUnit, this.c);
        }
        return ha50.c(lpiVarG, Throwable.class, new jg40(this, (byte) 12), qp40.g);
    }
}
