package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fw7 implements ServiceConnection {
    public Context b;

    public void a(ComponentName componentName, ew7 ew7Var) {
        ew7 ew7Var2;
        componentName.getClass();
        try {
            ((k6g) ew7Var.a).C2();
        } catch (RemoteException unused) {
        }
        vv7.c = ew7Var;
        ReentrantLock reentrantLock = vv7.e;
        reentrantLock.lock();
        if (vv7.d == null && (ew7Var2 = vv7.c) != null) {
            vv7.d = ew7Var2.c(null);
        }
        reentrantLock.unlock();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m6g m6gVar;
        if (this.b == null) {
            k530.f("Custom Tabs Service connected before an applicationcontext has been provided.");
            return;
        }
        int i = l6g.b;
        if (iBinder == null) {
            m6gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(m6g.t0);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof m6g)) {
                k6g k6gVar = new k6g();
                k6gVar.b = iBinder;
                m6gVar = k6gVar;
            } else {
                m6gVar = (m6g) iInterfaceQueryLocalInterface;
            }
        }
        a(componentName, new ew7(m6gVar, componentName));
    }
}
