package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class at30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        WorkSource workSource = new WorkSource();
        zzd zzdVar = null;
        boolean zC0 = false;
        int iG0 = 0;
        int iG1 = 0;
        boolean zC1 = false;
        long jH0 = -1;
        float fE0 = 0.0f;
        int iG2 = Integer.MAX_VALUE;
        long jH1 = Long.MAX_VALUE;
        long jH2 = Long.MAX_VALUE;
        long jH3 = 0;
        long jH4 = 600000;
        long jH5 = 3600000;
        int iG3 = 102;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iG3 = al6.G0(i, parcel);
                    break;
                case 2:
                    jH5 = al6.H0(i, parcel);
                    break;
                case 3:
                    jH4 = al6.H0(i, parcel);
                    break;
                case 4:
                case 14:
                default:
                    al6.T0(i, parcel);
                    break;
                case 5:
                    jH1 = al6.H0(i, parcel);
                    break;
                case 6:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 7:
                    fE0 = al6.E0(i, parcel);
                    break;
                case '\b':
                    jH3 = al6.H0(i, parcel);
                    break;
                case '\t':
                    zC0 = al6.C0(i, parcel);
                    break;
                case '\n':
                    jH2 = al6.H0(i, parcel);
                    break;
                case 11:
                    jH0 = al6.H0(i, parcel);
                    break;
                case '\f':
                    iG0 = al6.G0(i, parcel);
                    break;
                case '\r':
                    iG1 = al6.G0(i, parcel);
                    break;
                case 15:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 16:
                    workSource = (WorkSource) al6.e0(parcel, i, WorkSource.CREATOR);
                    break;
                case 17:
                    zzdVar = (zzd) al6.e0(parcel, i, zzd.CREATOR);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new LocationRequest(iG3, jH5, jH4, jH3, jH1, jH2, iG2, fE0, zC0, jH0, iG0, iG1, zC1, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new LocationRequest[i];
    }
}
