package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzm;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hn40 extends wm30 implements jn40 {
    public hn40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd", (byte) 3);
    }

    @Override // defpackage.jn40
    public final void V3(zzm zzmVar, qn40 qn40Var) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, qn40Var);
        E1(1, parcelL0);
    }

    @Override // defpackage.jn40
    public final void X2(mn40 mn40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, mn40Var);
        E1(2, parcelL0);
    }

    @Override // defpackage.jn40
    public final vd50 i() {
        Parcel parcelI1 = i1(12, l0());
        vd50 vd50VarB4 = r050.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return vd50VarB4;
    }

    @Override // defpackage.jn40
    public final void q0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(5, parcelL0);
    }

    @Override // defpackage.jn40
    public final void r2(zzm zzmVar, qn40 qn40Var) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, qn40Var);
        E1(14, parcelL0);
    }
}
