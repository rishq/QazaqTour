package defpackage;

import com.google.android.gms.ads.internal.client.zze;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i050 implements y050, c450, q250, e150, s540 {
    public final f150 b;
    public final fp50 c;
    public final ScheduledExecutorService d;
    public final pp40 e;
    public ScheduledFuture g;
    public final String i;
    public final n660 f = new n660();
    public final AtomicBoolean h = new AtomicBoolean();

    public i050(f150 f150Var, fp50 fp50Var, ScheduledExecutorService scheduledExecutorService, pp40 pp40Var, String str) {
        this.b = f150Var;
        this.c = fp50Var;
        this.d = scheduledExecutorService;
        this.e = pp40Var;
        this.i = str;
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        if (((Boolean) qb40.d.c.a(xa40.db)).booleanValue() && this.i.equals("com.google.ads.mediation.admob.AdMobAdapter") && r540Var.j && this.h.compareAndSet(false, true) && this.c.e != 3) {
            zvz.N("Full screen 1px impression occurred");
            this.b.i();
        }
    }

    @Override // defpackage.c450
    public final void a() {
        fp50 fp50Var = this.c;
        int i = fp50Var.q;
        if (fp50Var.e == 3) {
            return;
        }
        if (((Boolean) qb40.d.c.a(xa40.v1)).booleanValue() && fp50Var.Y == 2) {
            if (i == 0) {
                this.b.i();
                return;
            }
            n660 n660Var = this.f;
            n660Var.k(new d660(n660Var, new vwh((Object) this, (byte) 22), (byte) 0), this.e);
            this.g = this.d.schedule(new o340(this, (byte) 22), i, TimeUnit.MILLISECONDS);
        }
    }

    @Override // defpackage.q250
    public final synchronized void j() {
        try {
            if (this.f.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.f.d(Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.e150
    public final synchronized void l(zze zzeVar) {
        try {
            if (this.f.isDone()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.f.e(new Exception());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.y050
    public final void p() {
        fp50 fp50Var = this.c;
        if (fp50Var.e == 3) {
            return;
        }
        int i = fp50Var.Y;
        if (i == 0 || i == 1) {
            if (((Boolean) qb40.d.c.a(xa40.db)).booleanValue() && this.i.equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                return;
            }
            this.b.i();
        }
    }

    @Override // defpackage.c450
    public final void T() {
    }

    @Override // defpackage.y050
    public final void c() {
    }

    @Override // defpackage.y050
    public final void d() {
    }

    @Override // defpackage.q250
    public final void e() {
    }

    @Override // defpackage.y050
    public final void i() {
    }

    @Override // defpackage.y050
    public final void n() {
    }

    @Override // defpackage.y050
    public final void k(qm40 qm40Var, String str, String str2) {
    }
}
