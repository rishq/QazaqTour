package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class on40 extends wm30 implements qn40 {
    public on40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback", (byte) 3);
    }

    @Override // defpackage.qn40
    public final void f() {
        E1(1, l0());
    }

    @Override // defpackage.qn40
    public final void l(zze zzeVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzeVar);
        E1(3, parcelL0);
    }

    @Override // defpackage.qn40
    public final void v(int i) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        E1(2, parcelL0);
    }
}
