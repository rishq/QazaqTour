package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dmv implements Executor {
    public final Executor c;
    public final ArrayDeque b = new ArrayDeque();
    public final vd d = new vd(this, 22);
    public bmv e = bmv.IDLE;
    public long f = 0;

    public dmv(Executor executor) {
        executor.getClass();
        this.c = executor;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        bmv bmvVar;
        runnable.getClass();
        synchronized (this.b) {
            bmv bmvVar2 = this.e;
            if (bmvVar2 != bmv.RUNNING && bmvVar2 != (bmvVar = bmv.QUEUED)) {
                long j = this.f;
                boolean z = true;
                td tdVar = new td(runnable, (byte) 1);
                this.b.add(tdVar);
                bmv bmvVar3 = bmv.QUEUING;
                this.e = bmvVar3;
                try {
                    this.c.execute(this.d);
                    if (this.e != bmvVar3) {
                        return;
                    }
                    synchronized (this.b) {
                        try {
                            if (this.f == j && this.e == bmvVar3) {
                                this.e = bmvVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.b) {
                        try {
                            bmv bmvVar4 = this.e;
                            if (bmvVar4 != bmv.IDLE && bmvVar4 != bmv.QUEUING) {
                                z = false;
                            } else if (!this.b.removeLastOccurrence(tdVar)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.b.add(runnable);
        }
    }
}
