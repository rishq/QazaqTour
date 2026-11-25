package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qw50 extends l540 implements pw50 {
    public qw50() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                ngn.n3(parcel.readStrongBinder());
                parcel.readString();
                m540.b(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                m540.b(parcel);
                break;
            case 5:
                parcel.createByteArray();
                m540.b(parcel);
                break;
            case 6:
                parcel.readInt();
                m540.b(parcel);
                break;
            case 7:
                parcel.readInt();
                m540.b(parcel);
                break;
            case 8:
                ngn.n3(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                m540.b(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.pw50
    public final void d() {
    }

    @Override // defpackage.pw50
    public final void u2() {
    }

    @Override // defpackage.pw50
    public final void Q2(byte[] bArr) {
    }

    @Override // defpackage.pw50
    public final void y(int i) {
    }

    @Override // defpackage.pw50
    public final void y1(int i) {
    }

    @Override // defpackage.pw50
    public final void z1(ngn ngnVar, String str) {
    }
}
