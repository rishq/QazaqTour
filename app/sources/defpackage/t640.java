package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t640 extends l540 implements u640 {
    public t640() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        r640 q640Var;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                q640Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
                q640Var = iInterfaceQueryLocalInterface instanceof r640 ? (r640) iInterfaceQueryLocalInterface : new q640(strongBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd", (byte) 3);
            }
            m540.b(parcel);
            M2(q640Var);
        } else if (i == 2) {
            parcel.readInt();
            m540.b(parcel);
        } else {
            if (i != 3) {
                return false;
            }
            zze zzeVar = (zze) m540.a(parcel, zze.CREATOR);
            m540.b(parcel);
            r3(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
