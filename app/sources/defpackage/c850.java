package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c850 extends l540 implements yg40 {
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            parcel.readInt();
            m540.b(parcel);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.yg40
    public final void d() {
    }

    @Override // defpackage.yg40
    public final void v(int i) {
    }
}
