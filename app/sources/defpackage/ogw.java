package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ogw extends gt8 implements hfw {
    public cj9 d;

    @Override // defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.validate(this.d, cj9Var)) {
            this.d = cj9Var;
            this.b.e(this);
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        set(4);
        this.c = null;
        this.d.dispose();
    }

    @Override // defpackage.hfw
    public final void onError(Throwable th) {
        this.b.onError(th);
    }
}
