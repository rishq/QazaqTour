package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h740 extends ap30 {
    public final /* synthetic */ m33 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h740(m33 m33Var, Looper looper) {
        super(looper, (byte) 2);
        this.b = m33Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        dq30 dq30Var;
        m33 m33Var = this.b;
        int i = m33Var.zzd.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (dq30Var = (dq30) message.obj) != null) {
                synchronized (dq30Var) {
                    dq30Var.a = null;
                }
                m33 m33Var2 = dq30Var.c;
                synchronized (m33Var2.zzj()) {
                    m33Var2.zzj().remove(dq30Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || ((i3 == 4 && !m33Var.enableLocalFallback()) || message.what == 5)) && !m33Var.isConnecting()) {
            dq30 dq30Var2 = (dq30) message.obj;
            if (dq30Var2 != null) {
                synchronized (dq30Var2) {
                    dq30Var2.a = null;
                }
                m33 m33Var3 = dq30Var2.c;
                synchronized (m33Var3.zzj()) {
                    m33Var3.zzj().remove(dq30Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            m33Var.zzn(new ConnectionResult(message.arg2, null, null));
            if (m33Var.zzg() && !m33Var.zzo()) {
                m33Var.zzd(3, null);
                return;
            }
            ConnectionResult connectionResultZzm = m33Var.zzm() != null ? m33Var.zzm() : new ConnectionResult(8, null, null);
            m33Var.zzc.a(connectionResultZzm);
            m33Var.onConnectionFailed(connectionResultZzm);
            return;
        }
        if (i4 == 5) {
            ConnectionResult connectionResultZzm2 = m33Var.zzm() != null ? m33Var.zzm() : new ConnectionResult(8, null, null);
            m33Var.zzc.a(connectionResultZzm2);
            m33Var.onConnectionFailed(connectionResultZzm2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            m33Var.zzc.a(connectionResult);
            m33Var.onConnectionFailed(connectionResult);
            return;
        }
        if (i4 == 6) {
            m33Var.zzd(5, null);
            if (m33Var.zzk() != null) {
                m33Var.zzk().g0(message.arg2);
            }
            m33Var.onConnectionSuspended(message.arg2);
            m33Var.zze(5, 1, null);
            return;
        }
        if (i4 == 2 && !m33Var.isConnected()) {
            dq30 dq30Var3 = (dq30) message.obj;
            if (dq30Var3 != null) {
                synchronized (dq30Var3) {
                    dq30Var3.a = null;
                }
                m33 m33Var4 = dq30Var3.c;
                synchronized (m33Var4.zzj()) {
                    m33Var4.zzj().remove(dq30Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", rr4.q(new StringBuilder(String.valueOf(i5).length() + 34), "Don't know how to handle message: ", i5), new Exception());
            return;
        }
        dq30 dq30Var4 = (dq30) message.obj;
        synchronized (dq30Var4) {
            try {
                bool = dq30Var4.a;
                if (dq30Var4.b) {
                    String string = dq30Var4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            m33 m33Var5 = dq30Var4.f;
            int i6 = dq30Var4.d;
            if (i6 != 0) {
                m33Var5.zzd(1, null);
                Bundle bundle = dq30Var4.e;
                dq30Var4.b(new ConnectionResult(i6, bundle != null ? (PendingIntent) bundle.getParcelable(m33.KEY_PENDING_INTENT) : null, null));
            } else if (!dq30Var4.a()) {
                m33Var5.zzd(1, null);
                dq30Var4.b(new ConnectionResult(8, null, null));
            }
        }
        synchronized (dq30Var4) {
            dq30Var4.b = true;
        }
        synchronized (dq30Var4) {
            dq30Var4.a = null;
        }
        m33 m33Var6 = dq30Var4.c;
        synchronized (m33Var6.zzj()) {
            m33Var6.zzj().remove(dq30Var4);
        }
    }
}
