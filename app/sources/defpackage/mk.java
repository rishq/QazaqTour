package defpackage;

import android.os.Looper;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mk extends bl20 {
    public final tx7 c;
    public final wgw d;

    public mk(tx7 tx7Var, wgw wgwVar) {
        this.c = tx7Var;
        this.d = wgwVar;
    }

    @Override // defpackage.bl20
    public final void A6() {
        qct qctVar = (qct) ((tx7) ((nk) ml6.D(nk.class, this.c))).e.get();
        qctVar.getClass();
        if (gfj.b == null) {
            gfj.b = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != gfj.b) {
            k530.f("Must be called on the Main thread.");
            return;
        }
        Iterator it = qctVar.a.iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
    }
}
