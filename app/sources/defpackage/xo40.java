package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbxr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xo40 extends wm30 implements zo40 {
    public xo40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator", (byte) 3);
    }

    @Override // defpackage.zo40
    public final void I3(h7g h7gVar, zzbxr zzbxrVar, wo40 wo40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzbxrVar);
        m540.e(parcelL0, wo40Var);
        E1(1, parcelL0);
    }
}
