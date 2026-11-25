package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vjn extends qgn {
    public final qvu b;
    public final long c;
    public final TimeUnit d;

    public vjn(long j, TimeUnit timeUnit, qvu qvuVar) {
        this.c = j;
        this.d = timeUnit;
        this.b = qvuVar;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        ujn ujnVar = new ujn(mznVar);
        mznVar.c(ujnVar);
        jj9.trySet(ujnVar, this.b.d(ujnVar, this.c, this.d));
    }
}
