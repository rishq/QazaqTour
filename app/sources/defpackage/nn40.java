package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nn40 extends wm30 {
    public final IBinder E3(ngn ngnVar, String str, oi40 oi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, oi40Var);
        parcelL0.writeInt(250505300);
        Parcel parcelI1 = i1(1, parcelL0);
        IBinder strongBinder = parcelI1.readStrongBinder();
        parcelI1.recycle();
        return strongBinder;
    }
}
