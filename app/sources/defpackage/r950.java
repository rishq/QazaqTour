package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r950 extends wm30 implements na50 {
    public r950(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener", (byte) 3);
    }

    @Override // defpackage.na50
    public final boolean d() {
        Parcel parcelI1 = i1(2, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.na50
    public final void p3(zzt zztVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zztVar);
        E1(1, parcelL0);
    }
}
