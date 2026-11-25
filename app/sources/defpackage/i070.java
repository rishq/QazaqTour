package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i070 extends f1f {
    public final HashMap d = new HashMap();
    public final Context e;
    public volatile ap30 f;
    public final d36 g;
    public final short h;
    public final int i;

    public i070(Context context, Looper looper) {
        wu60 wu60Var = new wu60(this, (byte) 1);
        this.e = context.getApplicationContext();
        ap30 ap30Var = new ap30(looper, wu60Var);
        Looper.getMainLooper();
        this.f = ap30Var;
        this.g = d36.b();
        this.h = (short) 5000;
        this.i = 300000;
    }

    @Override // defpackage.f1f
    public final ConnectionResult b(rv60 rv60Var, gf50 gf50Var, String str, Executor executor) {
        ConnectionResult connectionResultA;
        HashMap map = this.d;
        synchronized (map) {
            try {
                tx60 tx60Var = (tx60) map.get(rv60Var);
                if (executor == null) {
                    executor = null;
                }
                if (tx60Var == null) {
                    tx60Var = new tx60(this, rv60Var);
                    tx60Var.b.put(gf50Var, gf50Var);
                    connectionResultA = tx60Var.a(str, executor);
                    map.put(rv60Var, tx60Var);
                } else {
                    this.f.removeMessages(0, rv60Var);
                    if (tx60Var.b.containsKey(gf50Var)) {
                        String string = rv60Var.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    tx60Var.b.put(gf50Var, gf50Var);
                    byte b = tx60Var.c;
                    if (b == 1) {
                        gf50Var.onServiceConnected(tx60Var.g, tx60Var.e);
                    } else if (b == 2) {
                        connectionResultA = tx60Var.a(str, executor);
                    }
                    connectionResultA = null;
                }
                if (tx60Var.d) {
                    return ConnectionResult.g;
                }
                if (connectionResultA == null) {
                    connectionResultA = new ConnectionResult(-1, null, null);
                }
                return connectionResultA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.f1f
    public final void c(rv60 rv60Var, ServiceConnection serviceConnection) {
        cn1.y(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.d;
        synchronized (map) {
            try {
                tx60 tx60Var = (tx60) map.get(rv60Var);
                if (tx60Var == null) {
                    String string = rv60Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!tx60Var.b.containsKey(serviceConnection)) {
                    String string2 = rv60Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                tx60Var.b.remove(serviceConnection);
                if (tx60Var.b.isEmpty()) {
                    this.f.sendMessageDelayed(this.f.obtainMessage(0, rv60Var), this.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ HashMap d() {
        return this.d;
    }

    public final /* synthetic */ Context e() {
        return this.e;
    }

    public final /* synthetic */ ap30 f() {
        return this.f;
    }

    public final /* synthetic */ d36 g() {
        return this.g;
    }

    public final /* synthetic */ long h() {
        return this.i;
    }
}
