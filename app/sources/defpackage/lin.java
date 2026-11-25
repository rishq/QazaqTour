package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lin implements mzn, cj9 {
    public final /* synthetic */ byte b;
    public cj9 c;
    public final Object d;

    public /* synthetic */ lin(Object obj, byte b) {
        this.b = b;
        this.d = obj;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        switch (this.b) {
            case 0:
                ((mzn) this.d).a();
                break;
            default:
                ((oe5) this.d).a();
                break;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        switch (this.b) {
            case 0:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((mzn) this.d).c(this);
                }
                break;
            default:
                this.c = cj9Var;
                ((oe5) this.d).c(this);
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
        switch (this.b) {
            case 0:
                ((mzn) this.d).g(obj);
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
        switch (this.b) {
            case 0:
                ((mzn) this.d).onError(th);
                break;
            default:
                ((oe5) this.d).onError(th);
                break;
        }
    }

    private final void b(Object obj) {
    }
}
