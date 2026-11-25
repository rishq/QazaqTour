package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rhd extends n2 {
    public final x3e d;
    public final int e;
    public final int f;

    public rhd(egd egdVar, x3e x3eVar, int i, int i2) {
        super(egdVar);
        this.d = x3eVar;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        egd egdVar = this.c;
        x3e x3eVar = this.d;
        if (al6.W0(egdVar, xhxVar, x3eVar)) {
            return;
        }
        egdVar.o(new qhd(xhxVar, x3eVar, this.e, this.f));
    }
}
