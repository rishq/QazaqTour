package defpackage;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzden;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d150 extends x0 implements b150 {
    public final ScheduledExecutorService d;
    public ScheduledFuture e;
    public boolean f;

    public d150(c150 c150Var, Set set, pp40 pp40Var, ScheduledExecutorService scheduledExecutorService) {
        super(set);
        this.f = false;
        this.d = scheduledExecutorService;
        O1(c150Var, pp40Var);
    }

    public final void d() {
        this.e = this.d.schedule(new o340(this, (byte) 23), ((Integer) qb40.d.c.a(xa40.pa)).intValue(), TimeUnit.MILLISECONDS);
    }

    @Override // defpackage.b150
    public final void n() {
        R1(new ypu((byte) 19));
    }

    @Override // defpackage.b150
    public final void s(zze zzeVar) {
        R1(new sk40(zzeVar));
    }

    @Override // defpackage.b150
    public final void y0(zzden zzdenVar) {
        if (this.f) {
            return;
        }
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        R1(new w030((Object) zzdenVar, (byte) 10));
    }
}
