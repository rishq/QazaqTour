package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xm40 extends wm30 implements mo40 {
    public xm40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager", (byte) 3);
    }

    @Override // defpackage.mo40
    public final String E() {
        Parcel parcelI1 = i1(31, l0());
        String string = parcelI1.readString();
        parcelI1.recycle();
        return string;
    }

    @Override // defpackage.mo40
    public final void E2(eg40 eg40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, eg40Var);
        E1(7, parcelL0);
    }

    @Override // defpackage.mo40
    public final boolean G1(zzm zzmVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzmVar);
        Parcel parcelI1 = i1(4, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.mo40
    public final void H() {
        E1(6, l0());
    }

    @Override // defpackage.mo40
    public final void M() {
        E1(5, l0());
    }

    @Override // defpackage.mo40
    public final void Q0(u640 u640Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, u640Var);
        E1(40, parcelL0);
    }

    @Override // defpackage.mo40
    public final void T0(uw40 uw40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, uw40Var);
        E1(8, parcelL0);
    }

    @Override // defpackage.mo40
    public final void W3(boolean z) {
        Parcel parcelL0 = l0();
        ClassLoader classLoader = m540.a;
        parcelL0.writeInt(z ? 1 : 0);
        E1(22, parcelL0);
    }

    @Override // defpackage.mo40
    public final vd50 a() {
        vd50 zc50Var;
        Parcel parcelI1 = i1(41, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            zc50Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            zc50Var = iInterfaceQueryLocalInterface instanceof vd50 ? (vd50) iInterfaceQueryLocalInterface : new zc50(strongBinder);
        }
        parcelI1.recycle();
        return zc50Var;
    }

    @Override // defpackage.mo40
    public final void a1(zzr zzrVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzrVar);
        E1(13, parcelL0);
    }

    @Override // defpackage.mo40
    public final void e2(zzm zzmVar, di40 di40Var) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, di40Var);
        E1(43, parcelL0);
    }

    @Override // defpackage.mo40
    public final zzr f() {
        Parcel parcelI1 = i1(12, l0());
        zzr zzrVar = (zzr) m540.a(parcelI1, zzr.CREATOR);
        parcelI1.recycle();
        return zzrVar;
    }

    @Override // defpackage.mo40
    public final void f3(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(44, parcelL0);
    }

    @Override // defpackage.mo40
    public final void g3(na50 na50Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, na50Var);
        E1(42, parcelL0);
    }

    @Override // defpackage.mo40
    public final zf50 m() {
        zf50 ne50Var;
        Parcel parcelI1 = i1(26, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            ne50Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            ne50Var = iInterfaceQueryLocalInterface instanceof zf50 ? (zf50) iInterfaceQueryLocalInterface : new ne50(strongBinder);
        }
        parcelI1.recycle();
        return ne50Var;
    }

    @Override // defpackage.mo40
    public final void p2(zzfx zzfxVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzfxVar);
        E1(29, parcelL0);
    }

    @Override // defpackage.mo40
    public final void q1(zz40 zz40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, zz40Var);
        E1(45, parcelL0);
    }

    @Override // defpackage.mo40
    public final h7g r() {
        return n830.d(i1(1, l0()));
    }

    @Override // defpackage.mo40
    public final void s3(ue40 ue40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ue40Var);
        E1(20, parcelL0);
    }

    @Override // defpackage.mo40
    public final void x() {
        E1(2, l0());
    }

    @Override // defpackage.mo40
    public final void z3(boolean z) {
        Parcel parcelL0 = l0();
        ClassLoader classLoader = m540.a;
        parcelL0.writeInt(z ? 1 : 0);
        E1(34, parcelL0);
    }
}
