package defpackage;

import android.os.Parcel;
import com.google.android.gms.ads.internal.client.zzey;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e050 extends wm30 implements h150 {
    @Override // defpackage.h150
    public final ui40 getAdapterCreator() {
        Parcel parcelI1 = i1(2, l0());
        ui40 ui40VarB4 = oi40.b4(parcelI1.readStrongBinder());
        parcelI1.recycle();
        return ui40VarB4;
    }

    @Override // defpackage.h150
    public final zzey getLiteSdkVersion() {
        Parcel parcelI1 = i1(1, l0());
        zzey zzeyVar = (zzey) m540.a(parcelI1, zzey.CREATOR);
        parcelI1.recycle();
        return zzeyVar;
    }
}
