package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wiq {
    public final viq a;
    public final v2b b;
    public short c;
    public Object d;
    public final Looper e;
    public boolean f;

    public wiq(v2b v2bVar, viq viqVar, avy avyVar, int i, Looper looper) {
        this.b = v2bVar;
        this.a = viqVar;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        ln1.F(!this.f);
        this.f = true;
        v2b v2bVar = this.b;
        if (!v2bVar.H && v2bVar.j.getThread().isAlive()) {
            v2bVar.h.c(14, this).b();
        } else {
            sm30.I("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
