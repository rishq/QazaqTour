package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u93 extends AtomicLong implements bix, op1 {
    public final xhx b;
    public final v93 c;
    public boolean d;
    public boolean e;
    public t040 f;
    public boolean g;
    public volatile boolean h;
    public long i;

    public u93(xhx xhxVar, v93 v93Var) {
        this.b = xhxVar;
        this.c = v93Var;
    }

    public final void a(long j, Object obj) {
        if (this.h) {
            return;
        }
        if (!this.g) {
            synchronized (this) {
                try {
                    if (this.h) {
                        return;
                    }
                    if (this.i == j) {
                        return;
                    }
                    if (this.e) {
                        t040 t040Var = this.f;
                        if (t040Var == null) {
                            t040Var = new t040((byte) 2);
                            this.f = t040Var;
                        }
                        t040Var.i(obj);
                        return;
                    }
                    this.d = true;
                    this.g = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.c.t(this);
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this, j);
        }
    }

    @Override // defpackage.nyq
    public final boolean test(Object obj) {
        if (this.h) {
            return true;
        }
        if (o9n.isComplete(obj)) {
            this.b.a();
            return true;
        }
        if (o9n.isError(obj)) {
            this.b.onError(o9n.getError(obj));
            return true;
        }
        long j = get();
        if (j == 0) {
            cancel();
            this.b.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            return true;
        }
        this.b.g(o9n.getValue(obj));
        if (j == Long.MAX_VALUE) {
            return false;
        }
        decrementAndGet();
        return false;
    }
}
