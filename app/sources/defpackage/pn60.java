package defpackage;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pn60 extends mf50 {
    public final /* synthetic */ byte c = 1;
    public final /* synthetic */ Object d;

    public pn60(mx60 mx60Var) {
        Objects.requireNonNull(mx60Var);
        this.d = mx60Var;
    }

    @Override // defpackage.mf50
    public final void b() {
        switch (this.c) {
            case 0:
                mx60 mx60Var = (mx60) this.d;
                synchronized (mx60Var.f) {
                    try {
                        if (mx60Var.k.get() > 0 && mx60Var.k.decrementAndGet() > 0) {
                            mx60Var.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        if (mx60Var.m != null) {
                            mx60Var.b.d("Unbind from service.", new Object[0]);
                            mx60Var.a.unbindService(mx60Var.l);
                            mx60Var.g = false;
                            mx60Var.m = null;
                            mx60Var.l = null;
                        }
                        HashSet hashSet = mx60Var.e;
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            ((hey) it.next()).c(new RemoteException(String.valueOf(mx60Var.c).concat(" : Binder has died.")));
                        }
                        hashSet.clear();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                mx60 mx60Var2 = (mx60) ((csv) this.d).c;
                mx60Var2.b.d("unlinkToDeath", new Object[0]);
                ((a6g) mx60Var2.m).b.unlinkToDeath(mx60Var2.j, 0);
                mx60Var2.m = null;
                mx60Var2.g = false;
                return;
        }
    }

    public pn60(csv csvVar) {
        this.d = csvVar;
    }
}
