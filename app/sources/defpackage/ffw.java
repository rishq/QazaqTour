package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ffw extends AtomicReference implements hfw, cj9, Runnable {
    public final hfw b;
    public final qvu c;
    public Object d;
    public Throwable e;

    public ffw(hfw hfwVar, qvu qvuVar) {
        this.b = hfwVar;
        this.c = qvuVar;
    }

    @Override // defpackage.hfw
    public final void c(cj9 cj9Var) {
        if (jj9.setOnce(this, cj9Var)) {
            this.b.c(this);
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        jj9.dispose(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return jj9.isDisposed((cj9) get());
    }

    @Override // defpackage.hfw
    public final void onError(Throwable th) {
        this.e = th;
        jj9.replace(this, this.c.c(this));
    }

    @Override // defpackage.hfw
    public final void onSuccess(Object obj) {
        this.d = obj;
        jj9.replace(this, this.c.c(this));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.e;
        hfw hfwVar = this.b;
        if (th != null) {
            hfwVar.onError(th);
        } else {
            hfwVar.onSuccess(this.d);
        }
    }
}
