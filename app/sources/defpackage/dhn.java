package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dhn extends AtomicInteger implements mzn, cj9 {
    public final zmv b;
    public final c66 c;
    public final chn d;
    public final int e;
    public rcw f;
    public cj9 g;
    public volatile boolean h;
    public volatile boolean i;
    public volatile boolean j;
    public int k;

    public dhn(zmv zmvVar, int i) {
        c66 c66Var = cn1.c;
        this.b = zmvVar;
        this.c = c66Var;
        this.e = i;
        this.d = new chn(zmvVar, this);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.j) {
            return;
        }
        this.j = true;
        b();
    }

    public final void b() {
        if (getAndIncrement() != 0) {
            return;
        }
        while (!this.i) {
            if (!this.h) {
                boolean z = this.j;
                try {
                    Object objPoll = this.f.poll();
                    boolean z2 = objPoll == null;
                    if (z && z2) {
                        this.i = true;
                        this.b.a();
                        return;
                    }
                    if (!z2) {
                        try {
                            this.c.getClass();
                            cn1.d0(objPoll, "The mapper returned a null ObservableSource");
                            njn njnVar = (njn) objPoll;
                            this.h = true;
                            njnVar.b(this.d);
                        } catch (Throwable th) {
                            hvo.K(th);
                            dispose();
                            this.f.clear();
                            this.b.onError(th);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    dispose();
                    this.f.clear();
                    this.b.onError(th2);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        this.f.clear();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.g, cj9Var)) {
            this.g = cj9Var;
            if (cj9Var instanceof ztr) {
                ztr ztrVar = (ztr) cj9Var;
                int iRequestFusion = ztrVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.k = iRequestFusion;
                    this.f = ztrVar;
                    this.j = true;
                    this.b.c(this);
                    b();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.k = iRequestFusion;
                    this.f = ztrVar;
                    this.b.c(this);
                    return;
                }
            }
            this.f = new tzw(this.e);
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.i = true;
        chn chnVar = this.d;
        chnVar.getClass();
        jj9.dispose(chnVar);
        this.g.dispose();
        if (getAndIncrement() == 0) {
            this.f.clear();
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        if (this.j) {
            return;
        }
        if (this.k == 0) {
            this.f.offer(obj);
        }
        b();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.i;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.j) {
            eo1.E(th);
            return;
        }
        this.j = true;
        dispose();
        this.b.onError(th);
    }
}
