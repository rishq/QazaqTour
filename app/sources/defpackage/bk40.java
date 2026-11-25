package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbqr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bk40 extends wm30 implements ck40 {
    @Override // defpackage.ck40
    public final void G0(String str, String str2, zzm zzmVar, h7g h7gVar, sj40 sj40Var, zi40 zi40Var, zzr zzrVar) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, sj40Var);
        m540.e(parcelL0, zi40Var);
        m540.c(parcelL0, zzrVar);
        E1(21, parcelL0);
    }

    @Override // defpackage.ck40
    public final void J3(String str, String str2, zzm zzmVar, h7g h7gVar, yj40 yj40Var, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, yj40Var);
        m540.e(parcelL0, zi40Var);
        E1(16, parcelL0);
    }

    @Override // defpackage.ck40
    public final void N1(String str, String str2, zzm zzmVar, ngn ngnVar, qh50 qh50Var, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, ngnVar);
        m540.e(parcelL0, qh50Var);
        m540.e(parcelL0, zi40Var);
        E1(18, parcelL0);
    }

    @Override // defpackage.ck40
    public final boolean S(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        Parcel parcelI1 = i1(24, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ck40
    public final void S0(String str, String str2, zzm zzmVar, h7g h7gVar, sj40 sj40Var, zi40 zi40Var, zzr zzrVar) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, sj40Var);
        m540.e(parcelL0, zi40Var);
        m540.c(parcelL0, zzrVar);
        E1(13, parcelL0);
    }

    @Override // defpackage.ck40
    public final void U0(h7g h7gVar, String str, Bundle bundle, Bundle bundle2, zzr zzrVar, ek40 ek40Var) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        parcelL0.writeString(str);
        m540.c(parcelL0, bundle);
        m540.c(parcelL0, bundle2);
        m540.c(parcelL0, zzrVar);
        m540.e(parcelL0, ek40Var);
        E1(1, parcelL0);
    }

    @Override // defpackage.ck40
    public final boolean W1(ngn ngnVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, ngnVar);
        Parcel parcelI1 = i1(17, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ck40
    public final void X1(String str) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        E1(19, parcelL0);
    }

    @Override // defpackage.ck40
    public final void X3(String str, String str2, zzm zzmVar, h7g h7gVar, yj40 yj40Var, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, yj40Var);
        m540.e(parcelL0, zi40Var);
        E1(20, parcelL0);
    }

    @Override // defpackage.ck40
    public final void a3(String str, String str2, zzm zzmVar, h7g h7gVar, uj40 uj40Var, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, uj40Var);
        m540.e(parcelL0, zi40Var);
        E1(14, parcelL0);
    }

    @Override // defpackage.ck40
    public final zf50 c() {
        Parcel parcelI1 = i1(5, l0());
        zf50 zf50VarB4 = ye50.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return zf50VarB4;
    }

    @Override // defpackage.ck40
    public final boolean c0(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        Parcel parcelI1 = i1(15, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.ck40
    public final zzbqr d() {
        Parcel parcelI1 = i1(2, l0());
        zzbqr zzbqrVar = (zzbqr) m540.a(parcelI1, zzbqr.CREATOR);
        parcelI1.recycle();
        return zzbqrVar;
    }

    @Override // defpackage.ck40
    public final zzbqr f() {
        Parcel parcelI1 = i1(3, l0());
        zzbqr zzbqrVar = (zzbqr) m540.a(parcelI1, zzbqr.CREATOR);
        parcelI1.recycle();
        return zzbqrVar;
    }

    @Override // defpackage.ck40
    public final void k3(String str, String str2, zzm zzmVar, h7g h7gVar, qj40 qj40Var, zi40 zi40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, qj40Var);
        m540.e(parcelL0, zi40Var);
        E1(23, parcelL0);
    }

    @Override // defpackage.ck40
    public final void s2(String str, String str2, zzm zzmVar, h7g h7gVar, wj40 wj40Var, zi40 zi40Var, zzben zzbenVar) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        m540.c(parcelL0, zzmVar);
        m540.e(parcelL0, h7gVar);
        m540.e(parcelL0, wj40Var);
        m540.e(parcelL0, zi40Var);
        m540.c(parcelL0, zzbenVar);
        E1(22, parcelL0);
    }
}
