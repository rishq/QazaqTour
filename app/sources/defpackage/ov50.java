package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.HandlerThread;
import android.os.Parcel;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.ads.zzfnf;
import com.google.android.gms.internal.ads.zzfnh;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ov50 implements i33, j33 {
    public final bw50 b;
    public final String c;
    public final String d;
    public final LinkedBlockingQueue e;
    public final HandlerThread f;
    public final rc2 g;
    public final long h;
    public final int i;

    public ov50(Context context, int i, String str, String str2, rc2 rc2Var) {
        this.c = str;
        this.i = i;
        this.d = str2;
        this.g = rc2Var;
        HandlerThread handlerThread = new HandlerThread("GassDGClient");
        this.f = handlerThread;
        handlerThread.start();
        this.h = System.currentTimeMillis();
        bw50 bw50Var = new bw50(19621000, this, this, context, handlerThread.getLooper());
        this.b = bw50Var;
        this.e = new LinkedBlockingQueue();
        bw50Var.checkAvailabilityAndConnect();
    }

    public final void a() {
        bw50 bw50Var = this.b;
        if (bw50Var != null) {
            if (bw50Var.isConnected() || bw50Var.isConnecting()) {
                bw50Var.disconnect();
            }
        }
    }

    public final void b(int i, long j, Exception exc) {
        this.g.u(i, System.currentTimeMillis() - j, exc);
    }

    @Override // defpackage.i33
    public final void g0(int i) {
        try {
            b(4011, this.h, null);
            this.e.put(new zzfnh());
        } catch (InterruptedException unused) {
        }
    }

    @Override // defpackage.i33
    public final void h0(Bundle bundle) {
        iw50 iw50Var;
        long j = this.h;
        HandlerThread handlerThread = this.f;
        try {
            iw50Var = (iw50) this.b.getService();
        } catch (DeadObjectException | IllegalStateException unused) {
            iw50Var = null;
        }
        if (iw50Var != null) {
            try {
                zzfnf zzfnfVar = new zzfnf(this.c, 1, 1, this.i - 1, this.d);
                Parcel parcelL0 = iw50Var.l0();
                m540.c(parcelL0, zzfnfVar);
                Parcel parcelI1 = iw50Var.i1(3, parcelL0);
                zzfnh zzfnhVar = (zzfnh) m540.a(parcelI1, zzfnh.CREATOR);
                parcelI1.recycle();
                b(5011, j, null);
                this.e.put(zzfnhVar);
            } catch (Throwable th) {
                try {
                    b(2010, j, new Exception(th));
                } finally {
                    a();
                    handlerThread.quit();
                }
            }
        }
    }

    @Override // defpackage.j33
    public final void l0(ConnectionResult connectionResult) {
        try {
            b(4012, this.h, null);
            this.e.put(new zzfnh());
        } catch (InterruptedException unused) {
        }
    }
}
