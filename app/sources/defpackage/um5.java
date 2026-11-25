package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class um5 extends qvu {
    public static final sm5 d;
    public static final gfu e;
    public static final int f;
    public static final tm5 g;
    public final AtomicReference c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f = iAvailableProcessors;
        tm5 tm5Var = new tm5(new gfu("RxComputationShutdown"));
        g = tm5Var;
        tm5Var.dispose();
        gfu gfuVar = new gfu("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        e = gfuVar;
        sm5 sm5Var = new sm5(0, gfuVar);
        d = sm5Var;
        for (tm5 tm5Var2 : sm5Var.b) {
            tm5Var2.dispose();
        }
    }

    public um5() {
        sm5 sm5Var = d;
        AtomicReference atomicReference = new AtomicReference(sm5Var);
        this.c = atomicReference;
        sm5 sm5Var2 = new sm5(f, e);
        while (!atomicReference.compareAndSet(sm5Var, sm5Var2)) {
            if (atomicReference.get() != sm5Var) {
                for (tm5 tm5Var : sm5Var2.b) {
                    tm5Var.dispose();
                }
                return;
            }
        }
    }

    @Override // defpackage.qvu
    public final pvu b() {
        return new rm5(((sm5) this.c.get()).a());
    }

    @Override // defpackage.qvu
    public final cj9 d(Runnable runnable, long j, TimeUnit timeUnit) {
        tm5 tm5VarA = ((sm5) this.c.get()).a();
        tm5VarA.getClass();
        kvu kvuVar = new kvu(runnable);
        ScheduledExecutorService scheduledExecutorService = tm5VarA.b;
        try {
            kvuVar.a(j <= 0 ? scheduledExecutorService.submit(kvuVar) : scheduledExecutorService.schedule(kvuVar, j, timeUnit));
            return kvuVar;
        } catch (RejectedExecutionException e2) {
            eo1.E(e2);
            return v9a.INSTANCE;
        }
    }

    @Override // defpackage.qvu
    public final cj9 e(ggd ggdVar, long j, long j2) {
        tm5 tm5VarA = ((sm5) this.c.get()).a();
        ScheduledExecutorService scheduledExecutorService = tm5VarA.b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (j2 <= 0) {
            vsg vsgVar = new vsg(ggdVar, scheduledExecutorService);
            try {
                vsgVar.a(j <= 0 ? scheduledExecutorService.submit(vsgVar) : scheduledExecutorService.schedule(vsgVar, j, timeUnit));
                return vsgVar;
            } catch (RejectedExecutionException e2) {
                eo1.E(e2);
                return v9a.INSTANCE;
            }
        }
        jvu jvuVar = new jvu(ggdVar);
        try {
            jvuVar.a(tm5VarA.b.scheduleAtFixedRate(jvuVar, j, j2, timeUnit));
            return jvuVar;
        } catch (RejectedExecutionException e3) {
            eo1.E(e3);
            return v9a.INSTANCE;
        }
    }
}
