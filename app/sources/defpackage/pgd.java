package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class pgd extends AtomicInteger implements vid, bix {
    public final x3e c;
    public bix f;
    public int g;
    public rcw h;
    public volatile boolean i;
    public volatile boolean j;
    public volatile boolean l;
    public int m;
    public final byte d = 2;
    public final int e = 2;
    public final sgd b = new sgd(this);
    public final c92 k = new c92();

    public pgd(x3e x3eVar) {
        this.c = x3eVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.i = true;
        b();
    }

    public abstract void b();

    public abstract void c(Throwable th);

    public abstract void d(Object obj);

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.f, bixVar)) {
            this.f = bixVar;
            if (bixVar instanceof iur) {
                iur iurVar = (iur) bixVar;
                int iRequestFusion = iurVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.m = iRequestFusion;
                    this.h = iurVar;
                    this.i = true;
                    f();
                    b();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.m = iRequestFusion;
                    this.h = iurVar;
                    f();
                    bixVar.request(this.d);
                    return;
                }
            }
            this.h = new szw(this.d);
            f();
            bixVar.request(this.d);
        }
    }

    public abstract void f();

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.m == 2 || this.h.offer(obj)) {
            b();
        } else {
            this.f.cancel();
            onError(new IllegalStateException("Queue full?!"));
        }
    }
}
