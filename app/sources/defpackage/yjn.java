package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class yjn extends qgn {
    public final qhn b;
    public final Iterable c;
    public final api d;

    public yjn(qhn qhnVar, Iterable iterable, api apiVar) {
        this.b = qhnVar;
        this.c = iterable;
        this.d = apiVar;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        try {
            Iterator it = this.c.iterator();
            cn1.d0(it, "The iterator returned by other is null");
            try {
                if (!it.hasNext()) {
                    v9a.complete(mznVar);
                } else {
                    this.b.b(new xjn(mznVar, it, this.d));
                }
            } catch (Throwable th) {
                hvo.K(th);
                v9a.error(th, mznVar);
            }
        } catch (Throwable th2) {
            hvo.K(th2);
            v9a.error(th2, mznVar);
        }
    }
}
