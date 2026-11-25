package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cmv implements Executor {
    public static final Logger g = Logger.getLogger(cmv.class.getName());
    public final Executor b;
    public final ArrayDeque c = new ArrayDeque();
    public amv d = amv.IDLE;
    public long e = 0;
    public final g050 f = new g050(this);

    public cmv(Executor executor) {
        cn1.x(executor);
        this.b = executor;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        amv amvVar;
        cn1.x(runnable);
        synchronized (this.c) {
            amv amvVar2 = this.d;
            if (amvVar2 != amv.RUNNING && amvVar2 != (amvVar = amv.QUEUED)) {
                long j = this.e;
                boolean z = true;
                kgu kguVar = new kgu(runnable, (byte) 1);
                this.c.add(kguVar);
                amv amvVar3 = amv.QUEUING;
                this.d = amvVar3;
                try {
                    this.b.execute(this.f);
                    if (this.d != amvVar3) {
                        return;
                    }
                    synchronized (this.c) {
                        try {
                            if (this.e == j && this.d == amvVar3) {
                                this.d = amvVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.c) {
                        try {
                            amv amvVar4 = this.d;
                            if (amvVar4 != amv.IDLE && amvVar4 != amv.QUEUING) {
                                z = false;
                            } else if (!this.c.removeLastOccurrence(kguVar)) {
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
            this.c.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.b + "}";
    }
}
