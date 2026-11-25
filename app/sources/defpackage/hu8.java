package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hu8 implements ku8 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ju8 c;
    public final /* synthetic */ Runnable d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ TimeUnit g;

    public /* synthetic */ hu8(ju8 ju8Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.b = b;
        this.c = ju8Var;
        this.d = runnable;
        this.e = j;
        this.f = j2;
        this.g = timeUnit;
    }

    @Override // defpackage.ku8
    public final ScheduledFuture a(ox50 ox50Var) {
        byte b = this.b;
        Runnable runnable = this.d;
        ju8 ju8Var = this.c;
        switch (b) {
            case 0:
                return ju8Var.c.scheduleAtFixedRate(new iu8(ju8Var, runnable, ox50Var, (byte) 0), this.e, this.f, this.g);
            default:
                return ju8Var.c.scheduleWithFixedDelay(new iu8(ju8Var, runnable, ox50Var, (byte) 2), this.e, this.f, this.g);
        }
    }
}
