package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rl40 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Thread.UncaughtExceptionHandler b;
    public final /* synthetic */ vl40 c;

    public /* synthetic */ rl40(vl40 vl40Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, byte b) {
        this.a = b;
        this.b = uncaughtExceptionHandler;
        this.c = vl40Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        byte b = this.a;
        vl40 vl40Var = this.c;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        switch (b) {
            case 0:
                try {
                    try {
                        vl40Var.k(th);
                    } catch (Throwable unused) {
                        zvz.T("AdMob exception reporter failed reporting the exception.");
                    }
                    if (uncaughtExceptionHandler != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
                break;
            default:
                try {
                    try {
                        vl40Var.k(th);
                    } finally {
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread, th);
                        }
                    }
                } catch (Throwable unused2) {
                    zvz.T("AdMob exception reporter failed reporting the exception.");
                }
                if (uncaughtExceptionHandler != null) {
                    return;
                } else {
                    return;
                }
        }
    }
}
