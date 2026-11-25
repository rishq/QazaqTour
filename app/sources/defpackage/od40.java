package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class od40 extends wm30 implements qd40 {
    public od40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate", (byte) 3);
    }

    @Override // defpackage.qd40
    public final void A1(String str, h7g h7gVar) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        m540.e(parcelL0, h7gVar);
        E1(1, parcelL0);
    }

    @Override // defpackage.qd40
    public final void L0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(6, parcelL0);
    }

    @Override // defpackage.qd40
    public final void W2(ngn ngnVar, int i) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        parcelL0.writeInt(i);
        E1(5, parcelL0);
    }

    @Override // defpackage.qd40
    public final void Z1(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(3, parcelL0);
    }

    @Override // defpackage.qd40
    public final void l2(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(7, parcelL0);
    }

    @Override // defpackage.qd40
    public final void u0(fd40 fd40Var) {
        Parcel parcelL0 = l0();
        ClassLoader classLoader = m540.a;
        parcelL0.writeStrongBinder(null);
        E1(8, parcelL0);
    }

    @Override // defpackage.qd40
    public final void w0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(9, parcelL0);
    }

    @Override // defpackage.qd40
    public final h7g z(String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        return n830.d(i1(2, parcelL0));
    }
}
