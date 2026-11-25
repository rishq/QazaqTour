package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qjn extends z4 {
    public final x3e c;
    public final int d;

    public qjn(qgn qgnVar, x3e x3eVar, int i) {
        super(qgnVar);
        this.c = x3eVar;
        this.d = i;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        njn njnVar = this.b;
        x3e x3eVar = this.c;
        if (e78.W(njnVar, mznVar, x3eVar)) {
            return;
        }
        njnVar.b(new pjn(mznVar, x3eVar, this.d));
    }
}
