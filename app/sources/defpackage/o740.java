package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o740 extends Thread {
    public final WeakReference b;
    public final long c;
    public final CountDownLatch d = new CountDownLatch(1);
    public boolean e = false;

    public o740(nw nwVar, long j) {
        this.b = new WeakReference(nwVar);
        this.c = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        nw nwVar;
        WeakReference weakReference = this.b;
        try {
            if (this.d.await(this.c, TimeUnit.MILLISECONDS) || (nwVar = (nw) weakReference.get()) == null) {
                return;
            }
            nwVar.c();
            this.e = true;
        } catch (InterruptedException unused) {
            nw nwVar2 = (nw) weakReference.get();
            if (nwVar2 != null) {
                nwVar2.c();
                this.e = true;
            }
        }
    }
}
