package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.location.CurrentLocationRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip60 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        WorkSource workSource = new WorkSource();
        zzd zzdVar = null;
        int iG0 = 0;
        boolean zC0 = false;
        int iG1 = 0;
        long jH0 = Long.MAX_VALUE;
        long jH1 = Long.MAX_VALUE;
        int iG2 = 102;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 2:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 3:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 4:
                    jH1 = al6.H0(i, parcel);
                    break;
                case 5:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 6:
                    workSource = (WorkSource) al6.e0(parcel, i, WorkSource.CREATOR);
                    break;
                case 7:
                    iG1 = al6.G0(i, parcel);
                    break;
                case '\b':
                default:
                    al6.T0(i, parcel);
                    break;
                case '\t':
                    zzdVar = (zzd) al6.e0(parcel, i, zzd.CREATOR);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new CurrentLocationRequest(jH0, iG0, iG2, jH1, zC0, iG1, workSource, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new CurrentLocationRequest[i];
    }
}
