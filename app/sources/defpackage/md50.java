package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzdwr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class md50 extends jd50 {
    public String h;
    public byte i;

    @Override // defpackage.i33
    public final void h0(Bundle bundle) {
        synchronized (this.c) {
            try {
                if (!this.e) {
                    this.e = true;
                    try {
                        try {
                            byte b = this.i;
                            if (b == 2) {
                                ((cm40) this.g.getService()).e1(this.f, ((Boolean) qb40.d.c.a(xa40.yc)).booleanValue() ? new id50(this.b, this.f) : new hd50(this));
                            } else if (b == 3) {
                                ((cm40) this.g.getService()).t2(this.h, ((Boolean) qb40.d.c.a(xa40.yc)).booleanValue() ? new id50(this.b, this.f) : new hd50(this));
                            } else {
                                this.b.b(new zzdwr(1));
                            }
                        } catch (Throwable th) {
                            g470.A.g.h("RemoteUrlAndCacheKeyClientTask.onConnected", th);
                            this.b.b(new zzdwr(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        this.b.b(new zzdwr(1));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.jd50, defpackage.j33
    public final void l0(ConnectionResult connectionResult) {
        zvz.R("Cannot connect to remote service, fallback to local instance.");
        this.b.b(new zzdwr(1));
    }
}
