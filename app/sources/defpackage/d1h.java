package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d1h extends pvu implements Runnable {
    public final c1h c;
    public final e1h d;
    public final AtomicBoolean e = new AtomicBoolean();
    public final al5 b = new al5();

    public d1h(c1h c1hVar) {
        e1h e1hVar;
        e1h e1hVar2;
        this.c = c1hVar;
        if (c1hVar.d.c) {
            e1hVar2 = f1h.g;
        } else {
            do {
                if (c1hVar.c.isEmpty()) {
                    e1hVar = new e1h(c1hVar.g);
                    c1hVar.d.a(e1hVar);
                    break;
                }
                e1hVar = (e1h) c1hVar.c.poll();
            } while (e1hVar == null);
            e1hVar2 = e1hVar;
        }
        this.d = e1hVar2;
    }

    @Override // defpackage.pvu
    public final cj9 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.b.c ? v9a.INSTANCE : this.d.d(runnable, j, timeUnit, this.b);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.e.compareAndSet(false, true)) {
            this.b.dispose();
            if (f1h.h) {
                this.d.d(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            c1h c1hVar = this.c;
            c1hVar.getClass();
            long jNanoTime = System.nanoTime() + c1hVar.b;
            e1h e1hVar = this.d;
            e1hVar.d = jNanoTime;
            c1hVar.c.offer(e1hVar);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.e.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1h c1hVar = this.c;
        c1hVar.getClass();
        long jNanoTime = System.nanoTime() + c1hVar.b;
        e1h e1hVar = this.d;
        e1hVar.d = jNanoTime;
        c1hVar.c.offer(e1hVar);
    }
}
