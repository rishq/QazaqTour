package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tgw extends AtomicInteger implements cj9 {
    public final hfw b;
    public final x3e c;
    public final xgn[] d;
    public final Object[] e;

    public tgw(hfw hfwVar, int i, x3e x3eVar) {
        super(i);
        this.b = hfwVar;
        this.c = x3eVar;
        xgn[] xgnVarArr = new xgn[i];
        for (int i2 = 0; i2 < i; i2++) {
            xgnVarArr[i2] = new xgn(this, i2, (byte) 1);
        }
        this.d = xgnVarArr;
        this.e = new Object[i];
    }

    public final void a(Throwable th, int i) {
        if (getAndSet(0) <= 0) {
            eo1.E(th);
            return;
        }
        xgn[] xgnVarArr = this.d;
        int length = xgnVarArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            xgn xgnVar = xgnVarArr[i2];
            xgnVar.getClass();
            jj9.dispose(xgnVar);
        }
        while (true) {
            i++;
            if (i >= length) {
                this.b.onError(th);
                return;
            } else {
                xgn xgnVar2 = xgnVarArr[i];
                xgnVar2.getClass();
                jj9.dispose(xgnVar2);
            }
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (getAndSet(0) > 0) {
            for (xgn xgnVar : this.d) {
                xgnVar.getClass();
                jj9.dispose(xgnVar);
            }
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() <= 0;
    }
}
