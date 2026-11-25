package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q6t extends t6t {
    public final /* synthetic */ usk a;
    public final /* synthetic */ cs3 b;

    public q6t(usk uskVar, cs3 cs3Var) {
        this.a = uskVar;
        this.b = cs3Var;
    }

    @Override // defpackage.t6t
    public final long contentLength() {
        return this.b.d();
    }

    @Override // defpackage.t6t
    public final usk contentType() {
        return this.a;
    }

    @Override // defpackage.t6t
    public final void writeTo(xm3 xm3Var) {
        xm3Var.F(this.b);
    }
}
