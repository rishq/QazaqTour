package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbxr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dp40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        String strF1 = null;
        zzr zzrVar = null;
        zzm zzmVar = null;
        String strF2 = null;
        int iG0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 2:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 3:
                    zzrVar = (zzr) al6.e0(parcel, i, zzr.CREATOR);
                    break;
                case 4:
                    zzmVar = (zzm) al6.e0(parcel, i, zzm.CREATOR);
                    break;
                case 5:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 6:
                    strF2 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzbxr(strF0, strF1, zzrVar, zzmVar, iG0, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzbxr[i];
    }
}
