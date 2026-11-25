package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cnk implements hfw, cj9, mzn {
    public final /* synthetic */ byte b;
    public cj9 c;
    public final Object d;

    public /* synthetic */ cnk(Object obj, byte b) {
        this.b = b;
        this.d = obj;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        ((mzn) this.d).a();
    }

    @Override // defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((hnk) obj).c(this);
                }
                break;
            default:
                this.c = cj9Var;
                ((mzn) obj).c(this);
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                this.c.dispose();
                this.c = jj9.DISPOSED;
                break;
            default:
                this.c.dispose();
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

    @Override // defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                this.c = jj9.DISPOSED;
                ((hnk) obj).onError(th);
                break;
            default:
                ((mzn) obj).onError(th);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        this.c = jj9.DISPOSED;
        ((hnk) this.d).onSuccess(obj);
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
    }
}
