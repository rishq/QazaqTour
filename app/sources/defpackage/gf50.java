package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gf50 implements ServiceConnection {
    public final int b;
    public final /* synthetic */ m33 c;

    public gf50(m33 m33Var, int i) {
        this.c = m33Var;
        this.b = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m33 m33Var = this.c;
        if (iBinder == null) {
            m33Var.zzf(16);
            return;
        }
        synchronized (m33Var.zzh()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                m33Var.zzi((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof t6g)) ? new vq30(iBinder) : (t6g) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.c.zzb(0, null, this.b);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        m33 m33Var = this.c;
        synchronized (m33Var.zzh()) {
            m33Var.zzi(null);
        }
        m33 m33Var2 = this.c;
        int i = this.b;
        Handler handler = m33Var2.zzb;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
