package defpackage;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.ads.internal.offline.buffering.zza;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uk40 extends wm30 implements vk40 {
    public uk40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils", (byte) 3);
    }

    @Override // defpackage.vk40
    public final void Q1(h7g h7gVar, zza zzaVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        m540.c(parcelL0, zzaVar);
        E1(6, parcelL0);
    }

    @Override // defpackage.vk40
    public final void Z3(h7g h7gVar) {
        Parcel parcelL0 = l0();
        m540.e(parcelL0, h7gVar);
        E1(4, parcelL0);
    }

    @Override // defpackage.vk40
    public final void h() {
        E1(3, l0());
    }

    @Override // defpackage.vk40
    public final void p0(Intent intent) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, intent);
        E1(1, parcelL0);
    }

    @Override // defpackage.vk40
    public final void s0(String[] strArr, int[] iArr, h7g h7gVar) {
        Parcel parcelL0 = l0();
        parcelL0.writeStringArray(strArr);
        parcelL0.writeIntArray(iArr);
        m540.e(parcelL0, h7gVar);
        E1(5, parcelL0);
    }
}
