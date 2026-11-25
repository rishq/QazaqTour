package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mm30 implements IBinder.DeathRecipient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mm30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ah30 ah30Var = (ah30) obj;
                ah30Var.b.a("reportBinderDeath", new Object[0]);
                if (ah30Var.j.get() != null) {
                    rbc.f();
                    return;
                }
                ah30Var.b.a("%s : Binder has died.", ah30Var.c);
                Iterator it = ah30Var.d.iterator();
                while (it.hasNext()) {
                    ((jm30) it.next()).a(new RemoteException(String.valueOf(ah30Var.c).concat(" : Binder has died.")));
                }
                ah30Var.d.clear();
                synchronized (ah30Var.f) {
                    ah30Var.c();
                    break;
                }
                return;
            case 1:
                mx60 mx60Var = (mx60) obj;
                x860 x860Var = mx60Var.b;
                x860Var.d("reportBinderDeath", new Object[0]);
                if (mx60Var.i.get() != null) {
                    rbc.f();
                    return;
                }
                x860Var.d("%s : Binder has died.", mx60Var.c);
                ArrayList arrayList = mx60Var.d;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((mf50) it2.next()).a(new RemoteException(String.valueOf(mx60Var.c).concat(" : Binder has died.")));
                }
                arrayList.clear();
                synchronized (mx60Var.f) {
                    HashSet hashSet = mx60Var.e;
                    Iterator it3 = hashSet.iterator();
                    while (it3.hasNext()) {
                        ((hey) it3.next()).c(new RemoteException(String.valueOf(mx60Var.c).concat(" : Binder has died.")));
                    }
                    hashSet.clear();
                    break;
                }
                return;
            default:
                cf7 cf7Var = (cf7) obj;
                ((x860) cf7Var.e).d("%s : Binder has died.", "OverlayDisplayService");
                synchronized (((ArrayList) cf7Var.f)) {
                    ((ArrayList) cf7Var.f).clear();
                    break;
                }
                return;
        }
    }
}
