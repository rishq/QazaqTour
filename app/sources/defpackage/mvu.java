package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mvu implements cj9, Runnable {
    public final Runnable b;
    public final pvu c;
    public Thread d;

    public mvu(Runnable runnable, pvu pvuVar) {
        this.b = runnable;
        this.c = pvuVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.d == Thread.currentThread()) {
            pvu pvuVar = this.c;
            if (pvuVar instanceof s1n) {
                s1n s1nVar = (s1n) pvuVar;
                if (s1nVar.c) {
                    return;
                }
                s1nVar.c = true;
                s1nVar.b.shutdown();
                return;
            }
        }
        this.c.dispose();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d = Thread.currentThread();
        try {
            this.b.run();
        } finally {
            dispose();
            this.d = null;
        }
    }
}
