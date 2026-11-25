package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class aur extends a930 implements vid {
    public final AtomicInteger j = new AtomicInteger();
    public final AtomicLong k = new AtomicLong();
    public final anv l;
    public final z930 m;
    public volatile boolean n;
    public volatile boolean o;

    public aur(anv anvVar, z930 z930Var) {
        this.l = anvVar;
        this.m = z930Var;
    }

    public void V(anv anvVar, Object obj) {
        anvVar.g((Collection) obj);
    }

    public final boolean W() {
        return this.j.getAndIncrement() == 0;
    }

    public final void X(Object obj, cj9 cj9Var) {
        anv anvVar = this.l;
        z930 z930Var = this.m;
        AtomicInteger atomicInteger = this.j;
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            long j = this.k.get();
            if (j == 0) {
                this.n = true;
                cj9Var.dispose();
                anvVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (z930Var.isEmpty()) {
                V(anvVar, obj);
                if (j != Long.MAX_VALUE) {
                    this.k.addAndGet(-1L);
                }
                if (this.j.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                z930Var.offer(obj);
            }
        } else {
            z930Var.offer(obj);
            if (!W()) {
                return;
            }
        }
        mbj.Z(z930Var, anvVar, cj9Var, this);
    }
}
