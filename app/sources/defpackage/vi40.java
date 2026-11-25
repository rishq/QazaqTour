package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbqr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vi40 extends wm30 implements wi40 {
    @Override // defpackage.wi40
    public final void A3(h7g h7gVar, ng40 ng40Var, ArrayList arrayList) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, ng40Var);
        parcelL0.writeTypedList(arrayList);
        E1(31, parcelL0);
    }

    @Override // defpackage.wi40
    public final void B() {
        E1(5, l0());
    }

    @Override // defpackage.wi40
    public final void C3(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(21, parcelL0);
    }

    @Override // defpackage.wi40
    public final void D1(zzm zzmVar, String str) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        E1(11, parcelL0);
    }

    @Override // defpackage.wi40
    public final boolean F() {
        Parcel parcelI1 = i1(22, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.wi40
    public final void H1(boolean z) {
        Parcel parcelL0 = l0();
        ClassLoader classLoader = m540.a;
        parcelL0.writeInt(z ? 1 : 0);
        E1(25, parcelL0);
    }

    @Override // defpackage.wi40
    public final void K() {
        E1(9, l0());
    }

    @Override // defpackage.wi40
    public final void K0(h7g h7gVar, zzm zzmVar, String str, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, zi40Var);
        E1(28, parcelL0);
    }

    @Override // defpackage.wi40
    public final void P0(h7g h7gVar, zzm zzmVar, String str, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, zi40Var);
        E1(38, parcelL0);
    }

    @Override // defpackage.wi40
    public final void U() {
        E1(4, l0());
    }

    @Override // defpackage.wi40
    public final boolean W() {
        Parcel parcelI1 = i1(13, l0());
        ClassLoader classLoader = m540.a;
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.wi40
    public final bj40 Y() {
        bj40 bj40Var;
        Parcel parcelI1 = i1(15, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            bj40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            bj40Var = iInterfaceQueryLocalInterface instanceof bj40 ? (bj40) iInterfaceQueryLocalInterface : new bj40(strongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper", (byte) 3);
        }
        parcelI1.recycle();
        return bj40Var;
    }

    @Override // defpackage.wi40
    public final ej40 a() {
        ej40 dj40Var;
        Parcel parcelI1 = i1(27, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            dj40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            dj40Var = iInterfaceQueryLocalInterface instanceof ej40 ? (ej40) iInterfaceQueryLocalInterface : new dj40(strongBinder);
        }
        parcelI1.recycle();
        return dj40Var;
    }

    @Override // defpackage.wi40
    public final void a0() {
        E1(12, l0());
    }

    @Override // defpackage.wi40
    public final void c1(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(39, parcelL0);
    }

    @Override // defpackage.wi40
    public final void e3(h7g h7gVar, zzr zzrVar, zzm zzmVar, String str, String str2, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzrVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.e(parcelL0, zi40Var);
        E1(35, parcelL0);
    }

    @Override // defpackage.wi40
    public final void f2(h7g h7gVar, zzm zzmVar, String str, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        m540.e(parcelL0, zi40Var);
        E1(32, parcelL0);
    }

    @Override // defpackage.wi40
    public final zf50 h() {
        Parcel parcelI1 = i1(26, l0());
        zf50 zf50VarB4 = ye50.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return zf50VarB4;
    }

    @Override // defpackage.wi40
    public final void h2(h7g h7gVar, zzm zzmVar, String str, String str2, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.e(parcelL0, zi40Var);
        E1(7, parcelL0);
    }

    @Override // defpackage.wi40
    public final cj40 i0() {
        cj40 cj40Var;
        Parcel parcelI1 = i1(16, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            cj40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            cj40Var = iInterfaceQueryLocalInterface instanceof cj40 ? (cj40) iInterfaceQueryLocalInterface : new cj40(strongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper", (byte) 3);
        }
        parcelI1.recycle();
        return cj40Var;
    }

    @Override // defpackage.wi40
    public final aj40 j() {
        aj40 aj40Var;
        Parcel parcelI1 = i1(36, l0());
        IBinder strongBinder = parcelI1.readStrongBinder();
        if (strongBinder == null) {
            aj40Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            aj40Var = iInterfaceQueryLocalInterface instanceof aj40 ? (aj40) iInterfaceQueryLocalInterface : new aj40(strongBinder);
        }
        parcelI1.recycle();
        return aj40Var;
    }

    @Override // defpackage.wi40
    public final void j2(h7g h7gVar, zzm zzmVar, String str, String str2, zi40 zi40Var, zzben zzbenVar, ArrayList arrayList) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.e(parcelL0, zi40Var);
        m540.c(parcelL0, zzbenVar);
        parcelL0.writeStringList(arrayList);
        E1(14, parcelL0);
    }

    @Override // defpackage.wi40
    public final void k1(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(37, parcelL0);
    }

    @Override // defpackage.wi40
    public final zzbqr m() {
        Parcel parcelI1 = i1(33, l0());
        zzbqr zzbqrVar = (zzbqr) m540.a(parcelI1, zzbqr.CREATOR);
        parcelI1.recycle();
        return zzbqrVar;
    }

    @Override // defpackage.wi40
    public final zzbqr o() {
        Parcel parcelI1 = i1(34, l0());
        zzbqr zzbqrVar = (zzbqr) m540.a(parcelI1, zzbqr.CREATOR);
        parcelI1.recycle();
        return zzbqrVar;
    }

    @Override // defpackage.wi40
    public final void o1(h7g h7gVar, zzr zzrVar, zzm zzmVar, String str, String str2, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzrVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.e(parcelL0, zi40Var);
        E1(6, parcelL0);
    }

    @Override // defpackage.wi40
    public final void o2(h7g h7gVar, zzm zzmVar, dn40 dn40Var, String str) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzmVar);
        parcelL0.writeString(null);
        m540.e(parcelL0, dn40Var);
        parcelL0.writeString(str);
        E1(10, parcelL0);
    }

    @Override // defpackage.wi40
    public final h7g r() {
        return n830.d(i1(2, l0()));
    }

    @Override // defpackage.wi40
    public final void t0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(30, parcelL0);
    }

    @Override // defpackage.wi40
    public final void v0(h7g h7gVar, dn40 dn40Var, List list) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, dn40Var);
        parcelL0.writeStringList(list);
        E1(23, parcelL0);
    }

    @Override // defpackage.wi40
    public final void v2() {
        E1(8, l0());
    }
}
