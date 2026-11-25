package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nc50 extends wm30 {
    public final ac50 E3(ngn ngnVar, oi40 oi40Var) {
        ac50 xa50Var;
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        m540.e(parcelL0, oi40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(1, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            xa50Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            xa50Var = iInterfaceQueryLocalInterface instanceof ac50 ? (ac50) iInterfaceQueryLocalInterface : new xa50(strongBinder);
        }
        parcelI1.recycle();
        return xa50Var;
    }
}
