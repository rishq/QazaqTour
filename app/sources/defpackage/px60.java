package defpackage;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzfu;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class px60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        long jH0 = 0;
        long jH1 = 0;
        int iG0 = 0;
        int iG1 = 0;
        boolean zC0 = false;
        int iG2 = 0;
        boolean zC1 = false;
        boolean zC2 = false;
        int iG3 = 0;
        int iG4 = 0;
        int iG5 = 0;
        Bundle bundleB0 = null;
        ArrayList arrayListH0 = null;
        String strF0 = null;
        zzfu zzfuVar = null;
        Location location = null;
        String strF1 = null;
        Bundle bundleB1 = null;
        Bundle bundleB2 = null;
        ArrayList arrayListH1 = null;
        String strF2 = null;
        String strF3 = null;
        zzc zzcVar = null;
        String strF4 = null;
        ArrayList arrayListH2 = null;
        String strF5 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 2:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 3:
                    bundleB0 = al6.b0(i, parcel);
                    break;
                case 4:
                    iG1 = al6.G0(i, parcel);
                    break;
                case 5:
                    arrayListH0 = al6.h0(i, parcel);
                    break;
                case 6:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 7:
                    iG2 = al6.G0(i, parcel);
                    break;
                case '\b':
                    zC1 = al6.C0(i, parcel);
                    break;
                case '\t':
                    strF0 = al6.f0(i, parcel);
                    break;
                case '\n':
                    zzfuVar = (zzfu) al6.e0(parcel, i, zzfu.CREATOR);
                    break;
                case 11:
                    location = (Location) al6.e0(parcel, i, Location.CREATOR);
                    break;
                case '\f':
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\r':
                    bundleB1 = al6.b0(i, parcel);
                    break;
                case 14:
                    bundleB2 = al6.b0(i, parcel);
                    break;
                case 15:
                    arrayListH1 = al6.h0(i, parcel);
                    break;
                case 16:
                    strF2 = al6.f0(i, parcel);
                    break;
                case 17:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 18:
                    zC2 = al6.C0(i, parcel);
                    break;
                case 19:
                    zzcVar = (zzc) al6.e0(parcel, i, zzc.CREATOR);
                    break;
                case 20:
                    iG3 = al6.G0(i, parcel);
                    break;
                case 21:
                    strF4 = al6.f0(i, parcel);
                    break;
                case 22:
                    arrayListH2 = al6.h0(i, parcel);
                    break;
                case 23:
                    iG4 = al6.G0(i, parcel);
                    break;
                case 24:
                    strF5 = al6.f0(i, parcel);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    iG5 = al6.G0(i, parcel);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    jH1 = al6.H0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzm(iG0, jH0, bundleB0, iG1, arrayListH0, zC0, iG2, zC1, strF0, zzfuVar, location, strF1, bundleB1, bundleB2, arrayListH1, strF2, strF3, zC2, zzcVar, iG3, strF4, arrayListH2, iG4, strF5, iG5, jH1);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzm[i];
    }
}
