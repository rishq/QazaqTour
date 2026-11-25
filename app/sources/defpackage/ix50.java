package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ix50 extends l540 implements na50 {
    public ix50() {
        super("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
    }

    public static na50 b4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
        return iInterfaceQueryLocalInterface instanceof na50 ? (na50) iInterfaceQueryLocalInterface : new r950(iBinder);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            m540.b(parcel);
            parcel2.writeNoException();
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        ClassLoader classLoader = m540.a;
        parcel2.writeInt(1);
        return true;
    }

    @Override // defpackage.na50
    public final boolean d() {
        return true;
    }

    @Override // defpackage.na50
    public final void p3(zzt zztVar) {
    }
}
