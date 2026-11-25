package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xj40 extends wm30 implements yj40 {
    public xj40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback", (byte) 3);
    }

    @Override // defpackage.yj40
    public final void l(zze zzeVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzeVar);
        E1(4, parcelL0);
    }
}
