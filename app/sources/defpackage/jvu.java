package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jvu extends k2 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        this.c = Thread.currentThread();
        try {
            this.b.run();
            this.c = null;
        } catch (Throwable th) {
            this.c = null;
            lazySet(k2.d);
            eo1.E(th);
        }
    }
}
