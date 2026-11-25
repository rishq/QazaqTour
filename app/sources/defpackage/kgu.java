package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kgu implements Runnable {
    public final /* synthetic */ byte b;
    public final Runnable c;

    public /* synthetic */ kgu(Runnable runnable, byte b) {
        this.b = b;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Runnable runnable = this.c;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception e) {
                    ut3.n0("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            case 1:
                runnable.run();
                break;
            default:
                Process.setThreadPriority(0);
                runnable.run();
                break;
        }
    }

    public String toString() {
        switch (this.b) {
            case 1:
                return this.c.toString();
            default:
                return super.toString();
        }
    }
}
