package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l660 extends u460 implements Runnable {
    public final Runnable i;

    public l660(Runnable runnable) {
        runnable.getClass();
        this.i = runnable;
    }

    @Override // defpackage.x460
    public final String b() {
        return d6e.B("task=[", this.i.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.i.run();
        } catch (Throwable th) {
            e(th);
            throw th;
        }
    }
}
