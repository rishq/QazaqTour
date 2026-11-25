package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qx60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        long jH0 = 0;
        boolean zC0 = false;
        int iG0 = 0;
        int iG1 = 0;
        boolean zC1 = false;
        zzc zzcVar = null;
        IBinder iBinderF0 = null;
        IBinder iBinderF1 = null;
        IBinder iBinderF2 = null;
        IBinder iBinderF3 = null;
        String strF0 = null;
        String strF1 = null;
        IBinder iBinderF4 = null;
        String strF2 = null;
        VersionInfoParcel versionInfoParcel = null;
        String strF3 = null;
        zzl zzlVar = null;
        IBinder iBinderF5 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        IBinder iBinderF6 = null;
        IBinder iBinderF7 = null;
        IBinder iBinderF8 = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    zzcVar = (zzc) al6.e0(parcel, i, zzc.CREATOR);
                    break;
                case 3:
                    iBinderF0 = al6.F0(i, parcel);
                    break;
                case 4:
                    iBinderF1 = al6.F0(i, parcel);
                    break;
                case 5:
                    iBinderF2 = al6.F0(i, parcel);
                    break;
                case 6:
                    iBinderF3 = al6.F0(i, parcel);
                    break;
                case 7:
                    strF0 = al6.f0(i, parcel);
                    break;
                case '\b':
                    zC0 = al6.C0(i, parcel);
                    break;
                case '\t':
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\n':
                    iBinderF4 = al6.F0(i, parcel);
                    break;
                case 11:
                    iG0 = al6.G0(i, parcel);
                    break;
                case '\f':
                    iG1 = al6.G0(i, parcel);
                    break;
                case '\r':
                    strF2 = al6.f0(i, parcel);
                    break;
                case 14:
                    versionInfoParcel = (VersionInfoParcel) al6.e0(parcel, i, VersionInfoParcel.CREATOR);
                    break;
                case 15:
                case 20:
                case 21:
                case 22:
                case 23:
                default:
                    al6.T0(i, parcel);
                    break;
                case 16:
                    strF3 = al6.f0(i, parcel);
                    break;
                case 17:
                    zzlVar = (zzl) al6.e0(parcel, i, zzl.CREATOR);
                    break;
                case 18:
                    iBinderF5 = al6.F0(i, parcel);
                    break;
                case 19:
                    strF4 = al6.f0(i, parcel);
                    break;
                case 24:
                    strF5 = al6.f0(i, parcel);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    strF6 = al6.f0(i, parcel);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    iBinderF6 = al6.F0(i, parcel);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    iBinderF7 = al6.F0(i, parcel);
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    iBinderF8 = al6.F0(i, parcel);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 30:
                    jH0 = al6.H0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new AdOverlayInfoParcel(zzcVar, iBinderF0, iBinderF1, iBinderF2, iBinderF3, strF0, zC0, strF1, iBinderF4, iG0, iG1, strF2, versionInfoParcel, strF3, zzlVar, iBinderF5, strF4, strF5, strF6, iBinderF6, iBinderF7, iBinderF8, zC1, jH0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new AdOverlayInfoParcel[i];
    }
}
