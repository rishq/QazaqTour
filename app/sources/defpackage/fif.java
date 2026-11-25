package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fif implements Runnable, cj9 {
    public final Handler b;
    public final Runnable c;
    public volatile boolean d;

    public fif(Handler handler, Runnable runnable) {
        this.b = handler;
        this.c = runnable;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.b.removeCallbacks(this);
        this.d = true;
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.c.run();
        } catch (Throwable th) {
            eo1.E(th);
        }
    }
}
