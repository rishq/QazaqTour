package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kn40 extends wm30 implements mn40 {
    @Override // defpackage.mn40
    public final void J0(gn40 gn40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, gn40Var);
        E1(3, parcelL0);
    }

    @Override // defpackage.mn40
    public final void R1(zze zzeVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzeVar);
        E1(5, parcelL0);
    }

    @Override // defpackage.mn40
    public final void V(int i) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        E1(4, parcelL0);
    }

    @Override // defpackage.mn40
    public final void c() {
        E1(7, l0());
    }

    @Override // defpackage.mn40
    public final void d() {
        E1(6, l0());
    }

    @Override // defpackage.mn40
    public final void f() {
        E1(2, l0());
    }

    @Override // defpackage.mn40
    public final void j() {
        E1(1, l0());
    }
}
