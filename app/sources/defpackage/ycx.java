package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ycx extends AtomicInteger implements vid, bix {
    public final xhx b;
    public final c92 c = new c92();
    public final AtomicLong d = new AtomicLong();
    public final AtomicReference e = new AtomicReference();
    public final AtomicBoolean f = new AtomicBoolean();
    public volatile boolean g;

    public ycx(xhx xhxVar) {
        this.b = xhxVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.g = true;
        xhx xhxVar = this.b;
        c92 c92Var = this.c;
        if (getAndIncrement() == 0) {
            Throwable thB = jza.b(c92Var);
            if (thB != null) {
                xhxVar.onError(thB);
            } else {
                xhxVar.a();
            }
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.g) {
            return;
        }
        zjx.cancel(this.e);
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (this.f.compareAndSet(false, true)) {
            this.b.e(this);
            zjx.deferredSetOnce(this.e, this.d, bixVar);
        } else {
            bixVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            xhx xhxVar = this.b;
            xhxVar.g(obj);
            if (decrementAndGet() != 0) {
                Throwable thB = jza.b(this.c);
                if (thB != null) {
                    xhxVar.onError(thB);
                } else {
                    xhxVar.a();
                }
            }
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.g = true;
        xhx xhxVar = this.b;
        c92 c92Var = this.c;
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
        } else if (getAndIncrement() == 0) {
            xhxVar.onError(jza.b(c92Var));
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (j > 0) {
            zjx.deferredRequest(this.e, this.d, j);
        } else {
            cancel();
            onError(new IllegalArgumentException(d6e.i(j, "§3.9 violated: positive request amount required but it was ")));
        }
    }
}
