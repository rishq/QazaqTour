package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y470 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        String strF0 = null;
        zze zzeVar = null;
        Bundle bundleB0 = null;
        String strF1 = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        long jH0 = 0;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 2:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 3:
                    zzeVar = (zze) al6.e0(parcel, i, zze.CREATOR);
                    break;
                case 4:
                    bundleB0 = al6.b0(i, parcel);
                    break;
                case 5:
                    strF1 = al6.f0(i, parcel);
                    break;
                case 6:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 7:
                    strF3 = al6.f0(i, parcel);
                    break;
                case '\b':
                    strF4 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzv(strF0, jH0, zzeVar, bundleB0, strF1, strF2, strF3, strF4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzv[i];
    }
}
