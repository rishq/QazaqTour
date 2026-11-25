package defpackage;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzdwr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jd50 implements i33, j33 {
    public final sp40 b = new sp40();
    public final Object c = new Object();
    public boolean d = false;
    public boolean e = false;
    public zzbud f;
    public z640 g;

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Context context, sp40 sp40Var, pp40 pp40Var) {
        if (((Boolean) wb40.j.e()).booleanValue() || ((Boolean) wb40.h.e()).booleanValue()) {
            sp40Var.k(new d660(sp40Var, new gn3(context, false), 0 == true ? 1 : 0), pp40Var);
        }
    }

    public final void a() {
        synchronized (this.c) {
            try {
                this.e = true;
                if (this.g.isConnected() || this.g.isConnecting()) {
                    this.g.disconnect();
                }
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i33
    public final void g0(int i) {
        zvz.R("Cannot connect to remote service, fallback to local instance.");
    }

    public void l0(ConnectionResult connectionResult) {
        zvz.R("Disconnected from remote ad request service.");
        this.b.b(new zzdwr(1));
    }
}
