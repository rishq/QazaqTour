package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzben;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kk40 extends wm30 implements ul40 {
    public kk40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder", (byte) 3);
    }

    @Override // defpackage.ul40
    public final void S3(ie40 ie40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ie40Var);
        E1(10, parcelL0);
    }

    @Override // defpackage.ul40
    public final void V0(eg40 eg40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, eg40Var);
        E1(2, parcelL0);
    }

    @Override // defpackage.ul40
    public final ak40 c() {
        ak40 pi40Var;
        Parcel parcelI1 = i1(1, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            pi40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            pi40Var = iInterfaceQueryLocalInterface instanceof ak40 ? (ak40) iInterfaceQueryLocalInterface : new pi40(strongBinder, "com.google.android.gms.ads.internal.client.IAdLoader", (byte) 3);
        }
        parcelI1.recycle();
        return pi40Var;
    }

    @Override // defpackage.ul40
    public final void h1(String str, ee40 ee40Var, ce40 ce40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        m540.e(parcelL0, ee40Var);
        m540.e(parcelL0, ce40Var);
        E1(5, parcelL0);
    }

    @Override // defpackage.ul40
    public final void m2(zzben zzbenVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzbenVar);
        E1(6, parcelL0);
    }
}
