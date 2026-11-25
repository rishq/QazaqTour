package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ti40 extends wm30 implements ui40 {
    @Override // defpackage.ui40
    public final boolean G(String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        Parcel parcelI1 = i1(4, parcelL0);
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ui40
    public final boolean b0(String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        Parcel parcelI1 = i1(2, parcelL0);
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ui40
    public final ck40 t(String str) {
        ck40 bk40Var;
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        Parcel parcelI1 = i1(3, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        int i = fk40.c;
        if (strongBinder == null) {
            bk40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
            bk40Var = iInterfaceQueryLocalInterface instanceof ck40 ? (ck40) iInterfaceQueryLocalInterface : new bk40(strongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter", (byte) 3);
        }
        parcelI1.recycle();
        return bk40Var;
    }

    @Override // defpackage.ui40
    public final wi40 z(String str) {
        wi40 vi40Var;
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        Parcel parcelI1 = i1(1, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            vi40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            vi40Var = iInterfaceQueryLocalInterface instanceof wi40 ? (wi40) iInterfaceQueryLocalInterface : new vi40(strongBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter", (byte) 3);
        }
        parcelI1.recycle();
        return vi40Var;
    }
}
