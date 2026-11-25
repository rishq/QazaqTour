package defpackage;

import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h26 {
    public final e0a a;

    public h26() {
        TimeUnit.MINUTES.getClass();
        this.a = new e0a(mey.h);
    }

    public final void a() {
        Socket socket;
        e0a e0aVar = this.a;
        Iterator it = ((ConcurrentLinkedQueue) e0aVar.e).iterator();
        it.getClass();
        while (it.hasNext()) {
            q1s q1sVar = (q1s) it.next();
            q1sVar.getClass();
            synchronized (q1sVar) {
                if (q1sVar.p.isEmpty()) {
                    it.remove();
                    q1sVar.j = true;
                    socket = q1sVar.d;
                    socket.getClass();
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                ua20.e(socket);
            }
        }
        if (((ConcurrentLinkedQueue) e0aVar.e).isEmpty()) {
            ((ley) e0aVar.c).a();
        }
    }
}
