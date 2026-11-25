package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y73 implements xo5, iur {
    public final xo5 b;
    public bix c;
    public iur d;
    public boolean e;
    public int f;

    public y73(xo5 xo5Var) {
        this.b = xo5Var;
    }

    @Override // defpackage.xhx
    public void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.a();
    }

    public final void b(Throwable th) {
        hvo.K(th);
        this.c.cancel();
        onError(th);
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.c.cancel();
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.d.clear();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            if (bixVar instanceof iur) {
                this.d = (iur) bixVar;
            }
            this.b.e(this);
        }
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // defpackage.rcw
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.xhx
    public void onError(Throwable th) {
        if (this.e) {
            eo1.E(th);
        } else {
            this.e = true;
            this.b.onError(th);
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        this.c.request(j);
    }

    @Override // defpackage.hur
    public int requestFusion(int i) {
        iur iurVar = this.d;
        if (iurVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = iurVar.requestFusion(i);
        if (iRequestFusion == 0) {
            return iRequestFusion;
        }
        this.f = iRequestFusion;
        return iRequestFusion;
    }
}
