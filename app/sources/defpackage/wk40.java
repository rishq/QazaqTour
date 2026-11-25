package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wk40 extends wm30 implements yk40 {
    public final vk40 E3(ngn ngnVar, oi40 oi40Var) {
        vk40 uk40Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        m540.e(parcelL0, oi40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(1, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            uk40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            uk40Var = iInterfaceQueryLocalInterface instanceof vk40 ? (vk40) iInterfaceQueryLocalInterface : new uk40(strongBinder);
        }
        parcelI1.recycle();
        return uk40Var;
    }
}
