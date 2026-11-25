package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzfq;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tt50 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kt50 c;

    public /* synthetic */ tt50(kt50 kt50Var, byte b) {
        this.b = b;
        this.c = kt50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                kt50 kt50Var = this.c;
                synchronized (kt50Var) {
                    if (kt50Var.l.get()) {
                        try {
                            es40 es40Var = kt50Var.g;
                            zzfq zzfqVar = kt50Var.e;
                            Parcel parcelL0 = es40Var.l0();
                            m540.c(parcelL0, zzfqVar);
                            es40Var.E1(1, parcelL0);
                        } catch (RemoteException unused) {
                            zvz.W("Failed to call onAdsAvailable");
                            return;
                        }
                    }
                    break;
                }
                return;
            case 1:
                this.c.h();
                return;
            case 2:
                kt50 kt50Var2 = this.c;
                synchronized (kt50Var2) {
                    if (kt50Var2.l.get()) {
                        try {
                            es40 es40Var2 = kt50Var2.g;
                            zzfq zzfqVar2 = kt50Var2.e;
                            Parcel parcelL1 = es40Var2.l0();
                            m540.c(parcelL1, zzfqVar2);
                            es40Var2.E1(2, parcelL1);
                        } catch (RemoteException unused2) {
                            zvz.W("Failed to call onAdsExhausted");
                            return;
                        }
                    }
                    break;
                }
                return;
            default:
                kt50 kt50Var3 = this.c;
                qt50 qt50Var = kt50Var3.n;
                if (qt50Var != null) {
                    jo adFormat = jo.getAdFormat(kt50Var3.e.c);
                    kt50Var3.o.getClass();
                    qt50Var.f(adFormat, null, "paeo_ts", System.currentTimeMillis(), null);
                    return;
                }
                return;
        }
    }
}
