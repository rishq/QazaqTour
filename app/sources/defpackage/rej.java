package defpackage;

import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rej implements rp6 {
    public final vy2 b;
    public final cr4 c;
    public final skd d;
    public final ltp e;
    public final skd f;
    public volatile AtomicLong g;
    public volatile AtomicLong h;
    public volatile ScheduledFuture i;

    public rej(vy2 vy2Var, cr4 cr4Var, skd skdVar, ltp ltpVar, skd skdVar2) {
        skdVar.getClass();
        skdVar2.getClass();
        this.b = vy2Var;
        this.c = cr4Var;
        this.d = skdVar;
        this.e = ltpVar;
        this.f = skdVar2;
        this.g = new AtomicLong(0L);
        this.h = new AtomicLong(0L);
    }

    public final void a(boolean z) {
        ltp ltpVar;
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.i = null;
        this.h.set(0L);
        isa isaVarK = this.f.k();
        List list = ((uej) isaVarK.e).a;
        if (list == null || list.isEmpty() || (ltpVar = this.e) == null) {
            return;
        }
        ltpVar.c(isaVarK);
    }

    public final synchronized boolean b() {
        long jD = this.c.d();
        if (this.d.D() < 50 && jD - this.g.get() < 2000) {
            long j = this.h.get();
            if (j == 0 || jD - j < 5000) {
                return false;
            }
        }
        a(false);
        return true;
    }

    @Override // defpackage.rp6
    public final void d(String str) {
        a(true);
    }
}
