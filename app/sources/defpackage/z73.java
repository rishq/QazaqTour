package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class z73 implements mzn, ztr {
    public final mzn b;
    public cj9 c;
    public ztr d;
    public boolean e;
    public int f;

    public z73(mzn mznVar) {
        this.b = mznVar;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.a();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.c, cj9Var)) {
            this.c = cj9Var;
            if (cj9Var instanceof ztr) {
                this.d = (ztr) cj9Var;
            }
            this.b.c(this);
        }
    }

    @Override // defpackage.rcw
    public final void clear() {
        this.d.clear();
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c.dispose();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // defpackage.rcw
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        if (this.e) {
            eo1.E(th);
        } else {
            this.e = true;
            this.b.onError(th);
        }
    }

    @Override // defpackage.hur
    public int requestFusion(int i) {
        ztr ztrVar = this.d;
        if (ztrVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = ztrVar.requestFusion(i);
        if (iRequestFusion == 0) {
            return iRequestFusion;
        }
        this.f = iRequestFusion;
        return iRequestFusion;
    }
}
