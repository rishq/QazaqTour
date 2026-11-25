package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class aj40 extends wm30 implements IInterface {
    public aj40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd", (byte) 3);
    }

    public final h7g E3() {
        return n830.d(i1(1, l0()));
    }

    public final boolean d() {
        Parcel parcelI1 = i1(2, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }
}
