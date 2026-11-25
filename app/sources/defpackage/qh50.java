package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qh50 extends l540 implements wj40 {
    public final qg50 b;
    public final /* synthetic */ gh50 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh50(gh50 gh50Var, qg50 qg50Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        this.c = gh50Var;
        this.b = qg50Var;
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        ej40 dj40Var;
        qg50 qg50Var = this.b;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                dj40Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
                dj40Var = iInterfaceQueryLocalInterface instanceof ej40 ? (ej40) iInterfaceQueryLocalInterface : new dj40(strongBinder);
            }
            m540.b(parcel);
            this.c.d = dj40Var;
            ((jh50) qg50Var.c).B();
        } else if (i == 2) {
            String string = parcel.readString();
            m540.b(parcel);
            ((jh50) qg50Var.c).B0(0, string);
        } else {
            if (i != 3) {
                return false;
            }
            zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
            m540.b(parcel);
            l(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.wj40
    public final void l(zze zzeVar) {
        ((jh50) this.b.c).E0(zzeVar);
    }
}
