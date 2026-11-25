package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sgd extends dix implements vid {
    public final pgd j;
    public long k;

    public sgd(pgd pgdVar) {
        super(false);
        this.j = pgdVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        long j = this.k;
        if (j != 0) {
            this.k = 0L;
            d(j);
        }
        pgd pgdVar = this.j;
        pgdVar.l = false;
        pgdVar.b();
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.k++;
        this.j.d(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        long j = this.k;
        if (j != 0) {
            this.k = 0L;
            d(j);
        }
        this.j.c(th);
    }
}
