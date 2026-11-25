package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eid extends did {
    public final xo5 n;
    public long o;

    public eid(xo5 xo5Var, pvu pvuVar, int i) {
        super(pvuVar, i);
        this.n = xo5Var;
    }

    @Override // defpackage.did
    public final void d() {
        xo5 xo5Var = this.n;
        rcw rcwVar = this.g;
        long j = this.l;
        long j2 = this.o;
        int iAddAndGet = 1;
        while (true) {
            long j3 = this.e.get();
            while (j != j3) {
                boolean z = this.i;
                try {
                    Object objPoll = rcwVar.poll();
                    boolean z2 = objPoll == null;
                    if (b(z, z2, xo5Var)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    if (xo5Var.l(objPoll)) {
                        j++;
                    }
                    j2++;
                    if (j2 == this.d) {
                        this.f.request(j2);
                        j2 = 0;
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    this.h = true;
                    this.f.cancel();
                    rcwVar.clear();
                    xo5Var.onError(th);
                    this.b.dispose();
                    return;
                }
            }
            if (j == j3 && b(this.i, rcwVar.isEmpty(), xo5Var)) {
                return;
            }
            int i = get();
            if (iAddAndGet == i) {
                this.l = j;
                this.o = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i;
            }
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.f, bixVar)) {
            this.f = bixVar;
            if (bixVar instanceof iur) {
                iur iurVar = (iur) bixVar;
                int iRequestFusion = iurVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.k = (byte) 1;
                    this.g = iurVar;
                    this.i = true;
                    this.n.e(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.k = (byte) 2;
                    this.g = iurVar;
                    this.n.e(this);
                    bixVar.request(this.c);
                    return;
                }
            }
            this.g = new szw(this.c);
            this.n.e(this);
            bixVar.request(this.c);
        }
    }

    @Override // defpackage.did
    public final void f() {
        int iAddAndGet = 1;
        while (!this.h) {
            boolean z = this.i;
            this.n.g(null);
            if (z) {
                this.h = true;
                Throwable th = this.j;
                xo5 xo5Var = this.n;
                if (th != null) {
                    xo5Var.onError(th);
                } else {
                    xo5Var.a();
                }
                this.b.dispose();
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // defpackage.did
    public final void h() {
        xo5 xo5Var = this.n;
        rcw rcwVar = this.g;
        long j = this.l;
        int iAddAndGet = 1;
        while (true) {
            long j2 = this.e.get();
            while (j != j2) {
                try {
                    Object objPoll = rcwVar.poll();
                    if (this.h) {
                        return;
                    }
                    if (objPoll == null) {
                        this.h = true;
                        xo5Var.a();
                        this.b.dispose();
                        return;
                    } else if (xo5Var.l(objPoll)) {
                        j++;
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    this.h = true;
                    this.f.cancel();
                    xo5Var.onError(th);
                    this.b.dispose();
                    return;
                }
            }
            if (this.h) {
                return;
            }
            if (rcwVar.isEmpty()) {
                this.h = true;
                xo5Var.a();
                this.b.dispose();
                return;
            } else {
                int i = get();
                if (iAddAndGet == i) {
                    this.l = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        Object objPoll = this.g.poll();
        if (objPoll != null && this.k != 1) {
            long j = this.o + 1;
            if (j == this.d) {
                this.o = 0L;
                this.f.request(j);
                return objPoll;
            }
            this.o = j;
        }
        return objPoll;
    }
}
