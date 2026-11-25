package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class d350 extends dn30 {
    public m33 c;
    public final int d;

    public d350(m33 m33Var, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", (byte) 2);
        this.c = m33Var;
        this.d = i;
    }

    @Override // defpackage.dn30
    public final boolean C2(int i, Parcel parcel, Parcel parcel2) {
        int i2 = this.d;
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) pq40.a(parcel, Bundle.CREATOR);
            pq40.c(parcel);
            cn1.y(this.c, "onPostInitComplete can be called only once per call to getRemoteService");
            this.c.onPostInitHandler(i3, strongBinder, bundle, i2);
            this.c = null;
        } else if (i == 2) {
            parcel.readInt();
            pq40.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) pq40.a(parcel, zzj.CREATOR);
            pq40.c(parcel);
            m33 m33Var = this.c;
            cn1.y(m33Var, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            cn1.x(zzjVar);
            m33Var.zzc(zzjVar);
            Bundle bundle2 = zzjVar.b;
            cn1.y(this.c, "onPostInitComplete can be called only once per call to getRemoteService");
            this.c.onPostInitHandler(i4, strongBinder2, bundle2, i2);
            this.c = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
