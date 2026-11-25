package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ow50 extends wm30 implements pw50 {
    @Override // defpackage.pw50
    public final void Q2(byte[] bArr) {
        Parcel parcelL0 = l0();
        parcelL0.writeByteArray(bArr);
        E1(5, parcelL0);
    }

    @Override // defpackage.pw50
    public final void d() {
        E1(3, l0());
    }

    @Override // defpackage.pw50
    public final void u2() {
        Parcel parcelL0 = l0();
        parcelL0.writeIntArray(null);
        E1(4, parcelL0);
    }

    @Override // defpackage.pw50
    public final void y(int i) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        E1(7, parcelL0);
    }

    @Override // defpackage.pw50
    public final void y1(int i) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        E1(6, parcelL0);
    }

    @Override // defpackage.pw50
    public final void z1(ngn ngnVar, String str) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        parcelL0.writeString(str);
        parcelL0.writeString(null);
        E1(8, parcelL0);
    }
}
