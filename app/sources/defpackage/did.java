package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class did extends c83 implements vid, Runnable {
    public final pvu b;
    public final int c;
    public final int d;
    public final AtomicLong e = new AtomicLong();
    public bix f;
    public rcw g;
    public volatile boolean h;
    public volatile boolean i;
    public Throwable j;
    public byte k;
    public long l;
    public boolean m;

    public did(pvu pvuVar, int i) {
        this.b = pvuVar;
        this.c = i;
        this.d = i - (i >> 2);
    }

    @Override // defpackage.xhx
    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        i();
    }

    public final boolean b(boolean z, boolean z2, xhx xhxVar) {
        if (this.h) {
            clear();
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th = this.j;
        if (th != null) {
            this.h = true;
            clear();
            xhxVar.onError(th);
            this.b.dispose();
            return true;
        }
        if (!z2) {
            return false;
        }
        this.h = true;
        xhxVar.a();
        this.b.dispose();
        return true;
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.f.cancel();
        this.b.dispose();
        if (this.m || getAndIncrement() != 0) {
            return;
        }
        this.g.clear();
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.g.clear();
    }

    public abstract void d();

    public abstract void f();

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.i) {
            return;
        }
        if (this.k == 2) {
            i();
            return;
        }
        if (!this.g.offer(obj)) {
            this.f.cancel();
            this.j = new MissingBackpressureException("Queue is full?!");
            this.i = true;
        }
        i();
    }

    public abstract void h();

    public final void i() {
        if (getAndIncrement() != 0) {
            return;
        }
        this.b.a(this);
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.g.isEmpty();
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.i) {
            eo1.E(th);
            return;
        }
        this.j = th;
        this.i = true;
        i();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this.e, j);
            i();
        }
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        this.m = true;
        return 2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.m) {
            f();
        } else if (this.k == 1) {
            h();
        } else {
            d();
        }
    }
}
