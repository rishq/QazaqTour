package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gid extends n2 {
    public final qvu d;
    public final int e;

    public gid(egd egdVar, qvu qvuVar, int i) {
        super(egdVar);
        this.d = qvuVar;
        this.e = i;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        pvu pvuVarB = this.d.b();
        boolean z = xhxVar instanceof xo5;
        int i = this.e;
        egd egdVar = this.c;
        if (z) {
            egdVar.o(new eid((xo5) xhxVar, pvuVarB, i));
        } else {
            egdVar.o(new fid(xhxVar, pvuVarB, i));
        }
    }
}
