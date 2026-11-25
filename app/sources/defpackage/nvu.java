package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nvu implements cj9, Runnable {
    public final ggd b;
    public final pvu c;
    public volatile boolean d;

    public nvu(ggd ggdVar, pvu pvuVar) {
        this.b = ggdVar;
        this.c = pvuVar;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.d = true;
        this.c.dispose();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d) {
            return;
        }
        try {
            this.b.run();
        } catch (Throwable th) {
            hvo.K(th);
            this.c.dispose();
            throw jza.d(th);
        }
    }
}
