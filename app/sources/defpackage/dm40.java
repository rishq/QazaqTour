package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dm40 extends wm30 implements fm40 {
    public dm40(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener", (byte) 3);
    }

    @Override // defpackage.fm40
    public final void A2(zzbb zzbbVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzbbVar);
        E1(2, parcelL0);
    }

    @Override // defpackage.fm40
    public final void B1(ParcelFileDescriptor parcelFileDescriptor, zzbud zzbudVar) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, parcelFileDescriptor);
        m540.c(parcelL0, zzbudVar);
        E1(3, parcelL0);
    }

    @Override // defpackage.fm40
    public final void V2(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, parcelFileDescriptor);
        E1(1, parcelL0);
    }
}
