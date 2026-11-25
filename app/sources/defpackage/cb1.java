package defpackage;

import android.os.Handler;
import android.os.Looper;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cb1 implements z8i, f8i {
    public final l8i b;
    public final Looper c;
    public final Thread d;
    public volatile obr e;

    public cb1(l8i l8iVar) {
        l8iVar.getClass();
        this.b = l8iVar;
        Looper mainLooper = Looper.getMainLooper();
        this.c = mainLooper;
        Thread thread = mainLooper.getThread();
        thread.getClass();
        this.d = thread;
    }

    @Override // defpackage.z8i
    public final void a(obr obrVar) throws JSONException {
        this.e = obrVar;
        a7 a7Var = new a7(this, (byte) 6);
        if (Thread.currentThread() != this.d) {
            new Handler(this.c).post(a7Var);
        } else {
            a7Var.run();
        }
    }

    @Override // defpackage.z8i
    public final lbr b() {
        return this.b.getLifecycle().b().isAtLeast(k7i.STARTED) ? lbr.FOREGROUND : lbr.BACKGROUND;
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        obr obrVar;
        int i = bb1.a[j7iVar.ordinal()];
        if (i != 1) {
            if (i == 2 && (obrVar = this.e) != null) {
                obrVar.c();
                return;
            }
            return;
        }
        obr obrVar2 = this.e;
        if (obrVar2 != null) {
            obrVar2.b();
        }
    }
}
