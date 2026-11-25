package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzdwr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ed50 extends jd50 {
    public final /* synthetic */ byte h;
    public final Context i;
    public final pp40 j;

    public ed50(Context context, pp40 pp40Var, byte b) {
        this.h = b;
        switch (b) {
            case 1:
                this.i = context;
                this.j = pp40Var;
                this.g = new z640(context, g470.A.r.q(), (jd50) this, (jd50) this);
                break;
            default:
                this.i = context;
                this.j = pp40Var;
                this.g = new z640(context, g470.A.r.q(), (jd50) this, (jd50) this);
                break;
        }
    }

    public lpi c(zzbud zzbudVar) {
        synchronized (this.c) {
            try {
                if (this.d) {
                    return this.b;
                }
                this.d = true;
                this.f = zzbudVar;
                this.g.checkAvailabilityAndConnect();
                sp40 sp40Var = this.b;
                sp40Var.b.k(new kd50((Object) this, (byte) 0), qp40.g);
                jd50.b(this.i, this.b, this.j);
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.i33
    public final void h0(Bundle bundle) {
        switch (this.h) {
            case 0:
                synchronized (this.c) {
                    try {
                        if (!this.e) {
                            this.e = true;
                            try {
                                try {
                                    ((cm40) this.g.getService()).i3(this.f, ((Boolean) qb40.d.c.a(xa40.yc)).booleanValue() ? new id50(this.b, this.f) : new hd50(this));
                                } catch (Throwable th) {
                                    g470.A.g.h("RemoteAdRequestClientTask.onConnected", th);
                                    this.b.b(new zzdwr(1));
                                }
                            } catch (RemoteException | IllegalArgumentException unused) {
                                this.b.b(new zzdwr(1));
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.c) {
                    try {
                        if (!this.e) {
                            this.e = true;
                            try {
                                ((cm40) this.g.getService()).v3(this.f, ((Boolean) qb40.d.c.a(xa40.yc)).booleanValue() ? new id50(this.b, this.f) : new hd50(this));
                            } catch (RemoteException | IllegalArgumentException unused2) {
                                this.b.b(new zzdwr(1));
                            } catch (Throwable th3) {
                                g470.A.g.h("RemoteSignalsClientTask.onConnected", th3);
                                this.b.b(new zzdwr(1));
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.jd50, defpackage.j33
    public void l0(ConnectionResult connectionResult) {
        switch (this.h) {
            case 0:
                zvz.R("Cannot connect to remote service, fallback to local instance.");
                this.b.b(new zzdwr(1));
                break;
            default:
                super.l0(connectionResult);
                break;
        }
    }
}
