package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class igd extends n2 {
    public final long d;
    public final long e;
    public final qvu f;
    public final Callable g;

    public igd(egd egdVar, long j, long j2, qvu qvuVar, Callable callable) {
        super(egdVar);
        this.d = j;
        this.e = j2;
        this.f = qvuVar;
        this.g = callable;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        long j = this.e;
        long j2 = this.d;
        qvu qvuVar = this.f;
        Callable callable = this.g;
        egd egdVar = this.c;
        if (j2 == j) {
            egdVar.o(new ggd(new anv(xhxVar), callable, j2, qvuVar));
            return;
        }
        pvu pvuVarB = qvuVar.b();
        long j3 = this.d;
        long j4 = this.e;
        if (j3 == j4) {
            egdVar.o(new fgd(new anv(xhxVar), callable, j3, pvuVarB));
        } else {
            egdVar.o(new hgd(new anv(xhxVar), callable, j3, j4, pvuVarB));
        }
    }
}
