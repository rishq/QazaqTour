package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sj50 implements a150 {
    public final /* synthetic */ mj50 b;
    public final /* synthetic */ ah40 c;

    public /* synthetic */ sj50(mj50 mj50Var, ah40 ah40Var) {
        this.b = mj50Var;
        this.c = ah40Var;
    }

    @Override // defpackage.a150
    public final void b1(zze zzeVar) {
        this.b.b1(zzeVar);
        ah40 ah40Var = this.c;
        if (ah40Var != null) {
            try {
                zg40 zg40Var = (zg40) ah40Var;
                Parcel parcelL0 = zg40Var.l0();
                m540.c(parcelL0, zzeVar);
                zg40Var.E1(3, parcelL0);
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
        if (ah40Var != null) {
            try {
                int i = zzeVar.b;
                zg40 zg40Var2 = (zg40) ah40Var;
                Parcel parcelL1 = zg40Var2.l0();
                parcelL1.writeInt(i);
                zg40Var2.E1(2, parcelL1);
            } catch (RemoteException e2) {
                zvz.Y("#007 Could not call remote method.", e2);
            }
        }
    }
}
