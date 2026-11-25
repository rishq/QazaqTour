package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.internal.ads.zzbvb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xi40 extends wm30 implements zi40 {
    public xi40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener", (byte) 3);
    }

    @Override // defpackage.zi40
    public final void B() {
        E1(6, l0());
    }

    @Override // defpackage.zi40
    public final void B0(int i, String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        parcelL0.writeString(str);
        E1(22, parcelL0);
    }

    @Override // defpackage.zi40
    public final void C() {
        E1(25, l0());
    }

    @Override // defpackage.zi40
    public final void D() {
        E1(11, l0());
    }

    @Override // defpackage.zi40
    public final void E0(zze zzeVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzeVar);
        E1(23, parcelL0);
    }

    @Override // defpackage.zi40
    public final void I1(int i) {
        throw null;
    }

    @Override // defpackage.zi40
    public final void K3(vd40 vd40Var, String str) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, vd40Var);
        parcelL0.writeString(str);
        E1(10, parcelL0);
    }

    @Override // defpackage.zi40
    public final void M() {
        E1(13, l0());
    }

    @Override // defpackage.zi40
    public final void O0(zzbvb zzbvbVar) {
        throw null;
    }

    @Override // defpackage.zi40
    public final void X() {
        E1(18, l0());
    }

    @Override // defpackage.zi40
    public final void c() {
        E1(1, l0());
    }

    @Override // defpackage.zi40
    public final void d() {
        E1(2, l0());
    }

    @Override // defpackage.zi40
    public final void d0() {
        E1(4, l0());
    }

    @Override // defpackage.zi40
    public final void e0() {
        E1(8, l0());
    }

    @Override // defpackage.zi40
    public final void h3() {
        E1(5, l0());
    }

    @Override // defpackage.zi40
    public final void r1(zze zzeVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzeVar);
        E1(24, parcelL0);
    }

    @Override // defpackage.zi40
    public final void t3(String str, String str2) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        E1(9, parcelL0);
    }

    @Override // defpackage.zi40
    public final void w2(gn40 gn40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, gn40Var);
        E1(16, parcelL0);
    }

    @Override // defpackage.zi40
    public final void x() {
        E1(15, l0());
    }

    @Override // defpackage.zi40
    public final void x0() {
        E1(20, l0());
    }

    @Override // defpackage.zi40
    public final void y(int i) {
        Parcel parcelL0 = l0();
        parcelL0.writeInt(i);
        E1(3, parcelL0);
    }

    @Override // defpackage.zi40
    public final void y0(String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        E1(21, parcelL0);
    }
}
