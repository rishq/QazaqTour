package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xg30 extends jm30 {
    public final /* synthetic */ IBinder c;
    public final /* synthetic */ csv d;

    public xg30(csv csvVar, IBinder iBinder) {
        this.d = csvVar;
        this.c = iBinder;
    }

    @Override // defpackage.jm30
    public final void b() {
        em30 xl30Var;
        ah30 ah30Var = (ah30) this.d.c;
        ah30Var.i.getClass();
        int i = bm30.c;
        IBinder iBinder = this.c;
        if (iBinder == null) {
            xl30Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
            xl30Var = iInterfaceQueryLocalInterface instanceof em30 ? (em30) iInterfaceQueryLocalInterface : new xl30(iBinder);
        }
        ah30Var.n = xl30Var;
        hm30 hm30Var = ah30Var.b;
        hm30Var.a("linkToDeath", new Object[0]);
        try {
            ((xl30) ah30Var.n).b.linkToDeath(ah30Var.k, 0);
        } catch (RemoteException e) {
            Object[] objArr = new Object[0];
            hm30Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", hm30.b(hm30Var.a, "linkToDeath failed", objArr), e);
            }
        }
        ah30Var.g = false;
        Iterator it = ah30Var.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ah30Var.d.clear();
    }
}
