package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y5e implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ScheduledFuture c;

    public /* synthetic */ y5e(ScheduledFuture scheduledFuture, byte b) {
        this.b = b;
        this.c = scheduledFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ScheduledFuture scheduledFuture = this.c;
        switch (b) {
            case 0:
                scheduledFuture.cancel(true);
                break;
            default:
                scheduledFuture.cancel(true);
                break;
        }
    }
}
