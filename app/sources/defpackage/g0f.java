package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g0f extends Thread {
    public final /* synthetic */ byte b = 0;

    public /* synthetic */ g0f(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                Process.setThreadPriority(9);
                super.run();
                break;
            default:
                Process.setThreadPriority(10);
                super.run();
                break;
        }
    }

    public /* synthetic */ g0f(Runnable runnable, String str) {
        super(runnable, str);
    }
}
