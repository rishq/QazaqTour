package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzey;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s050 extends l540 implements h150 {
    public static h150 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
        return iInterfaceQueryLocalInterface instanceof h150 ? (h150) iInterfaceQueryLocalInterface : new e050(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo", (byte) 3);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            zzey liteSdkVersion = getLiteSdkVersion();
            parcel2.writeNoException();
            m540.d(parcel2, liteSdkVersion);
            return true;
        }
        if (i != 2) {
            return false;
        }
        ui40 adapterCreator = getAdapterCreator();
        parcel2.writeNoException();
        m540.e(parcel2, adapterCreator);
        return true;
    }
}
