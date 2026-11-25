package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mgd extends dix implements vid {
    public final xhx j;
    public final ipr[] k;
    public final AtomicInteger l;
    public int m;
    public long n;

    public mgd(ipr[] iprVarArr, xhx xhxVar) {
        super(false);
        this.j = xhxVar;
        this.k = iprVarArr;
        this.l = new AtomicInteger();
    }

    @Override // defpackage.xhx
    public final void a() {
        AtomicInteger atomicInteger = this.l;
        if (atomicInteger.getAndIncrement() == 0) {
            ipr[] iprVarArr = this.k;
            int length = iprVarArr.length;
            int i = this.m;
            do {
                xhx xhxVar = this.j;
                if (i == length) {
                    xhxVar.a();
                    return;
                }
                ipr iprVar = iprVarArr[i];
                if (iprVar == null) {
                    xhxVar.onError(new NullPointerException("A Publisher entry is null"));
                    return;
                }
                long j = this.n;
                if (j != 0) {
                    this.n = 0L;
                    d(j);
                }
                iprVar.b(this);
                i++;
                this.m = i;
            } while (atomicInteger.decrementAndGet() != 0);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        this.n++;
        this.j.g(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        this.j.onError(th);
    }
}
