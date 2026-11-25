package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h8a implements Thread.UncaughtExceptionHandler {
    public final Thread.UncaughtExceptionHandler a;
    public final zbh b;
    public final xxg c;

    public h8a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, zbh zbhVar, xxg xxgVar) {
        this.a = uncaughtExceptionHandler;
        this.b = zbhVar;
        this.c = xxgVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        thread.getClass();
        th.getClass();
        try {
            this.b.g(th);
        } catch (Exception e) {
            ((zxg) this.c).c(qxg.d, e);
        } finally {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }
}
