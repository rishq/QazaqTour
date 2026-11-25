package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip40 extends wm30 {
    public ip40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator", (byte) 3);
    }

    public final IBinder E3(ngn ngnVar, zzr zzrVar, String str, ui40 ui40Var, int i) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        m540.c(parcelL0, zzrVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, ui40Var);
        parcelL0.writeInt(250505300);
        parcelL0.writeInt(i);
        Parcel parcelI1 = i1(2, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        parcelI1.recycle();
        return strongBinder;
    }
}
