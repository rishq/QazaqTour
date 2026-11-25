package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.offline.buffering.zza;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ij40 extends wm30 implements lk40 {
    @Override // defpackage.lk40
    public final void zze(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(2, parcelL0);
    }

    @Override // defpackage.lk40
    public final boolean zzf(h7g h7gVar, String str, String str2) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        parcelL0.writeString(str);
        parcelL0.writeString(str2);
        Parcel parcelI1 = i1(1, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }

    @Override // defpackage.lk40
    public final boolean zzg(h7g h7gVar, zza zzaVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzaVar);
        Parcel parcelI1 = i1(3, parcelL0);
        boolean z = parcelI1.readInt() != 0;
        parcelI1.recycle();
        return z;
    }
}
