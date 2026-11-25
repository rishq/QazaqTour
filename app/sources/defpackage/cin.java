package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cin extends b83 implements mzn {
    public final mzn b;
    public final x3e d;
    public cj9 f;
    public volatile boolean g;
    public final c92 c = new c92();
    public final al5 e = new al5();

    public cin(mzn mznVar, x3e x3eVar) {
        this.b = mznVar;
        this.d = x3eVar;
        lazySet(1);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        if (decrementAndGet() == 0) {
            c92 c92Var = this.c;
            c92Var.getClass();
            Throwable thB = jza.b(c92Var);
            mzn mznVar = this.b;
            if (thB != null) {
                mznVar.onError(thB);
            } else {
                mznVar.a();
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.f, cj9Var)) {
            this.f = cj9Var;
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.g = true;
        this.f.dispose();
        this.e.dispose();
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        try {
            Object objApply = this.d.apply(obj);
            cn1.d0(objApply, "The mapper returned a null CompletableSource");
            xd5 xd5Var = (xd5) objApply;
            getAndIncrement();
            bin binVar = new bin(this, (byte) 0);
            if (this.g || !this.e.a(binVar)) {
                return;
            }
            xd5Var.i(binVar);
        } catch (Throwable th) {
            hvo.K(th);
            this.f.dispose();
            onError(th);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.f.isDisposed();
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        c92 c92Var = this.c;
        c92Var.getClass();
        if (!jza.a(c92Var, th)) {
            eo1.E(th);
            return;
        }
        dispose();
        if (getAndSet(0) > 0) {
            this.b.onError(jza.b(c92Var));
        }
    }

    @Override // defpackage.rcw
    public final Object poll() {
        return null;
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        return 2;
    }

    @Override // defpackage.rcw
    public final void clear() {
    }
}
