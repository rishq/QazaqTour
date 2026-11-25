package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.zzb;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wq40 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        WorkSource workSource = null;
        String strF0 = null;
        int[] iArrD0 = null;
        String strF1 = null;
        String strF2 = null;
        long jH0 = 0;
        long jH1 = 0;
        boolean zC0 = false;
        boolean zC1 = false;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    jH0 = al6.H0(i, parcel);
                    break;
                case 2:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 3:
                    workSource = (WorkSource) al6.e0(parcel, i, WorkSource.CREATOR);
                    break;
                case 4:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 5:
                    iArrD0 = al6.d0(i, parcel);
                    break;
                case 6:
                    zC1 = al6.C0(i, parcel);
                    break;
                case 7:
                    strF1 = al6.f0(i, parcel);
                    break;
                case '\b':
                    jH1 = al6.H0(i, parcel);
                    break;
                case '\t':
                    strF2 = al6.f0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzb(jH0, zC0, workSource, strF0, iArrD0, zC1, strF1, jH1, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzb[i];
    }
}
