package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l170 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ0 = al6.Z0(parcel);
        int iG0 = 0;
        int iG1 = 0;
        boolean zC0 = false;
        int iG2 = 0;
        int iG3 = 0;
        boolean zC1 = false;
        boolean zC2 = false;
        boolean zC3 = false;
        boolean zC4 = false;
        boolean zC5 = false;
        boolean zC6 = false;
        boolean zC7 = false;
        boolean zC8 = false;
        String strF0 = null;
        zzr[] zzrVarArr = null;
        while (parcel.dataPosition() < iZ0) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    strF0 = al6.f0(i, parcel);
                    break;
                case 3:
                    iG0 = al6.G0(i, parcel);
                    break;
                case 4:
                    iG1 = al6.G0(i, parcel);
                    break;
                case 5:
                    zC0 = al6.C0(i, parcel);
                    break;
                case 6:
                    iG2 = al6.G0(i, parcel);
                    break;
                case 7:
                    iG3 = al6.G0(i, parcel);
                    break;
                case '\b':
                    zzrVarArr = (zzr[]) al6.i0(parcel, i, zzr.CREATOR);
                    break;
                case '\t':
                    zC1 = al6.C0(i, parcel);
                    break;
                case '\n':
                    zC2 = al6.C0(i, parcel);
                    break;
                case 11:
                    zC3 = al6.C0(i, parcel);
                    break;
                case '\f':
                    zC4 = al6.C0(i, parcel);
                    break;
                case '\r':
                    zC5 = al6.C0(i, parcel);
                    break;
                case 14:
                    zC6 = al6.C0(i, parcel);
                    break;
                case 15:
                    zC7 = al6.C0(i, parcel);
                    break;
                case 16:
                    zC8 = al6.C0(i, parcel);
                    break;
                default:
                    al6.T0(i, parcel);
                    break;
            }
        }
        al6.n0(iZ0, parcel);
        return new zzr(strF0, iG0, iG1, zC0, iG2, iG3, zzrVarArr, zC1, zC2, zC3, zC4, zC5, zC6, zC7, zC8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzr[i];
    }
}
