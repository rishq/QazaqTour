package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzaf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tx60 implements ServiceConnection {
    public final HashMap b = new HashMap();
    public byte c = 2;
    public boolean d;
    public IBinder e;
    public final rv60 f;
    public ComponentName g;
    public final /* synthetic */ i070 h;

    public tx60(i070 i070Var, rv60 rv60Var) {
        this.h = i070Var;
        this.f = rv60Var;
    }

    public final ConnectionResult a(String str, Executor executor) {
        rv60 rv60Var = this.f;
        i070 i070Var = this.h;
        try {
            Intent intentA = xv30.a(i070Var.e(), rv60Var);
            this.c = (byte) 3;
            StrictMode.VmPolicy vmPolicyA = e350.a();
            try {
                boolean zD = i070Var.g().d(i070Var.e(), str, intentA, this, 4225, executor);
                this.d = zD;
                if (zD) {
                    i070Var.f().sendMessageDelayed(i070Var.f().obtainMessage(1, rv60Var), i070Var.h());
                    return ConnectionResult.g;
                }
                this.c = (byte) 2;
                try {
                    i070Var.g().c(i070Var.e(), this);
                } catch (IllegalArgumentException unused) {
                }
                return new ConnectionResult(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicyA);
            }
        } catch (zzaf e) {
            return e.b;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        i070 i070Var = this.h;
        synchronized (i070Var.d()) {
            try {
                i070Var.f().removeMessages(1, this.f);
                this.e = iBinder;
                this.g = componentName;
                Iterator it = this.b.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.c = (byte) 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        i070 i070Var = this.h;
        synchronized (i070Var.d()) {
            try {
                i070Var.f().removeMessages(1, this.f);
                this.e = null;
                this.g = componentName;
                Iterator it = this.b.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.c = (byte) 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
