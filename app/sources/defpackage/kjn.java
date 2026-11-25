package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kjn implements mzn, cj9 {
    public final /* synthetic */ byte b = 0;
    public cj9 c;
    public boolean d;
    public final Object e;
    public Object f;

    public kjn(mzn mznVar, f84 f84Var) {
        this.e = mznVar;
        this.f = f84Var;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        byte b = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (!this.d) {
                    this.d = true;
                    Object obj2 = this.f;
                    this.f = null;
                    hnk hnkVar = (hnk) obj;
                    if (obj2 != null) {
                        hnkVar.onSuccess(obj2);
                    } else {
                        hnkVar.a();
                    }
                    break;
                }
                break;
            default:
                if (!this.d) {
                    this.d = true;
                    ((mzn) obj).a();
                }
                break;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((hnk) obj).c(this);
                }
                break;
            default:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((mzn) obj).c(this);
                }
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                this.c.dispose();
                break;
            default:
                this.c.dispose();
                break;
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        byte b = this.b;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                if (!this.d) {
                    if (this.f == null) {
                        this.f = obj;
                    } else {
                        this.d = true;
                        this.c.dispose();
                        ((hnk) obj2).onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    }
                    break;
                }
                break;
            default:
                mzn mznVar = (mzn) obj2;
                if (!this.d) {
                    mznVar.g(obj);
                    try {
                        if (((f84) this.f).test(obj)) {
                            this.d = true;
                            this.c.dispose();
                            mznVar.a();
                        }
                    } catch (Throwable th) {
                        hvo.K(th);
                        this.c.dispose();
                        onError(th);
                    }
                }
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                break;
        }
        return this.c.isDisposed();
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (!this.d) {
                    this.d = true;
                    ((hnk) obj).onError(th);
                } else {
                    eo1.E(th);
                }
                break;
            default:
                if (!this.d) {
                    this.d = true;
                    ((mzn) obj).onError(th);
                } else {
                    eo1.E(th);
                }
                break;
        }
    }

    public kjn(hnk hnkVar) {
        this.e = hnkVar;
    }
}
