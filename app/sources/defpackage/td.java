package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class td implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ td(Runnable runnable, byte b) {
        this.b = b;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Runnable runnable = this.c;
        switch (b) {
            case 0:
                Process.setThreadPriority(10);
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
