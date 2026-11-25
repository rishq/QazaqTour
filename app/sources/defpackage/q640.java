package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q640 extends wm30 implements r640 {
    @Override // defpackage.r640
    public final void c2(h7g h7gVar, w640 w640Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, w640Var);
        E1(4, parcelL0);
    }

    @Override // defpackage.r640
    public final vd50 d() {
        Parcel parcelI1 = i1(5, l0());
        vd50 vd50VarB4 = r050.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return vd50VarB4;
    }
}
