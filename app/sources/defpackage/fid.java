package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fid extends did {
    public final xhx n;

    public fid(xhx xhxVar, pvu pvuVar, int i) {
        super(pvuVar, i);
        this.n = xhxVar;
    }

    @Override // defpackage.did
    public final void d() {
        xhx xhxVar = this.n;
        rcw rcwVar = this.g;
        long j = this.l;
        int iAddAndGet = 1;
        while (true) {
            long jAddAndGet = this.e.get();
            while (j != jAddAndGet) {
                boolean z = this.i;
                try {
                    Object objPoll = rcwVar.poll();
                    boolean z2 = objPoll == null;
                    if (b(z, z2, xhxVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    xhxVar.g(objPoll);
                    j++;
                    if (j == this.d) {
                        if (jAddAndGet != Long.MAX_VALUE) {
                            jAddAndGet = this.e.addAndGet(-j);
                        }
                        this.f.request(j);
                        j = 0;
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    this.h = true;
                    this.f.cancel();
                    rcwVar.clear();
                    xhxVar.onError(th);
                    this.b.dispose();
                    return;
                }
            }
            if (j == jAddAndGet && b(this.i, rcwVar.isEmpty(), xhxVar)) {
                return;
            }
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
                xhx xhxVar = this.n;
                if (th != null) {
                    xhxVar.onError(th);
                } else {
                    xhxVar.a();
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
        xhx xhxVar = this.n;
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
                        xhxVar.a();
                        this.b.dispose();
                        return;
                    }
                    xhxVar.g(objPoll);
                    j++;
                } catch (Throwable th) {
                    hvo.K(th);
                    this.h = true;
                    this.f.cancel();
                    xhxVar.onError(th);
                    this.b.dispose();
                    return;
                }
            }
            if (this.h) {
                return;
            }
            if (rcwVar.isEmpty()) {
                this.h = true;
                xhxVar.a();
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
            long j = this.l + 1;
            if (j == this.d) {
                this.l = 0L;
                this.f.request(j);
                return objPoll;
            }
            this.l = j;
        }
        return objPoll;
    }
}
