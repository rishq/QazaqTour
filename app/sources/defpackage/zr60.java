package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zr60 extends mf50 {
    public final /* synthetic */ IBinder c;
    public final /* synthetic */ csv d;

    public zr60(csv csvVar, IBinder iBinder) {
        this.c = iBinder;
        this.d = csvVar;
    }

    @Override // defpackage.mf50
    public final void b() {
        c6g a6gVar;
        int i = b6g.c;
        IBinder iBinder = this.c;
        if (iBinder == null) {
            a6gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.agesignals.protocol.IAgeSignalsService");
            a6gVar = iInterfaceQueryLocalInterface instanceof c6g ? (c6g) iInterfaceQueryLocalInterface : new a6g(iBinder);
        }
        mx60 mx60Var = (mx60) this.d.c;
        mx60Var.m = a6gVar;
        ArrayList arrayList = mx60Var.d;
        x860 x860Var = mx60Var.b;
        x860Var.d("linkToDeath", new Object[0]);
        try {
            ((a6g) mx60Var.m).b.linkToDeath(mx60Var.j, 0);
        } catch (RemoteException e) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", x860.f(x860Var.c, "linkToDeath failed", objArr), e);
            }
        }
        mx60Var.g = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        arrayList.clear();
    }
}
