package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class em40 extends l540 implements fm40 {
    public em40() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) m540.a(parcel, ParcelFileDescriptor.CREATOR);
            m540.b(parcel);
            V2(parcelFileDescriptor);
        } else if (i == 2) {
            zzbb zzbbVar = (zzbb) m540.a(parcel, zzbb.CREATOR);
            m540.b(parcel);
            A2(zzbbVar);
        } else {
            if (i != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) m540.a(parcel, ParcelFileDescriptor.CREATOR);
            zzbud zzbudVar = (zzbud) m540.a(parcel, zzbud.CREATOR);
            m540.b(parcel);
            B1(parcelFileDescriptor2, zzbudVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
